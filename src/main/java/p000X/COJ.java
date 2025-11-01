package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class COJ implements InterfaceC30057E6u {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ COJ[] A01;
    public static final COJ A02;
    public final String text = "open_recorder";

    static {
        COJ coj = new COJ();
        A02 = coj;
        COJ[] cojArr = {coj};
        A01 = cojArr;
        A00 = AbstractC269016z.A00(cojArr);
    }

    public static COJ valueOf(String str) {
        return (COJ) Enum.valueOf(COJ.class, str);
    }

    public static COJ[] values() {
        return (COJ[]) A01.clone();
    }
}
