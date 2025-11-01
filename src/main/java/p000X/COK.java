package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COK implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COK[] A01;
    public static final COK A02;
    public final String text = "open_drawer";

    static {
        COK cok = new COK();
        A02 = cok;
        COK[] cokArr = {cok};
        A01 = cokArr;
        A00 = AbstractC269016z.A00(cokArr);
    }

    public static COK valueOf(String str) {
        return (COK) Enum.valueOf(COK.class, str);
    }

    public static COK[] values() {
        return (COK[]) A01.clone();
    }
}
