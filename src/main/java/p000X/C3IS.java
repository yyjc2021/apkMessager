package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3IS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3IS {
    public int A00;
    public int A01;
    public Integer A02 = null;
    public String A03;
    public String A04;

    public C3IS(String str, String str2, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A04 = str;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
