package com.facebook.messaging.search.messages.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26051CPu;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C187098rB;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C22951AuO;
import p000X.C24638Bj1;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C34436GRv;
import p000X.C48c;
import p000X.ECG;
import p000X.GnB;
import p000X.InterfaceC75823dg;
import p000X.RunnableC36051HCt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SyncingChatHistoryBottomsheetFragment extends BaseMigBottomSheetDialogFragment {
    public float A00;
    public LithoView A02;
    public boolean A03;
    public float A01 = 100.0f;
    public final Handler A04 = AnonymousClass001.A09();
    public final C273418w A05 = ECG.A0H();
    public final InterfaceC75823dg A06 = new GnB(this, 1);
    public final C34436GRv A07 = (C34436GRv) AbstractC272018e.A05(98699);

    public SyncingChatHistoryBottomsheetFragment() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    public static final C24638Bj1 A06(SyncingChatHistoryBottomsheetFragment syncingChatHistoryBottomsheetFragment) {
        C48c c48cA0A;
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(syncingChatHistoryBottomsheetFragment);
        FbUserSession fbUserSessionA0L = C18P.A0L(syncingChatHistoryBottomsheetFragment);
        float fAp8 = syncingChatHistoryBottomsheetFragment.A00 / syncingChatHistoryBottomsheetFragment.A01;
        if (fAp8 == 0.0f) {
            fAp8 = C273418w.A0B(syncingChatHistoryBottomsheetFragment.A07.A01).Ap8(C1DM.A5f, 0.0f);
        } else {
            C34436GRv c34436GRv = syncingChatHistoryBottomsheetFragment.A07;
            if (fAp8 == 1.0f) {
                c48cA0A = C273418w.A0A(c34436GRv.A01);
                c48cA0A.Ck6(C1DM.A5f, 0.01f);
            } else {
                c48cA0A = C273418w.A0A(c34436GRv.A01);
                c48cA0A.Ck6(C1DM.A5f, fAp8);
            }
            c48cA0A.commit();
        }
        boolean z = syncingChatHistoryBottomsheetFragment.A03;
        AbstractC22360AkL.A1B(syncingChatHistoryBottomsheetFragment.A05, fbUserSessionA0L);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341615930907958L);
        C187098rB c187098rB = new C187098rB(syncingChatHistoryBottomsheetFragment, 47);
        C24750yX.A0G(migColorSchemeA0V, 2);
        C24638Bj1 c24638Bj1 = new C24638Bj1();
        c24638Bj1.A01 = fbUserSessionA0L;
        c24638Bj1.A02 = migColorSchemeA0V;
        c24638Bj1.A04 = z;
        c24638Bj1.A05 = zA1X;
        c24638Bj1.A00 = fAp8;
        c24638Bj1.A03 = c187098rB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24638Bj1;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        this.A02 = lithoViewA0G;
        return lithoViewA0G;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(70);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1862649762);
        super.onDestroy();
        this.A04.removeMessages(0);
        C0DX.A08(1364931214, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        boolean zA0P = ((FbNetworkManager) C272118f.A01(65824)).A0P();
        this.A03 = zA0P;
        if (zA0P) {
            this.A04.post(new RunnableC36051HCt(C18P.A0L(this), this));
            return;
        }
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            C24750yX.A0O("contentView");
            throw C0RU.createAndThrow();
        }
        lithoView.A11(A06(this));
    }
}
