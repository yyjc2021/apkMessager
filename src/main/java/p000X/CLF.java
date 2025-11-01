package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLF[] A01;
    public static final CLF A02;
    public static final CLF A03;
    public static final CLF A04;
    public static final CLF A05;
    public static final CLF A06;
    public final int value;

    static {
        CLF clf = new CLF("INITIAL", 0, -1);
        A03 = clf;
        CLF clf2 = new CLF("IN_PROGRESS", 1, 1);
        A04 = clf2;
        CLF clf3 = new CLF("SUCCESS", 2, 2);
        A06 = clf3;
        CLF clf4 = new CLF("ERROR", 3, 3);
        A02 = clf4;
        CLF clf5 = new CLF("NO_RC_IN_BLOCK_STORE", 4, 4);
        A05 = clf5;
        CLF[] clfArr = {clf, clf2, clf3, clf4, clf5};
        A01 = clfArr;
        A00 = AbstractC269016z.A00(clfArr);
    }

    public CLF(String str, int i, int i2) {
        this.value = i2;
    }

    public static CLF valueOf(String str) {
        return (CLF) Enum.valueOf(CLF.class, str);
    }

    public static CLF[] values() {
        return (CLF[]) A01.clone();
    }
}
