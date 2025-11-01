package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F49 extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "PhotosAndMediaPreferenceFragment";
    public FbUserSession A00;
    public C34430GRj A01;
    public final C273418w A02 = C273318u.A00(147914);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C273418w.A0G(this.A02);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A01 = new C34430GRj(fragmentActivityRequireActivity, fbUserSession);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        Context context;
        String str;
        Boolean boolValueOf;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || (context = getContext()) == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030736;
        C27357CtL c27357CtLA00 = c27605CyS.A00();
        FbUserSession fbUserSession = this.A00;
        Boolean boolValueOf2 = null;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            C34430GRj c34430GRj = this.A01;
            str = "controller";
            if (c34430GRj != null) {
                String strA05 = c34430GRj.A05(C57782iL.A0f);
                C34430GRj c34430GRj2 = this.A01;
                if (c34430GRj2 != null) {
                    String strA052 = c34430GRj2.A05(C57782iL.A0h);
                    C34430GRj c34430GRj3 = this.A01;
                    if (c34430GRj3 != null) {
                        String strA053 = c34430GRj3.A05(C57782iL.A01);
                        C34430GRj c34430GRj4 = this.A01;
                        if (c34430GRj4 != null) {
                            String strA054 = c34430GRj4.A05(C57782iL.A07);
                            C34430GRj c34430GRj5 = this.A01;
                            if (c34430GRj5 != null) {
                                boolean zA07 = c34430GRj5.A07();
                                C34430GRj c34430GRj6 = this.A01;
                                if (c34430GRj6 != null) {
                                    if (c34430GRj6.A08()) {
                                        C34430GRj c34430GRj7 = this.A01;
                                        if (c34430GRj7 != null) {
                                            boolValueOf = Boolean.valueOf(C18N.A1W(C273418w.A0B(c34430GRj7.A0B), C1DM.A1X));
                                        }
                                    } else {
                                        boolValueOf = null;
                                    }
                                    C34430GRj c34430GRj8 = this.A01;
                                    if (c34430GRj8 != null) {
                                        if (C18N.A1X(C273418w.A09(c34430GRj8.A0D), 36321348716414436L) && !c34430GRj8.A08()) {
                                            C34430GRj c34430GRj9 = this.A01;
                                            if (c34430GRj9 != null) {
                                                boolValueOf2 = Boolean.valueOf(((G9G) C273418w.A0D(c34430GRj9.A0D)).A00());
                                                if (this.A01 != null) {
                                                }
                                            }
                                        } else if (this.A01 != null) {
                                            boolean zA1X = C18N.A1X(C1CO.A08(), 36323655113855519L);
                                            C34430GRj c34430GRj10 = this.A01;
                                            if (c34430GRj10 != null) {
                                                C273418w.A0G(c34430GRj10.A0E);
                                                C33863FxC c33863FxC = new C33863FxC(this);
                                                Boolean boolValueOf3 = Boolean.valueOf(zA07);
                                                Boolean boolValueOf4 = Boolean.valueOf(zA1X);
                                                C31948EwE c31948EwE = new C31948EwE();
                                                c31948EwE.A00 = fbUserSession;
                                                c31948EwE.A03 = migColorSchemeA0k;
                                                c31948EwE.A02 = c34430GRj;
                                                c31948EwE.A07 = boolValueOf3;
                                                c31948EwE.A05 = boolValueOf;
                                                c31948EwE.A06 = boolValueOf2;
                                                c31948EwE.A04 = boolValueOf4;
                                                c31948EwE.A0A = strA05;
                                                c31948EwE.A0B = strA052;
                                                c31948EwE.A08 = strA053;
                                                c31948EwE.A09 = strA054;
                                                c31948EwE.A0C = true;
                                                c31948EwE.A01 = c33863FxC;
                                                AbstractC25831CFz.A0B(c31948EwE, c41681s6A07, lithoView, this, c27357CtLA00);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 953099600);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1370211702, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(2013988176);
        C34430GRj c34430GRj = this.A01;
        if (c34430GRj == null) {
            C24750yX.A0O("controller");
            throw C0RU.createAndThrow();
        }
        ((C40371pX) C273418w.A0D(c34430GRj.A0A)).A00("Leave current preference ", C0RG.A0j);
        super.onDestroy();
        C0DX.A08(1521922031, iA02);
    }
}
