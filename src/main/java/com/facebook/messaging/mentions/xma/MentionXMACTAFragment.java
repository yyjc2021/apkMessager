package com.facebook.messaging.mentions.xma;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC22352AkD;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C22481AmL;
import p000X.C23092Awy;
import p000X.C24750yX;
import p000X.C26927Clq;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29050DmC;
import p000X.C29674DwT;
import p000X.C29680DwZ;
import p000X.C29691Dwk;
import p000X.C41051qp;
import p000X.EnumC41031qn;
import p000X.RunnableC28613Ddo;

/* loaded from: classes6.dex */
public final class MentionXMACTAFragment extends FullScreenDialogFragment {
    public FbUserSession A00;
    public final C273418w A01;
    public final C0K4 A02;

    public MentionXMACTAFragment() {
        C0K4 c0k4A01 = C29680DwZ.A01(C0RG.A0C, new C29680DwZ(this, 48), 49);
        C08O c08oA1G = AbstractC93734aB.A1G(C23092Awy.class);
        this.A02 = AbstractC22352AkD.A0C(new C29674DwT(c0k4A01, 0), C29691Dwk.A01(this, c0k4A01, 29), C29691Dwk.A01(c0k4A01, null, 28), c08oA1G);
        this.A01 = C273518x.A00(82795);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            A0z();
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2017024950);
        C24750yX.A0G(layoutInflater, 0);
        this.A00 = C18P.A0L(this);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e023a, viewGroup, false);
        viewInflate.findViewById(R.id._name_removed__res_0x7f0b1305).setBackgroundColor(C41051qp.A00(C0RG.A00).AGq(EnumC41031qn.A16).A01);
        C0M4 c0m4 = this.A01.A00;
        C273418w.A0C(((C26927Clq) c0m4.get()).A00).markerStart(481239365);
        String string = requireArguments().getString("story_id");
        if (string != null) {
            C23092Awy c23092Awy = (C23092Awy) this.A02.getValue();
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = requireContext();
            C22481AmL c22481AmL = new C22481AmL(string, this, 19);
            AbstractC42681u7.A02(null, new C0151xc2c2896a(CoroutineExceptionHandler.Key, c23092Awy, c22481AmL), new C29050DmC(contextRequireContext, fbUserSession, c22481AmL, c23092Awy, string, null, 8), ViewModelKt.getViewModelScope(c23092Awy), 2);
        } else {
            C273418w.A0C(((C26927Clq) c0m4.get()).A00).markerEnd(481239365, (short) 3);
            viewInflate.postDelayed(new RunnableC28613Ddo(this), 500L);
        }
        C0DX.A08(-196717923, iA02);
        return viewInflate;
    }
}
