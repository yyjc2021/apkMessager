package com.facebook.messaging.translation.nux.bottomsheetnux;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import p000X.A7t;
import p000X.A8A;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC26051CPu;
import p000X.AbstractC272018e;
import p000X.BT7;
import p000X.BW5;
import p000X.C1GB;
import p000X.C207649tL;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C28246DRs;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.C41681s6;
import p000X.CAa;
import p000X.CJ9;
import p000X.E8O;

/* loaded from: classes5.dex */
public final class TranslationNuxFragment extends MigBottomSheetDialogFragment {
    public ThreadKey A00;
    public C207649tL A01;
    public final C33331bj A02;

    public TranslationNuxFragment() {
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01892.translation_interstitial_image);
        c33291be.A00 = Integer.valueOf(C01892.translation_interstitial_image_dark);
        this.A02 = c33291be.A00();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(80);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public E8O A1T(C41681s6 c41681s6) {
        return new C28246DRs(this);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        MigColorScheme migColorSchemeA1U = A1U();
        AbstractC165607oQ.A1O(c41681s6);
        Object objA05 = AbstractC272018e.A05(69321);
        ThreadKey threadKey = this.A00;
        boolean zA1V = threadKey != null ? AbstractC165627oS.A1V(threadKey.A15() ? 1 : 0) : false;
        return new C25014Bp5(null, CJ9.A03, new BW5(new BT7(new A7t(4, objA05, threadKey, this), zA1V ? new A8A(5, c41681s6, objA05, threadKey, this) : null, c41681s6.A0P(2132034672), zA1V ? c41681s6.A0P(2132034673) : null), new CAa(null, (Integer) A1U().CsK(this.A02), null, null), c41681s6.A0P(2132034674), null, c41681s6.A0P(2132034675), null, true, true), null, migColorSchemeA1U, false);
    }
}
