package com.facebook.xapp.messaging.publicchats.join.jointointeract;

import android.os.Bundle;
import com.facebook.mig.nux.MigNuxBottomSheet;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0K8;
import p000X.C0R7;
import p000X.C0RU;
import p000X.C23370uy;
import p000X.C24750yX;
import p000X.InterfaceC23460v8;

/* loaded from: classes6.dex */
public final class ChannelJoinToInteractBottomSheetFragment extends MigNuxBottomSheet {
    public static final /* synthetic */ C0K8[] A02 = {new C0R7(ChannelJoinToInteractBottomSheetFragment.class, "threadKeyFbId", "getThreadKeyFbId()J", 0)};
    public String A00;
    public final InterfaceC23460v8 A01 = new C23370uy();

    @Override // com.facebook.mig.nux.MigNuxBottomSheet, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(-1195975510);
        super.onCreate(bundle);
        AbstractC22357AkI.A1U(this.A01, A02, 0, bundle != null ? bundle.getLong("arg_thread_key_fbid", 0L) : requireArguments().getLong("arg_thread_key_fbid"));
        String strA00 = AbstractC93724aA.A00(298);
        if ((bundle == null || (string = bundle.getString(strA00)) == null) && (string = requireArguments().getString(strA00)) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1663372093, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A00 = string;
        C0DX.A08(1826690030, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("arg_thread_key_fbid", AbstractC22360AkL.A0B(this.A01, A02, 0));
        String str = this.A00;
        if (str == null) {
            C24750yX.A0O("threadEntrypoint");
            throw C0RU.createAndThrow();
        }
        bundle.putString(AbstractC93724aA.A00(298), str);
    }
}
