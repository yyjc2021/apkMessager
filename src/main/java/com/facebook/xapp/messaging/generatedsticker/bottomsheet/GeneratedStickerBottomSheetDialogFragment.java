package com.facebook.xapp.messaging.generatedsticker.bottomsheet;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC08260Ek;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C18O;
import p000X.C1GB;
import p000X.C22462Am2;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.C9LV;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GeneratedStickerBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public ThreadKey A00;
    public Uri A01;
    public String A02;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.fbUserSession;
        Uri uri = this.A01;
        String str = this.A02;
        MigColorScheme migColorSchemeA1U = A1U();
        C22462Am2 c22462Am2 = new C22462Am2(this, 3);
        C18O.A1M(fbUserSession, 1, migColorSchemeA1U);
        C9LV c9lv = new C9LV();
        c9lv.A01 = fbUserSession;
        c9lv.A00 = uri;
        c9lv.A03 = str;
        c9lv.A02 = migColorSchemeA1U;
        c9lv.A04 = c22462Am2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9lv;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Uri uriA04;
        String string;
        int iA02 = C0DX.A02(-1629293611);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("URI")) == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(string);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA04 = null;
            }
        }
        this.A01 = uriA04;
        Bundle bundle3 = this.mArguments;
        this.A02 = bundle3 != null ? bundle3.getString("PROMPT") : null;
        Bundle bundle4 = this.mArguments;
        Parcelable parcelable = bundle4 != null ? bundle4.getParcelable("THREAD_KEY") : null;
        Parcelable.Creator creator = ThreadKey.CREATOR;
        C24750yX.A0D(creator);
        this.A00 = (ThreadKey) AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class);
        C0DX.A08(954277338, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1739919882);
        super.onPause();
        A10();
        C0DX.A08(-1444711291, iA02);
    }
}
