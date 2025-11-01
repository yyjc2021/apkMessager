package com.facebook.stickers.generatedstickers.bottomsheet;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18P;
import p000X.C1GB;
import p000X.C206339qZ;
import p000X.C41681s6;
import p000X.C9LR;
import p000X.InterfaceC22025AeN;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GeneratedStickerBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public InterfaceC22025AeN A00;
    public String A01;
    public String A02;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        String str = this.A02;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        String str2 = this.A01;
        C206339qZ c206339qZ = new C206339qZ(this);
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C9LR c9lr = new C9LR();
        c9lr.A00 = fbUserSession;
        c9lr.A01 = migColorSchemeA1U;
        c9lr.A04 = str;
        c9lr.A03 = str2;
        c9lr.A02 = c206339qZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lr;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(-2088325736);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("STICKER_ID")) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(2051680137, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A02 = string;
        Bundle bundle3 = this.mArguments;
        this.A01 = bundle3 != null ? bundle3.getString("PROMPT") : null;
        C0DX.A08(-1744044152, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1650057914);
        super.onPause();
        A10();
        C0DX.A08(1810724005, iA02);
    }
}
