package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.search.universal.qplnullstatelatency.QPLSearchNullStateLatencyLoggingJni;
import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemClicked;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.repository.SearchPersistentStoreSync;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomViewPager;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.EEa */
/* loaded from: classes7.dex */
public final class C30229EEa extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessagingTabbedSearchFragment";
    public int A00;
    public Animator A01;
    public Animator A02;
    public View A03;
    public View A04;
    public FbUserSession A05;
    public C0M4 A06;
    public LithoView A07;
    public C30233EEf A08;
    public C6VF A09;
    public C5TV A0A;
    public C44811xz A0B;
    public C1072752b A0C;
    public C21y A0D;
    public C145666r4 A0E;
    public InterfaceC36377HQc A0F;
    public G8S A0G;
    public G8T A0H;
    public G8U A0J;
    public C69593Gl A0K;
    public C64492w3 A0L;
    public EnumC32441FKi A0M;
    public C30237EEj A0N;
    public HNU A0O;
    public C31770EsN A0P;
    public C30461EOj A0Q;
    public C35333GqF A0R;
    public C30230EEb A0S;
    public C30230EEb A0T;
    public C33329Fnj A0U;
    public ELO A0V;
    public C122815qK A0W;
    public C32788Fbp A0X;
    public C32713FZu A0Y;
    public C35508GtX A0Z;
    public MigColorScheme A0a;
    public CustomViewPager A0b;
    public ImmutableList A0c;
    public Integer A0d;
    public Integer A0e;
    public String A0f;
    public String A0g;
    public HashMap A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public FN5[] A0n;
    public View A0o;
    public AnonymousClass266 A0p;
    public HP2 A0q;
    public EnumC32441FKi A0r;
    public HSX A0s;
    public C35409GrZ A0t;
    public C33903Fxs A0u;
    public final C273418w A0w;
    public final C273418w A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A11;
    public final C273418w A12;
    public final C273418w A14;
    public final C273418w A16;
    public final C273418w A17;
    public final HashMap A1G;
    public final HashMap A1H;
    public final boolean A1I;
    public final boolean A1J;
    public final C44D A1K;
    public final C33320Fna A1N;
    public final C273418w A0x = C273518x.A00(68129);
    public final C34781ei A18 = AbstractC22359AkK.A0U();
    public final C273418w A13 = C273518x.A00(65825);
    public final C34206GCk A1E = new C34206GCk();
    public final HNS A1M = new C35294Gpb(this);
    public final AbstractC30342EIz A1A = new F1U(this, 4);
    public final C30234EEg A1D = new C30234EEg(this);
    public C35385Gr8 A0I = new C35385Gr8(this);
    public final C35310Gps A1C = new C35310Gps(this);
    public final C35308Gpq A1L = new C35308Gpq(this);
    public final C06A A0v = ECF.A0E(0);
    public final Go3 A1B = new Go3();
    public final InterfaceC36271HLx A19 = new C34998Giq(this);
    public final C4GZ A1F = new GwR(this, 7);
    public final C273418w A15 = AbstractC165607oQ.A0N();

    public C30229EEa() {
        C273418w c273418wA0H = ECG.A0H();
        this.A16 = c273418wA0H;
        this.A1I = ECH.A0R(c273418wA0H).A07();
        this.A0z = C273518x.A00(98589);
        this.A17 = C273318u.A00(147483);
        this.A0y = C273318u.A00(98638);
        this.A14 = C273318u.A00(131118);
        this.A10 = C273318u.A00(98595);
        this.A0w = C273518x.A00(98562);
        this.A12 = C273318u.A00(98598);
        this.A1N = (C33320Fna) AbstractC272018e.A05(98625);
        this.A0f = "";
        this.A0M = EnumC32441FKi.A02;
        this.A1H = AnonymousClass001.A0w();
        this.A1G = AnonymousClass001.A0w();
        this.A1J = !AbstractC93754aD.A1Y(ECH.A0R(this.A16).A04);
        this.A0g = C3E7.A00(C0RG.A0C);
        this.A0d = C0RG.A00;
        this.A11 = C273518x.A00(67808);
        this.A1K = new C30227EDy(this, 3);
    }

    public static final LithoView A01(C30229EEa c30229EEa) {
        LithoView lithoView = c30229EEa.A07;
        String strA00 = C18M.A00(14);
        if (lithoView != null) {
            return lithoView;
        }
        ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(c30229EEa, R.id._name_removed__res_0x7f0b0e32);
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0419);
        viewStub.setInflatedId(R.id._name_removed__res_0x7f0b0e31);
        View viewInflate = viewStub.inflate();
        C24750yX.A0K(viewInflate, strA00);
        LithoView lithoView2 = (LithoView) viewInflate;
        c30229EEa.A07 = lithoView2;
        return lithoView2;
    }

    public static final C41321rL A02(C30229EEa c30229EEa) {
        return ECH.A0R(c30229EEa.A16);
    }

    private final F3Y A03(FN5 fn5) {
        LiveData liveData;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(C35340GqM.A01);
        C35327Gq9 c35327Gq9 = new C35327Gq9();
        c35327Gq9.A00 = immutableListA0y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashMap map = this.A1H;
        C35347GqU c35347GqU = (C35347GqU) map.get(fn5);
        if (c35347GqU == null) {
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            C35385Gr8 c35385Gr8 = this.A0I;
            C44811xz c44811xz = C30236EEi.A00((C30236EEi) C273418w.A0D(this.A0y), fn5.loggingName).A00;
            HashMap map2 = this.A0h;
            C21y c21y = this.A0D;
            if (c21y != null) {
                C21y.A04(c21y);
                liveData = (LiveData) c21y.A0D.getValue();
            } else {
                liveData = null;
            }
            c35347GqU = new C35347GqU(contextRequireContext, liveData, fbUserSession, c44811xz, fn5, null, null, c35385Gr8, this.A0Q, null, map2);
            map.put(fn5, c35347GqU);
        }
        EMF emf = new EMF(this, fn5, 0);
        FbUserSession fbUserSession2 = this.A05;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0O();
        }
        F3Y f3y = new F3Y(fbUserSession2, c35347GqU, emf);
        f3y.A00 = c35327Gq9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return f3y;
    }

    private final ImmutableList A04() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        FN5 fn5 = new FN5[]{FN5.A0Q}[0];
        HashMap map = this.A1G;
        if (!map.containsKey(fn5)) {
            Context contextA02 = AbstractC22354AkF.A02(this, 98585);
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C35385Gr8 c35385Gr8 = this.A0I;
            map.put(fn5, C34265GFj.A00(contextA02, fbUserSession, C30236EEi.A00((C30236EEi) C273418w.A0D(this.A0y), fn5.loggingName).A00, this.A0B, this.A0F, fn5, C2B8.A0S, c35385Gr8, this.A0h));
        }
        Object obj = map.get(fn5);
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EMP emp = (EMP) obj;
        EMF emf = new EMF(this, fn5, 1);
        C24750yX.A0H(fn5, 1, emp);
        EMa eMa = new EMa();
        eMa.A01 = emp;
        eMa.A00 = emf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22358AkJ.A0r(builderA0x, eMa);
    }

    public static final ImmutableList A05(C30229EEa c30229EEa) {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        if (c30229EEa.A0M == EnumC32441FKi.A04) {
            C30230EEb c30230EEb = (C30230EEb) c30229EEa.A0v.get(c30229EEa.A1Y());
            immutableListM410of = c30230EEb != null ? c30230EEb.A1X() : null;
        }
        if (c30229EEa.A0M == EnumC32441FKi.A03) {
            ELO elo = c30229EEa.A0V;
            if (elo == null || (immutableListM410of2 = elo.A01()) == null) {
                immutableListM410of2 = ImmutableList.m410of();
            }
            C30230EEb c30230EEb2 = c30229EEa.A0S;
            if (c30230EEb2 != null) {
                ImmutableList immutableListA1X = c30230EEb2.A1X();
                if (!immutableListA1X.isEmpty()) {
                    immutableListM410of2 = ECH.A0n(immutableListM410of2, immutableListA1X);
                }
            }
        }
        return immutableListM410of2 == null ? immutableListM410of : immutableListM410of == null ? immutableListM410of2 : ECH.A0n(immutableListM410of2, immutableListM410of);
    }

    public static final ImmutableList A06(C30229EEa c30229EEa) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        HashMap map = c30229EEa.A0h;
        if (map != null) {
            Iterator itA0t = C18O.A0t(map);
            while (itA0t.hasNext()) {
                Object next = itA0t.next();
                C24750yX.A0C(next);
                builderA0x.add((Object) ((UserKey) next).f3830id);
            }
        }
        return C1C4.A01(builderA0x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A07(Context context, C30229EEa c30229EEa, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, C1CQ c1cq, ImmutableList immutableList, Long l, String str, String str2, int i, int i2, int i3, int i4, boolean z) {
        C35409GrZ c35409GrZ;
        ELV elv;
        String str3;
        ImmutableList immutableListA05 = A05(c30229EEa);
        C273418w c273418wA00 = C273318u.A00(98615);
        if (immutableListA05 != null) {
            C5TV c5tv = c30229EEa.A0A;
            if (c5tv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv.A0D(c30229EEa.A1Y(), interfaceC36423HSd, immutableListA05, A06(c30229EEa), c30229EEa.A0f, str);
            int i5 = 0;
            for (int i6 = 0; i6 < immutableListA05.size() && i5 < 2; i6++) {
                if (((C30244EEs) immutableListA05.get(i6)).A07 == C51b.A07 && (!(((C30244EEs) immutableListA05.get(i6)).A08 instanceof ELV) || (elv = (ELV) ((C30244EEs) immutableListA05.get(i6)).A08) == null || (str3 = elv.A00) == null || !AbstractC18130li.A0V(str3, "message_search", false))) {
                    i5++;
                }
            }
        }
        if (str == null || (c35409GrZ = c30229EEa.A0t) == null) {
            C18960nH.A0E(__redex_internal_original_name, "No fbid for clicked SearchResultItem!");
            return;
        }
        Object objA08 = c30246EEu.A08(c35409GrZ);
        if (objA08 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ListenableFuture listenableFuture = (ListenableFuture) objA08;
        AbstractC272018e.A05(98616);
        FbUserSession fbUserSession = c30229EEa.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30229EEa.A0D(new GmD(context, c273418wA00, (ThreadSummary) c30246EEu.A08(C30248EEx.A00), c30229EEa, fn5, interfaceC36423HSd, c30246EEu, new EFB(fbUserSession, c30229EEa.requireContext()), c1cq, immutableList, l, str, str2, i, i2, i3, i4, z), listenableFuture);
    }

    public static final void A08(Context context, C30229EEa c30229EEa, String str, int i) {
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        C273418w c273418wA01 = C273318u.A01(context, 67082);
        if (c30229EEa.A03 != null) {
            C93834aM c93834aM = (C93834aM) C273418w.A0D(c273418wA01);
            View view = c30229EEa.A03;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            if (str == null || str.length() == 0) {
                str = context.getString(i);
            }
            C24750yX.A0F(str);
            c93834aM.A03(view, migColorScheme, str);
        }
    }

    public static final void A09(View view, View view2, C30229EEa c30229EEa, int i) throws Resources.NotFoundException {
        float f = -i;
        String strA00 = AnonymousClass000.A00(329);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, strA00, 0.0f, f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        view2.setVisibility(8);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        c30229EEa.A01 = animatorSet;
        animatorSet.setDuration(200L);
        Animator animator = c30229EEa.A01;
        if (animator != null) {
            animator.addListener(new C23007AvL(c30229EEa, 0));
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, strA00, f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        view2.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        c30229EEa.A02 = animatorSet2;
        animatorSet2.setDuration(200L);
        Animator animator2 = c30229EEa.A02;
        if (animator2 != null) {
            animator2.addListener(new C23007AvL(c30229EEa, 1));
        }
        EnumC32441FKi enumC32441FKi = c30229EEa.A0r;
        if (enumC32441FKi != null) {
            A0N(c30229EEa, enumC32441FKi, false);
        }
    }

    public static final void A0A(LithoView lithoView, C30229EEa c30229EEa) {
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN != null) {
            List list = c31770EsN.A02;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Integer num = ((C34323GIe) it.next()).A00;
                if (num == C0RG.A00 || num == C0RG.A01 || num == C0RG.A0C) {
                    C5TV c5tv = c30229EEa.A0A;
                    if (c5tv != null) {
                        c5tv.A0L(num);
                    }
                }
            }
            if (list.isEmpty()) {
                return;
            }
            lithoView.A10(new C24914BnT(new C35306Gpo(c30229EEa), AbstractC22361AkM.A0V(c30229EEa), list));
        }
    }

    public static final void A0B(LithoView lithoView, C30229EEa c30229EEa) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (FN5 fn5 : A0Y(c30229EEa)) {
            builder.add((Object) AbstractC93744aC.A06(c30229EEa.A15).getString(fn5.titleResId));
        }
        C24750yX.A0C(builder.build());
        new C41681s6(lithoView.getContext());
        AbstractC272018e.A07(c30229EEa.requireContext(), 66203);
        A0A(lithoView, c30229EEa);
    }

    @NeverInline
    public static final void A0C(GroupInviteLinkData groupInviteLinkData, ThreadSummary threadSummary, C30229EEa c30229EEa, C30246EEu c30246EEu, EnumC28021Bz enumC28021Bz, int i, int i2) {
        C35409GrZ c35409GrZ = c30229EEa.A0t;
        if (c35409GrZ != null) {
            Object objA08 = c30246EEu.A08(c35409GrZ);
            if (objA08 == null) {
                throw AnonymousClass001.A0O();
            }
            c30229EEa.A0D(new GmB(new OnSearchItemClicked(), groupInviteLinkData, threadSummary, c30229EEa, c30246EEu, enumC28021Bz, i, i2), (ListenableFuture) objA08);
        }
    }

    private final void A0D(InterfaceC36295HMw interfaceC36295HMw, ListenableFuture listenableFuture) {
        Executor executorA14;
        C0M4 c0m4 = this.A06;
        if (c0m4 == null || (executorA14 = C18N.A14(c0m4)) == null) {
            return;
        }
        listenableFuture.addListener(new RunnableC36046HCo(interfaceC36295HMw, listenableFuture), executorA14);
    }

    public static final void A0E(ThreadSummary threadSummary, C31755Es2 c31755Es2, C30229EEa c30229EEa, EnumC28021Bz enumC28021Bz, long j) {
        ThreadKey threadKey = threadSummary.A0i;
        ThreadKey threadKey2 = new ThreadKey(threadKey.A06, threadKey.A04, threadKey.A02, threadKey.A05, threadKey.A03, j, false);
        C2MQ c2mqA0n = ECF.A0n(threadSummary);
        c2mqA0n.A0i = threadKey2;
        ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
        C30246EEu c30246EEuA00 = C30246EEu.A00(null, threadSummaryA0q, ClientDataSourceIdentifier.A07, C1070551c.A01(threadSummaryA0q));
        C31768EsK c31768EsK = c31755Es2.A0B.A01;
        if (c31768EsK != null) {
            c30246EEuA00.A01 = c31768EsK;
        }
        InterfaceC36423HSd interfaceC36423HSd = c31755Es2.A0A;
        FN5 fn5 = c31755Es2.A09;
        int i = c31755Es2.A01;
        int i2 = c31755Es2.A03;
        int i3 = c31755Es2.A02;
        int i4 = c31755Es2.A05;
        int i5 = c31755Es2.A04;
        ImmutableList immutableList = c31755Es2.A0C;
        boolean z = c31755Es2.A0E;
        int i6 = c31755Es2.A00;
        c30229EEa.A0H(new C31755Es2(c31755Es2.A06, c31755Es2.A07, threadSummaryA0q, fn5, interfaceC36423HSd, c30246EEuA00, immutableList, c31755Es2.A0D, i, i2, i3, i4, i5, i6, z), enumC28021Bz);
    }

    public static final void A0F(ThreadSummary threadSummary, C30229EEa c30229EEa, Integer num, Integer num2) {
        C6VF c6vf = c30229EEa.A09;
        if (c6vf != null) {
            C5TV c5tv = c30229EEa.A0A;
            if (c5tv == null) {
                throw AnonymousClass001.A0O();
            }
            c6vf.A06(threadSummary, num, num2, AbstractC93754aD.A0s(c5tv.A0G.A02));
        }
    }

    public static final void A0G(C31755Es2 c31755Es2, C30229EEa c30229EEa, EnumC28021Bz enumC28021Bz) {
        ThreadKey threadKey;
        String str = c30229EEa.A0f;
        if (str == null || str.length() == 0) {
            C34206GCk c34206GCk = c30229EEa.A1E;
            if (c34206GCk.A03) {
                C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
                FbUserSession fbUserSession = c30229EEa.A05;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c41321rLA0R.A0E(fbUserSession)) {
                    c34206GCk.A02 = true;
                }
            }
        }
        ThreadSummary threadSummary = c31755Es2.A08;
        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A07) {
            c30229EEa.A0H(c31755Es2, enumC28021Bz);
            return;
        }
        FbUserSession fbUserSession2 = c30229EEa.A05;
        if (fbUserSession2 != null) {
            A02(c30229EEa);
            if (C18N.A1X(C1CO.A03(), 72342084082868446L)) {
                AbstractC42681u7.A02(null, null, new C29049DmB(c31755Es2, c30229EEa, C1C7.A02(null, fbUserSession2, 99464), enumC28021Bz, null, 16), LifecycleKt.getCoroutineScope(c30229EEa.getLifecycle()), 3);
                return;
            }
        }
        Object objA05 = AbstractC272018e.A05(99239);
        FbUserSession fbUserSession3 = c30229EEa.A05;
        if (fbUserSession3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        long j = threadKey.A04;
        G2Z g2z = new G2Z(c31755Es2, c30229EEa, enumC28021Bz);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession3, 99116);
        EDK edkA01 = EDK.A01(g2z, objA05, 52);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(edkA01, c1070751eA07, "loadGetClientThreadPkForResultId");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35645Gwu(iA00, 4, j, mailboxFeatureA0Z, c1070751eA07), false), iA00);
    }

    private final void A0H(C31755Es2 c31755Es2, EnumC28021Bz enumC28021Bz) {
        C35409GrZ c35409GrZ;
        if (c31755Es2.A0E) {
            C30246EEu c30246EEu = c31755Es2.A0B;
            InterfaceC36423HSd interfaceC36423HSd = c31755Es2.A0A;
            FN5 fn5 = c31755Es2.A09;
            int i = c31755Es2.A03;
            int i2 = c31755Es2.A02;
            int i3 = c31755Es2.A05;
            String strA06 = C30246EEu.A06(c30246EEu);
            ThreadSummary threadSummary = c31755Es2.A08;
            A07(c31755Es2.A06, this, fn5, interfaceC36423HSd, c30246EEu, null, c31755Es2.A0C, (threadSummary == null || !ECF.A1b(threadSummary)) ? null : ECF.A1A(threadSummary), strA06, c31755Es2.A0D, i, i2, i3, c31755Es2.A00, false);
        }
        ThreadSummary threadSummary2 = c31755Es2.A08;
        Context context = c31755Es2.A06;
        if (threadSummary2 != null && this.A05 != null) {
            ((C461721e) C272118f.A01(98532)).A00(threadSummary2, 3);
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (AbstractC134076Rg.A00(context, fbUserSession, threadSummary2)) {
                A0J(this);
                C35509GtY c35509GtY = (C35509GtY) AbstractC272018e.A05(98533);
                C0X0 c0x0 = this.mFragmentManager;
                C24750yX.A0C(c0x0);
                FbUserSession fbUserSession2 = this.A05;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c35509GtY.A01(context, c0x0, fbUserSession2, threadSummary2, 3);
                return;
            }
        }
        C271918d c271918dA00 = C271918d.A00(67542);
        if (threadSummary2 != null && this.A05 != null) {
            C1722582r c1722582r = (C1722582r) c271918dA00.get();
            FbUserSession fbUserSession3 = this.A05;
            if (fbUserSession3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c1722582r.A01(fbUserSession3, threadSummary2)) {
                C30246EEu c30246EEu2 = c31755Es2.A0B;
                int i4 = c31755Es2.A01;
                int i5 = c31755Es2.A04;
                if (getContext() == null || this.mFragmentManager == null || this.A05 == null) {
                    A0C(null, threadSummary2, this, c30246EEu2, EnumC28021Bz.A25, i4, i5);
                    return;
                }
                C32229F6i c32229F6i = new C32229F6i(threadSummary2, this, c30246EEu2, i4, i5);
                HTL htlA0H = AbstractC22355AkG.A0H(631);
                Context context2 = getContext();
                FbUserSession fbUserSession4 = this.A05;
                if (fbUserSession4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C35508GtX c35508GtXA16 = htlA0H.A16(context2, this.mFragmentManager, fbUserSession4, threadSummary2, c32229F6i);
                this.A0Z = c35508GtXA16;
                c35508GtXA16.A00(true);
                return;
            }
        }
        C273418w c273418wA00 = C273318u.A00(82949);
        if (this.A05 != null) {
            C273418w.A0G(c273418wA00);
            FbUserSession fbUserSession5 = this.A05;
            if (fbUserSession5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C140996id.A02(fbUserSession5) && (c35409GrZ = this.A0t) != null) {
                Object objA08 = c31755Es2.A0B.A08(c35409GrZ);
                if (objA08 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                A0D(new Gm9(context, c273418wA00, threadSummary2, c31755Es2, this, enumC28021Bz), (ListenableFuture) objA08);
                return;
            }
        }
        A0C(c31755Es2.A07, threadSummary2, this, c31755Es2.A0B, enumC28021Bz, c31755Es2.A01, c31755Es2.A04);
    }

    public static final void A0I(C30229EEa c30229EEa) {
        HP2 hp2 = c30229EEa.A0q;
        if (hp2 != null) {
            EnumC476227t enumC476227t = EnumC476227t.A03;
            C30219EDq c30219EDq = new C30219EDq(c30229EEa, 4);
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            hp2.DC7(fbUserSession, c30219EDq, enumC476227t);
        }
    }

    public static final void A0J(C30229EEa c30229EEa) {
        View view = c30229EEa.mView;
        if (view != null) {
            Context context = c30229EEa.getContext();
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC22359AkK.A1A(view, AbstractC22361AkM.A07(context));
            view.requestFocus();
        }
    }

    public static final void A0K(C30229EEa c30229EEa) {
        C30230EEb c30230EEb;
        C06A c06a = c30229EEa.A0v;
        if (c06a.containsKey(c30229EEa.A1Y()) && (c30230EEb = (C30230EEb) c06a.get(c30229EEa.A1Y())) != null) {
            c30230EEb.A1b(c30229EEa.A0k);
        }
        C30230EEb c30230EEb2 = c30229EEa.A0T;
        if (c30230EEb2 != null) {
            c30230EEb2.A1b(c30229EEa.A0k);
        }
    }

    public static final void A0L(C30229EEa c30229EEa, C51b c51b, String str, int i, int i2) {
        FN5 fn5A1Y = c30229EEa.A1Y();
        ImmutableList immutableListA05 = A05(c30229EEa);
        if (immutableListA05 != null) {
            C5TV c5tv = c30229EEa.A0A;
            if (c5tv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv.A0E(fn5A1Y, immutableListA05, A06(c30229EEa), c30229EEa.A0f);
        }
        ((C9Xo) C272118f.A01(69236)).A09();
        C5TV c5tv2 = c30229EEa.A0A;
        if (c5tv2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30229EEa.getContext();
        EL0 el0 = EL0.A0S;
        String str2 = c30229EEa.A0f;
        EEe.A00(fn5A1Y);
        C41321rL c41321rL = c5tv2.A0I;
        FbUserSession fbUserSession = c5tv2.A09;
        c5tv2.A0B(null, null, null, ClientDataSourceIdentifier.A07, c51b, fn5A1Y, el0, EnumC32529FOf.A02, null, null, false, null, null, c41321rL.A02(fbUserSession) == null ? null : c41321rL.A02(fbUserSession).toString(), str2, null, str, null, null, i2, i, -1, -1, false, false);
    }

    public static final void A0M(C30229EEa c30229EEa, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu) {
        C34181GBe c34181GBe = (C34181GBe) c30246EEu.A08(new C35408GrY(C273318u.A00(99294), c30229EEa, 0));
        if (c34181GBe != null) {
            C34032G0z c34032G0z = (C34032G0z) AbstractC272018e.A05(98544);
            String strAxF = interfaceC36423HSd.AxF();
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            C18N.A14(c34032G0z.A00).execute(new RunnableC36091HEh(fbUserSession, c34032G0z, c34181GBe, strAxF));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x011c, code lost:
    
        if (r0.A0Q() == false) goto L249;
     */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0N(C30229EEa c30229EEa, EnumC32441FKi enumC32441FKi, boolean z) throws Resources.NotFoundException {
        boolean z2;
        boolean z3;
        Animator animator;
        G8S g8s;
        G8S g8s2;
        C5TV c5tv;
        QPLSearchNullStateLatencyLoggingJni qPLSearchNullStateLatencyLoggingJni;
        if (!z && c30229EEa.getContext() != null) {
            AnonymousClass001.A09().postDelayed(new RunnableC35993HAn(c30229EEa), 100L);
        }
        EnumC32441FKi enumC32441FKi2 = EnumC32441FKi.A03;
        if (enumC32441FKi != enumC32441FKi2) {
            z2 = false;
        } else {
            C5TV c5tv2 = c30229EEa.A0A;
            if (c5tv2 == null) {
                throw AnonymousClass001.A0O();
            }
            boolean zA0Q = c5tv2.A0Q();
            z2 = true;
            if (!zA0Q) {
            }
        }
        if (z2) {
            ((C34216GCy) C273418w.A0D(c30229EEa.A0z)).A00("null_search");
            G2F g2f = (G2F) C272118f.A01(98531);
            C48c c48cA0A = C273418w.A0A(g2f.A01);
            C28051Cd c28051CdA05 = ((C29051Hk) C273418w.A0D(((C33800Fvv) C273418w.A0D(g2f.A02)).A00)).A05(AbstractC28041Cc.A0B, "orca_main_sections_stats/last_visited_time/", true);
            C24750yX.A0F(c28051CdA05);
            C18P.A13(g2f.A00.A00, c48cA0A, C18O.A0K(c28051CdA05, "null_search"));
            C34206GCk c34206GCk = c30229EEa.A1E;
            C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c41321rLA0R.A0E(fbUserSession)) {
                c34206GCk.A00 = ECI.A0G().now();
                c34206GCk.A03 = true;
            }
        } else {
            if (enumC32441FKi == enumC32441FKi2) {
                C5TV c5tv3 = c30229EEa.A0A;
                if (c5tv3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            if (c30229EEa.A0M == enumC32441FKi2) {
                ((C34216GCy) C273418w.A0D(c30229EEa.A0z)).A01("null_search");
                C34206GCk c34206GCk2 = c30229EEa.A1E;
                if (c34206GCk2.A03) {
                    Context contextRequireContext = c30229EEa.requireContext();
                    FbUserSession fbUserSession2 = c30229EEa.A05;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C5TV c5tv4 = c30229EEa.A0A;
                    if (c5tv4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41321rL c41321rLA0R2 = ECH.A0R(c30229EEa.A16);
                    FbUserSession fbUserSession3 = c30229EEa.A05;
                    if (fbUserSession3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c34206GCk2.A01(contextRequireContext, fbUserSession2, c5tv4, c41321rLA0R2.A0E(fbUserSession3));
                }
            }
        }
        if (enumC32441FKi == enumC32441FKi2) {
            C5TV c5tv5 = c30229EEa.A0A;
            if (c5tv5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!c5tv5.A0Q()) {
            }
        } else if (c30229EEa.A0M == enumC32441FKi2 && (c5tv = c30229EEa.A0A) != null && (qPLSearchNullStateLatencyLoggingJni = c5tv.A02) != null) {
            qPLSearchNullStateLatencyLoggingJni.endCurrentFlow("leavingNullState");
        }
        if (c30229EEa.A0M != enumC32441FKi) {
            if (c30229EEa.A04 != null) {
                z3 = c30229EEa.A03 != null;
            }
            String str = c30229EEa.A0f;
            if (str == null || str.length() == 0 || !c30229EEa.A1J ? !z3 : !z3 || c30229EEa.A07 == null || c30229EEa.A01 == null || c30229EEa.A02 == null) {
                c30229EEa.A0r = enumC32441FKi;
                return;
            }
            c30229EEa.A0M = enumC32441FKi;
            c30229EEa.A0r = null;
            boolean zA1W = C18O.A1W(enumC32441FKi, enumC32441FKi2);
            if (c30229EEa.A0b != null) {
                C30230EEb c30230EEb = c30229EEa.A0S;
                if (c30230EEb != null) {
                    int i = zA1W ? 0 : 8;
                    LithoView lithoView = c30230EEb.A03;
                    if (lithoView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    lithoView.setVisibility(i);
                }
                boolean z4 = c30229EEa.A1J;
                if (z4) {
                    for (C30230EEb c30230EEb2 : c30229EEa.A0v.values()) {
                        int i2 = zA1W ? 8 : 0;
                        LithoView lithoView2 = c30230EEb2.A03;
                        if (lithoView2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        lithoView2.setVisibility(i2);
                    }
                }
                if (!z4) {
                    CustomViewPager customViewPager = c30229EEa.A0b;
                    if (customViewPager != null) {
                        customViewPager.A0N(0);
                    }
                    CustomViewPager customViewPager2 = c30229EEa.A0b;
                    if (customViewPager2 != null) {
                        customViewPager2.A02 = false;
                    }
                }
            }
            boolean z5 = c30229EEa.A1J;
            if (!(!z5)) {
                String str2 = c30229EEa.A0f;
                if (str2 == null || str2.length() == 0 || !z5) {
                    Animator animator2 = c30229EEa.A02;
                    if (animator2 != null) {
                        animator2.cancel();
                    }
                    animator = c30229EEa.A01;
                } else {
                    Animator animator3 = c30229EEa.A01;
                    if (animator3 != null) {
                        animator3.cancel();
                    }
                    animator = c30229EEa.A02;
                }
                if (animator != null) {
                    C0ID.A00(animator);
                    return;
                }
                return;
            }
            EnumC32441FKi enumC32441FKi3 = c30229EEa.A0M;
            EnumC32441FKi enumC32441FKi4 = EnumC32441FKi.A04;
            C5TV c5tv6 = c30229EEa.A0A;
            if (enumC32441FKi3 != enumC32441FKi4) {
                if (c5tv6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c5tv6.A0Q() && (g8s = c30229EEa.A0G) != null) {
                    g8s.A00(C0RG.A01);
                }
                View view = c30229EEa.A03;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            if (c5tv6 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c5tv6.A0Q() && (g8s2 = c30229EEa.A0G) != null) {
                g8s2.A00(C0RG.A01);
            }
            CustomViewPager customViewPager3 = c30229EEa.A0b;
            if (customViewPager3 != null) {
                customViewPager3.setVisibility(0);
            }
            View view2 = c30229EEa.A03;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    public static final void A0O(C30229EEa c30229EEa, C30246EEu c30246EEu) {
        AbstractC272018e.A05(66955);
        FbUserSession fbUserSession = c30229EEa.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36313403027102869L)) {
            c30246EEu.A08((EFH) AbstractC272018e.A05(98555));
        }
    }

    public static final void A0P(C30229EEa c30229EEa, String str, boolean z) {
        ELO elo;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c5tv.A0Q()) {
            if ((str == null || str.length() == 0) && z) {
                c5tv.A0I(FLC.A0A);
            }
            ImmutableList immutableListA05 = A05(c30229EEa);
            if (immutableListA05 != null) {
                FN5 fn5A1Y = c30229EEa.A1Y();
                EnumC32533FOj enumC32533FOjA00 = EEe.A00(fn5A1Y);
                C5TV c5tv2 = c30229EEa.A0A;
                if (z) {
                    if (c5tv2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else if (c5tv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5tv2.A0E(fn5A1Y, immutableListA05, A06(c30229EEa), str);
                if (enumC32533FOjA00 != EnumC32533FOj.A06 || (elo = c30229EEa.A0V) == null) {
                    return;
                }
                elo.A02.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0Q(C30229EEa c30229EEa, String str, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        boolean z4;
        HSX hsxA1Z;
        HSX hsxA1Z2;
        Long l;
        AnonymousClass061 anonymousClass061 = ((FyY) AbstractC272018e.A05(98535)).A00;
        List listA00 = anonymousClass061.A00();
        C24750yX.A0C(listA00);
        try {
            Iterator it = listA00.iterator();
            while (it.hasNext()) {
                ((WeakReference) it.next()).get();
            }
            anonymousClass061.A01();
            String str2 = c30229EEa.A0f;
            String string = AbstractC29281Ij.A03(str, true).toString();
            int length = string.length();
            int i = length - 1;
            int i2 = 0;
            boolean z5 = false;
            while (i2 <= i) {
                int i3 = i;
                if (!z5) {
                    i3 = i2;
                }
                boolean zA1K = AbstractC93764aE.A1K(string, i3);
                if (z5) {
                    if (!zA1K) {
                        break;
                    } else {
                        i--;
                    }
                } else if (zA1K) {
                    i2++;
                } else {
                    z5 = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(i, i2, string);
            boolean zA0X = A0X(c30229EEa, string);
            boolean z6 = !zA0X;
            c30229EEa.A0f = strA0o;
            if (!zA0X && !c30229EEa.A0i && strA0o.length() > 0) {
                c30229EEa.A0i = true;
            }
            if (z6) {
                if (c30229EEa.A0h == null) {
                    A0I(c30229EEa);
                }
                A0P(c30229EEa, str2, true);
                C30230EEb c30230EEb = (C30230EEb) c30229EEa.A0v.get(c30229EEa.A1Y());
                if (c30230EEb != null) {
                    c30230EEb.A1a(string);
                }
                C5TV c5tv = c30229EEa.A0A;
                if (c5tv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c5tv.A0O(string);
                if (length > 0) {
                    C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
                    FbUserSession fbUserSession = c30229EEa.A05;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c41321rLA0R.A0E(fbUserSession)) {
                        C34206GCk c34206GCk = c30229EEa.A1E;
                        if (c34206GCk.A03) {
                            c34206GCk.A02 = true;
                        }
                        C5TV c5tv2 = c30229EEa.A0A;
                        if (c5tv2 != null) {
                            c5tv2.A04 = true;
                        }
                    }
                }
            }
            String str3 = c30229EEa.A0f;
            if (str3 != null) {
                z4 = str3.length() == 0;
            }
            boolean z7 = !z4;
            c30229EEa.A1Y();
            A0N(c30229EEa, z7 ? EnumC32441FKi.A04 : EnumC32441FKi.A03, z);
            c30229EEa.A1Y();
            if (c30229EEa.A1Z() == null) {
                return;
            }
            C5TV c5tv3 = c30229EEa.A0A;
            String strA12 = (c5tv3 == null || (l = c5tv3.A0G.A02) == null) ? null : ECG.A12(l);
            if (z4) {
                if (c30229EEa.A0P != null && c30229EEa.getContext() != null) {
                    c30229EEa.A0m = true;
                    C31770EsN c31770EsN = c30229EEa.A0P;
                    if (c31770EsN != null) {
                        c31770EsN.A01();
                        c31770EsN.A00 = 0;
                        c31770EsN.A01 = "";
                    }
                    if (c30229EEa.A00 == 1) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C34421dv c34421dv = C34323GIe.A03;
                        arrayListA0t.add(new C34323GIe(C0RG.A0N, C18N.A0t(c30229EEa.requireContext(), 2132026069), true));
                        arrayListA0t.addAll(AbstractC34392GLp.A00(c30229EEa.requireContext()));
                        C31770EsN c31770EsN2 = c30229EEa.A0P;
                        if (c31770EsN2 != null) {
                            c31770EsN2.A02 = arrayListA0t;
                        }
                    }
                }
                HSX hsxA1Z3 = c30229EEa.A1Z();
                if (hsxA1Z3 != null) {
                    hsxA1Z3.D03(null, strA12, null, c30229EEa.A1X(), z2);
                    return;
                }
                return;
            }
            if (z6) {
                if (z3) {
                }
                if (c30229EEa.A0m) {
                    c30229EEa.A0m = false;
                    LithoView lithoView = c30229EEa.A07;
                    if (lithoView != null) {
                        A0A(lithoView, c30229EEa);
                    }
                }
                hsxA1Z = c30229EEa.A1Z();
                if (hsxA1Z != null) {
                    hsxA1Z.D03(string, strA12, c30229EEa.A1Y() == FN5.A0S ? c30229EEa.A1b() : null, c30229EEa.A1X(), z2);
                }
                if (z3) {
                    return;
                }
                if (c30229EEa.A05 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (!C18N.A1V(C1DO.A0A, C1CO.A08(), 36321052377498782L) || (hsxA1Z2 = c30229EEa.A1Z()) == null) {
                    return;
                }
                hsxA1Z2.D4g(false, "");
                return;
            }
            if (!z3) {
                return;
            }
            HSX hsxA1Z4 = c30229EEa.A1Z();
            if (hsxA1Z4 != null) {
                hsxA1Z4.D5w();
            }
            if (c30229EEa.A05 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36321052377498782L) && c30229EEa.A1Y() == FN5.A04) {
                HSX hsxA1Z5 = c30229EEa.A1Z();
                if (hsxA1Z5 != null) {
                    hsxA1Z5.D4g(true, "keyboard_send");
                }
                C35333GqF c35333GqF = c30229EEa.A0R;
                if (c35333GqF != null) {
                    c35333GqF.A02 = true;
                }
            }
            if (c30229EEa.A0m) {
            }
            hsxA1Z = c30229EEa.A1Z();
            if (hsxA1Z != null) {
            }
            if (z3) {
            }
        } catch (Throwable th) {
            anonymousClass061.A01();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:210:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0R(C30229EEa c30229EEa, boolean z) throws Resources.NotFoundException {
        String str;
        C5TV c5tv;
        int iA00;
        String str2;
        String str3;
        HSX hsxA1Z;
        Long l;
        String str4;
        C30237EEj c30237EEj;
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN != null) {
            int i = c31770EsN.A00;
            C32788Fbp c32788Fbp = c30229EEa.A0X;
            if (c32788Fbp != null) {
                int iIntValue = c32788Fbp.A05.intValue();
                int i2 = 1;
                if (iIntValue == 0) {
                    i2 = 0;
                } else if (iIntValue == 2) {
                    i2 = 1 + i;
                }
                CustomViewPager customViewPager = c30229EEa.A0b;
                if (customViewPager != null) {
                    FN5 fn5 = A0Y(c30229EEa)[i2];
                    C5TV c5tv2 = c30229EEa.A0A;
                    if (c5tv2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c5tv2.A0Q()) {
                        A0P(c30229EEa, c30229EEa.A0f, false);
                    }
                    HSX hsxA1Z2 = c30229EEa.A1Z();
                    if (hsxA1Z2 != null) {
                        A02(c30229EEa);
                        if (c30229EEa.A05 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (C18N.A1X(C1CO.A03(), 72342165686198619L)) {
                            hsxA1Z2.Br0();
                        }
                    }
                    c30229EEa.A00 = i2;
                    Integer num = z ? C0RG.A01 : C0RG.A00;
                    if (num != c30229EEa.A0d && (c30237EEj = c30229EEa.A0N) != null) {
                        c30237EEj.A0B();
                        c30229EEa.A0d = num;
                    }
                    if ((fn5 == FN5.A04 || fn5 == FN5.A0d || fn5 == FN5.A0Q || fn5 == FN5.A0S || fn5 == FN5.A0J || fn5 == FN5.A05 || fn5 == FN5.A0O || fn5 == FN5.A0M) && ((str = c30229EEa.A0f) == null || str.length() == 0)) {
                        A0N(c30229EEa, EnumC32441FKi.A03, false);
                    } else {
                        A0N(c30229EEa, EnumC32441FKi.A04, false);
                        A0J(c30229EEa);
                        if (c30229EEa.A1Z() != null && (str2 = c30229EEa.A0f) != null && str2.length() != 0) {
                            C06A c06a = c30229EEa.A0v;
                            if (c06a.containsKey(c30229EEa.A1Y())) {
                                C30230EEb c30230EEb = (C30230EEb) c06a.get(c30229EEa.A1Y());
                                if (c30230EEb != null) {
                                    str4 = (c30230EEb.A0J && !c30230EEb.A0G.isEmpty()) ? c30230EEb.A0H : null;
                                    c30230EEb.A1b(true);
                                    c30230EEb.A1Z(null, C18N.A0c(), null);
                                    str3 = c30229EEa.A0f;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    c30230EEb.A1a(str3);
                                    C5TV c5tv3 = c30229EEa.A0A;
                                    String strA12 = (c5tv3 != null || (l = c5tv3.A0G.A02) == null) ? null : ECG.A12(l);
                                    hsxA1Z = c30229EEa.A1Z();
                                    if (hsxA1Z != null) {
                                        hsxA1Z.D03(c30229EEa.A0f, strA12, c30229EEa.A1b(), c30229EEa.A1X(), false);
                                    }
                                }
                                if (!C24750yX.areEqual(str4, c30229EEa.A0f) || z) {
                                    if (c30230EEb != null) {
                                        c30230EEb.A1b(true);
                                        c30230EEb.A1Z(null, C18N.A0c(), null);
                                        str3 = c30229EEa.A0f;
                                        if (str3 == null) {
                                        }
                                        c30230EEb.A1a(str3);
                                    }
                                    C5TV c5tv32 = c30229EEa.A0A;
                                    if (c5tv32 != null) {
                                        hsxA1Z = c30229EEa.A1Z();
                                        if (hsxA1Z != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    String str5 = c30229EEa.A0f;
                    if (str5 != null && str5.length() != 0 && c30229EEa.A1J && (c5tv = c30229EEa.A0A) != null) {
                        C5UK c5ukA01 = C5TV.A01(c5tv);
                        if (c5ukA01.A0K != null && (iA00 = C5UK.A00(fn5)) != Integer.MIN_VALUE) {
                            C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2190));
                            if (c62112rgA0A.isSampled()) {
                                AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                                C62112rg.A07(c62112rgA0A, "folder_name", iA00);
                                AbstractC93764aE.A0u(c62112rgA0A);
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                    customViewPager.A0S(i2, false);
                    InterfaceC36377HQc interfaceC36377HQc = c30229EEa.A0F;
                    if (interfaceC36377HQc != null) {
                        interfaceC36377HQc.DES(fn5);
                    }
                }
            }
        }
    }

    public static final boolean A0X(C30229EEa c30229EEa, String str) {
        int iA01 = ECH.A01(str);
        int i = 0;
        boolean z = false;
        while (i <= iA01) {
            int i2 = iA01;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(str, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                iA01--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        return C24750yX.areEqual(c30229EEa.A0f, AbstractC93754aD.A0o(iA01, i, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final FN5[] A0Y(C30229EEa c30229EEa) {
        InterfaceC36403HRd interfaceC36403HRd;
        FN5[] fn5Arr = c30229EEa.A0n;
        if (fn5Arr != null) {
            return fn5Arr;
        }
        A02(c30229EEa);
        if (c30229EEa.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA08 = C18N.A08(C1CO.A03(), 72625079476881145L);
        C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
        FbUserSession fbUserSession = c30229EEa.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!c41321rLA0R.A0D(fbUserSession)) {
            interfaceC36403HRd = InterfaceC36403HRd.A03;
        } else if (iA08 == 1) {
            interfaceC36403HRd = InterfaceC36403HRd.A01;
        } else if (iA08 == 2) {
            interfaceC36403HRd = InterfaceC36403HRd.A02;
        }
        FN5[] fn5ArrBCH = interfaceC36403HRd.BCH();
        c30229EEa.A0n = fn5ArrBCH;
        return fn5ArrBCH;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012d  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        C44811xz c44811xz;
        this.A05 = C18P.A0L(this);
        C02M.A05("MessagingTabbedSearchFragment.onFragmentCreate", -163848276);
        try {
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession != null) {
                Bundle bundle2 = this.mArguments;
                if (bundle2 != null) {
                    this.A0g = bundle2.getString("entry_point", C3E7.A00(C0RG.A0C));
                }
                this.A06 = AbstractC165607oQ.A0K();
                this.A0p = (AnonymousClass266) AbstractC165617oR.A0l(this, 67046);
                this.A0E = (C145666r4) AbstractC165617oR.A0l(this, 82787);
                this.A0C = (C1072752b) ECG.A0r(this, fbUserSession, 49244);
                this.A08 = (C30233EEf) C1C7.A05(fbUserSession, 99219);
                this.A0A = (C5TV) ECG.A0r(this, fbUserSession, 49281);
                this.A0D = (C21y) ECG.A0r(this, fbUserSession, 82163);
                this.A0D = (C21y) ECG.A0r(this, fbUserSession, 82163);
                this.A0Y = (C32713FZu) ECG.A0r(this, fbUserSession, 98529);
                this.A0q = (HP2) AbstractC165617oR.A0l(this, 98558);
                this.A0U = (C33329Fnj) ECG.A0r(this, fbUserSession, 98304);
                C35333GqF c35333GqF = (C35333GqF) AbstractC22356AkH.A0l(this, 98584);
                this.A0R = c35333GqF;
                if (c35333GqF != null) {
                    c35333GqF.A01 = fbUserSession;
                }
                Context contextA02 = AbstractC22354AkF.A02(this, 148017);
                C30461EOj c30461EOj = new C30461EOj();
                AbstractC272018e.A05(148005);
                C32712FZr c32712FZr = new C32712FZr();
                c32712FZr.A00 = contextA02;
                c32712FZr.A01 = fbUserSession;
                c32712FZr.A03 = C273518x.A00(16469);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c30461EOj.A01 = c32712FZr;
                c30461EOj.A05 = AbstractC07270Ab.A00(null);
                c30461EOj.A00 = AnonymousClass001.A09();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0Q = c30461EOj;
                this.A0N = (C30237EEj) ECG.A0r(this, fbUserSession, 99238);
                A0I(this);
                this.A0W = (C122815qK) ECG.A0r(this, fbUserSession, 98538);
                ELO elo = (ELO) AbstractC272018e.A05(98590);
                this.A0V = elo;
                if (elo == null) {
                    c44811xz = null;
                } else {
                    if (this.A05 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ELO.A00(elo);
                    c44811xz = elo.A00;
                }
                this.A0B = c44811xz;
                if (bundle != null) {
                    boolean z = bundle.getBoolean("null_state_initial_load_finished");
                    this.A0j = z;
                    if (bundle != null) {
                        boolean z2 = bundle.getBoolean("first_query_change_logged");
                        this.A0i = z2;
                        this.A0m = bundle != null && bundle.getBoolean("search_filter_updated_from_null_state_key");
                        this.A0a = AbstractC22361AkM.A0V(this);
                        this.A09 = (C6VF) C1C7.A05(fbUserSession, 67823);
                        this.A0t = new C35409GrZ(fbUserSession, requireContext());
                        ((G8W) C273418w.A0D(this.A0w)).A00.A03(AbstractC93734aB.A1C(this.A1M));
                        AnonymousClass266 anonymousClass266 = this.A0p;
                        if (anonymousClass266 != null) {
                            anonymousClass266.A01(fbUserSession, this.A1K);
                        }
                    }
                }
            }
            C21y c21y = this.A0D;
            if (c21y != null) {
                C21y.A04(c21y);
                LiveData liveData = (LiveData) c21y.A0D.getValue();
                if (liveData != null) {
                    ECG.A1C(this, liveData, new C190528y9(this, 37), 25);
                }
            }
            if (getContext() != null) {
                AbstractC272018e.A05(68036);
                boolean zA0A = C41331rM.A0A();
                C5TV c5tv = this.A0A;
                if (c5tv != null) {
                    C5TV.A01(c5tv).A0L = zA0A;
                }
            }
            C02M.A00(86663542);
        } catch (Throwable th) {
            C02M.A00(-1374782020);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A1X() {
        Integer num;
        String str = this.A0f;
        if (str == null || str.length() == 0 || !this.A1J) {
            num = C24750yX.areEqual(this.A0g, C3E7.A00(C0RG.A01)) ? C0RG.A06 : C0RG.A04;
        } else {
            FN5 fn5A1Y = A1Y();
            AbstractC33278Fms abstractC33278Fms = AbstractC33278Fms.$redex_init_class;
            int iOrdinal = fn5A1Y.ordinal();
            if (iOrdinal == 5) {
                num = C0RG.A09;
            } else if (iOrdinal != 7) {
                if (iOrdinal == 8) {
                    num = C0RG.A08;
                } else if (iOrdinal == 9) {
                    num = C0RG.A0D;
                } else if (iOrdinal == 10) {
                    num = C0RG.A07;
                }
            }
        }
        return AbstractC33070FjS.A00(num);
    }

    public final FN5 A1Y() {
        EnumC32441FKi enumC32441FKi = this.A0M;
        AbstractC33278Fms abstractC33278Fms = AbstractC33278Fms.$redex_init_class;
        int iOrdinal = enumC32441FKi.ordinal();
        if (iOrdinal == 1) {
            return FN5.A0Q;
        }
        if (iOrdinal != 2) {
            return FN5.A0P;
        }
        FN5[] fn5ArrA0Y = this.A0n;
        if (fn5ArrA0Y == null) {
            fn5ArrA0Y = A0Y(this);
        }
        return fn5ArrA0Y[this.A00];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HSX A1Z() {
        C35364Gql c35364GqlA00;
        C35312Gpu c35312Gpu;
        HSX hsx = this.A0s;
        if (hsx != null) {
            return hsx;
        }
        if (getContext() != null) {
            A02(this);
            if (this.A05 == null) {
                throw AnonymousClass001.A0O();
            }
            if (C18N.A1X(C1CO.A03(), 72342165686067545L)) {
                C32713FZu c32713FZu = this.A0Y;
                if (c32713FZu == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Lifecycle lifecycle = getLifecycle();
                C24750yX.A0C(lifecycle);
                C35310Gps c35310Gps = this.A1C;
                HashMap mapA0w = AnonymousClass001.A0w();
                for (FN5 fn5 : A0Y(this)) {
                    mapA0w.put(fn5, A03(fn5));
                }
                C35349GqW c35349GqW = new C35349GqW();
                c35349GqW.A01 = mapA0w;
                c35349GqW.A00 = FN5.A04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(c35310Gps, 2);
                if (C18N.A1X(AbstractC165617oR.A0Q(c32713FZu.A00), 72342165686329693L)) {
                    C273418w.A0G(c32713FZu.A02);
                    c35312Gpu = new C35312Gpu(fbUserSession);
                } else {
                    c35312Gpu = c32713FZu.A03;
                    if (c35312Gpu == null) {
                        C273418w.A0G(c32713FZu.A02);
                        c35312Gpu = new C35312Gpu(fbUserSession);
                        c32713FZu.A03 = c35312Gpu;
                    }
                }
                c35312Gpu.A03 = c35349GqW;
                C41321rL c41321rLA0R = ECH.A0R(c32713FZu.A00);
                FY0 fy0 = (FY0) C273418w.A0D(c32713FZu.A01);
                C18O.A1P(c41321rLA0R, 3, fy0);
                C35363Gqk c35363Gqk = new C35363Gqk();
                c35363Gqk.A00 = fbUserSession;
                c35363Gqk.A02 = c41321rLA0R;
                c35363Gqk.A01 = c35310Gps;
                c35363Gqk.A07 = c35349GqW;
                c35363Gqk.A05 = c35312Gpu;
                c35363Gqk.A06 = fy0;
                c35363Gqk.A04 = new G8Y();
                c35363Gqk.A08 = "";
                if (C18N.A1X(C1CO.A03(), 72342165686657375L)) {
                    c35312Gpu.A0B.add(c35363Gqk);
                } else {
                    AbstractC42681u7.A02(null, null, new C22556Anb(lifecycle, c35363Gqk, (InterfaceC09350Kg) null, 21), LifecycleKt.getCoroutineScope(lifecycle), 3);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35364GqlA00 = c35363Gqk;
            } else {
                GAG gag = (GAG) AbstractC272018e.A05(99167);
                Context contextRequireContext = requireContext();
                C35310Gps c35310Gps2 = this.A1C;
                C5TV c5tv = this.A0A;
                if (c5tv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C113275Td c113275Td = c5tv.A0G;
                ImmutableList.Builder builder = ImmutableList.builder();
                for (FN5 fn52 : A0Y(this)) {
                    builder.add((Object) A03(fn52));
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                C2B8 c2b8 = C2B8.A0S;
                FbUserSession fbUserSession2 = this.A05;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c35364GqlA00 = gag.A00(contextRequireContext, fbUserSession2, c113275Td, c2b8, c35310Gps2, immutableListA01);
            }
        } else {
            c35364GqlA00 = null;
        }
        this.A0s = c35364GqlA00;
        return c35364GqlA00;
    }

    public final C33903Fxs A1a() {
        C33903Fxs c33903Fxs = this.A0u;
        if (c33903Fxs != null) {
            return c33903Fxs;
        }
        Context contextA02 = AbstractC22354AkF.A02(this, 148025);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        GRS grs = new GRS(fbUserSession, contextA02);
        ImmutableList immutableListA04 = A04();
        C35308Gpq c35308Gpq = this.A1L;
        FbUserSession fbUserSession2 = this.A05;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C24750yX.A0G(c35308Gpq, 1);
        GLC glcA00 = GLC.A00(new C30413EMb(), immutableListA04, "universal_search_null_state");
        glcA00.A09.add((Object) c35308Gpq);
        C33903Fxs c33903FxsA00 = GRS.A00(fbUserSession2, glcA00, grs);
        this.A0u = c33903FxsA00;
        return c33903FxsA00;
    }

    public final ArrayList A1b() {
        C31770EsN c31770EsN = this.A0P;
        if (c31770EsN != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (String str : c31770EsN.A04) {
                if (str.length() > 0) {
                    arrayListA0t.add(str);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                return arrayListA0t;
            }
        }
        return null;
    }

    public final void A1c() {
        EFP efp;
        C5TV c5tv = this.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c5tv.A0Q() || c5tv.A0R()) {
            A0P(this, this.A0f, false);
            C5TV c5tv2 = this.A0A;
            if (c5tv2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv2.A0F(A1Y(), A1b());
        }
        EFK efk = (EFK) C272118f.A01(98520);
        C2B8 c2b8 = C2B8.A0S;
        C1BN.A0B();
        String str = c2b8._loggingName;
        synchronized (efk) {
            Map map = efk.A01;
            efp = (EFP) map.get(str);
            if (efp == null) {
                InterfaceC76673fl interfaceC76673fl = efk.A00.A00;
                efp = new EFP(ECF.A0A(interfaceC76673fl), (EFM) AbstractC272018e.A09(interfaceC76673fl, 98522), C0RG.A00);
                map.put(str, efp);
            }
        }
        synchronized (efp.A03) {
            efp.A04.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0153 A[PHI: r2
      0x0153: PHI (r2v1 java.lang.Long) = (r2v0 java.lang.Long), (r2v3 java.lang.Long) binds: [B:60:0x0010, B:89:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1d(String str, boolean z, boolean z2) throws Resources.NotFoundException {
        HSX hsxA1Z;
        C122815qK c122815qK;
        if (this.A0b == null) {
            return;
        }
        C5TV c5tv = this.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Long lValueOf = c5tv.A0G.A02;
        if (lValueOf == null) {
            long jNextLong = ((Random) AbstractC93744aC.A0a(131137)).nextLong();
            C113275Td c113275Td = c5tv.A0G;
            C30391Nn c30391Nn = (C30391Nn) c113275Td.A06.get();
            Integer num = C0RG.A00;
            if (c30391Nn.A03(num)) {
                int iNextInt = ((Random) c113275Td.A05.get()).nextInt();
                Long lValueOf2 = Long.valueOf(jNextLong);
                c113275Td.A02 = lValueOf2;
                ((C100454mZ) C1C7.A04(c113275Td.A01, 98459)).A00("UniversalSearchLogger", "Starting funnel with instanceId: %d", c113275Td.A02);
                C0M4 c0m4 = c113275Td.A07;
                c113275Td.A00 = ECF.A0y(c0m4).generateFlowId(282147745, iNextInt);
                C18O.A1I(ECF.A0y(c0m4), "UniversalSearchLogger", c113275Td.A00, false);
                C5TV c5tv2 = c113275Td.A09.A00;
                EFF eff = (EFF) c5tv2.A0F.get();
                C5TY c5ty = c5tv2.A0H;
                FbUserSession fbUserSession = c5tv2.A09;
                eff.A02 = c5ty;
                eff.A01 = fbUserSession;
                eff.A07.get();
                eff.A00 = C18N.A08(AbstractC93734aB.A0o(fbUserSession, 0), 72624783125120723L);
                c113275Td.A08.CzR(lValueOf2);
            }
            C5UK c5ukA01 = C5TV.A01(c5tv);
            String string = Long.toString(jNextLong);
            if (((C30391Nn) c5ukA01.A0S.get()).A03(num)) {
                c5ukA01.A0K = string;
                c5ukA01.A0I = null;
                c5ukA01.A03 = null;
                c5ukA01.A0E = null;
                C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, C18M.A00(2194));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, c5ukA01.A0K);
                    c62112rgA0A.A0H("search_mode");
                    AbstractC93764aE.A0u(c62112rgA0A);
                    c62112rgA0A.Beo();
                }
            }
            lValueOf = Long.valueOf(jNextLong);
            if (getContext() != null && (c122815qK = this.A0W) != null) {
                C273418w.A0G(c122815qK.A01);
                FbUserSession fbUserSession2 = c122815qK.A00;
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72341976707833928L)) {
                    ((GAI) C273418w.A0D(c122815qK.A04)).A00(fbUserSession2);
                } else {
                    AbstractC33302FnI.A00(fbUserSession2);
                }
                if (ECH.A0R(c122815qK.A01).A04()) {
                    ((SearchPersistentStoreSync) C273418w.A0D(c122815qK.A03)).A07(C36203HJf.A00);
                }
            }
            C5TV c5tv3 = this.A0A;
            if (c5tv3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv3.A0A.A03(this.A19);
            HSX hsxA1Z2 = A1Z();
            if (hsxA1Z2 != null) {
                hsxA1Z2.CzR(lValueOf);
            }
            C5TV c5tv4 = this.A0A;
            if (c5tv4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv4.A0O(null);
            this.A1E.A02 = false;
            C5TV c5tv5 = this.A0A;
            if (c5tv5 != null) {
                c5tv5.A04 = false;
                c5tv5.A05 = false;
            }
            if (lValueOf != null) {
                if (A1Z() != null && (hsxA1Z = A1Z()) != null) {
                    hsxA1Z.D4X(lValueOf.toString());
                }
            }
        }
        A0Q(this, str, false, z, z2);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof C30230EEb) {
            C30230EEb c30230EEb = (C30230EEb) fragment;
            c30230EEb.A0E = this.A1D;
            c30230EEb.A09 = this.A0G;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        List listA01;
        int iA02 = C0DX.A02(1356728471);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0418, viewGroup, false);
        this.A0o = viewInflate;
        if (viewInflate != null) {
            viewInflate.setFocusableInTouchMode(true);
            viewInflate.requestFocus();
            viewInflate.setOnKeyListener(new ViewOnKeyListenerC34512Gak(this, 1));
        }
        this.A0P = new C31770EsN(null, null, null, null, null, null, 0, 63);
        C41321rL c41321rLA0R = ECH.A0R(this.A16);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean zA0D = c41321rLA0R.A0D(fbUserSession);
        C34421dv c34421dv = C34323GIe.A03;
        Context contextRequireContext = requireContext();
        if (zA0D) {
            A02(this);
            if (this.A05 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            listA01 = AbstractC34392GLp.A02(contextRequireContext, C18N.A08(C1CO.A03(), 72625079476881145L));
        } else {
            listA01 = AbstractC34392GLp.A01(contextRequireContext);
        }
        C31770EsN c31770EsN = this.A0P;
        if (c31770EsN != null) {
            ArrayList arrayListA0g = AbstractC12100Xa.A0g(listA01);
            C24750yX.A0G(arrayListA0g, 0);
            c31770EsN.A02 = arrayListA0g;
        }
        this.A0O = new C35302Gpk(this);
        G8U g8u = new G8U(this);
        this.A0J = g8u;
        Context contextRequireContext2 = requireContext();
        C41321rL c41321rLA0R2 = ECH.A0R(this.A16);
        FbUserSession fbUserSession2 = this.A05;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C24750yX.A0G(c41321rLA0R2, 3);
        C32788Fbp c32788Fbp = new C32788Fbp();
        c32788Fbp.A02 = g8u;
        c32788Fbp.A00 = contextRequireContext2;
        c32788Fbp.A03 = c41321rLA0R2;
        c32788Fbp.A01 = fbUserSession2;
        C35423Grn c35423Grn = new C35423Grn();
        c35423Grn.A02 = g8u;
        c35423Grn.A00 = contextRequireContext2;
        c35423Grn.A03 = c41321rLA0R2;
        c35423Grn.A01 = fbUserSession2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32788Fbp.A04 = c35423Grn;
        c32788Fbp.A05 = C0RG.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0X = c32788Fbp;
        View view = this.A0o;
        C0DX.A08(-1281239452, iA02);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-859451854);
        super.onDestroy();
        C5TV c5tv = this.A0A;
        if (c5tv != null) {
            c5tv.A0A.A04(this.A19);
            HSX hsx = this.A0s;
            if (hsx instanceof C35363Gqk) {
                C35363Gqk c35363Gqk = (C35363Gqk) hsx;
                if (C18N.A1X(C1CO.A05(c35363Gqk.A00), 72342165686657375L)) {
                    c35363Gqk.A05.A0B.remove(c35363Gqk);
                }
                C35312Gpu c35312Gpu = c35363Gqk.A05;
                c35312Gpu.A03 = null;
                c35312Gpu.A00 = null;
            }
            this.A0s = null;
            this.A0u = null;
            this.A0F = null;
            this.A0I = null;
            this.A0K = null;
            this.A1H.clear();
            this.A1G.clear();
            AnonymousClass266 anonymousClass266 = this.A0p;
            if (anonymousClass266 != null) {
                anonymousClass266.A00();
            }
            C30237EEj c30237EEj = this.A0N;
            if (c30237EEj != null) {
                c30237EEj.A0B();
            }
            C48c c48cEdit = C18P.A0W().edit();
            c48cEdit.Cph(AbstractC28041Cc.A08.A06("messenger_search_friendship_status_update"));
            c48cEdit.commit();
            if (getContext() != null) {
                C28061Ce c28061Ce = EEk.A02;
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    EEk eEk = new EEk(fbUserSession, contextRequireContext);
                    ((C1070651d) AbstractC29061Hl.A06(eEk.A01, 99116)).A09(ECr.A00(eEk, 85), 100);
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -357277538;
                }
            }
            C0DX.A08(-566833907, iA02);
            return;
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = 1872206167;
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1118952950);
        super.onDestroyView();
        this.A07 = null;
        CustomViewPager customViewPager = this.A0b;
        if (customViewPager != null) {
            customViewPager.A0T(null);
        }
        this.A0b = null;
        this.A0G = null;
        this.A0o = null;
        C30415EMd c30415EMd = A1a().A00;
        C4GG it = c30415EMd.A0H.iterator();
        while (it.hasNext()) {
            ((InterfaceC36393HQs) it.next()).CoM(c30415EMd.A0E);
        }
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession != null) {
            A02(this);
            if (C18N.A1X(C1CO.A03(), 72342084082868446L)) {
                ((SearchThreadPkRepository) C1C7.A02(null, fbUserSession, 99464)).A02.clear();
            }
        }
        C0DX.A08(1997845732, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1209128013);
        super.onPause();
        A0P(this, this.A0f, false);
        C35508GtX c35508GtX = this.A0Z;
        if (c35508GtX != null) {
            c35508GtX.dismiss();
        }
        C0DX.A08(1218451812, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        int i = this.A00;
        if (i != 0) {
            bundle.putInt("selected_tab_position", i);
        }
        bundle.putBoolean("null_state_initial_load_finished", this.A0j);
        bundle.putBoolean("first_query_change_logged", this.A0i);
        bundle.putBoolean("search_filter_updated_from_null_state_key", this.A0m);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x002f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() {
        C34206GCk c34206GCk;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-128888651);
        super.onStop();
        HSX hsx = this.A0s;
        if (hsx == null) {
            c34206GCk = this.A1E;
            if (c34206GCk.A03) {
            }
            C0DX.A08(-1156169740, iA02);
            return;
        }
        A02(this);
        if (this.A05 != null) {
            if (C18N.A1X(C1CO.A03(), 72342165686198619L)) {
                hsx.Br0();
            }
            c34206GCk = this.A1E;
            if (c34206GCk.A03) {
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    C5TV c5tv = this.A0A;
                    if (c5tv != null) {
                        C41321rL c41321rLA0R = ECH.A0R(this.A16);
                        FbUserSession fbUserSession2 = this.A05;
                        if (fbUserSession2 != null) {
                            c34206GCk.A01(contextRequireContext, fbUserSession, c5tv, c41321rLA0R.A0E(fbUserSession2));
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = 1821585243;
                        }
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 2060409778;
                    }
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -776044925;
                }
            }
            C0DX.A08(-1156169740, iA02);
            return;
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = 95221250;
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View view2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (!C24750yX.areEqual(this.A0g, C3E7.A00(C0RG.A01))) {
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            if (c0x0A0C.A0a("null_state_fragment_tag") == null) {
                C30230EEb c30230EEbA0M = ECJ.A0M(FN5.A0Q);
                C0A7 c0a7A0F = ECF.A0F(c0x0A0C);
                c0a7A0F.A0S(c30230EEbA0M, "null_state_fragment_tag", R.id._name_removed__res_0x7f0b0e2e);
                c0a7A0F.A06();
            }
        }
        this.A03 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0e30);
        this.A04 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0e33);
        CustomViewPager customViewPager = (CustomViewPager) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0e34);
        this.A0b = customViewPager;
        if (customViewPager != null && (view2 = this.A03) != null) {
            customViewPager.A0T(new C30456EOe(AbstractC22355AkG.A0C(this), this));
            customViewPager.A0N(5);
            if (bundle != null && bundle.containsKey("selected_tab_position")) {
                this.A00 = bundle.getInt("selected_tab_position");
            }
            customViewPager.A02 = false;
            if (!(!this.A1J)) {
                LithoView lithoViewA01 = A01(this);
                A0B(lithoViewA01, this);
                ViewTreeObserverOnGlobalLayoutListenerC22584Ao3 viewTreeObserverOnGlobalLayoutListenerC22584Ao3 = new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(2, lithoViewA01, view2, this);
                lithoViewA01.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC22584Ao3);
                lithoViewA01.addOnAttachStateChangeListener(new HUB(viewTreeObserverOnGlobalLayoutListenerC22584Ao3, 4));
                A09(lithoViewA01, view2, this, C0CS.A03(AbstractC93744aC.A06(this.A15), 48.0f));
            }
        }
        ECI.A0a().A01(this, this.A1F);
    }
}
