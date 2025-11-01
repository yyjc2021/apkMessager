package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.13t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C260913t {
    public final C11L A00;
    public final C11L A01;
    public final C11L A02;
    public final C11L A03;
    public final C11L A04;
    public final boolean A05;

    public C260913t(C0DL c0dl, C258212s c258212s) {
        C11L c11lA01 = C072009u.A00;
        c11lA01 = c0dl.equals(C0DL.A00) ? c11lA01 : C11L.A01(c0dl);
        C11L c11lA012 = C258212s.A01.equals(c258212s) ? c11lA01 : C11L.A01(c258212s);
        this.A05 = true;
        this.A04 = c11lA01;
        this.A01 = c11lA01;
        this.A00 = c11lA01;
        this.A02 = c11lA01;
        this.A03 = c11lA012;
    }

    public C260913t(C14S c14s) {
        C11N c11nA01 = C11L.A01(c14s);
        C072009u c072009u = C072009u.A00;
        this.A05 = false;
        this.A04 = c11nA01;
        this.A01 = c072009u;
        this.A00 = c072009u;
        this.A02 = c072009u;
        this.A03 = c072009u;
    }

    public C260913t(C14S c14s, byte b) {
        C11N c11nA01 = C11L.A01(c14s);
        C072009u c072009u = C072009u.A00;
        C11N c11nA012 = C11L.A01(Byte.valueOf(b));
        this.A05 = false;
        this.A04 = c11nA01;
        this.A01 = c072009u;
        this.A00 = c11nA012;
        this.A02 = c072009u;
        this.A03 = c072009u;
    }

    public C260913t(C14S c14s, Exception exc) {
        C11N c11nA01 = C11L.A01(c14s);
        C11N c11n = new C11N();
        c11n.reference = exc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C072009u c072009u = C072009u.A00;
        this.A05 = false;
        this.A04 = c11nA01;
        this.A01 = c11n;
        this.A00 = c072009u;
        this.A02 = c072009u;
        this.A03 = c072009u;
    }
}
