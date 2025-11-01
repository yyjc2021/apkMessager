package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class F4G extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "SafetyDetectionSettingsFragment";
    public FbUserSession A00;
    public C165737od A01;
    public C34417GQj A02;
    public C93834aM A03;
    public boolean A04 = true;
    public final C273418w A06 = AbstractC22354AkF.A0O();
    public final C118595iC A08 = (C118595iC) C272118f.A01(68360);
    public final View.OnClickListener A05 = ViewOnClickListenerC34509Gah.A00(this, 14);
    public final UBW A07 = Gv5.A03(this, 100);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(F4G f4g, boolean z) {
        C165737od c165737od;
        String str;
        if (z) {
            str = "fbUserSession";
            if (f4g.A00 != null) {
                if (C18N.A1X(C1CO.A03(), 72343368277043088L)) {
                    C168547uP c168547uP = (C168547uP) AbstractC272018e.A05(132719);
                    FbUserSession fbUserSession = f4g.A00;
                    if (fbUserSession != null) {
                        c168547uP.A02(fbUserSession, C0RG.A00);
                        f4g.A04 = z;
                        f4g.A1d();
                        c165737od = f4g.A01;
                        if (c165737od == null) {
                            f4g.requireContext();
                            EnumC165757of enumC165757of = EnumC165757of.A03;
                            C22409Al9 c22409Al9 = new C22409Al9(15, f4g, z);
                            if (!z && C18N.A1X(C1CO.A03(), 72343368277174162L)) {
                                C27248CrM c27248CrM = c165737od.A01;
                                C273418w.A0E(c27248CrM.A00).execute(new HBN(c27248CrM));
                            }
                            ((H6M) AbstractC29061Hl.A06(c165737od.A00, 99520)).A02(c22409Al9, enumC165757of.f393id, z);
                            return;
                        }
                        str = "userSafetySettingsManager";
                    }
                } else {
                    f4g.A04 = z;
                    f4g.A1d();
                    c165737od = f4g.A01;
                    if (c165737od == null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        boolean z;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L != null) {
            this.A01 = new C165737od(fbUserSessionA0L);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A02 = (C34417GQj) C1C7.A05(fbUserSession, 99643);
                if (bundle == null) {
                    A1e(FOB.SCAM_DETECTION_SETTINGS_PAGE);
                }
                this.A03 = AbstractC22361AkM.A0X(this);
                try {
                    C165737od c165737od = this.A01;
                    if (c165737od == null) {
                        C24750yX.A0O("userSafetySettingsManager");
                        throw C0RU.createAndThrow();
                    }
                    C7p8 c7p8 = C7p8.A03;
                    C7p8 c7p82 = (C7p8) ((C7p7) AbstractC29061Hl.A06(c165737od.A00, 68337)).A00.get("SCAM_DETECTION");
                    if (c7p82 != null) {
                        z = c7p82 == c7p8;
                    }
                    this.A04 = z;
                    return;
                } catch (Exception unused) {
                    A1e(this.A04 ? FOB.ERROR_MESSAGE_TOGGLE_OFF : FOB.ERROR_MESSAGE_TOGGLE_ON);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null || !isAdded()) {
            return;
        }
        A1c();
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132032960;
        c27605CyS.A01(GwU.A00(this, 31));
        C27357CtL c27357CtLA00 = c27605CyS.A00();
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        UBW ubw = this.A07;
        View.OnClickListener onClickListener = this.A05;
        boolean z = this.A04;
        C24750yX.A0J(ubw, onClickListener);
        C31908Eva c31908Eva = new C31908Eva();
        c31908Eva.A02 = migColorSchemeA0k;
        c31908Eva.A01 = ubw;
        c31908Eva.A00 = onClickListener;
        c31908Eva.A03 = z;
        AbstractC25831CFz.A0B(c31908Eva, c41681s6A0I, lithoView, this, c27357CtLA00);
    }

    @NeverInline
    public final void A1e(FOB fob) {
        C34417GQj c34417GQj = this.A02;
        if (c34417GQj == null) {
            C24750yX.A0O("scamDetectionLogger");
            throw C0RU.createAndThrow();
        }
        c34417GQj.A02(fob, C2KN.A0L, ThreadKey.A09(0L));
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -109802581);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(1029448286, iA05);
        return lithoViewA1Y;
    }
}
