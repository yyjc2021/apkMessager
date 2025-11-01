package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COM implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COM[] A01;
    public static final COM A02;
    public final String text;

    static {
        COM com2 = new COM("CLICK_SEND_POWER_UP", 0, "click_send_power_up");
        A02 = com2;
        COM[] comArr = {com2, new COM("VIEW_AVATAR_POWER_UP", 1, "view_avatar_power_up")};
        A01 = comArr;
        A00 = AbstractC269016z.A00(comArr);
    }

    public COM(String str, int i, String str2) {
        this.text = str2;
    }

    public static COM valueOf(String str) {
        return (COM) Enum.valueOf(COM.class, str);
    }

    public static COM[] values() {
        return (COM[]) A01.clone();
    }
}
