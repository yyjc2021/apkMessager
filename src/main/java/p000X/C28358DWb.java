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

/* renamed from: X.DWb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28358DWb implements InterfaceC144396ol, InterfaceC76503fR {
    public static final int A0c = View.generateViewId();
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
    public C22693Apt A0H;
    public C74E A0I;
    public EBH A0J;
    public InterfaceC164637mW A0K;
    public MailboxThreadSourceKey A0L;
    public InterfaceC90084Ig A0M;
    public CHH A0N;
    public C0K4 A0O;
    public C0K4 A0P;
    public C0K4 A0Q;
    public Function0 A0R;
    public InterfaceC880948m A0S;
    public InterfaceC880948m A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public ViewGroup A0X;
    public FrameLayout A0Y;
    public FrameLayout A0Z;
    public LithoView A0a;
    public Integer A0b;

    public static final C25859CHf A00(C28358DWb c28358DWb) {
        Fragment fragment = c28358DWb.A03;
        if (fragment instanceof C25859CHf) {
            return (C25859CHf) fragment;
        }
        return null;
    }

    private final void A01() {
        C25859CHf c25859CHf;
        C25859CHf c25859CHfA00 = A00(this);
        if (c25859CHfA00 != null) {
            c25859CHfA00.A0F(CK0.A03);
        }
        this.A0I = C74E.A03;
        this.A0J.ARc(new AiVoiceSessionStatusUpdateEvent(false, false));
        DAV.A02(this, false).A09(true);
        ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
        ((C43021uj) C273418w.A0D(this.A0D)).A02(true);
        Fragment fragment = this.A03;
        if (!(fragment instanceof C25859CHf) || (c25859CHf = (C25859CHf) fragment) == null) {
            return;
        }
        c25859CHf.A0D();
    }

    public static final void A02(BT1 bt1, C28358DWb c28358DWb) {
        C0WF c0wf;
        C22606AoP c22606AoP;
        CQB cqb;
        C74E c74e;
        C74E c74e2 = c28358DWb.A0I;
        if (c74e2 == C74E.A02) {
            c74e = C74E.A04;
        } else {
            if (c74e2 != C74E.A03) {
                if (c74e2 == C74E.A04 || c74e2 == C74E.A05) {
                    C273418w.A0D(c28358DWb.A09);
                    if (C40501pk.A04(c28358DWb.A04)) {
                        C25859CHf c25859CHfA00 = A00(c28358DWb);
                        if (c25859CHfA00 == null || (c0wf = AbstractC22355AkG.A0l(c25859CHfA00).A0X) == null || (c22606AoP = (C22606AoP) c0wf.getValue()) == null || (cqb = c22606AoP.A08) == null || D1J.A01(cqb)) {
                            return;
                        }
                        Fragment fragment = c28358DWb.A03;
                        C24750yX.A0K(fragment, "null cannot be cast to non-null type com.meta.metaai.voicecard.core.intf.VoiceCardContent");
                        ((C25859CHf) fragment).A0G(false);
                        return;
                    }
                }
                C18960nH.A0E("AiBotThreadViewManagerV2", AnonymousClass001.A0Z(c74e2, "AiVoiceComposerEntry button shown in wrong threadViewState: ", AnonymousClass001.A0k()));
                return;
            }
            c74e = C74E.A05;
        }
        c28358DWb.A04(bt1, c74e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Type inference failed for: r0v58, types: [X.0WF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(BT1 bt1, C28358DWb c28358DWb, boolean z) {
        String str;
        Fragment fragment = c28358DWb.A03;
        if (fragment == null || !fragment.isAdded()) {
            ViewGroup viewGroup = c28358DWb.A01;
            if (!(viewGroup instanceof FrameLayout) || viewGroup == null) {
                return;
            }
            if (fragment != null) {
                ((C25859CHf) fragment).A0G(false);
            } else if (z) {
                boolean z2 = c28358DWb.A0E.A01.A02();
                AbstractC22360AkL.A18(c28358DWb.A08);
                ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A02(false);
                BRO bro = c28358DWb.A0E;
                String strA03 = bro.A07;
                String strA00 = strA03;
                if (strA03 == null) {
                    strA00 = AbstractC26277Cam.A00(bro.A00);
                }
                EnumC28021Bz enumC28021Bz = bro.A00;
                if (strA03 == null) {
                    strA03 = enumC28021Bz == null ? null : AbstractC70593Md.A03(enumC28021Bz);
                }
                FbUserSession fbUserSession = c28358DWb.A04;
                C24750yX.A0G(fbUserSession, 0);
                long j = c28358DWb.A0F.A02;
                if (strA00 == null) {
                    strA00 = "";
                }
                String strA032 = bro.A06;
                if (strA032 == null) {
                    strA032 = C24750yX.A03(((C2JA) C273418w.A0D(c28358DWb.A08)).A01);
                }
                String strA0i = bro.A05;
                if (strA0i == null) {
                    strA0i = C18P.A0i();
                }
                C27098Cop c27098Cop = (C27098Cop) c28358DWb.A0P.getValue();
                C0VW c0vwA10 = c27098Cop != null ? c27098Cop.A01 : AbstractC22352AkD.A10(AbstractC22355AkG.A0o());
                if (bro.A09) {
                    boolean z3 = bro.A08 ? false : true;
                    String str2 = null;
                    C40956JZl c40956JZl = new C40956JZl(null, C39672It0.A00, EnumC40033Iyx.A1T, true, true, z3, false, true);
                    CK0 ck0A00 = c28358DWb.A0I.A00();
                    C273418w.A0D(c28358DWb.A09);
                    if (!C18N.A1X(C1CO.A08(), 36323964352025622L)) {
                        C273418w.A0D(c28358DWb.A09);
                        boolean z4 = C40501pk.A05(fbUserSession);
                        C273418w.A0D(c28358DWb.A09);
                        boolean zA01 = C40501pk.A01();
                        C273418w.A0D(c28358DWb.A09);
                        boolean zA1X = C18N.A1X(C1CO.A03(), 72342599477896114L);
                        String str3 = bro.A04;
                        C273418w.A0D(c28358DWb.A09);
                        boolean zA00 = C40501pk.A00();
                        C2ON c2onA00 = AbstractC70593Md.A00(enumC28021Bz);
                        boolean zA09 = ((C40501pk) C273418w.A0D(c28358DWb.A09)).A09(fbUserSession);
                        boolean z5 = bro.A0A;
                        if (bt1 != null) {
                            str2 = bt1.A01;
                            str = bt1.A00;
                        } else {
                            str = null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z2);
                        String strA0e = C18O.A0e();
                        String strA0e2 = C18O.A0e();
                        C24750yX.A0G(strA0i, 4);
                        AbstractC93754aD.A1M(strA0e, strA0e2);
                        C24750yX.A0G(ck0A00, 9);
                        CZM czm = new CZM();
                        czm.A00 = j;
                        czm.A0D = strA00;
                        czm.A0F = strA032;
                        czm.A0C = strA0i;
                        czm.A09 = strA0e;
                        czm.A06 = strA0e2;
                        czm.A03 = c40956JZl;
                        czm.A0G = c0vwA10;
                        czm.A02 = ck0A00;
                        czm.A0H = true;
                        czm.A0E = strA03;
                        czm.A0L = z4;
                        czm.A0J = zA01;
                        czm.A0K = zA1X;
                        czm.A0A = str3;
                        czm.A0I = true;
                        czm.A0M = zA00;
                        czm.A01 = c2onA00;
                        czm.A0N = zA09;
                        czm.A05 = null;
                        czm.A04 = boolValueOf;
                        czm.A0B = null;
                        czm.A0O = z5;
                        czm.A07 = str2;
                        czm.A08 = str;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C42778KKz c42778KKz = new C42778KKz();
                        c42778KKz.A00 = fbUserSession;
                        c42778KKz.A01 = czm;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C25859CHf c25859CHfA00 = AbstractC26619Cgj.A00(c28358DWb.A00, c42778KKz, C29960E3b.A00(c28358DWb, 18));
                        c28358DWb.A03 = c25859CHfA00;
                        C22436Ala.A03(c28358DWb, LifecycleOwnerKt.getLifecycleScope(c25859CHfA00), 47);
                        Fragment fragment2 = c28358DWb.A03;
                        if (fragment2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C22436Ala.A03(c28358DWb, AbstractC22355AkG.A0E(fragment2), 49);
                        Fragment fragment3 = c28358DWb.A03;
                        if (fragment3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C22429AlT.A0D(c28358DWb, AbstractC22355AkG.A0E(fragment3), 1);
                    }
                }
            }
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c28358DWb.A05);
            int i = A0c;
            Fragment fragment4 = c28358DWb.A03;
            if (fragment4 == null) {
                throw AnonymousClass001.A0O();
            }
            c0a7A0L.A0P(fragment4, i);
            c0a7A0L.A09();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04(BT1 bt1, C74E c74e) {
        Function0 function0A00;
        EnumC22700Aq0 enumC22700Aq0A00;
        C25859CHf c25859CHf;
        C74E c74e2 = this.A0I;
        C74E c74e3 = C74E.A05;
        if (c74e2 != c74e3) {
            if (c74e2 == C74E.A03) {
                C74E c74e4 = C74E.A02;
                if (c74e != c74e4) {
                    if (c74e == c74e3) {
                        function0A00 = new C22392Aks(this, 19);
                    }
                    Function0 function0 = function0A00;
                    enumC22700Aq0A00 = this.A0H.A00();
                    if (enumC22700Aq0A00 != EnumC22700Aq0.A03) {
                        function0.invoke();
                        return;
                    }
                    D8S d8s = (D8S) C273418w.A0D(this.A0C);
                    FbUserSession fbUserSession = this.A04;
                    Context context = this.A00;
                    D8S.A00(context, enumC22700Aq0A00, new C28348DVr(function0), d8s, AbstractC22361AkM.A1a(fbUserSession, context, enumC22700Aq0A00));
                    return;
                }
                Fragment fragment = this.A03;
                if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
                    c25859CHf.A0F(CK0.A02);
                }
                this.A0I = c74e4;
                AbstractC22356AkH.A0d(this).A09(false);
                AbstractC22356AkH.A0d(this).A08(false);
                A08(this, c74e4);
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
                    if (c74e2 != c74e) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Invalid state transition from: ");
                        sbA0k.append(c74e2);
                        C18960nH.A0E("AiBotThreadViewManagerV2", AnonymousClass001.A0Z(c74e, " to: ", sbA0k));
                        return;
                    }
                    return;
                }
                function0A00 = C29676DwV.A00(this, bt1, 47);
                Function0 function02 = function0A00;
                enumC22700Aq0A00 = this.A0H.A00();
                if (enumC22700Aq0A00 != EnumC22700Aq0.A03) {
                }
            }
        } else if (c74e == C74E.A03) {
            A01();
            return;
        } else if (c74e == C74E.A04) {
            A07(this);
            return;
        } else if (c74e != C74E.A02) {
        }
        A09(this, false);
    }

    public static final void A05(C28358DWb c28358DWb) {
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(c28358DWb.A07);
        ThreadKey threadKey = c28358DWb.A0F;
        BRO bro = c28358DWb.A0E;
        C2ON c2onA00 = BRO.A00(bro);
        int i = !bro.A09 ? 1 : 0;
        C25859CHf c25859CHfA00 = A00(c28358DWb);
        c2j8A0d.A0c(c2onA00, threadKey, c25859CHfA00 != null ? AbstractC22355AkG.A0l(c25859CHfA00).A0G : null, bro.A06, i, AbstractC22361AkM.A1V(c28358DWb.A00));
    }

    @NeverInline
    public static final void A06(C28358DWb c28358DWb) {
        c28358DWb.A0I = C74E.A05;
        EBH.A00(c28358DWb.A0J);
        DAV.A02(c28358DWb, true).A09(true);
        ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A03(true);
        C25859CHf c25859CHfA00 = A00(c28358DWb);
        if (c25859CHfA00 != null) {
            c25859CHfA00.A0E();
        }
    }

    public static final void A07(C28358DWb c28358DWb) {
        LinearLayout linearLayout = c28358DWb.A02;
        if (linearLayout != null) {
            linearLayout.post(new RunnableC28578Dd6(c28358DWb));
        }
        C74E c74e = C74E.A04;
        A08(c28358DWb, c74e);
        EBH.A00(c28358DWb.A0J);
        Fragment fragment = c28358DWb.A03;
        AbstractC22361AkM.A0x(fragment instanceof C25859CHf ? 1 : 0, fragment);
        c28358DWb.A0I = c74e;
        AbstractC22360AkL.A18(c28358DWb.A08);
        A05(c28358DWb);
    }

    public static final void A08(C28358DWb c28358DWb, C74E c74e) {
        LinearLayout linearLayout = c28358DWb.A02;
        if (linearLayout != null) {
            linearLayout.removeView(c28358DWb.A01);
            linearLayout.removeView(c28358DWb.A0X);
            linearLayout.removeView(c28358DWb.A0Y);
            int iOrdinal = c74e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                ViewGroup viewGroup = c28358DWb.A01;
                if (viewGroup != null) {
                    linearLayout.addView(viewGroup, 0);
                }
                LithoView lithoView = c28358DWb.A0a;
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
                ViewGroup viewGroup2 = c28358DWb.A0X;
                if (viewGroup2 != null) {
                    linearLayout.addView(viewGroup2, 0);
                }
                FrameLayout frameLayout = c28358DWb.A0Y;
                if (frameLayout != null) {
                    linearLayout.addView(frameLayout, 1);
                }
                AbstractC22364AkP.A0p(c28358DWb.A0a, linearLayout);
                c28358DWb.A0R.invoke();
                return;
            }
            ViewGroup viewGroup3 = c28358DWb.A01;
            if (viewGroup3 != null) {
                linearLayout.addView(viewGroup3, 0);
            }
            C273418w.A0D(c28358DWb.A09);
            boolean zA04 = C40501pk.A04(c28358DWb.A04);
            LithoView lithoView2 = c28358DWb.A0a;
            if (!zA04) {
                linearLayout.removeView(lithoView2);
            } else {
                AbstractC22364AkP.A0p(lithoView2, linearLayout);
                c28358DWb.A0J.ARc(ClearMessageReplySummaryEvent.A03);
            }
        }
    }

    public static final void A09(C28358DWb c28358DWb, boolean z) {
        LinearLayout linearLayout;
        C25859CHf c25859CHf;
        C74E c74e = C74E.A02;
        c28358DWb.A0I = c74e;
        c28358DWb.A0J.ARc(new AiVoiceSessionStatusUpdateEvent(false, false));
        DAV.A02(c28358DWb, false).A09(false);
        AbstractC22356AkH.A0d(c28358DWb).A08(false);
        InterfaceC30161EAv interfaceC30161EAv = c28358DWb.A0G;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.ASr();
        }
        A08(c28358DWb, c74e);
        ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A02(true);
        Fragment fragment = c28358DWb.A03;
        if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
            c25859CHf.A0D();
        }
        C0VW.A00(null, false, (C0VW) ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A0K);
        ((C43021uj) C273418w.A0D(c28358DWb.A0D)).A03(false);
        Fragment fragment2 = c28358DWb.A03;
        if (fragment2 != null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c28358DWb.A05);
            c0a7A0L.A0L(fragment2);
            c0a7A0L.A09();
        }
        c28358DWb.A03 = null;
        if (z && (linearLayout = c28358DWb.A02) != null) {
            linearLayout.post(new RunnableC28579Dd7(c28358DWb));
        }
        if (!c28358DWb.A0E.A09 || interfaceC30161EAv == null) {
            return;
        }
        interfaceC30161EAv.D1f(1.0f);
    }

    @Override // p000X.InterfaceC76503fR
    public void A7x(C74E c74e) {
        LinearLayout linearLayout;
        if (c74e.A02()) {
            A08(this, c74e);
            if (c74e == C74E.A04 || (linearLayout = this.A02) == null) {
                return;
            }
            linearLayout.post(new RunnableC28579Dd7(this));
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void AMG(C74E c74e, float f) {
        LifecycleOwner viewLifecycleOwner;
        InterfaceC30161EAv interfaceC30161EAv;
        C34251de c34251de;
        boolean zA02 = c74e.A02();
        if (zA02) {
            AbstractC22356AkH.A0d(this).A01 = ((C145416qf) AbstractC29061Hl.A06(this.A04, 83135)).Aid(this.A0F).A01;
            DAV.A02(this, zA02).A09(true);
            ((C43021uj) C273418w.A0D(this.A0D)).A03(zA02);
            this.A0I = c74e;
            C62082rd c62082rd = this.A05;
            if (!(c62082rd instanceof C34251de) || (c34251de = (C34251de) c62082rd) == null || (viewLifecycleOwner = c34251de.visibilityLifecycle) == null) {
                viewLifecycleOwner = c62082rd.getViewLifecycleOwner();
            }
            this.A0T = AbstractC42681u7.A02(null, null, new C22434AlY(viewLifecycleOwner, this, null, 41), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            this.A0S = AbstractC42681u7.A02(null, null, new C22434AlY(viewLifecycleOwner, this, null, 43), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            if (this.A0E.A09 && c74e == C74E.A04 && (interfaceC30161EAv = this.A0G) != null) {
                interfaceC30161EAv.D1f(0.03f);
                interfaceC30161EAv.A5O(this.A0N);
                interfaceC30161EAv.Cw3(C29960E3b.A00(this, 20));
            }
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(this.A00);
            frameLayoutA08.setId(A0c);
            frameLayoutA08.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.A01 = frameLayoutA08;
            this.A0b = Integer.valueOf(f == 100.0f ? 3 : 4);
            frameLayoutA08.setKeepScreenOn(true);
            FrameLayout frameLayout = this.A0Z;
            if (frameLayout != null) {
                new C27485Cvu(frameLayout).A00(this.A05, (MetaAiRepository) C273418w.A0D(this.A0B), this.A0L);
            }
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void AO0() {
        ViewGroup viewGroup = this.A01;
        if (viewGroup != null) {
            viewGroup.setKeepScreenOn(false);
        }
        this.A0Z = null;
        this.A02 = null;
        this.A0X = null;
        this.A0a = null;
        this.A0Y = null;
        this.A03 = null;
        this.A01 = null;
        InterfaceC30161EAv interfaceC30161EAv = this.A0G;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.CoL(this.A0N);
        }
        DAV.A02(this, false).A09(false);
        AbstractC22356AkH.A0d(this).A08(false);
        ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
        C273418w.A0D(this.A09);
        if ((!C40501pk.A05(this.A04)) || this.A0E.A09) {
            this.A0I = C74E.A02;
        }
        InterfaceC880948m interfaceC880948m = this.A0T;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A0T = null;
        InterfaceC880948m interfaceC880948m2 = this.A0S;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        this.A0S = null;
    }

    @Override // p000X.InterfaceC144396ol
    public void AS0(String str, String str2) {
        C80113nm c80113nmA00;
        BT1 bt1 = str != null ? new BT1(str, str2, 2) : null;
        C80113nm c80113nmA002 = AbstractC79973nY.A00();
        if (c80113nmA002 != null) {
            if (((C43021uj) C273418w.A0D(this.A0D)).A08()) {
                AbstractC27813D5o.A00(this.A00, new L8D(48, bt1, this.A05.getViewLifecycleOwner(), this));
                return;
            } else if (!((C43021uj) C273418w.A0D(this.A0D)).A07() && (((c80113nmA00 = AbstractC79973nY.A00()) == null || C24750yX.areEqual(AbstractC165607oQ.A0u(c80113nmA00).A00(AbstractC26570Cft.class), C22701Aq1.A00)) && AbstractC27679Czo.A01())) {
                AbstractC27813D5o.A01(this.A00, new C22368AkU(20, bt1, c80113nmA002, this, this.A05.getViewLifecycleOwner()));
                return;
            }
        }
        A02(bt1, this);
    }

    @Override // p000X.InterfaceC144396ol
    public C74E BJJ() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC144396ol
    public boolean Bcd() {
        Integer num = this.A0b;
        return num != null && num.intValue() == 4;
    }

    @Override // p000X.InterfaceC144396ol
    public void Bpz() throws JSONException, Resources.NotFoundException, IOException {
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0S(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22361AkM.A0o(), !bro.A09 ? 1 : 0, this.A0U);
        C25859CHf c25859CHfA00 = A00(this);
        if (c25859CHfA00 != null) {
            boolean z = this.A0U;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHfA00).A04;
            if (metaAiRsysSdkRealTimeSession != null) {
                metaAiRsysSdkRealTimeSession.A04(z);
            }
        }
        ((C1v0) this.A0Q.getValue()).A02(this.A01, C0RG.A00);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFP() {
        int iA05 = AbstractC22364AkP.A05(this.A0I);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0T(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22360AkL.A0p(), iA05, AbstractC22361AkM.A1V(this.A00), false);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFQ() {
        int iA05 = AbstractC22364AkP.A05(this.A0I);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0T(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22360AkL.A0p(), iA05, AbstractC22361AkM.A1V(this.A00), true);
    }

    @Override // p000X.InterfaceC144396ol
    public void CFW(boolean z) throws JSONException, Resources.NotFoundException, IOException {
        C25859CHf c25859CHfA00 = A00(this);
        if (c25859CHfA00 != null) {
            boolean z2 = !z;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHfA00).A04;
            if (metaAiRsysSdkRealTimeSession != null) {
                metaAiRsysSdkRealTimeSession.A05(z2);
            }
        }
        ((C1v0) this.A0Q.getValue()).A02(this.A01, C0RG.A00);
    }

    @Override // p000X.InterfaceC76503fR
    public void CZa() {
        AbstractC22361AkM.A1B(this.A08);
        C74E c74e = this.A0I;
        if (c74e.A02()) {
            C25859CHf c25859CHfA00 = A00(this);
            C273418w.A0D(this.A09);
            boolean zA0I = !C40501pk.A05(this.A04);
            if (c25859CHfA00 != null) {
                zA0I = c25859CHfA00.A0I(zA0I);
            }
            if (c74e == C74E.A04 && zA0I) {
                A09(this, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // p000X.InterfaceC76503fR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZg() {
        boolean zA0A;
        boolean z;
        boolean z2;
        C74E c74e = this.A0I;
        if (c74e.A02()) {
            boolean zA1X = AbstractC22361AkM.A1X(this.A0A);
            if (zA1X) {
                C273418w.A0D(this.A09);
                zA0A = !C40501pk.A05(this.A04);
            } else {
                zA0A = ((C43021uj) C273418w.A0D(this.A0D)).A0A(true);
            }
            C25859CHf c25859CHfA00 = A00(this);
            if (c25859CHfA00 != null && c25859CHfA00.A0H(zA0A)) {
                z = true;
                z2 = true;
                if (!zA1X) {
                }
                this.A0V = z2;
                if (z) {
                    ((C43021uj) C273418w.A0D(this.A0D)).A02(true);
                    if (c74e == C74E.A05) {
                        A01();
                    }
                }
                ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
            }
            z = false;
            z2 = false;
            this.A0V = z2;
            if (z) {
            }
            ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void Ca6() {
        C25859CHf c25859CHfA00 = A00(this);
        if (c25859CHfA00 != null && c25859CHfA00.A04 && this.A0V) {
            c25859CHfA00.A0G(true);
            if (this.A0I == C74E.A03) {
                A06(this);
            }
        }
        if (this.A0I.A02()) {
            ((C43021uj) C273418w.A0D(this.A0D)).A03(true);
        } else if (this.A0E.A0B && ((C43021uj) C273418w.A0D(this.A0D)).A05()) {
            DET(C74E.A04);
        }
        if (((C43021uj) C273418w.A0D(this.A0D)).A05()) {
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
        this.A0Z = frameLayout;
        this.A0X = viewGroup;
        this.A0a = lithoView;
        this.A0Y = frameLayout2;
        this.A02 = linearLayout;
    }

    @Override // p000X.InterfaceC76503fR
    public void DAn(boolean z) {
        A03(null, this, z);
    }

    @Override // p000X.InterfaceC144396ol
    public void DET(C74E c74e) {
        C24750yX.A0G(c74e, 0);
        A04(null, c74e);
    }

    @Override // p000X.InterfaceC144396ol
    public boolean DEV() {
        return this.A0W;
    }
}
