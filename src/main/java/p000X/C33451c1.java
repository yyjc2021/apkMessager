package p000X;

import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.auth.blockstore.StoreBytesData;
import com.google.android.gms.common.Feature;
import redex.C$StoreFenceHelper;

/* renamed from: X.1c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33451c1 extends AbstractC63332tk implements C48O {
    public static final C33511cA A00;
    public static final L7I A01;
    public static final C1c2 A02;

    static {
        C1c2 c1c2 = new C1c2();
        A02 = c1c2;
        C1c3 c1c3 = new C1c3();
        A01 = c1c3;
        A00 = new C33511cA(c1c3, c1c2, "Blockstore.API");
    }

    @Override // p000X.C48O
    public final AnonymousClass416 BX1() {
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC48682Co.A04};
        O2U o2u = new O2U();
        o2u.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2u;
        lggA00.A02 = false;
        lggA00.A00 = 1651;
        return AbstractC63332tk.A00(this, lggA00.A01(), 0);
    }

    @Override // p000X.C48O
    public final AnonymousClass416 Csi(RetrieveBytesRequest retrieveBytesRequest) {
        C1ZW.A03(retrieveBytesRequest, "RetrieveBytesRequest cannot be null");
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC48682Co.A07};
        C49878O2f c49878O2f = new C49878O2f();
        c49878O2f.A01 = this;
        c49878O2f.A00 = retrieveBytesRequest;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = c49878O2f;
        lggA00.A02 = false;
        lggA00.A00 = 1668;
        return AbstractC63332tk.A00(this, lggA00.A01(), 0);
    }

    @Override // p000X.C48O
    public final AnonymousClass416 DDW(StoreBytesData storeBytesData) {
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC48682Co.A03, AbstractC48682Co.A05};
        C49877O2e c49877O2e = new C49877O2e();
        c49877O2e.A01 = this;
        c49877O2e.A00 = storeBytesData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = c49877O2e;
        lggA00.A00 = 1645;
        lggA00.A02 = false;
        return AbstractC63332tk.A00(this, lggA00.A01(), 1);
    }
}
