package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NiO implements OW7 {

    /* renamed from: $t */
    public final int f2874$t;
    public final Object A00;

    public NiO(Object obj, int i) {
        this.f2874$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OW7
    public void C4T(MMH mmh) {
        switch (this.f2874$t) {
            case 2:
                ((Ni2) this.A00).A01.onFailure(mmh);
                break;
            case 3:
                break;
            default:
                C24750yX.A0G(mmh, 0);
                ((OW7) this.A00).C4T(mmh);
                break;
        }
    }

    @Override // p000X.OW7
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C26733Cig c26733Cig;
        switch (this.f2874$t) {
            case 2:
                C52788PtO c52788PtO = (C52788PtO) obj;
                Ni2 ni2 = (Ni2) this.A00;
                C26103CRw c26103CRw = ni2.A00;
                AnonymousClass066.A00(c26103CRw.A00);
                if (c52788PtO != null && c52788PtO.A00() != null) {
                    E9D e9d = ni2.A01;
                    ARRequestAsset aRRequestAsset = c26103CRw.A00;
                    String strA00 = c52788PtO.A00();
                    LBB lbb = c26103CRw.A00.A02;
                    String str = lbb.A09;
                    String str2 = lbb.A0A;
                    AnonymousClass066.A00(str2);
                    String str3 = c26103CRw.A00.A02.A0B;
                    AnonymousClass066.A00(str3);
                    AbstractC22363AkO.A0u(3, strA00, str, str2, str3);
                    MS2 ms2 = new MS2();
                    ms2.A00 = c52788PtO;
                    ms2.A01 = aRRequestAsset;
                    ms2.A02 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    e9d.CXg(ms2);
                    break;
                } else {
                    ni2.A01.onFailure(AnonymousClass001.A0T("effect not loaded or effect file path null"));
                    break;
                }
                break;
            case 3:
                C52788PtO c52788PtO2 = (C52788PtO) obj;
                C196629Oh c196629Oh = (C196629Oh) this.A00;
                if (c196629Oh.isAttachedToWindow() && c52788PtO2 != null) {
                    C48303Myv c48303Myv = c52788PtO2.A00;
                    C26732Cif c26732Cif = c196629Oh.A00;
                    if (c26732Cif != null && (c26733Cig = c26732Cif.A00) != null) {
                        c26733Cig.A00.A03(c48303Myv);
                        break;
                    }
                }
                break;
            default:
                ((OW7) this.A00).onSuccess(obj);
                break;
        }
    }
}
