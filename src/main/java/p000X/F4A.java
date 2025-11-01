package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F4A extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "DarkModeSettingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public final C33708FuF A02;
    public final C27357CtL A03;

    public F4A() {
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132021322;
        c27605CyS.A01(GwU.A00(this, 4));
        this.A03 = c27605CyS.A00();
        this.A02 = new C33708FuF(this);
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        C27357CtL c27357CtL = this.A03;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C33171bQ c33171bQ = (C33171bQ) C1C7.A05(fbUserSession, 67554);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                C33141bN c33141bN = (C33141bN) C1C7.A05(fbUserSession2, 68394);
                FbUserSession fbUserSession3 = this.A00;
                if (fbUserSession3 != null) {
                    C33708FuF c33708FuF = this.A02;
                    MigColorScheme migColorSchemeA00 = c33141bN.A00();
                    String strA00 = AbstractC33191bS.A00(C33171bQ.A00(c33171bQ, true));
                    C24750yX.A0G(c33708FuF, 3);
                    C31896EvN c31896EvN = new C31896EvN();
                    c31896EvN.A00 = fbUserSession3;
                    c31896EvN.A02 = migColorSchemeA00;
                    c31896EvN.A01 = c33708FuF;
                    c31896EvN.A03 = strA00;
                    AbstractC25831CFz.A0B(c31896EvN, c41681s6A07, lithoView, this, c27357CtL);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1970997462);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-1766145407, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(782283511);
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView != null) {
            lithoView.A0m();
        }
        super.onStop();
        C0DX.A08(-242837826, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
