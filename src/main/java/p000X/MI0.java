package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MI0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MI0[] A01;
    public static final MI0 A02;
    public static final MI0 A03;
    public static final MI0 A04;
    public String pauseTag;
    public String resumeTag;

    static {
        MI0 mi0 = new MI0("ARCADE_PRESENTED", 0, "arcade_shown", "arcade_dismiss");
        A03 = mi0;
        MI0 mi02 = new MI0("APP_BACKGROUNDED", 1, "app_backgrounded", "app_foregrounded");
        A02 = mi02;
        MI0 mi03 = new MI0("MENU_PRESENTED", 2, "game_menu_shown", "game_menu_hidden");
        A04 = mi03;
        MI0[] mi0Arr = {mi0, mi02, mi03};
        A01 = mi0Arr;
        A00 = AbstractC269016z.A00(mi0Arr);
    }

    public MI0(String str, int i, String str2, String str3) {
        this.pauseTag = str2;
        this.resumeTag = str3;
    }

    public static MI0 valueOf(String str) {
        return (MI0) Enum.valueOf(MI0.class, str);
    }

    public static MI0[] values() {
        return (MI0[]) A01.clone();
    }
}
