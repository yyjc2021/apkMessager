package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SjY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57246SjY {
    public U8j A00;
    public boolean A01;

    public final void A00(PNB pnb) {
        boolean z = this.A01;
        String strA00 = AbstractC44809L6o.A00(192);
        if (z) {
            NQ8.A0A(strA00, "Skipping logging since initialization failed.");
            return;
        }
        try {
            U8j u8j = this.A00;
            SU6 su6 = SU6.DEFAULT;
            SR3 sr3 = new SR3();
            if (pnb == null) {
                throw AnonymousClass001.A0R("Null payload");
            }
            sr3.A01 = pnb;
            sr3.A00 = su6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8j.Cup(sr3);
        } catch (Throwable unused) {
            NQ8.A0A(strA00, "logging failed.");
        }
    }
}
