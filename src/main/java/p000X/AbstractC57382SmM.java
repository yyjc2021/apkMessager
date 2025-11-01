package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SmM */
/* loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC57382SmM {
    public static UCC A00(UCC ucc, UCC ucc2) {
        if (ucc2 == UCC.A00) {
            return ucc;
        }
        C58640TaD c58640TaD = new C58640TaD();
        c58640TaD.A01 = ucc;
        c58640TaD.A00 = ucc2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58640TaD;
    }
}
