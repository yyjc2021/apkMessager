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
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C70 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "BestPracticesFragment";
    public ThreadKey A00;
    public InterfaceC30151EAl A01;
    public InterfaceC30126E9m A02;
    public boolean A03;
    public FbUserSession A04;
    public final C118315hS A05 = AbstractC22359AkK.A0e();

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A04 = C18P.A0L(this);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A01 = interfaceC30151EAl;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1739993548);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        Context applicationContext = lithoViewA1Y.getContext().getApplicationContext();
        C24750yX.A0F(applicationContext);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(applicationContext, 66203);
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            InterfaceC30126E9m interfaceC30126E9m = this.A02;
            if (interfaceC30126E9m == null) {
                str = "actionHandler";
            } else {
                ThreadKey threadKey = this.A00;
                if (threadKey != null) {
                    C118315hS c118315hS = this.A05;
                    boolean z = this.A03;
                    C18O.A1N(migColorScheme, 2, c118315hS);
                    C25023BpE c25023BpE = new C25023BpE();
                    c25023BpE.A00 = fbUserSession;
                    c25023BpE.A04 = migColorScheme;
                    c25023BpE.A03 = interfaceC30126E9m;
                    c25023BpE.A01 = threadKey;
                    c25023BpE.A02 = c118315hS;
                    c25023BpE.A05 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoViewA1Y.A10(c25023BpE);
                    C0DX.A08(2103087418, iA05);
                    return lithoViewA1Y;
                }
                str = "threadKey";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1485475377);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A01;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.CrA(getString(2132034316));
        }
        C0DX.A08(551547810, iA02);
    }
}
