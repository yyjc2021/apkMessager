package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;

/* loaded from: classes9.dex */
public final class Ls8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FU1 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39896Iwf A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public Ls8() {
        super("FlmConsentWebView");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        FbUserSession fbUserSession = this.A00;
        FU1 fu1 = this.A01;
        boolean z = this.A03;
        EnumC39896Iwf enumC39896Iwf = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(view, fbUserSession, fu1);
        C24750yX.A0G(enumC39896Iwf, 5);
        SecureWebView secureWebView = (SecureWebView) view.findViewById(R.id._name_removed__res_0x7f0b13fe);
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0cce);
        String strBGV = ((MobileConfigUnsafeContext) C1CO.A08()).BGV(C1DO.A0A, C18M.A00(1383), 36881137573954616L);
        C24750yX.A0C(strBGV);
        Uri uriA0A = AbstractC22356AkH.A0A(AbstractC44811L6q.A03(strBGV), "consent_entry_source", enumC39896Iwf.code);
        Map<String, String> mapA0x = z ? C18O.A0x("x-fb-dark-mode", ConstantsKt.CAMERA_ID_BACK) : C05A.A0E();
        C24750yX.A0F(secureWebView);
        C24750yX.A0F(viewFindViewById);
        C24750yX.A0F(uriA0A);
        M19 m19 = new M19(viewFindViewById, 0);
        secureWebView.getSettings().setJavaScriptEnabled(true);
        secureWebView.getSettings().setCacheMode(2);
        Context contextA08 = AbstractC22353AkE.A08(c41681s6.A0C);
        M1E m1e = new M1E();
        C35706GzZ c35706GzZ = new C35706GzZ(contextA08, uriA0A, fu1);
        C21210rH c21210rH = new C21210rH();
        c21210rH.A00.add(m1e);
        c21210rH.A01.add(new InterfaceC15950gF[]{c35706GzZ}[0]);
        secureWebView.A01 = c21210rH.A01();
        secureWebView.A06(m19);
        secureWebView.loadUrl(uriA0A.toString(), mapA0x);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                Ls8 ls8 = (Ls8) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = ls8.A00;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A03 == ls8.A03) {
                    EnumC39896Iwf enumC39896Iwf = this.A02;
                    EnumC39896Iwf enumC39896Iwf2 = ls8.A02;
                    if (enumC39896Iwf != null) {
                        if (!enumC39896Iwf.equals(enumC39896Iwf2)) {
                            return false;
                        }
                    } else if (enumC39896Iwf2 != null) {
                        return false;
                    }
                    FU1 fu1 = this.A01;
                    FU1 fu12 = ls8.A01;
                    if (fu1 != null) {
                        if (!fu1.equals(fu12)) {
                            return false;
                        }
                    } else if (fu12 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        View viewA06 = AbstractC44810L6p.A06(LayoutInflater.from(context), C01932._name_removed__res_0x7f1e0229);
        C24750yX.A0C(viewA06);
        return viewA06;
    }
}
