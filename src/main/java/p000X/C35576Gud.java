package p000X;

import android.view.View;
import com.facebook.messaging.business.bizrtc.plugins.settings.mesetting.PageRtcMeSetting;

/* renamed from: X.Gud */
/* loaded from: classes7.dex */
public final class C35576Gud implements UBW {

    /* renamed from: $t */
    public final int f1919$t;
    public final Object A00;
    public final String A01;

    public C35576Gud(String str, Object obj, int i) {
        this.f1919$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        switch (this.f1919$t) {
            case 0:
                A2P a2p = (A2P) C273418w.A0D(((PageRtcMeSetting) this.A00).A02);
                String str = this.A01;
                if (A2P.A00(a2p)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), C18M.A00(1975));
                    if (c62112rgA0A.isSampled()) {
                        AbstractC165617oR.A12(c62112rgA0A, str);
                        break;
                    }
                }
                break;
            case 1:
                ((InterfaceC36378HQd) this.A00).CP8(this.A01);
                break;
            case 2:
                C8L0 c8l0 = ((C31984Ewo) this.A00).A00;
                if (c8l0 != null) {
                    c8l0.A0I.put(this.A01, AnonymousClass001.A0K());
                    C8L0.A01(c8l0);
                    break;
                }
                break;
        }
    }
}
