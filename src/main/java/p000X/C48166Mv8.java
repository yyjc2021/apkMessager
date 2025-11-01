package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Mv8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48166Mv8 {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public static C48166Mv8 A00(String str, String str2) {
        C48166Mv8 c48166Mv8 = new C48166Mv8();
        c48166Mv8.A05 = false;
        c48166Mv8.A01 = null;
        c48166Mv8.A00 = 0;
        c48166Mv8.A04 = null;
        c48166Mv8.A02 = str;
        c48166Mv8.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48166Mv8;
    }
}
