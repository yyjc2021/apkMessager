package p000X;

import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC81203pr {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC81203pr[] A02;
    public static final EnumC81203pr A03;
    public static final EnumC81203pr A04;
    public static final EnumC81203pr A05;
    public static final EnumC81203pr A06;
    public static final EnumC81203pr A07;
    public static final EnumC81203pr A08;
    public static final EnumC81203pr A09;
    public static final EnumC81203pr A0A;
    public static final EnumC81203pr A0B;
    public static final EnumC81203pr A0C;
    public static final EnumC81203pr A0D;
    public final String categoryName;

    static {
        EnumC81203pr enumC81203pr = new EnumC81203pr("RECENTS_TAB", 0, "Recents Tab");
        A09 = enumC81203pr;
        EnumC81203pr enumC81203pr2 = new EnumC81203pr("GROUPS_TAB", 1, "Groups Tab");
        A04 = enumC81203pr2;
        EnumC81203pr enumC81203pr3 = new EnumC81203pr("PEOPLE_TAB", 2, "People Tab");
        A07 = enumC81203pr3;
        EnumC81203pr enumC81203pr4 = new EnumC81203pr("SETTINGS_TAB", 3, "Settings Tab");
        A0B = enumC81203pr4;
        EnumC81203pr enumC81203pr5 = new EnumC81203pr("COMPOSE_MESSAGE_FLOW", 4, "Compose Message Flow");
        A03 = enumC81203pr5;
        EnumC81203pr enumC81203pr6 = new EnumC81203pr("QUICK_CAM", 5, "QuickCam");
        A08 = enumC81203pr6;
        EnumC81203pr enumC81203pr7 = new EnumC81203pr("MEDIA_TRAY", 6, "Media Tray");
        A05 = enumC81203pr7;
        EnumC81203pr enumC81203pr8 = new EnumC81203pr("STICKERS", 7, "Stickers");
        A0C = enumC81203pr8;
        EnumC81203pr enumC81203pr9 = new EnumC81203pr("VOICE_CLIPS", 8, "Voice Clips");
        A0D = enumC81203pr9;
        EnumC81203pr enumC81203pr10 = new EnumC81203pr("P2P", 9, "P2P");
        A06 = enumC81203pr10;
        EnumC81203pr enumC81203pr11 = new EnumC81203pr("SEARCH", 10, "Search");
        A0A = enumC81203pr11;
        EnumC81203pr enumC81203pr12 = new EnumC81203pr("DIALOG", 11, "Dialog");
        EnumC81203pr[] enumC81203prArr = {enumC81203pr, enumC81203pr2, enumC81203pr3, enumC81203pr4, enumC81203pr5, enumC81203pr6, enumC81203pr7, enumC81203pr8, enumC81203pr9, enumC81203pr10, enumC81203pr11, enumC81203pr12};
        A02 = enumC81203prArr;
        A01 = AbstractC269016z.A00(enumC81203prArr);
        A00 = C05A.A0D(new C03R("thread_list", enumC81203pr), new C03R("people", enumC81203pr3), new C03R("groups_tab", enumC81203pr2), new C03R("settings", enumC81203pr4), new C03R("thread", enumC81203pr5), new C03R("quickcam_popup", enumC81203pr6), new C03R("sticker_keyboard", enumC81203pr8), new C03R("payment_tray_popup", enumC81203pr10), new C03R("audio_popup", enumC81203pr9), new C03R("search", enumC81203pr11), new C03R("dialog", enumC81203pr12));
    }

    public EnumC81203pr(String str, int i, String str2) {
        this.categoryName = str2;
    }

    public static EnumC81203pr valueOf(String str) {
        return (EnumC81203pr) Enum.valueOf(EnumC81203pr.class, str);
    }

    public static EnumC81203pr[] values() {
        return (EnumC81203pr[]) A02.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.categoryName;
    }
}
