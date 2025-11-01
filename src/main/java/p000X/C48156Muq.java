package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Muq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48156Muq {
    public String A00;
    public String A01;
    public String A02;
    public String A03 = null;
    public String A04;
    public boolean A05;

    public C48156Muq(String str, String str2, String str3, String str4, boolean z) {
        this.A04 = str;
        this.A02 = str2;
        this.A00 = str3;
        this.A05 = z;
        this.A01 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
