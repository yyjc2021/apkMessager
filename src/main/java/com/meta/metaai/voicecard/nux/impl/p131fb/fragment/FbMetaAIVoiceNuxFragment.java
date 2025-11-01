package com.meta.metaai.voicecard.nux.impl.p131fb.fragment;

import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC33121bL;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C23146Axx;
import p000X.C23152Ay4;
import p000X.C24750yX;
import p000X.C27080CoX;
import p000X.C273418w;
import p000X.C27478Cvn;
import p000X.C29101DnA;
import p000X.C37465HrF;
import p000X.C41782JnS;
import p000X.C41803Jns;
import p000X.C43329KdW;
import p000X.CIJ;
import p000X.CIK;
import p000X.CKS;
import p000X.EnumC77263iL;
import p000X.HZE;
import p000X.JAC;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class FbMetaAIVoiceNuxFragment extends MigBottomSheetDialogFragment {
    public C27080CoX A00;
    public final JAC A02;
    public final C41782JnS A03;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C273418w A01 = AbstractC22354AkF.A0C();
    public final C27478Cvn A04 = new C27478Cvn();

    public FbMetaAIVoiceNuxFragment() {
        JAC jacA05 = AbstractC33121bL.A05("IMPLEMENTATION");
        this.A02 = jacA05;
        this.A03 = jacA05.A00;
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, new C29101DnA(this, 21));
        this.A05 = AnonymousClass016.A00(num, new C29101DnA(this, 19));
        C29101DnA c29101DnA = new C29101DnA(this, 20);
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C29101DnA(new C29101DnA(this, 25), 26));
        this.A06 = AbstractC22352AkD.A0C(new C29101DnA(c0k4A00, 27), c29101DnA, new HZE(1, c0k4A00, null), AbstractC93734aB.A1G(C37465HrF.class));
        C29101DnA c29101DnA2 = new C29101DnA(this, 32);
        C0K4 c0k4A002 = AnonymousClass016.A00(num, new C29101DnA(new C29101DnA(this, 28), 29));
        this.A09 = AbstractC22352AkD.A0C(new C29101DnA(c0k4A002, 30), c29101DnA2, new HZE(2, c0k4A002, null), AbstractC93734aB.A1G(C23146Axx.class));
        C29101DnA c29101DnA3 = new C29101DnA(this, 31);
        C0K4 c0k4A003 = AnonymousClass016.A00(num, new C29101DnA(new C29101DnA(this, 22), 23));
        this.A08 = AbstractC22352AkD.A0C(new C29101DnA(c0k4A003, 24), c29101DnA3, new HZE(0, c0k4A003, null), AbstractC93734aB.A1G(C23152Ay4.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDismiss(DialogInterface dialogInterface) throws IllegalStateException {
        Integer num;
        CIJ cij;
        boolean z;
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        C0K4 c0k4 = this.A08;
        C23152Ay4 c23152Ay4 = (C23152Ay4) c0k4.getValue();
        C0WC c0wc = c23152Ay4.A07;
        Object value = c0wc.getValue();
        CKS cks = CKS.A02;
        if (value != cks) {
            Object value2 = c0wc.getValue();
            CKS cks2 = CKS.A03;
            if (value2 != cks2) {
                c23152Ay4.A04 = (CKS) c0wc.getValue();
                C0VW.A00(null, cks2, (C0VW) c0wc);
                CKS cks3 = c23152Ay4.A04;
                CKS cks4 = CKS.A0A;
                C41803Jns c41803Jns = c23152Ay4.A03;
                if (cks3 == cks4) {
                    C41803Jns.A00(null, EnumC77263iL.A01, null, c41803Jns, "skip", null, 0, 76, 7);
                } else {
                    c41803Jns.A02(c23152Ay4.A01, false);
                }
            }
        }
        C23146Axx c23146Axx = (C23146Axx) this.A09.getValue();
        C23146Axx.A00(c23146Axx);
        try {
            MediaPlayer mediaPlayer = c23146Axx.A01;
            mediaPlayer.reset();
            mediaPlayer.release();
        } catch (IllegalStateException unused) {
        }
        C27080CoX c27080CoX = this.A00;
        if (c27080CoX != null) {
            C23152Ay4 c23152Ay42 = (C23152Ay4) c0k4.getValue();
            Object value3 = c23152Ay42.A07.getValue();
            CKS cks5 = c23152Ay42.A04;
            if (value3 != cks) {
                if (cks5 == CKS.A0A) {
                    num = C0RG.A01;
                }
                C24750yX.A0G(num, 1);
                CIJ cij2 = new CIJ();
                cij2.A00 = num;
                cij = cij2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c27080CoX.A00.invoke(cij);
            }
            if (cks5 != CKS.A06) {
                Boolean bool = c23152Ay42.A05;
                if (cks5 == CKS.A0A || cks5 == CKS.A08) {
                    z = true;
                    CIK cik = new CIK();
                    cik.A00 = bool;
                    cik.A01 = z;
                    cij = cik;
                } else {
                    z = false;
                    if (cks5 == CKS.A09) {
                    }
                    CIK cik2 = new CIK();
                    cik2.A00 = bool;
                    cik2.A01 = z;
                    cij = cik2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c27080CoX.A00.invoke(cij);
            }
            num = C0RG.A00;
            C24750yX.A0G(num, 1);
            CIJ cij22 = new CIJ();
            cij22.A00 = num;
            cij = cij22;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c27080CoX.A00.invoke(cij);
        }
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC42681u7.A02(null, null, new C43329KdW(this, null, 42), AbstractC22355AkG.A0E(this), 3);
    }
}
