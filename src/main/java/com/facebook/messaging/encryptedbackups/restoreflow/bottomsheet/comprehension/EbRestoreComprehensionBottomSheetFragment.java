package com.facebook.messaging.encryptedbackups.restoreflow.bottomsheet.comprehension;

import android.os.Bundle;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass223;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C1DM;
import p000X.C21u;
import p000X.C24750yX;
import p000X.C26867Ckr;
import p000X.C27126CpI;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48c;
import p000X.EnumC25999CMt;

/* loaded from: classes6.dex */
public final class EbRestoreComprehensionBottomSheetFragment extends MigBottomSheetDialogFragment {
    public AnonymousClass223 A00;
    public final C273418w A02 = C273518x.A00(82211);
    public boolean A01 = true;
    public final C26867Ckr A03 = new C26867Ckr(this);

    @NeverInline
    public EbRestoreComprehensionBottomSheetFragment() {
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        EnumC25999CMt enumC25999CMt;
        int iA02 = C0DX.A02(1538683459);
        super.onCreate(bundle);
        C21u c21u = (C21u) AbstractC22353AkE.A0r(this, 67924);
        this.A00 = (AnonymousClass223) C272118f.A01(67219);
        C48c c48cA0A = C273418w.A0A(c21u.A03);
        c48cA0A.CkB(AbstractC93754aD.A0a(c21u.A06, C1DM.A6H), C273418w.A00(c21u.A02));
        c48cA0A.commitImmediately();
        C0M4 c0m4 = this.A02.A00;
        C27126CpI c27126CpI = (C27126CpI) c0m4.get();
        AnonymousClass223 anonymousClass223 = this.A00;
        if (anonymousClass223 != null) {
            if (anonymousClass223.A0J(this.fbUserSession)) {
                enumC25999CMt = EnumC25999CMt.A0D;
            } else {
                AnonymousClass223 anonymousClass2232 = this.A00;
                if (anonymousClass2232 != null) {
                    enumC25999CMt = anonymousClass2232.A0K(this.fbUserSession) ? EnumC25999CMt.A0e : EnumC25999CMt.A0f;
                }
            }
            C0M4 c0m42 = c27126CpI.A01.A00;
            long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m42).generateNewFlowId(231357237);
            Long lValueOf = Long.valueOf(jGenerateNewFlowId);
            c27126CpI.A00 = lValueOf;
            if (lValueOf != null) {
                AbstractC22359AkK.A1R(AbstractC22355AkG.A0b(c0m42), enumC25999CMt.name(), jGenerateNewFlowId);
            }
            C27126CpI c27126CpI2 = (C27126CpI) c0m4.get();
            Long l = c27126CpI2.A00;
            if (l != null) {
                AbstractC93744aC.A0O(c27126CpI2.A01).flowMarkPoint(l.longValue(), "COMPREHENSION_SHEET_IMPRESSION");
            }
            C0DX.A08(887434877, iA02);
            return;
        }
        C24750yX.A0O("gatingUtil");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        C27126CpI c27126CpI;
        Long l;
        int iA02 = C0DX.A02(-1445613934);
        if (this.A01 && (l = (c27126CpI = (C27126CpI) C273418w.A0D(this.A02)).A00) != null) {
            AbstractC93744aC.A0O(c27126CpI.A01).flowEndCancel(l.longValue(), "COMPREHENSION_DISMISS");
        }
        super.onDestroy();
        C0DX.A08(2048193827, iA02);
    }
}
