package com.facebook.messaging.graph.contactinfomenu.contactbottomsheet;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C31913Evf;
import p000X.C41681s6;
import p000X.H9B;
import p000X.HM2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ContactBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public H9B A00;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A1c(C41681s6 c41681s6) {
        boolean z;
        H9B h9b = this.A00;
        if (h9b == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorScheme = h9b.colorScheme;
        if (migColorScheme == null || h9b.items == null || h9b.bottomSheetCallback == null) {
            z = false;
        } else {
            z = true;
            if (h9b.user == null) {
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            throw C18N.A0k();
        }
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        User user = h9b.user;
        if (user == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HM2 hm2 = h9b.bottomSheetCallback;
        if (hm2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (migColorScheme == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = h9b.items;
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C18O.A1N(user, 2, hm2);
        C31913Evf c31913Evf = new C31913Evf();
        c31913Evf.A00 = fbUserSession;
        c31913Evf.A03 = user;
        c31913Evf.A04 = immutableList;
        c31913Evf.A02 = migColorScheme;
        c31913Evf.A01 = hm2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31913Evf;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(217800110);
        super.onCreate(bundle);
        Serializable serializable = requireArguments().getSerializable("builder_key");
        if (serializable != null) {
            this.A00 = (H9B) serializable;
            C0DX.A08(993985293, iA02);
        } else {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-305522900, iA02);
            throw illegalStateExceptionA0O;
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("builder_key", this.A00);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        int iA02 = C0DX.A02(-1086306776);
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("builder_key");
            if (serializable == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1795105930, iA02);
                throw illegalStateExceptionA0O;
            }
            this.A00 = (H9B) serializable;
        }
        C0DX.A08(787730540, iA02);
    }
}
