package p000X;

import java.util.Set;

/* renamed from: X.QNj */
/* loaded from: classes10.dex */
public final class C53544QNj {
    public RHD A00;
    public final Set A01 = AnonymousClass001.A0x();
    public final /* synthetic */ RHH A02;

    public C53544QNj(RHH rhh) {
        this.A02 = rhh;
    }

    public void A00(RHD rhd) {
        this.A01.add(rhd);
        if (this.A00 == null) {
            this.A00 = rhd;
            C52497PoP c52497PoPB87 = rhd.A0B.B87();
            rhd.A0A = c52497PoPB87;
            HandlerC51360Org handlerC51360Org = rhd.A04;
            AbstractC116205dI.A01(c52497PoPB87);
            handlerC51360Org.A01(1, c52497PoPB87, true);
        }
    }
}
