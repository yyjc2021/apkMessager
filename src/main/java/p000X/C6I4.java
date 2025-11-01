package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6I4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6I4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6I4[] A01;
    public static final C6I4 A02;
    public static final C6I4 A03;
    public static final C6I4 A04;
    public static final C6I4 A05;
    public static final C6I4 A06;
    public static final C6I4 A07;
    public static final C6I4 A08;
    public final String eligibility;
    public final String value;

    static {
        C6I4 c6i4 = new C6I4("ELIGIBLE", 0, "eligible", "eligible");
        A04 = c6i4;
        C6I4 c6i42 = new C6I4("CHANNEL_DISABLED", 1, "channel_disabled", "channel_disabled");
        A03 = c6i42;
        C6I4 c6i43 = new C6I4("NO_RELATED", 2, "no_related", "no_related");
        A06 = c6i43;
        C6I4 c6i44 = new C6I4("NO_INFO", 3, "no_info", "no_related");
        A05 = c6i44;
        C6I4 c6i45 = new C6I4("SPONSORED_VIDEO", 4, "sponsored_video", "sponsored_video");
        A07 = c6i45;
        C6I4 c6i46 = new C6I4("CALL_TO_ACTION_VIDEO", 5, "call_to_action_video", "call_to_action_video");
        A02 = c6i46;
        C6I4 c6i47 = new C6I4("WRONG_STORY_TYPE", 6, "wrong_story_type", "wrong_story_type");
        A08 = c6i47;
        C6I4[] c6i4Arr = {c6i4, c6i42, c6i43, c6i44, c6i45, c6i46, c6i47, new C6I4("UNSUPPORTED_LOCATION", 7, "unsupported_location", "unsupported_location")};
        A01 = c6i4Arr;
        A00 = AbstractC269016z.A00(c6i4Arr);
    }

    public C6I4(String str, int i, String str2, String str3) {
        this.value = str2;
        this.eligibility = str3;
    }

    public static C6I4 valueOf(String str) {
        return (C6I4) Enum.valueOf(C6I4.class, str);
    }

    public static C6I4[] values() {
        return (C6I4[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
