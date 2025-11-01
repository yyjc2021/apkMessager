package com.facebook.messaging.publicchats.prompts;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.BQR;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C118315hS;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.CWI;
import p000X.CYZ;
import p000X.EAH;

/* loaded from: classes6.dex */
public final class PromptResponseEntryMenuBottomSheetFragment extends MigBottomSheetDialogFragment implements EAH {
    public BQR A00;
    public CYZ A01;
    public CWI A02;
    public final C273418w A03 = AbstractC22354AkF.A0I();

    @NeverInline
    public PromptResponseEntryMenuBottomSheetFragment() {
    }

    @Override // p000X.EAH
    public void CPP(BQR bqr) {
    }

    @Override // p000X.EAH
    public void CPT(String str) {
        C24750yX.A0G(str, 0);
        CYZ cyz = this.A01;
        String str2 = "presenter";
        if (cyz != null) {
            ThreadKey threadKeyA00 = cyz.A00();
            if (threadKeyA00 == null) {
                return;
            }
            C118315hS c118315hS = (C118315hS) C273418w.A0D(this.A03);
            FbUserSession fbUserSession = this.fbUserSession;
            long jA0w = threadKeyA00.A0w();
            CYZ cyz2 = this.A01;
            if (cyz2 != null) {
                PromptArgs promptArgs = cyz2.A06;
                if (promptArgs == null) {
                    str2 = "promptArgs";
                } else {
                    String str3 = promptArgs.A03;
                    BQR bqr = this.A00;
                    if (bqr == null) {
                        str2 = "responseEntry";
                    } else {
                        c118315hS.A0G(fbUserSession, str3, bqr.A04, jA0w);
                        CWI cwi = this.A02;
                        if (cwi != null) {
                            cwi.A00(getParentFragmentManager(), this.fbUserSession, threadKeyA00, str);
                            A0z();
                            return;
                        }
                        str2 = "navigator";
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAH
    public void CcB() {
        C0X0 parentFragmentManager = getParentFragmentManager();
        BQR bqr = this.A00;
        if (bqr == null) {
            C24750yX.A0O("responseEntry");
            throw C0RU.createAndThrow();
        }
        String str = bqr.A04;
        C24750yX.A0G(str, 1);
        PromptUnsendResponseBottomSheetFragment.A06(parentFragmentManager, new PromptUnsendResponseBottomSheetFragment(), str);
        A0z();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
        this.A02 = (CWI) AbstractC22356AkH.A0l(this, 82390);
    }
}
