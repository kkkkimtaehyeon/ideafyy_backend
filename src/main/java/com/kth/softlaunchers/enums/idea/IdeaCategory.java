package com.kth.softlaunchers.enums.idea;

import java.util.ArrayList;
import java.util.List;

public enum IdeaCategory {
    TECHNOLOGY("Technology"),        // IT, 소프트웨어, 하드웨어
    HEALTH("Health"),                // 헬스케어, 웰빙, 의료
    EDUCATION("Education"),          // 교육, 학습, 온라인 강의
    ENVIRONMENT("Environment"),      // 친환경, 재생에너지, 환경 보호
    ENTERTAINMENT("Entertainment"),  // 게임, 영상, 음악, 여가
    FINANCE("Finance"),              // 핀테크, 투자, 금융 서비스
    SOCIAL("Social"),  // 사회 문제 해결, 비영리, 공익
    GOODS("Goods"),// 생활용품, 패션, 식음료
    MOBILITY("Mobility"),            // 자동차, 모빌리티, 물류
    OTHER("Other");                  // 기타

    public final String displayName;

    IdeaCategory(String displayName) {
        this.displayName = displayName;
    }

    public static List<String> getAllByDisplayName() {
        List<String> displayNames = new ArrayList<>();
        for (IdeaCategory category : IdeaCategory.values()) {
            displayNames.add(category.displayName);
        }
        return displayNames;
    }

}
