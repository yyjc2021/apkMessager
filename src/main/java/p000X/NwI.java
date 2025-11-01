package p000X;

import com.facebook.common.locale.Country;
import com.facebook.resources.p103ui.FbTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NwI implements OXj {

    /* renamed from: $t */
    public final int f2948$t;
    public final Object A00;

    public NwI(Object obj, int i) {
        this.f2948$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OXj
    public OUY AtP() {
        switch (this.f2948$t) {
            case 0:
                return C49760Nxo.A00((LSr) this.A00);
            case 1:
                return new C49759Nxn(AbstractC22356AkH.A0p(((LT1) this.A00).A0J.A02));
            default:
                LT1 lt1 = (LT1) this.A00;
                String strA0p = AbstractC22356AkH.A0p(lt1.A0G.A02);
                Country country = lt1.A02;
                C49758Nxm c49758Nxm = new C49758Nxm();
                c49758Nxm.A01 = strA0p;
                c49758Nxm.A00 = country;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49758Nxm;
        }
    }

    @Override // p000X.OXj
    public void BuV() {
        int i;
        FbTextView fbTextView;
        switch (this.f2948$t) {
            case 0:
                return;
            case 1:
                i = 8;
                fbTextView = ((LT1) this.A00).A0Q;
                break;
            default:
                i = 8;
                fbTextView = ((LT1) this.A00).A0R;
                break;
        }
        if (fbTextView != null) {
            fbTextView.setVisibility(i);
        }
    }

    @Override // p000X.OXj
    public void CTr(String str) {
        int i;
        FbTextView fbTextView;
        switch (this.f2948$t) {
            case 0:
                return;
            case 1:
                LT1 lt1 = (LT1) this.A00;
                i = 0;
                FbTextView fbTextView2 = lt1.A0Q;
                if (fbTextView2 != null) {
                    fbTextView2.setText(str);
                    fbTextView = lt1.A0Q;
                    break;
                } else {
                    return;
                }
            default:
                LT1 lt12 = (LT1) this.A00;
                i = 0;
                FbTextView fbTextView3 = lt12.A0R;
                if (fbTextView3 != null) {
                    fbTextView3.setText(str);
                    fbTextView = lt12.A0R;
                    break;
                } else {
                    return;
                }
        }
        fbTextView.setVisibility(i);
    }
}
