package com.facebook.messaging.business.notificationmessages.notificationmessagetopics.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC165637oT;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.DialogInterfaceOnClickListenerC34463GTs;
import p000X.F4Q;
import p000X.FiM;

/* loaded from: classes7.dex */
public final class NotificationMessageTopicsDialogFragment extends AbstractC48312Ay {
    public View A00;
    public ThreadKey A01;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public /* bridge */ /* synthetic */ Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        this.A00 = LayoutInflater.from(contextRequireContext).inflate(C01932._name_removed__res_0x7f1e0434, (ViewGroup) null);
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextRequireContext);
        View view = this.A00;
        if (view == null) {
            C24750yX.A0O("itemView");
            throw C0RU.createAndThrow();
        }
        c23061AwOA0b.A0I(view);
        c23061AwOA0b.A0G(DialogInterfaceOnClickListenerC34463GTs.A00, getString(2132029320));
        return c23061AwOA0b.A0L();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(-1181367628);
        super.onActivityCreated(bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        C0DX.A08(884149928, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1048642956);
        View view = this.A00;
        if (view == null) {
            C24750yX.A0O("itemView");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(1973665032, iA02);
        return view;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Parcelable parcelable = requireArguments().getParcelable("arg_thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelable;
        this.A01 = threadKey;
        if (threadKey == null) {
            C24750yX.A0O("threadKey");
            throw C0RU.createAndThrow();
        }
        int iA00 = FiM.A00(C0RG.A0N);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("THREAD_KEY", threadKey);
        bundleA0G.putInt("ENTRY_POINT", iA00);
        F4Q f4q = new F4Q();
        f4q.setArguments(bundleA0G);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(f4q, R.id._name_removed__res_0x7f0b0f93);
        c0a7A0L.A06();
    }
}
