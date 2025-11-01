package com.facebook.messaging.communitymessaging.communitynotificationsettings.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECF;
import p000X.GBh;
import p000X.GTZ;
import p000X.GUS;
import p000X.GUV;
import p000X.IFC;
import p000X.InterfaceC36429HSj;

/* loaded from: classes7.dex */
public final class MuteCommunityNotificationDialogFragment extends AbstractC48312Ay {
    public static final GBh A0A = new GBh();
    public FbUserSession A01;
    public InterfaceC36429HSj A02;
    public ThreadKey A03;
    public Long A04;
    public String A05;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A07 = C273318u.A00(101062);
    public final C273418w A08 = C273318u.A00(101059);
    public final C273418w A09 = C273318u.A00(101066);
    public int A00 = -1;

    public static final void A06(DialogInterface dialogInterface) {
        C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = (DialogInterfaceC37358Hog) dialogInterface;
        int checkedItemPosition = dialogInterfaceC37358Hog.A00.A0N.getCheckedItemPosition();
        Button button = dialogInterfaceC37358Hog.A00.A0K;
        if (button != null) {
            button.setEnabled(checkedItemPosition >= 0);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Context contextRequireContext = requireContext();
        C273418w.A0G(this.A07);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new IFC(2132020467, 0, 1));
        arrayListA0t.add(new IFC(2132020469, 1, 1));
        arrayListA0t.add(new IFC(2132020468, 2, 1));
        arrayListA0t.add(new IFC(2132020466, 3, 1));
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(contextRequireContext.getString(((IFC) it.next()).A01));
        }
        String[] strArrA1b = C18N.A1b(arrayListA1R, 0);
        AbstractC272018e.A05(68401);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(contextRequireContext, this.A06);
        c23061AwOA0U.A0M(2132020464);
        c23061AwOA0U.A0O(GUS.A00(this, 14), strArrA1b, this.A00);
        c23061AwOA0U.A0D(new GTZ(2, contextRequireContext, this, arrayListA0t), 2132020465);
        c23061AwOA0U.A0B(null, 2132020463);
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0U.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new GUV(this, 0));
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(429746459);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        if (bundle != null) {
            this.A03 = AbstractC22352AkD.A0a(bundle, "thread_key");
            this.A05 = bundle.getString("group_id");
            this.A04 = AbstractC22356AkH.A0j(bundle, "community_id");
            this.A00 = bundle.getInt("mute_duration_selection_index");
            Serializable serializable = bundle.getSerializable("listener");
            this.A02 = serializable instanceof InterfaceC36429HSj ? (InterfaceC36429HSj) serializable : null;
        } else {
            Bundle bundleRequireArguments = requireArguments();
            this.A03 = AbstractC22352AkD.A0a(bundleRequireArguments, "thread_key");
            this.A05 = bundleRequireArguments.getString("group_id");
            this.A04 = AbstractC22356AkH.A0j(bundleRequireArguments, "community_id");
            Serializable serializable2 = bundleRequireArguments.getSerializable("listener");
            this.A02 = serializable2 instanceof InterfaceC36429HSj ? (InterfaceC36429HSj) serializable2 : null;
            this.A00 = -1;
        }
        C0DX.A08(921716213, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A03;
        if (threadKey != null) {
            ECF.A1K(bundle, threadKey);
        }
        String str = this.A05;
        if (str != null) {
            bundle.putString("group_id", str);
        }
        Long l = this.A04;
        if (l != null) {
            bundle.putLong("community_id", l.longValue());
        }
        bundle.putInt("mute_duration_selection_index", this.A00);
    }
}
