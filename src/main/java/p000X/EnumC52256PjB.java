package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.PjB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52256PjB implements InterfaceC55649RmC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52256PjB[] A01;
    public static final EnumC52256PjB A02;
    public static final EnumC52256PjB A03;
    public static final EnumC52256PjB A04;
    public static final EnumC52256PjB A05;
    public static final EnumC52256PjB A06;
    public static final EnumC52256PjB A07;
    public final String reasonName;

    static {
        EnumC52256PjB enumC52256PjB = new EnumC52256PjB("ADD_VIA_CAMERA_SHARE_SHEET", 0, "add_via_camera_share_sheet");
        A02 = enumC52256PjB;
        EnumC52256PjB enumC52256PjB2 = new EnumC52256PjB("ADD_VIA_CAMERA_STORY_SHORT_CUT", 1, "add_via_camera_story_short_cut");
        A03 = enumC52256PjB2;
        EnumC52256PjB enumC52256PjB3 = new EnumC52256PjB("ADD_VIA_COMPOSER", 2, "add_via_composer");
        A04 = enumC52256PjB3;
        EnumC52256PjB enumC52256PjB4 = new EnumC52256PjB("FINISH_AND_RETURN_ACTIVITY", 3, "finish_and_return_camera_activity");
        A07 = enumC52256PjB4;
        EnumC52256PjB enumC52256PjB5 = new EnumC52256PjB("ADD_VIA_COMPOSER_MEDIA_PICKER", 4, "add_via_composer_media_picker");
        A05 = enumC52256PjB5;
        EnumC52256PjB enumC52256PjB6 = new EnumC52256PjB("ADD_VIA_SHORT_FORM_VIDEO", 5, "add_via_short_form_video");
        A06 = enumC52256PjB6;
        EnumC52256PjB[] enumC52256PjBArr = {enumC52256PjB, enumC52256PjB2, enumC52256PjB3, enumC52256PjB4, enumC52256PjB5, enumC52256PjB6};
        A01 = enumC52256PjBArr;
        A00 = AbstractC269016z.A00(enumC52256PjBArr);
    }

    public EnumC52256PjB(String str, int i, String str2) {
        this.reasonName = str2;
    }

    public static EnumC52256PjB valueOf(String str) {
        return (EnumC52256PjB) Enum.valueOf(EnumC52256PjB.class, str);
    }

    public static EnumC52256PjB[] values() {
        return (EnumC52256PjB[]) A01.clone();
    }

    @Override // p000X.InterfaceC55649RmC
    public String B8w() {
        return this.reasonName;
    }
}
