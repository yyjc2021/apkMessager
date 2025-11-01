package com.facebook.messaging.wellbeing.selfremediation.restrict.nux;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28260DSg;
import p000X.C29495DtY;
import p000X.C30299EHe;
import p000X.C30379EKm;
import p000X.C35065Gjw;
import p000X.C4Q;
import p000X.C93774aF;
import p000X.CVW;
import p000X.DFH;
import p000X.E8N;
import p000X.EDI;
import p000X.InterfaceC30151EAl;
import p000X.InterfaceC36323HNy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class RestrictNuxFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC36323HNy {
    public E8N A00;
    public C4Q A01;
    public final C0K4 A02 = AnonymousClass016.A01(new C30379EKm(this, 42));
    public final C0K4 A03 = AnonymousClass016.A01(C29495DtY.A00);

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C4Q c4q = this.A01;
        if (c4q == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C4Q.A01(c4q, false);
        return false;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.D4c(false);
            C4Q c4q = this.A01;
            if (c4q == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            c4q.A05 = false;
        }
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1871482702);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 82144);
        boolean zA1Z = AbstractC22357AkI.A1Z(fbUserSessionA0L);
        C4Q c4q = new C4Q();
        c4q.A00 = contextA02;
        c4q.A01 = fbUserSessionA0L;
        c4q.A02 = C273318u.A01(contextA02, 66697);
        c4q.A05 = zA1Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c4q;
        C0DX.A08(939257149, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1645448616);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(getContext());
        CVW cvw = (CVW) this.A02.getValue();
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 63);
        DFH dfhA01 = DFH.A01(this, 157);
        DFH dfhA012 = DFH.A01(this, 158);
        cvw.A05 = lithoViewA0N;
        cvw.A06 = c28260DSgA00;
        cvw.A01 = dfhA01;
        cvw.A00 = dfhA012;
        C0DX.A08(1121818579, iA02);
        return lithoViewA0N;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-618646848);
        super.onDestroyView();
        C4Q c4q = this.A01;
        if (c4q == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c4q.A05();
        C0DX.A08(672855842, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(448743254);
        super.onStart();
        C4Q c4q = this.A01;
        if (c4q == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        User user = (User) requireArguments().getParcelable("args_user");
        UserKey userKey = (UserKey) requireArguments().getParcelable("args_user_key");
        if (user != null) {
            C4Q.A00(c4q, user);
        } else if (userKey != null) {
            ((C30299EHe) C273418w.A0D(c4q.A02)).A03(new C35065Gjw(c4q, 6), userKey);
        } else {
            user = null;
            C4Q.A00(c4q, user);
        }
        C0DX.A08(-689157825, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C4Q c4q = this.A01;
        if (c4q == null) {
            C24750yX.A0O("presenter");
            throw C0RU.createAndThrow();
        }
        ((EDI) c4q).A00 = this;
        E8N e8n = this.A00;
        if (e8n != null) {
            c4q.A03 = e8n;
        }
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(view.getContext(), 66203);
        C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            if (!A1N()) {
                return;
            } else {
                window = A1J().getWindow();
            }
        }
        c93774aF.A02(window, migColorSchemeA0Z);
    }
}
