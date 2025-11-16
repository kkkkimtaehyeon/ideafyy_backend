CREATE TABLE users
(
    id                BIGSERIAL PRIMARY KEY,
    email             VARCHAR(255) UNIQUE NOT NULL,
    username          VARCHAR(100)        NOT NULL,
    introduction      VARCHAR(100),
    profile_image_url VARCHAR(300),
    password          VARCHAR(255)        NOT NULL,
    created_at        TIMESTAMPTZ DEFAULT NOW()
);

drop table idea_post;
CREATE TABLE idea_post
(
    id                BIGSERIAL     NOT NULL,
    title             VARCHAR(100)  NOT NULL,
    summary           VARCHAR(500)  NOT NULL,
    category          VARCHAR(50)   NOT NULL,
    stage             VARCHAR(50)   NOT NULL,
    problem           TEXT          NOT NULL,
    solution          TEXT          NOT NULL,
    target_user       TEXT          NOT NULL,
    feedback          TEXT          NULL,
    revenue_model     TEXT          NULL,
    tech_stacks       TEXT          NULL,
    alternatives      TEXT          NULL,
    key_metrics       TEXT          NULL,
    thumbnail_url     VARCHAR(2000) NULL,
    url_map           jsonb         NULL,
    is_deleted        BOOLEAN       NOT NULL DEFAULT FALSE,
    created_at        TIMESTAMPTZ   NOT NULL DEFAULT NOW(),
    updated_at        TIMESTAMPTZ   NULL,
    view_count        INT           NOT NULL default 0,
    like_count        INT           NOT NULL default 0,
    comment_count     INT           NOT NULL default 0,
    user_id           BIGINT        NOT NULL,
    summary_embedding vector(3072)  NULL,
    primary key (id),
    foreign key (user_id) references users (id) on delete cascade
);
drop table idea_attachment;
CREATE TABLE idea_attachment
(
    id           BIGSERIAL     NOT NULL,
    file_name    VARCHAR(200)  NULL,
    file_type    VARCHAR(10)   NULL,
    file_url     VARCHAR(2000) NULL,
    created_at   TIMESTAMPTZ   NOT NULL,
    idea_post_id BIGINT        NOT NULL,
    description  VARCHAR(500)  NOT NULL,
    is_deleted   BOOLEAN       NOT NULL DEFAULT FALSE,
    primary key (id),
    foreign key (idea_post_id) references idea_post (id) on delete cascade
);

drop table comment;
CREATE TABLE comment
(
    id                BIGSERIAL    NOT NULL,
    content           VARCHAR(500) NOT NULL CHECK (char_length(content) >= 1),
    is_deleted        BOOLEAN      NULL DEFAULT FALSE,
    created_at        TIMESTAMPTZ  NULL DEFAULT NOW(),
    updated_at        TIMESTAMPTZ  NULL,
    idea_post_id      BIGSERIAL    NOT NULL,
    user_id           BIGINT       NOT NULL,
    parent_comment_id BIGINT       NULL,
    primary key (id),
    foreign key (idea_post_id) references idea_post (id),
    foreign key (user_id) references users (id),
    foreign key (parent_comment_id) references comment (id) ON DELETE CASCADE
);

drop table idea_rating;
CREATE TABLE idea_rating
(
    id           BIGSERIAL NOT NULL,
    rating       SMALLINT  NOT NULL CHECK ( rating BETWEEN 0 AND 5 ),
    user_id      BIGINT    NOT NULL,
    idea_post_id BIGINT    NOT NULL,
    primary key (id),
    foreign key (user_id) references users (id) on delete cascade,
    foreign key (idea_post_id) references idea_post (id) on delete cascade,
    unique (user_id, idea_post_id)
);

CREATE TABLE likes
(
    id           BIGSERIAL NOT NULL,
    user_id      BIGINT    NOT NULL,
    idea_post_id BIGINT    NOT NULL,
    primary key (id),
    foreign key (user_id) references users (id) on delete cascade,
    foreign key (idea_post_id) references idea_post (id) on delete cascade,
    unique (user_id, idea_post_id)
);