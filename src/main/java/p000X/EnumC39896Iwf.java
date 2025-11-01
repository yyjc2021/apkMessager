package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39896Iwf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39896Iwf[] A01;
    public static final EnumC39896Iwf A02;
    public static final EnumC39896Iwf A03;
    public static final EnumC39896Iwf A04;
    public static final EnumC39896Iwf A05;
    public static final EnumC39896Iwf A06;
    public static final EnumC39896Iwf A07;
    public final String code;

    static {
        EnumC39896Iwf enumC39896Iwf = new EnumC39896Iwf("MSGR_CAMERA_EFFECT_TRAY", 0, "msgr_camera_effect_tray");
        A02 = enumC39896Iwf;
        EnumC39896Iwf enumC39896Iwf2 = new EnumC39896Iwf("MSGR_PRIVACY_SETTING", 1, "msgr_privacy_setting");
        A03 = enumC39896Iwf2;
        EnumC39896Iwf enumC39896Iwf3 = new EnumC39896Iwf("MSGR_RTC_EFFECT", 2, "msgr_rtc_effect");
        A04 = enumC39896Iwf3;
        EnumC39896Iwf enumC39896Iwf4 = new EnumC39896Iwf("MSGR_RTC_MIMICRY", 3, "msgr_rtc_mimicry");
        A05 = enumC39896Iwf4;
        EnumC39896Iwf enumC39896Iwf5 = new EnumC39896Iwf("MSGR_RTC_POST_CALL", 4, "msgr_rtc_post_call");
        A06 = enumC39896Iwf5;
        EnumC39896Iwf enumC39896Iwf6 = new EnumC39896Iwf("MSGR_THREAD", 5, "msgr_thread");
        A07 = enumC39896Iwf6;
        EnumC39896Iwf[] enumC39896IwfArr = {enumC39896Iwf, enumC39896Iwf2, enumC39896Iwf3, enumC39896Iwf4, enumC39896Iwf5, enumC39896Iwf6, new EnumC39896Iwf("FB_RTC_EFFECT_TRAY", 6, "fb_rtc_effect_tray")};
        A01 = enumC39896IwfArr;
        A00 = AbstractC269016z.A00(enumC39896IwfArr);
    }

    public EnumC39896Iwf(String str, int i, String str2) {
        this.code = str2;
    }

    public static EnumC39896Iwf valueOf(String str) {
        return (EnumC39896Iwf) Enum.valueOf(EnumC39896Iwf.class, str);
    }

    public static EnumC39896Iwf[] values() {
        return (EnumC39896Iwf[]) A01.clone();
    }
}
