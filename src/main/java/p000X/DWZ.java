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
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class DWZ implements InterfaceC144396ol, InterfaceC76503fR {
    public static final int A0Z = View.generateViewId();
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
    public ViewGroup A0U;
    public FrameLayout A0V;
    public FrameLayout A0W;
    public LithoView A0X;
    public Integer A0Y;

    public static final String A00(DWZ dwz) {
        C25859CHf c25859CHf;
        Fragment fragment = dwz.A03;
        if (!(fragment instanceof C25859CHf) || (c25859CHf = (C25859CHf) fragment) == null) {
            return null;
        }
        return AbstractC22355AkG.A0l(c25859CHf).A0G;
    }

    public static final void A01(DWZ dwz, C74E c74e) {
        LinearLayout linearLayout = dwz.A02;
        if (linearLayout != null) {
            linearLayout.removeView(dwz.A01);
            linearLayout.removeView(dwz.A0U);
            linearLayout.removeView(dwz.A0V);
            int iOrdinal = c74e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                ViewGroup viewGroup = dwz.A01;
                if (viewGroup != null) {
                    linearLayout.addView(viewGroup, 0);
                }
                LithoView lithoView = dwz.A0X;
                if (lithoView == null || linearLayout.indexOfChild(lithoView) != -1) {
                    return;
                }
                linearLayout.addView(lithoView);
                return;
            }
            if (iOrdinal != 3 && iOrdinal != 2) {
                throw C18N.A16();
            }
            ViewGroup viewGroup2 = dwz.A0U;
            if (viewGroup2 != null) {
                linearLayout.addView(viewGroup2, 0);
            }
            FrameLayout frameLayout = dwz.A0V;
            if (frameLayout != null) {
                linearLayout.addView(frameLayout, 1);
            }
            AbstractC22364AkP.A0p(dwz.A0X, linearLayout);
            dwz.A0R.invoke();
        }
    }

    private final void A02(Function0 function0) {
        EnumC22700Aq0 enumC22700Aq0A00 = this.A0H.A00();
        if (enumC22700Aq0A00 == EnumC22700Aq0.A03) {
            function0.invoke();
            return;
        }
        D8S d8s = (D8S) C273418w.A0D(this.A0C);
        FbUserSession fbUserSession = this.A04;
        Context context = this.A00;
        D8S.A00(context, enumC22700Aq0A00, new C28348DVr(function0), d8s, AbstractC22361AkM.A1a(fbUserSession, context, enumC22700Aq0A00));
    }

    @Override // p000X.InterfaceC76503fR
    public void A7x(C74E c74e) {
        LinearLayout linearLayout;
        if (c74e.A02()) {
            A01(this, c74e);
            if (c74e == C74E.A04 || (linearLayout = this.A02) == null) {
                return;
            }
            linearLayout.post(new RunnableC28581Dd9(this));
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void AMG(C74E c74e, float f) {
        LifecycleOwner viewLifecycleOwner;
        InterfaceC30161EAv interfaceC30161EAv;
        C34251de c34251de;
        boolean zA02 = c74e.A02();
        if (zA02) {
            AbstractC22356AkH.A0e(this).A01 = ((C145416qf) AbstractC29061Hl.A06(this.A04, 83135)).Aid(this.A0F).A01;
            AbstractC22356AkH.A0e(this).A07(zA02);
            AbstractC22356AkH.A0e(this).A09(true);
            ((C43021uj) C273418w.A0D(this.A0D)).A03(zA02);
            this.A0I = c74e;
            C62082rd c62082rd = this.A05;
            if (!(c62082rd instanceof C34251de) || (c34251de = (C34251de) c62082rd) == null || (viewLifecycleOwner = c34251de.visibilityLifecycle) == null) {
                viewLifecycleOwner = c62082rd.getViewLifecycleOwner();
            }
            this.A0T = AbstractC42681u7.A02(null, null, new C22434AlY(viewLifecycleOwner, this, null, 45), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            this.A0S = AbstractC42681u7.A02(null, null, new C22434AlY(viewLifecycleOwner, this, null, 47), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), 3);
            if (this.A0E.A09 && c74e == C74E.A04 && (interfaceC30161EAv = this.A0G) != null) {
                interfaceC30161EAv.D1f(0.03f);
                interfaceC30161EAv.A5O(this.A0N);
                interfaceC30161EAv.Cw3(C29960E3b.A00(this, 22));
            }
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(this.A00);
            frameLayoutA08.setId(A0Z);
            frameLayoutA08.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.A01 = frameLayoutA08;
            this.A0Y = Integer.valueOf(f == 100.0f ? 3 : 4);
            frameLayoutA08.setKeepScreenOn(true);
            FrameLayout frameLayout = this.A0W;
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
        this.A0W = null;
        this.A02 = null;
        this.A0U = null;
        this.A0X = null;
        this.A0V = null;
        this.A03 = null;
        this.A01 = null;
        InterfaceC30161EAv interfaceC30161EAv = this.A0G;
        if (interfaceC30161EAv != null) {
            interfaceC30161EAv.CoL(this.A0N);
        }
        AbstractC22356AkH.A0e(this).A07(false);
        AbstractC22356AkH.A0e(this).A09(false);
        AbstractC22356AkH.A0e(this).A08(false);
        ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
        C273418w.A0G(this.A09);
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
        C80113nm c80113nmA002 = AbstractC79973nY.A00();
        if (c80113nmA002 != null) {
            if (((C43021uj) C273418w.A0D(this.A0D)).A08()) {
                AbstractC27813D5o.A00(this.A00, C29676DwV.A00(this, this.A05.getViewLifecycleOwner(), 48));
                return;
            } else if (!((C43021uj) C273418w.A0D(this.A0D)).A07() && (((c80113nmA00 = AbstractC79973nY.A00()) == null || C24750yX.areEqual(AbstractC165607oQ.A0u(c80113nmA00).A00(AbstractC26570Cft.class), C22701Aq1.A00)) && AbstractC27679Czo.A01())) {
                AbstractC27813D5o.A01(this.A00, new L8D(49, this.A05.getViewLifecycleOwner(), c80113nmA002, this));
                return;
            }
        }
        DAn(false);
    }

    @Override // p000X.InterfaceC144396ol
    public C74E BJJ() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC144396ol
    public boolean Bcd() {
        Integer num = this.A0Y;
        return num != null && num.intValue() == 4;
    }

    @Override // p000X.InterfaceC144396ol
    public void Bpz() throws JSONException, Resources.NotFoundException, IOException {
        C25859CHf c25859CHf;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession;
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A07);
        FbUserSession fbUserSession = this.A04;
        ThreadKey threadKey = this.A0F;
        BRO bro = this.A0E;
        c2j8A0d.A0S(BRO.A00(bro), fbUserSession, threadKey, bro.A06, AbstractC22361AkM.A0o(), !bro.A09 ? 1 : 0, false);
        Fragment fragment = this.A03;
        if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null && (metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHf).A04) != null) {
            metaAiRsysSdkRealTimeSession.A04(false);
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
        C25859CHf c25859CHf;
        Fragment fragment = this.A03;
        if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
            boolean z2 = !z;
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHf).A04;
            if (metaAiRsysSdkRealTimeSession != null) {
                metaAiRsysSdkRealTimeSession.A05(z2);
            }
        }
        ((C1v0) this.A0Q.getValue()).A02(this.A01, C0RG.A00);
    }

    @Override // p000X.InterfaceC76503fR
    public void CZa() {
        AbstractC22361AkM.A1B(this.A08);
    }

    @Override // p000X.InterfaceC76503fR
    public void CZg() {
        boolean zA0A;
        if (this.A0I.A02()) {
            if (AbstractC22361AkM.A1X(this.A0A)) {
                C273418w.A0G(this.A09);
                zA0A = !C40501pk.A05(this.A04);
            } else {
                zA0A = ((C43021uj) C273418w.A0D(this.A0D)).A0A(true);
            }
            Fragment fragment = this.A03;
            C25859CHf c25859CHf = fragment instanceof C25859CHf ? (C25859CHf) fragment : null;
            if (c25859CHf != null && c25859CHf.A0H(zA0A)) {
                ((C43021uj) C273418w.A0D(this.A0D)).A02(true);
            }
            ((C43021uj) C273418w.A0D(this.A0D)).A03(false);
        }
    }

    @Override // p000X.InterfaceC76503fR
    public void Ca6() {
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
        this.A0W = frameLayout;
        this.A0U = viewGroup;
        this.A0X = lithoView;
        this.A0V = frameLayout2;
        this.A02 = linearLayout;
    }

    @Override // p000X.InterfaceC76503fR
    public void DAn(boolean z) {
        A02(new C22392Aks(this, 23));
    }

    @Override // p000X.InterfaceC144396ol
    public void DET(C74E c74e) {
        C74E c74e2;
        C25859CHf c25859CHf;
        C24750yX.A0G(c74e, 0);
        C74E c74e3 = this.A0I;
        C74E c74e4 = C74E.A03;
        if (c74e3 == c74e4 && c74e == (c74e2 = C74E.A02)) {
            Fragment fragment = this.A03;
            if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null) {
                c25859CHf.A0F(CK0.A02);
            }
            this.A0I = c74e2;
            AbstractC22356AkH.A0e(this).A09(false);
            AbstractC22356AkH.A0e(this).A08(false);
            A01(this, c74e2);
            return;
        }
        if (c74e3 != C74E.A02 ? c74e3 == c74e4 && c74e == C74E.A05 : c74e == C74E.A04) {
            A02(new C22392Aks(this, 24));
        } else if (c74e3 != c74e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Invalid state transition from: ");
            sbA0k.append(c74e3);
            C18960nH.A0E("AiBotThreadViewManagerV2", AnonymousClass001.A0Z(c74e, " to: ", sbA0k));
        }
    }

    @Override // p000X.InterfaceC144396ol
    public boolean DEV() {
        return false;
    }
}
