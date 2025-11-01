package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QMs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53527QMs {
    public static final C53527QMs A01;
    public static final C53527QMs A02;
    public static final C53527QMs A03;
    public String A00;

    static {
        C53527QMs c53527QMs = new C53527QMs();
        c53527QMs.A00 = "ENABLED";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c53527QMs;
        C53527QMs c53527QMs2 = new C53527QMs();
        c53527QMs2.A00 = "DISABLED";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c53527QMs2;
        C53527QMs c53527QMs3 = new C53527QMs();
        c53527QMs3.A00 = "DESTROYED";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c53527QMs3;
    }

    public String toString() {
        return this.A00;
    }
}
