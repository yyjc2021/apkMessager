package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pdj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pdj[] A01;
    public static final Pdj A02;
    public static final Pdj A03;

    static {
        Pdj pdj = new Pdj("VOLUME_BUTTON", 0);
        A03 = pdj;
        Pdj pdj2 = new Pdj("CAPTURE_BUTTON", 1);
        A02 = pdj2;
        Pdj[] pdjArr = {pdj, pdj2};
        A01 = pdjArr;
        A00 = AbstractC269016z.A00(pdjArr);
    }

    public Pdj(String str, int i) {
    }

    public static Pdj valueOf(String str) {
        return (Pdj) Enum.valueOf(Pdj.class, str);
    }

    public static Pdj[] values() {
        return (Pdj[]) A01.clone();
    }
}
