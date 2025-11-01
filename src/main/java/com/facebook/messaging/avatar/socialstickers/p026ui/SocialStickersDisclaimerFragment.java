package com.facebook.messaging.avatar.socialstickers.p026ui;

import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C22445All;
import p000X.C24750yX;
import p000X.C26288Cax;
import p000X.C26290Caz;
import p000X.C26764CjB;
import p000X.C62112rg;

/* loaded from: classes6.dex */
public final class SocialStickersDisclaimerFragment extends MigBottomSheetDialogFragment {
    public static final C26290Caz A05 = new C26290Caz();
    public C0M4 A00;
    public C26288Cax A01;
    public Integer A02;
    public final C0K4 A04 = C22445All.A00(this, 25);
    public final C26764CjB A03 = new C26764CjB(this);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1854101887);
        super.onCreate(bundle);
        this.A00 = AbstractC29061Hl.A00(requireContext(), this.fbUserSession, 67785);
        this.A01 = (C26288Cax) AbstractC272018e.A05(82818);
        C0DX.A08(-1923015096, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        String str;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        if (this.A01 == null) {
            C24750yX.A0O("logger");
            throw C0RU.createAndThrow();
        }
        Integer num = this.A02;
        if (num == null) {
            num = C0RG.A01;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_privacy_bottom_sheet_disclaimer_dismiss");
        if (c62112rgA0A.isSampled()) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                str = "swipe";
            } else if (iIntValue == 0) {
                str = "settings_clicked";
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                str = "close_button";
            }
            c62112rgA0A.A7f(AbstractC93724aA.A00(1107), str);
            AbstractC22361AkM.A17(c62112rgA0A);
            c62112rgA0A.Beo();
        }
        this.A02 = null;
    }
}
