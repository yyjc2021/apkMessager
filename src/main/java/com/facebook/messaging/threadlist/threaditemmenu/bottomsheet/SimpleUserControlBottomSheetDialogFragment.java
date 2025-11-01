package com.facebook.messaging.threadlist.threaditemmenu.bottomsheet;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C31864Euh;
import p000X.C31998ExK;
import p000X.C32799FcA;
import p000X.C41681s6;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SimpleUserControlBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public C32799FcA A00;

    @Override // p000X.C4C1
    public void A1D(Bundle bundle) {
        if (bundle == null || this.A00 != null) {
            return;
        }
        A0z();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        Context contextA00 = C41681s6.A00(c41681s6);
        C32799FcA c32799FcA = this.A00;
        if (c32799FcA == null) {
            throw AnonymousClass001.A0O();
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextA00);
        C31998ExK c31998ExK = new C31998ExK();
        C31864Euh c31864Euh = new C31864Euh(c31998ExK, c41681s6A0L, 0, 0);
        c31864Euh.A03 = new String[]{"callback", "colorScheme", "fbUserSession", "headerTitle", "inboxUnitThreadItems", "mainTitle", "threadSummary"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c31864Euh.A02 = bitSetA1D;
        c31864Euh.A01 = c31998ExK;
        c31864Euh.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c31998ExK.A04 = c32799FcA.A05;
        bitSetA1D.set(4);
        MigColorScheme migColorSchemeA1U = A1U();
        C31998ExK c31998ExK2 = c31864Euh.A01;
        c31998ExK2.A03 = migColorSchemeA1U;
        BitSet bitSet = c31864Euh.A02;
        bitSet.set(1);
        c31998ExK2.A02 = c32799FcA.A03;
        bitSet.set(0);
        c31998ExK2.A01 = c32799FcA.A02;
        bitSet.set(6);
        c31998ExK2.A05 = c32799FcA.A06;
        bitSet.set(3);
        bitSet.set(5);
        c31998ExK2.A00 = this.fbUserSession;
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, c31864Euh.A03, 7);
        c31864Euh.A0D();
        C31998ExK c31998ExK3 = c31864Euh.A01;
        C24750yX.A0C(c31998ExK3);
        return c31998ExK3;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C32799FcA c32799FcA = this.A00;
        if (c32799FcA == null || (onDismissListener = c32799FcA.A00) == null) {
            return;
        }
        onDismissListener.onDismiss(dialogInterface);
    }
}
