package com.facebook.payments.p2p.general.input;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;
import p000X.AbstractC22356AkH;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C37893Hzj;
import p000X.C45062LNf;
import p000X.C45075LNs;
import p000X.C47809Moc;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.ECH;
import p000X.NjN;

/* loaded from: classes9.dex */
public class DeclinePayDialogFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public C47809Moc A01;
    public Executor A02;
    public final C0M4 A03 = AbstractC44811L6q.A0E();
    public final NjN A04 = AbstractC44814L6t.A0b();

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String strA0q = AbstractC22356AkH.A0q(this, this.mArguments.getString("sender_name"), 2132031438);
        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(getContext());
        c37893HzjA0T.A03(2132031439);
        c37893HzjA0T.A0A(strA0q);
        DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T, this, 53, 2132031437);
        c37893HzjA0T.A04(DialogInterfaceOnClickListenerC48749NQv.A01(this, 54), 2132021593);
        return c37893HzjA0T.A00();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1891900362);
        super.onCreate(bundle);
        this.A00 = AbstractC44815L6u.A0B(this);
        this.A02 = ECH.A17();
        C0DX.A08(-545161412, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C45062LNf c45062LNfA00 = C45062LNf.A00(AbstractC44810L6p.A09(this.A03));
        C45075LNs c45075LNsA05 = C45075LNs.A05("p2p_decline_payment_initiate", "p2p_receive");
        c45075LNsA05.A0E("parent_activity_name", getActivity().getComponentName().getShortClassName());
        c45062LNfA00.A03(c45075LNsA05);
    }
}
