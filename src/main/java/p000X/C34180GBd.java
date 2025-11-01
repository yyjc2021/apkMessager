package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GBd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34180GBd {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public FUn A03;
    public C33118FkH A04;
    public FeedbackReportFragment A05;
    public C33126FkP A06;
    public C33127FkQ A07;
    public InterfaceC36293HMu A08;
    public GA6 A09;
    public C34259GFd A0A;
    public HQD A0B;
    public HRI A0C;
    public C30236EEi A0D;
    public C33323Fnd A0E;
    public MigColorScheme A0F;
    public String A0G;

    public static final void A00(C34180GBd c34180GBd, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3) {
        EvidenceSearchPage evidenceSearchPage;
        C24750yX.A0C(ImmutableList.m410of());
        ImmutableList immutableList4 = immutableList != null ? immutableList : null;
        ImmutableList immutableList5 = immutableList3 != null ? immutableList3 : null;
        FeedbackReportFragment feedbackReportFragment = c34180GBd.A05;
        if (feedbackReportFragment != null) {
            FX8 fx8 = new FX8();
            fx8.A02 = immutableList2;
            fx8.A00 = immutableList5;
            fx8.A01 = immutableList4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41681s6 c41681s6 = feedbackReportFragment.A03;
            FRXNavState fRXNavState = feedbackReportFragment.A0H;
            FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment);
            MigColorScheme migColorScheme = feedbackReportFragment.A0O;
            C31899EvQ c31899EvQ = null;
            if (c41681s6 != null && fRXNavState != null && fRXPageA06 != null && migColorScheme != null && (evidenceSearchPage = fRXPageA06.A04) != null) {
                C25399Bvz c25399Bvz = new C25399Bvz();
                C31800Etb c31800Etb = new C31800Etb(c25399Bvz, c41681s6, 0, 0);
                c31800Etb.A03 = new String[]{"canNavigateBack", "fbUserSession", "navigationListener", "textChangedListener"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c31800Etb.A02 = bitSetA1D;
                c31800Etb.A01 = c25399Bvz;
                c31800Etb.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession = feedbackReportFragment.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c25399Bvz.A00 = fbUserSession;
                bitSetA1D.set(1);
                c25399Bvz.A05 = evidenceSearchPage.A03;
                String strA0P = c41681s6.A0P(2132026213);
                C25399Bvz c25399Bvz2 = c31800Etb.A01;
                c25399Bvz2.A04 = strA0P;
                c25399Bvz2.A01 = feedbackReportFragment.A0s;
                BitSet bitSet = c31800Etb.A02;
                bitSet.set(2);
                c25399Bvz2.A02 = feedbackReportFragment.A0u;
                bitSet.set(3);
                boolean z = fRXNavState.A00.size() > 1;
                C25399Bvz c25399Bvz3 = c31800Etb.A01;
                c25399Bvz3.A06 = z;
                BitSet bitSet2 = c31800Etb.A02;
                bitSet2.set(0);
                c25399Bvz3.A03 = migColorScheme;
                AbstractC88894Cm.A05(bitSet2, c31800Etb.A03, 4);
                c31800Etb.A0D();
                C25399Bvz c25399Bvz4 = c31800Etb.A01;
                C24750yX.A0C(c25399Bvz4);
                FbUserSession fbUserSession2 = feedbackReportFragment.A00;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c31899EvQ = new C31899EvQ();
                c31899EvQ.A00 = fbUserSession2;
                c31899EvQ.A01 = c25399Bvz4;
                c31899EvQ.A02 = fx8;
                c31899EvQ.A03 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            LithoView lithoView = feedbackReportFragment.A04;
            if (c31899EvQ == null || lithoView == null) {
                return;
            }
            lithoView.A10(c31899EvQ);
        }
    }

    public final void A01(InterfaceC36292HMt interfaceC36292HMt) {
        String str = this.A0G;
        if (str != null) {
            ((FZE) C273418w.A0D(this.A02)).A02 = interfaceC36292HMt;
            FZE fze = (FZE) C273418w.A0D(this.A02);
            fze.A01.A0A();
            fze.A03 = str;
        }
    }
}
