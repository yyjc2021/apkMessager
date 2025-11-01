package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IZU extends IZA {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public JXU A08;
    public IZJ A09;
    public IZ6 A0A;
    public JVR A0B;
    public KDA A0C;
    public JY3 A0D;
    public ImmutableSet A0E;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    @Override // p000X.AbstractC41979JtA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ View A05(ViewGroup viewGroup) {
        boolean zA00;
        Capabilities capabilities;
        HighlightsMomentData highlightsMomentData;
        AbstractC41979JtA abstractC41979JtA;
        J8Q j8q = super.A05;
        C6HV c6hv = j8q.A01.A0A;
        ViewGroup viewGroup2 = super.A04;
        boolean z = false;
        ViewGroup viewGroup3 = (ViewGroup) ECH.A06(viewGroup2).inflate(C01932._name_removed__res_0x7f1e048f, viewGroup2, false);
        C6HZ c6hz = super.A06;
        if (super.A05.A01.A0B.A05 != null && c6hz != null) {
            this.A02.get();
            ThreadKey threadKey = super.A05.A01.A0B.A05;
            C24750yX.A0G(threadKey, 1);
            if (!threadKey.A15()) {
                boolean z2 = threadKey.A1S();
                if (z2) {
                    this.A03.get();
                    boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(this.A01, 0), 72342152801231181L);
                    JXU jxu = this.A08;
                    if (zA1X) {
                        FbUserSession fbUserSession = jxu.A01;
                        J8Q j8q2 = jxu.A0c;
                        JEJ jejA00 = JXU.A00(jxu);
                        KDA kda = jxu.A0f;
                        IZC izc = new IZC(viewGroup3, j8q2, c6hz, jejA00);
                        Context context = ((AbstractC41979JtA) izc).A04.getContext();
                        izc.A00 = context;
                        izc.A03 = AbstractC22352AkD.A0J(context, 66204);
                        izc.A02 = C271818c.A00(69506);
                        izc.A01 = fbUserSession;
                        izc.A05 = kda;
                        izc.A04 = AbstractC36437HSs.A0k(viewGroup3);
                        abstractC41979JtA = izc;
                    } else {
                        JVR jvr = this.A0B;
                        jxu.A0I.get();
                        FbUserSession fbUserSession2 = jxu.A01;
                        J8Q j8q3 = jxu.A0c;
                        JEJ jejA002 = JXU.A00(jxu);
                        KDA kda2 = jxu.A0f;
                        IZL izl = new IZL(viewGroup3, j8q3, c6hz, jejA002);
                        Context context2 = ((AbstractC41979JtA) izl).A04.getContext();
                        izl.A00 = context2;
                        izl.A04 = ECF.A0U(context2, 131212);
                        izl.A07 = AbstractC36436HSr.A0a();
                        izl.A08 = AbstractC36437HSs.A0h();
                        izl.A03 = C271818c.A00(69506);
                        izl.A05 = C271818c.A00(147867);
                        C271918d c271918dA0i = AbstractC36437HSs.A0i(context2);
                        izl.A06 = c271918dA0i;
                        izl.A02 = new C64X(((MigColorScheme) c271918dA0i.get()).AYk());
                        izl.A01 = fbUserSession2;
                        izl.A0A = kda2;
                        izl.A09 = jvr;
                        abstractC41979JtA = izl;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0T(abstractC41979JtA);
                }
            }
        }
        C6HZ c6hz2 = C6HZ.A06;
        if (c6hz == c6hz2 || ((highlightsMomentData = j8q.A01.A0B.A01) != null && highlightsMomentData.A0T)) {
            JXU jxu2 = this.A08;
            JVR jvr2 = this.A0B;
            C4MP c4mpA0W = AbstractC36436HSr.A0W(jxu2.A0O);
            J8Q j8q4 = jxu2.A0c;
            JEJ jejA003 = JXU.A00(jxu2);
            FbUserSession fbUserSession3 = jxu2.A01;
            AbstractC272018e.A0F(c4mpA0W);
            try {
                IZJ izj = new IZJ(viewGroup3, j8q4, c6hz, jejA003);
                izj.A00 = 0;
                izj.A03 = C271818c.A00(114795);
                izj.A04 = AbstractC36437HSs.A0h();
                izj.A02 = fbUserSession3;
                Preconditions.checkNotNull(jvr2);
                izj.A06 = jvr2;
                izj.A07 = (MontageFriendsTabMomentsBackgroundCoordinator) C1C7.A04(fbUserSession3, 114796);
                izj.A09 = ECH.A17();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A09 = izj;
                A0T(izj);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        if (c6hz != null && c6hz != c6hz2 && this.A0D != null && !this.A0E.contains(EnumC84593wU.A0V)) {
            JXU jxu3 = this.A08;
            JY3 jy3 = this.A0D;
            KDA kda3 = this.A0C;
            C4MP c4mpA0W2 = AbstractC36436HSr.A0W(jxu3.A0M);
            FbUserSession fbUserSession4 = jxu3.A01;
            J8Q j8q5 = jxu3.A0c;
            JEJ jejA004 = JXU.A00(jxu3);
            AbstractC272018e.A0F(c4mpA0W2);
            final IZD izd = new IZD(viewGroup3, j8q5, c6hz, jejA004);
            InterfaceC44291KuC interfaceC44291KuC = new InterfaceC44291KuC() { // from class: X.KD8
                @Override // p000X.InterfaceC44291KuC
                public final void CGP(MusicData musicData) {
                    IZD izd2 = izd;
                    View viewA04 = izd2.A04();
                    if (viewA04 != null) {
                        if (musicData == null) {
                            viewA04.setVisibility(0);
                            izd2.A05.A01(izd2.A06);
                        } else {
                            izd2.A05.A01(true);
                            viewA04.setVisibility(8);
                        }
                    }
                }
            };
            izd.A04 = interfaceC44291KuC;
            izd.A01 = AbstractC36436HSr.A0a();
            izd.A02 = AbstractC36437HSs.A0h();
            izd.A06 = false;
            izd.A00 = fbUserSession4;
            izd.A05 = jy3;
            jy3.A04.add(new IZX(izd));
            izd.A03 = kda3;
            kda3.A0Q.A0W.add(interfaceC44291KuC);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            A0T(izd);
        }
        C0M4 c0m4 = this.A06;
        if (((C34581eE) C273418w.A0D(((C51432Pj) c0m4.get()).A02)).A00() && C6HW.A03(c6hv)) {
            JXU jxu4 = this.A08;
            JVR jvr3 = this.A0B;
            jxu4.A06.get();
            FbUserSession fbUserSession5 = jxu4.A01;
            C38778IYy c38778IYy = new C38778IYy(viewGroup3, jxu4.A0c, c6hz, JXU.A00(jxu4));
            c38778IYy.A00 = fbUserSession5;
            Preconditions.checkNotNull(jvr3);
            c38778IYy.A01 = jvr3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0T(c38778IYy);
            JXU jxu5 = this.A08;
            JVR jvr4 = this.A0B;
            jxu5.A0W.get();
            FbUserSession fbUserSession6 = jxu5.A01;
            IZ6 iz6 = new IZ6(viewGroup3, jxu5.A0c, c6hz, JXU.A00(jxu5));
            iz6.A03 = C271818c.A00(100185);
            iz6.A02 = AbstractC36436HSr.A0a();
            iz6.A01 = fbUserSession6;
            Preconditions.checkNotNull(jvr4);
            iz6.A04 = jvr4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0T(iz6);
            this.A0A = iz6;
        }
        if (c6hz != null && ((C34581eE) C273418w.A0D(((C51432Pj) c0m4.get()).A02)).A00() && ((C34640Gcq) this.A04.get()).A00() != C0RG.A00 && !C6HW.A03(c6hv)) {
            FbUserSession fbUserSession7 = this.A01;
            C81463qK c81463qKA0v = AbstractC36435HSq.A0v(this.A05);
            ThreadSummary threadSummary = j8q.A01.A03;
            C24750yX.A0G(fbUserSession7, 0);
            C24750yX.A0G(c6hv, 2);
            boolean z3 = true;
            if (threadSummary == null || (capabilities = threadSummary.A13) == null) {
                zA00 = true;
                C0M4 c0m42 = ((C40657JMz) C273418w.A0D(c81463qKA0v.A01)).A00.A00;
                C18N.A0W(c0m42).markerStart(481241415, 0);
                C18N.A0W(c0m42).markerAnnotate(481241415, 0, "has_ats_capability", zA00);
                C18N.A0W(c0m42).markerEnd(481241415, (short) 2);
                if (C18N.A1X(AbstractC165617oR.A0Q(c81463qKA0v.A04), 72340937326336185L)) {
                    zA00 = ((C81553qT) C273418w.A0D(c81463qKA0v.A06)).A00(fbUserSession7);
                }
                if (zA00) {
                    InterfaceC90164Io interfaceC90164IoA00 = C81463qK.A00(c81463qKA0v);
                    C1DO c1do = C1DO.A0A;
                    if (!C18N.A1V(c1do, interfaceC90164IoA00, 36323023754710768L)) {
                        if (C18N.A1V(c1do, C81463qK.A00(c81463qKA0v), 36323023754448622L)) {
                            ThreadKey threadKey2 = threadSummary != null ? threadSummary.A0i : null;
                            if (!C6HV.A00.A09(c6hv) || !((C146316sN) C273418w.A0D(c81463qKA0v.A02)).A00(fbUserSession7, threadKey2)) {
                            }
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (!z3) {
                    JXU jxu6 = this.A08;
                    JVR jvr5 = this.A0B;
                    C4MP c4mpA0W3 = AbstractC36436HSr.A0W(jxu6.A0L);
                    FbUserSession fbUserSession8 = jxu6.A01;
                    Context context3 = jxu6.A00;
                    J8Q j8q6 = jxu6.A0c;
                    JEJ jejA005 = JXU.A00(jxu6);
                    KDA kda4 = jxu6.A0f;
                    AbstractC272018e.A0F(c4mpA0W3);
                    IZO izo = new IZO(viewGroup3, j8q6, c6hz, jejA005);
                    izo.A07 = C271818c.A00(100655);
                    izo.A04 = AbstractC36436HSr.A0a();
                    izo.A02 = C271818c.A00(67365);
                    izo.A09 = C271818c.A00(66055);
                    izo.A00 = fbUserSession8;
                    izo.A08 = AbstractC22352AkD.A0J(context3, 100585);
                    izo.A05 = AbstractC22352AkD.A0J(context3, 100181);
                    izo.A06 = AbstractC22352AkD.A0J(context3, 100180);
                    izo.A03 = AbstractC36437HSs.A0i(context3);
                    Preconditions.checkNotNull(jvr5);
                    izo.A0A = jvr5;
                    izo.A0B = kda4;
                    izo.A0C = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    A0T(izo);
                }
            } else {
                zA00 = false;
                if (capabilities.A00(280)) {
                }
                C0M4 c0m422 = ((C40657JMz) C273418w.A0D(c81463qKA0v.A01)).A00.A00;
                C18N.A0W(c0m422).markerStart(481241415, 0);
                C18N.A0W(c0m422).markerAnnotate(481241415, 0, "has_ats_capability", zA00);
                C18N.A0W(c0m422).markerEnd(481241415, (short) 2);
                if (C18N.A1X(AbstractC165617oR.A0Q(c81463qKA0v.A04), 72340937326336185L)) {
                }
                if (zA00) {
                }
                if (!z3) {
                }
            }
        }
        if (j8q.A01.A03 != null && c6hz != null) {
            C1296568q c1296568q = (C1296568q) this.A07.get();
            FbUserSession fbUserSession9 = this.A01;
            ThreadSummary threadSummary2 = j8q.A01.A03;
            C18O.A1K(fbUserSession9, 0, threadSummary2);
            if (!C2P5.A0E(threadSummary2) && !((C1YA) C273418w.A0D(c1296568q.A00)).A00()) {
                ThreadKey threadKey3 = threadSummary2.A0i;
                C24750yX.A0C(threadKey3);
                if (C1296568q.A00(threadKey3) && C18N.A1X(C1CO.A08(), 36323023753662182L)) {
                    z = true;
                }
            }
            if (z) {
                JXU jxu7 = this.A08;
                JVR jvr6 = this.A0B;
                jxu7.A0U.get();
                FbUserSession fbUserSession10 = jxu7.A01;
                J8Q j8q7 = jxu7.A0c;
                JEJ jejA006 = JXU.A00(jxu7);
                KDA kda5 = jxu7.A0f;
                IZM izm = new IZM(viewGroup3, j8q7, c6hz, jejA006);
                Context context4 = ((AbstractC41979JtA) izm).A04.getContext();
                izm.A00 = context4;
                izm.A03 = ECF.A0U(context4, 131212);
                izm.A06 = AbstractC36436HSr.A0a();
                izm.A07 = AbstractC36437HSs.A0h();
                C271918d c271918dA0i2 = AbstractC36437HSs.A0i(context4);
                izm.A04 = c271918dA0i2;
                izm.A05 = AbstractC22352AkD.A0J(context4, 66204);
                izm.A02 = new C64X(((MigColorScheme) c271918dA0i2.get()).AYk());
                izm.A01 = fbUserSession10;
                izm.A0A = kda5;
                izm.A09 = jvr6;
                izm.A08 = AbstractC36437HSs.A0k(viewGroup3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A0T(izm);
            }
        }
        return viewGroup3;
    }
}
