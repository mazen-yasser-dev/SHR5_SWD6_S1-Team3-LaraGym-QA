package utils;

public final class TestConfig {

    private TestConfig() {
    }

    public static final String ADMIN_URL = get("admin.url", "ADMIN_BASE_URL", "https://admin.mazenyasser.me");
    public static final String MEMBER_URL = get("member.url", "MEMBER_BASE_URL", "https://member.mazenyasser.me");

    public static final String ADMIN_EMAIL = get("admin.email", "ADMIN_EMAIL", "admin@admin.com");
    public static final String ADMIN_PASSWORD = get("admin.password", "ADMIN_PASSWORD", "password");

    public static final String MAZEN_MEMBER_EMAIL = get("mazen.member.email", "MAZEN_MEMBER_EMAIL", "member4@example.com");
    public static final String MAZEN_MEMBER_NAME = get("mazen.member.name", "MAZEN_MEMBER_NAME", "Member 4");
    public static final String MAZEN_MEMBER_PASSWORD = get("mazen.member.password", "MAZEN_MEMBER_PASSWORD", "password");

    public static final String SALMA_MEMBER_EMAIL = get("salma.member.email", "MEMBER_EMAIL", "member2@example.com");
    public static final String SALMA_MEMBER_PASSWORD = get("salma.member.password", "MEMBER_PASSWORD", "password");

    public static final String HANY_MEMBER_EMAIL = get("hany.member.email", "HANY_MEMBER_EMAIL", "member10@example.com");
    public static final String HANY_MEMBER_PASSWORD = get("hany.member.password", "HANY_MEMBER_PASSWORD", "password");

    public static final String SAMEH_MEMBER_EMAIL = get("sameh.member.email", "GYM_EMAIL", "member5@example.com");
    public static final String SAMEH_MEMBER_PASSWORD = get("sameh.member.password", "GYM_PASSWORD", "password");

    public static final String BROWSER = get("browser", "BROWSER", "chrome");
    public static final boolean HEADLESS = Boolean.parseBoolean(get("headless", "HEADLESS", "false"));

    private static String get(String propKey, String envKey, String fallback) {
        String prop = System.getProperty(propKey);
        if (prop != null && !prop.isBlank()) {
            return prop.trim();
        }
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) {
            return env.trim();
        }
        return fallback;
    }
}
