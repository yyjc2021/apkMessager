package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.ClearMessageReplySummaryEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.DWa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28357DWa implements InterfaceC144396ol, InterfaceC76503fR {
    public static final int A0a = View.generateViewId();
    public Context A00;
    public ViewGroup A01;
    public LinearLayout A02;
    public Fragment A03;
    public FbUserSession A04;
    public C62082rd A05;
    public AbstractC90674Kz A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public BRO A0E;
    public ThreadKey A0F;
    public InterfaceC30161EAv A0G;
    public C74E A0H;
    public EBH A0I;
    public MailboxThreadSourceKey A0J;
    public InterfaceC90084Ig A0K;
    public CHH A0L;
    public C0K4 A0M;
    public C0K4 A0N;
    public C0K4 A0O;
    public Function0 A0P;
    public InterfaceC880948m A0Q;
    public InterfaceC880948m A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public ViewGroup A0V;
    public FrameLayout A0W;
    public FrameLayout A0X;
    public LithoView A0Y;
    public Integer A0Z;

    @NeverInline
    public static final C43021uj A00(C28357DWa c28357DWa) {
        return (C43021uj) C273418w.A0D(c28357DWa.A0D);
    }

    @NeverInline
    public static final C25859CHf A01(C28357DWa c28357DWa) {
        Fragment fragment = c28357DWa.A03;
        if (fragment instanceof C25859CHf) {
            return (C25859CHf) fragment;
        }
        return null;
    }

    private final void A02() {
        C25859CHf c25859CHf;
        C25859CHf c25859CHfA01 = A01(this);
        if (c25859CHfA01 != null) {
            c25859CHfA01.A0F(CK0.A03);
        }
        this.A0H = C74E.A03;
        this.A0I.ARc(new AiVoiceSessionStatusUpdateEvent(false, false));
        DAV.A03(this, false);
        A00(this).A02(true);
        Fragment fragment = this.A03;
        if (!(fragment instanceof C25859CHf) || (c25859CHf = (C25859CHf) fragment) == null) {
            return;
        }
        c25859CHf.A0D();
    }

    public static final void A03(C28357DWa c28357DWa) {
        C0WF c0wf;
        C22606AoP c22606AoP;
        CQB cqb;
        C74E c74e;
        C74E c74e2 = c28357DWa.A0H;
        if (c74e2 == C74E.A02) {
            c74e = C74E.A04;
        } else {
            if (c74e2 != C74E.A03) {
                if (c74e2 == C74E.A04 || c74e2 == C74E.A05) {
                    C273418w.A0G(c28357DWa.A09);
                    if (C40501pk.A04(c28357DWa.A04)) {
                        C25859CHf c25859CHfA01 = A01(c28357DWa);
                        if (c25859CHfA01 == null || (c0wf = AbstractC22355AkG.A0l(c25859CHfA01).A0X) == null || (c22606AoP = (C22606AoP) c0wf.getValue()) == null || (cqb = c22606AoP.A08) == null || D1J.A01(cqb)) {
                            return;
                        }
                        Fragment fragment = c28357DWa.A03;
                        C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.voicecard.core.intf.VoiceCardContent");
                        ((C25859CHf) fragment).A0G(false);
                        return;
                    }
                }
                C18960nH.A0E("BizAiAgentThreadViewManager", AnonymousClass001.A0Z(c74e2, "AiVoiceComposerEntry button shown in wrong threadViewState: ", AnonymousClass001.A0k()));
                return;
            }
            c74e = C74E.A05;
        }
        c28357DWa.DET(c74e);
    }

    public static final void A04(C28357DWa c28357DWa) {
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(c28357DWa.A07);
        ThreadKey threadKey = c28357DWa.A0F;
        BRO bro = c28357DWa.A0E;
        c2j8A0d.A0c(BRO.A00(bro), threadKey, null, bro.A06, !bro.A09 ? 1 : 0, AbstractC22361AkM.A1V(c28357DWa.A00));
    }

    public static final void A05(C28357DWa c28357DWa) {
        LinearLayout linearLayout = c28357DWa.A02;
        if (linearLayout != null) {
            linearLayout.post(new RunnableC28582DdA(c28357DWa));
        }
        C74E c74e = C74E.A04;
        A06(c28357DWa, c74e);
        EBH.A00(c28357DWa.A0I);
        Fragment fragment = c28357DWa.A03;
        AbstractC22361AkM.A0x(fragment instanceof C25859CHf ? 1 : 0, fragment);
        c28357DWa.A0H = c74e;
        AbstractC22360AkL.A18(c28357DWa.A08);
        A04(c28357DWa);
    }

    public static final void A06(C28357DWa c28357DWa, C74E c74e) {
        LinearLayout linearLayout = c28357DWa.A02;
        if (linearLayout != null) {
            linearLayout.removeView(c28357DWa.A01);
            linearLayout.removeView(c28357DWa.A0V);
            linearLayout.removeView(c28357DWa.A0W);
            int iOrdinal = c74e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                ViewGroup viewGroup = c28357DWa.A01;
                if (viewGroup != null) {
                    linearLayout.addView(viewGroup, 0);
                }
                LithoView lithoView = c28357DWa.A0Y;
                if (lithoView == null || linearLayout.indexOfChild(lithoView) != -1) {
                    return;
                }
                linearLayout.addView(lithoView);
                return;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                ViewGroup viewGroup2 = c28357DWa.A0V;
                if (viewGroup2 != null) {
                    linearLayout.addView(viewGroup2, 0);
                }
                FrameLayout frameLayout = c28357DWa.A0W;
                if (frameLayout != null) {
                    linearLayout.addView(frameLayout, 1);
                }
                AbstractC22364AkP.A0p(c28357DWa.A0Y, linearLayout);
                c28357DWa.A0P.invoke();
                return;
            }
            ViewGroup viewGroup3 = c28357DWa.A01;
            if (viewGroup3 != null) {
                linearLayout.addView(viewGroup3, 0);
            }
            C273418w.A0G(c28357DWa.A09);
            boolean zA04 = C40501pk.A04(c28357DWa.A04);
            LithoView lithoView2 = c28357DWa.A0Y;
            if (!zA04) {
                linearLayout.removeView(lithoView2);
            } else {
                AbstractC22364AkP.A0p(lithoView2, linearLayout);
                c28357DWa.A0I.ARc(ClearMessageReplySummaryEvent.A03);
            }
        }
    }

    public static final void A07(C28357DWa c28357DWa, boolean z) {
        LinearLayout linearLayout;
        C25859CHf c25859CHf;
        C74E c74e = C74E.A02;
        c28357DWa.A0H = c74e;
        c28357DWa.A0I.ARc(new AiVoiceSessionStatusUpdateEvent(false, false));
        ((DAV) c28357DWa.A0M.getValue()).A07(false);
        InterfaceC30161EAv interfaceC30161EAv = c28357DWa.A0G;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.ASr();
        }
        A06(c28357DWa, c74e);
        A00(c28357DWa).A02(true);
        Fragment fragment = c28357DWa.A03;
        if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
            c25859CHf.A0D();
        }
        A00(c28357DWa).A03(false);
        Fragment fragment2 = c28357DWa.A03;
        if (fragment2 != null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c28357DWa.A05);
            c0a7A0L.A0L(fragment2);
            c0a7A0L.A09();
        }
        c28357DWa.A03 = null;
        if (z && (linearLayout = c28357DWa.A02) != null) {
            linearLayout.post(new RunnableC28583DdB(c28357DWa));
        }
        if (!c28357DWa.A0E.A09 || interfaceC30161EAv == null) {
            return;
        }
        interfaceC30161EAv.D1f(1.0f);
    }

    @Override // p000X.InterfaceC76503fR
    public void A7x(C74E c74e) {
        LinearLayout linearLayout;
        if (c74e.A02()) {
            A06(this, c74e);
            if (c74e == C74E.A04 || (linearLayout = this.A02) == null) {
                return;
            }
            linearLayout.post(new RunnableC28583DdB(this));
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void AMG(C74E c74e, float f) {
        LifecycleOwner viewLifecycleOwner;
        InterfaceC30161EAv interfaceC30161EAv;
        C34251de c34251de;
        boolean zA02 = c74e.A02();
        if (zA02) {
            DAV dav = (DAV) this.A0M.getValue();
            FbUserSession fbUserSession = this.A04;
            Context context = this.A00;
            dav.A01 = ((C145416qf) AbstractC29061Hl.A04(context, fbUserSession, 83135)).Aid(this.A0F).A01;
            DAV.A03(this, zA02);
            this.A0H = c74e;
            C62082rd c62082rd = this.A05;
            if (!(c62082rd instanceof C34251de) || (c34251de = (C34251de) c62082rd) == null || (viewLifecycleOwner = c34251de.visibilityLifecycle) == null) {
                viewLifecycleOwner = c62082rd.getViewLifecycleOwner();
            }
            this.A0R = AbstractC42681u7.A02(null, null, new C22434AlY(viewLifecycleOwner, this, null, 49), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            this.A0Q = AbstractC42681u7.A02(null, null, new C29046Dm8(viewLifecycleOwner, this, null, 1), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            if (this.A0E.A09 && c74e == C74E.A04 && (interfaceC30161EAv = this.A0G) != null) {
                interfaceC30161EAv.D1f(0.03f);
                interfaceC30161EAv.A5O(this.A0L);
                interfaceC30161EAv.Cw3(C29960E3b.A00(this, 27));
            }
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
            frameLayoutA08.setId(A0a);
            frameLayoutA08.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.A01 = frameLayoutA08;
            this.A0Z = Integer.valueOf(f == 100.0f ? 3 : 4);
            frameLayoutA08.setKeepScreenOn(true);
            FrameLayout frameLayout = this.A0X;
            if (frameLayout != null) {
                new C27485Cvu(frameLayout).A00(this.A05, (MetaAiRepository) C273418w.A0D(this.A0B), this.A0J);
            }
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void AO0() {
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.setKeepScreenOn(false);
        }
        this.A0X = null;
        this.A02 = null;
        this.A0V = null;
        this.A0Y = null;
        this.A0W = null;
        this.A03 = null;
        this.A01 = null;
        InterfaceC30161EAv interfaceC30161EAv = this.A0G;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.CoL(this.A0L);
        }
        DAV.A03(this, false);
        C273418w.A0G(this.A09);
        if ((!C40501pk.A05(this.A04)) || this.A0E.A09) {
            this.A0H = C74E.A02;
        }
        InterfaceC880948m interfaceC880948m = this.A0R;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0R = null;
        InterfaceC880948m interfaceC880948m2 = this.A0Q;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        this.A0Q = null;
    }

    @Override // p000X.InterfaceC144396ol
    public void AS0(String str, String str2) {
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null) {
            if (A00(this).A08()) {
                AbstractC27813D5o.A00(this.A00, C29676DwV.A00(this, this.A05.getViewLifecycleOwner(), 49));
                return;
            } else if (!A00(this).A07()) {
                AbstractC27813D5o.A01(this.A00, C22496Ama.A00(c80113nmA00, this, this.A05.getViewLifecycleOwner(), 0));
                return;
            }
        }
        A03(this);
    }

    @Override // p000X.InterfaceC144396ol
    public C74E BJJ() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC144396ol
    public boolean Bcd() {
        Integer num = this.A0Z;
        return num != null && num.intValue() == 4;
    }

    @Override // p000X.InterfaceC144396ol
    public void Bpz() throws JSONException, Resources.NotFoundException, IOException {
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0S(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22361AkM.A0o(), !bro.A09 ? 1 : 0, this.A0S);
        C25859CHf c25859CHfA01 = A01(this);
        if (c25859CHfA01 != null) {
            boolean z = this.A0S;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHfA01).A04;
            if (metaAiRsysSdkRealTimeSession != null) {
                metaAiRsysSdkRealTimeSession.A04(z);
            }
        }
        ((C1v0) this.A0O.getValue()).A02(this.A01, C0RG.A00);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFP() {
        int iA05 = AbstractC22364AkP.A05(this.A0H);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0T(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22360AkL.A0p(), iA05, AbstractC22361AkM.A1V(this.A00), false);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFQ() {
        int iA05 = AbstractC22364AkP.A05(this.A0H);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0T(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22360AkL.A0p(), iA05, AbstractC22361AkM.A1V(this.A00), true);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFW(boolean z) throws JSONException, Resources.NotFoundException, IOException {
        C25859CHf c25859CHfA01 = A01(this);
        if (c25859CHfA01 != null) {
            boolean z2 = !z;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHfA01).A04;
            if (metaAiRsysSdkRealTimeSession != null) {
                metaAiRsysSdkRealTimeSession.A05(z2);
            }
        }
        ((C1v0) this.A0O.getValue()).A02(this.A01, C0RG.A00);
    }

    @Override // p000X.InterfaceC76503fR
    public void CZa() {
        AbstractC22361AkM.A1B(this.A08);
        C74E c74e = this.A0H;
        if (c74e.A02()) {
            C25859CHf c25859CHfA01 = A01(this);
            C273418w.A0G(this.A09);
            boolean zA0I = !C40501pk.A05(this.A04);
            if (c25859CHfA01 != null) {
                zA0I = c25859CHfA01.A0I(zA0I);
            }
            if (c74e == C74E.A04 && zA0I) {
                A07(this, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // p000X.InterfaceC76503fR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZg() {
        boolean zA0A;
        boolean z;
        boolean z2;
        C74E c74e = this.A0H;
        if (c74e.A02()) {
            boolean zA1X = AbstractC22361AkM.A1X(this.A0A);
            if (zA1X) {
                C273418w.A0G(this.A09);
                zA0A = !C40501pk.A05(this.A04);
            } else {
                zA0A = A00(this).A0A(false);
            }
            C25859CHf c25859CHfA01 = A01(this);
            if (c25859CHfA01 != null && c25859CHfA01.A0H(zA0A)) {
                z = true;
                z2 = true;
                if (!zA1X) {
                }
                this.A0T = z2;
                if (z) {
                    A00(this).A02(true);
                    if (c74e == C74E.A05) {
                        A02();
                    }
                }
                A00(this).A03(false);
            }
            z = false;
            z2 = false;
            this.A0T = z2;
            if (z) {
            }
            A00(this).A03(false);
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void Ca6() {
        C25859CHf c25859CHfA01 = A01(this);
        if (c25859CHfA01 != null && c25859CHfA01.A04 && this.A0T) {
            c25859CHfA01.A0G(true);
            if (this.A0H == C74E.A03) {
                this.A0H = C74E.A05;
                EBH.A00(this.A0I);
                DAV.A03(this, true);
                C25859CHf c25859CHfA012 = A01(this);
                if (c25859CHfA012 != null) {
                    c25859CHfA012.A0E();
                }
            }
        }
        if (this.A0H.A02()) {
            A00(this).A03(true);
        } else if (this.A0E.A0B && A00(this).A05()) {
            DET(C74E.A04);
        }
        if (A00(this).A05()) {
            BRO bro = this.A0E;
            EnumC28021Bz enumC28021Bz = bro.A00;
            if ((enumC28021Bz == EnumC28021Bz.A1x || enumC28021Bz == EnumC28021Bz.A1g) && AbstractC22361AkM.A1X(this.A0A)) {
                AbstractC22357AkI.A0d(this.A07).A0f(AbstractC70593Md.A00(enumC28021Bz), this.A0F, bro.A06, AbstractC22360AkL.A0p(), AbstractC22361AkM.A1V(this.A00));
            }
        }
    }

    @Override // p000X.InterfaceC144396ol
    public void CcR(boolean z) {
    }

    @Override // p000X.InterfaceC144396ol
    public void Cvc(String str) {
    }

    @Override // p000X.InterfaceC76503fR
    public void D6f(ViewGroup viewGroup, FrameLayout frameLayout, FrameLayout frameLayout2, LinearLayout linearLayout, LithoView lithoView) {
        this.A0X = frameLayout;
        this.A0V = viewGroup;
        this.A0Y = lithoView;
        this.A0W = frameLayout2;
        this.A02 = linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0WF] */
    @Override // p000X.InterfaceC76503fR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DAn(boolean z) {
        Fragment fragment = this.A03;
        if (fragment == null || !fragment.isAdded()) {
            ViewGroup viewGroup = this.A01;
            if (!(viewGroup instanceof FrameLayout) || viewGroup == null) {
                return;
            }
            if (fragment != null) {
                ((C25859CHf) fragment).A0G(false);
            } else if (z) {
                boolean z2 = this.A0E.A01.A02();
                AbstractC22360AkL.A18(this.A08);
                A00(this).A02(false);
                BRO bro = this.A0E;
                String strA03 = bro.A07;
                String strA00 = strA03;
                if (strA03 == null) {
                    strA00 = AbstractC26277Cam.A00(bro.A00);
                }
                EnumC28021Bz enumC28021Bz = bro.A00;
                if (strA03 == null) {
                    strA03 = enumC28021Bz == null ? null : AbstractC70593Md.A03(enumC28021Bz);
                }
                FbUserSession fbUserSession = this.A04;
                C24750yX.A0G(fbUserSession, 0);
                long j = this.A0F.A02;
                if (strA00 == null) {
                    strA00 = "";
                }
                String strA032 = bro.A06;
                if (strA032 == null) {
                    strA032 = C24750yX.A03(((C2JA) C273418w.A0D(this.A08)).A01);
                }
                C27098Cop c27098Cop = (C27098Cop) this.A0N.getValue();
                C0VW c0vwA10 = c27098Cop != null ? c27098Cop.A01 : AbstractC22352AkD.A10(AbstractC22355AkG.A0o());
                if (bro.A09) {
                    boolean z3 = bro.A08 ? false : true;
                    C40956JZl c40956JZl = new C40956JZl(null, C39672It0.A00, EnumC40033Iyx.A1T, true, true, z3, false, true);
                    CK0 ck0A00 = this.A0H.A00();
                    if (!C18N.A1X(C273418w.A09(this.A09), 36323964352025622L)) {
                        C273418w.A0G(this.A09);
                        boolean z4 = C40501pk.A05(fbUserSession);
                        C273418w.A0G(this.A09);
                        boolean zA01 = C40501pk.A01();
                        boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(this.A09), 72342599477896114L);
                        String str = bro.A04;
                        C273418w.A0G(this.A09);
                        boolean zA00 = C40501pk.A00();
                        C2ON c2onA00 = AbstractC70593Md.A00(enumC28021Bz);
                        String str2 = bro.A02;
                        String str3 = bro.A03;
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        String strA0e = C18O.A0e();
                        String strA0e2 = C18O.A0e();
                        String strA0e3 = C18O.A0e();
                        C24750yX.A0G(strA0e, 4);
                        AbstractC93754aD.A1M(strA0e2, strA0e3);
                        C24750yX.A0G(ck0A00, 9);
                        CZM czm = new CZM();
                        czm.A00 = j;
                        czm.A0D = strA00;
                        czm.A0F = strA032;
                        czm.A0C = strA0e;
                        czm.A09 = strA0e2;
                        czm.A06 = strA0e3;
                        czm.A03 = c40956JZl;
                        czm.A0G = c0vwA10;
                        czm.A02 = ck0A00;
                        czm.A0H = true;
                        czm.A0E = strA03;
                        czm.A0L = z4;
                        czm.A0J = zA01;
                        czm.A0K = zA1X;
                        czm.A0A = str;
                        czm.A0I = true;
                        czm.A0M = zA00;
                        czm.A01 = c2onA00;
                        czm.A0N = false;
                        czm.A05 = str2;
                        czm.A04 = boolValueOf;
                        czm.A0B = str3;
                        czm.A0O = false;
                        czm.A07 = null;
                        czm.A08 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C42778KKz c42778KKz = new C42778KKz();
                        c42778KKz.A00 = fbUserSession;
                        c42778KKz.A01 = czm;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C25859CHf c25859CHfA00 = AbstractC26619Cgj.A00(this.A00, c42778KKz, C29960E3b.A00(this, 25));
                        this.A03 = c25859CHfA00;
                        C22429AlT.A0D(this, LifecycleOwnerKt.getLifecycleScope(c25859CHfA00), 8);
                        Fragment fragment2 = this.A03;
                        if (fragment2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C22429AlT.A0D(this, AbstractC22355AkG.A0E(fragment2), 10);
                        Fragment fragment3 = this.A03;
                        if (fragment3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C22429AlT.A0D(this, AbstractC22355AkG.A0E(fragment3), 12);
                    }
                }
            }
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this.A05);
            int i = A0a;
            Fragment fragment4 = this.A03;
            if (fragment4 == null) {
                throw AnonymousClass001.A0O();
            }
            c0a7A0L.A0P(fragment4, i);
            c0a7A0L.A09();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    @Override // p000X.InterfaceC144396ol
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DET(C74E c74e) {
        EnumC22700Aq0 enumC22700Aq0A00;
        C25859CHf c25859CHf;
        C24750yX.A0G(c74e, 0);
        C74E c74e2 = this.A0H;
        C74E c74e3 = C74E.A05;
        if (c74e2 != c74e3) {
            if (c74e2 == C74E.A03) {
                C74E c74e4 = C74E.A02;
                if (c74e != c74e4) {
                    int i = c74e == c74e3 ? 28 : 29;
                    C22392Aks c22392Aks = new C22392Aks(this, i);
                    FbUserSession fbUserSession = this.A04;
                    enumC22700Aq0A00 = ((C22693Apt) AbstractC29061Hl.A06(fbUserSession, 82420)).A00();
                    if (enumC22700Aq0A00 != EnumC22700Aq0.A03) {
                        c22392Aks.invoke();
                        return;
                    }
                    D8S d8s = (D8S) C273418w.A0D(this.A0C);
                    Context context = this.A00;
                    D8S.A00(context, enumC22700Aq0A00, new C28348DVr(c22392Aks), d8s, AbstractC22361AkM.A1a(fbUserSession, context, enumC22700Aq0A00));
                    return;
                }
                Fragment fragment = this.A03;
                if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
                    c25859CHf.A0F(CK0.A02);
                }
                this.A0H = c74e4;
                A06(this, c74e4);
                Fragment fragment2 = this.A03;
                if (fragment2 != null) {
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this.A05);
                    c0a7A0L.A0L(fragment2);
                    c0a7A0L.A09();
                }
                this.A03 = null;
                return;
            }
            C74E c74e5 = C74E.A04;
            if (c74e2 != c74e5 || c74e != C74E.A02) {
                if (c74e2 != C74E.A02 || c74e != c74e5) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Invalid state transition from: ");
                    sbA0k.append(c74e2);
                    C18960nH.A0E("BizAiAgentThreadViewManager", AnonymousClass001.A0Z(c74e, " to: ", sbA0k));
                    return;
                }
                C22392Aks c22392Aks2 = new C22392Aks(this, i);
                FbUserSession fbUserSession2 = this.A04;
                enumC22700Aq0A00 = ((C22693Apt) AbstractC29061Hl.A06(fbUserSession2, 82420)).A00();
                if (enumC22700Aq0A00 != EnumC22700Aq0.A03) {
                }
            }
        } else if (c74e == C74E.A03) {
            A02();
            return;
        } else if (c74e == C74E.A04) {
            A05(this);
            return;
        } else if (c74e != C74E.A02) {
        }
        A07(this, false);
    }

    @Override // p000X.InterfaceC144396ol
    public boolean DEV() {
        return this.A0U;
    }
}
