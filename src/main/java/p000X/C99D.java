package p000X;

import com.facebook.messaging.business.bizrtc.plugins.entrypoint.dataload.PageRtcEntrypointDataLoad;
import redex.C$StoreFenceHelper;

/* renamed from: X.99D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C99D {
    public final /* synthetic */ PageRtcEntrypointDataLoad A00;
    public final /* synthetic */ C180548eO A01;
    public final /* synthetic */ C03G A02;

    public C99D(PageRtcEntrypointDataLoad pageRtcEntrypointDataLoad, C180548eO c180548eO, C03G c03g) {
        this.A01 = c180548eO;
        this.A00 = pageRtcEntrypointDataLoad;
        this.A02 = c03g;
    }

    public final void A00(EnumC168497uK enumC168497uK, EnumC198269Yh enumC198269Yh, boolean z, boolean z2) {
        C179818cm c179818cm;
        C180548eO c180548eO = this.A01;
        if (enumC198269Yh == null) {
            EnumC198269Yh enumC198269Yh2 = EnumC198269Yh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            c179818cm = new C179818cm();
            c179818cm.A03 = z;
            c179818cm.A01 = enumC198269Yh2;
        } else {
            c179818cm = new C179818cm();
            c179818cm.A03 = z;
            c179818cm.A01 = enumC198269Yh;
        }
        c179818cm.A02 = z2;
        c179818cm.A00 = enumC168497uK;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c180548eO.A02(c179818cm);
        if (z) {
            A2P a2p = (A2P) C273418w.A0D(this.A00.A02);
            String str = (String) this.A02.element;
            if (A2P.A00(a2p)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), C18M.A00(1969));
                if (c62112rgA0A.isSampled()) {
                    AbstractC165617oR.A12(c62112rgA0A, str);
                }
            }
        }
    }
}
