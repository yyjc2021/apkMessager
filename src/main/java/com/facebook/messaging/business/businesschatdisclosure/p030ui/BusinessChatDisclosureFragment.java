package com.facebook.messaging.business.businesschatdisclosure.p030ui;

import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC18180ln;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C4AH;

/* loaded from: classes6.dex */
public final class BusinessChatDisclosureFragment extends MigBottomSheetDialogFragment implements C4AH {
    public long A00;
    public final C273418w A01 = AbstractC93734aB.A0X();

    @NeverInline
    public BusinessChatDisclosureFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Long lA0g;
        String string2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        long jLongValue = 0;
        if (bundle2 != null && (string2 = bundle2.getString("page_id")) != null) {
            AbstractC18180ln.A0g(string2);
        }
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null && (string = bundle3.getString("user_id")) != null && (lA0g = AbstractC18180ln.A0g(string)) != null) {
            jLongValue = lA0g.longValue();
        }
        this.A00 = jLongValue;
    }
}
