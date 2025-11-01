package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QWs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53685QWs {
    public int A00;
    public int A01;
    public int A02;
    public String A03;

    public C53685QWs(String str, int i, int i2, int i3) {
        this.A03 = str;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C53685QWs(String str, int i, int i2) {
        this.A03 = str;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
