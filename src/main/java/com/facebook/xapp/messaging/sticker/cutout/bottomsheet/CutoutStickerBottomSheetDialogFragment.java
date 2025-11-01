package com.facebook.xapp.messaging.sticker.cutout.bottomsheet;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import p000X.AZI;
import p000X.C0DX;
import p000X.C18O;
import p000X.C1GB;
import p000X.C22462Am2;
import p000X.C41681s6;
import p000X.C479929i;
import p000X.C9L4;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class CutoutStickerBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public Function0 A00 = AZI.A00;
    public String A01 = "";
    public String A02;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        String str = this.A02;
        if (str == null) {
            return new C479929i();
        }
        MigColorScheme migColorSchemeA1U = A1U();
        C22462Am2 c22462Am2 = new C22462Am2(this, 35);
        String str2 = this.A01;
        C18O.A1M(migColorSchemeA1U, 1, str2);
        C9L4 c9l4 = new C9L4();
        c9l4.A00 = migColorSchemeA1U;
        c9l4.A03 = c22462Am2;
        c9l4.A02 = str;
        c9l4.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9l4;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(793810780);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        this.A02 = bundle2 != null ? bundle2.getString("URI") : null;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (string = bundle3.getString("AUTHOR_NAME")) == null) {
            string = "";
        }
        this.A01 = string;
        C0DX.A08(786481644, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1888267220);
        super.onPause();
        A10();
        C0DX.A08(-1665249620, iA02);
    }
}
