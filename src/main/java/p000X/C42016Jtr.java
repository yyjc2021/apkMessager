package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jtr */
/* loaded from: classes8.dex */
public final class C42016Jtr {
    public FbUserSession A00;
    public C0M4 A01;
    public C41910JrZ A02;
    public IZN A03;
    public IZ5 A04;
    public IZF A05;
    public IZU A06;
    public JXU A07;
    public CanvasOverlayWritingPrompt A08;
    public C41975Jt3 A09;
    public C42349K4c A0A;
    public C41624Jkf A0B;
    public C41977Jt8 A0C;
    public C6HV A0D;
    public C23101Ax8 A0E;
    public ImmutableSet A0F;
    public String A0G;
    public Map A0H;
    public Function0 A0I;
    public boolean A0J;
    public boolean A0K;
    public IZK A0L;
    public IZ7 A0M;
    public IZB A0N;
    public boolean A0O;

    public static void A00(C42016Jtr c42016Jtr) {
        C42349K4c c42349K4c = c42016Jtr.A0A;
        if ((c42349K4c.A1D.A0B.A0I.contains(C6HZ.A02) || c42349K4c.A1D.A0B.A0I.contains(C6HZ.A06)) && !C0DB.A01(c42349K4c.A1D.A0B.A0H)) {
            C40639JMh c40639JMh = new C40639JMh(c42016Jtr);
            JXU jxu = c42016Jtr.A07;
            MontageComposerFragmentParams montageComposerFragmentParams = c42349K4c.A1D.A0B;
            EnumC131556Ha enumC131556Ha = montageComposerFragmentParams.A07;
            ImmutableList immutableList = montageComposerFragmentParams.A0H;
            ViewGroup viewGroup = jxu.A0e.A00;
            J8Q j8q = jxu.A0c;
            C113595Um c113595Um = (C113595Um) jxu.A0Z.get();
            C18P.A1I(viewGroup, j8q);
            IZ5 iz5 = new IZ5(viewGroup, j8q, null, null);
            iz5.A01 = viewGroup;
            iz5.A02 = c113595Um;
            iz5.A04 = c40639JMh;
            iz5.A07 = immutableList;
            iz5.A05 = enumC131556Ha;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42016Jtr.A04 = iz5;
            A05(c42016Jtr, iz5);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void A01(C42016Jtr c42016Jtr) {
        ImmutableList immutableList = c42016Jtr.A0A.A1D.A0B.A0I;
        C6HZ c6hz = C6HZ.A02;
        if (immutableList.contains(c6hz)) {
            AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) c42016Jtr.A02.A03();
            JXU jxu = c42016Jtr.A07;
            String str = c42016Jtr.A0G;
            C4MP c4mpA0W = AbstractC36436HSr.A0W(jxu.A07);
            FbUserSession fbUserSession = jxu.A01;
            Context context = jxu.A00;
            ViewGroup viewGroup = jxu.A0e.A00;
            J8Q j8q = jxu.A0c;
            JQ9 jq9 = new JQ9(jxu, abstractC37789HxV);
            JQA jqa = new JQA(jxu, abstractC37789HxV);
            AbstractC272018e.A0F(c4mpA0W);
            try {
                IZN izn = new IZN(viewGroup, j8q, c6hz);
                izn.A05 = C271918d.A00(83179);
                izn.A04 = C271918d.A00(114873);
                izn.A03 = C271918d.A00(147659);
                izn.A01 = fbUserSession;
                izn.A00 = context;
                izn.A06 = AbstractC22352AkD.A0J(context, 100585);
                izn.A0A = j8q;
                izn.A08 = jq9;
                izn.A09 = jqa;
                izn.A0C = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c42016Jtr.A03 = izn;
                C41977Jt8 c41977Jt8 = c42016Jtr.A0C;
                c41977Jt8.A0A.add(izn);
                jxu.A08.get();
                FbUserSession fbUserSession2 = jxu.A01;
                C40760JRf c40760JRf = abstractC37789HxV.A09;
                JY3 jy3 = abstractC37789HxV.A0A;
                JNL jnl = abstractC37789HxV.A0D;
                C40761JRg c40761JRg = abstractC37789HxV.A0B;
                ViewGroup viewGroup2 = jxu.A0e.A00;
                J8Q j8q2 = jxu.A0c;
                IZK izk = new IZK(viewGroup2, j8q2, c6hz);
                Context context2 = ((AbstractC41979JtA) izk).A04.getContext();
                izk.A00 = context2;
                izk.A03 = AbstractC22352AkD.A0J(context2, 114797);
                izk.A04 = ECF.A0U(context2, 131212);
                izk.A05 = AbstractC22352AkD.A0J(context2, 83179);
                izk.A02 = fbUserSession2;
                izk.A07 = c40760JRf;
                c40760JRf.A02.add(new KDJ(izk));
                izk.A08 = jy3;
                jy3.A04.add(new IZV(izk));
                izk.A0A = jnl;
                izk.A09 = c40761JRg;
                c40761JRg.A02.add(new JMW(izk));
                izk.A06 = j8q2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42016Jtr.A0L = izk;
                c41977Jt8.A0A.add(izk);
                IZN izn2 = c42016Jtr.A03;
                if (izn2 == null || c42016Jtr.A0D != C6HV.A0j) {
                    return;
                }
                jxu.A09.get();
                ViewGroup viewGroup3 = jxu.A0e.A00;
                J8Q j8q3 = jxu.A0c;
                JQB jqb = new JQB(izn2, jxu);
                C18P.A1I(viewGroup3, j8q3);
                IZ7 iz7 = new IZ7(viewGroup3, j8q3, null, null);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                iz7.A03 = interfaceC90164IoA08;
                iz7.A05 = false;
                iz7.A00 = new CountDownTimerC37144HjO(iz7, C18N.A0B(interfaceC90164IoA08, 36598511546274370L) * 1000, 0);
                iz7.A01 = jqb;
                iz7.A02 = j8q3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42016Jtr.A0M = iz7;
                c41977Jt8.A0A.add(iz7);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void A02(C42016Jtr c42016Jtr) {
        C42349K4c c42349K4c = c42016Jtr.A0A;
        ImmutableList immutableList = c42349K4c.A1D.A0B.A0I;
        C6HZ c6hz = C6HZ.A02;
        if (!immutableList.contains(c6hz) || C0DB.A01(c42349K4c.A1D.A0B.A0H)) {
            return;
        }
        JXU jxu = c42016Jtr.A07;
        C4MP c4mpA0t = AbstractC36435HSq.A0t(jxu.A0A);
        FbUserSession fbUserSession = jxu.A01;
        ViewGroup viewGroup = jxu.A0e.A00;
        J8Q j8q = jxu.A0c;
        AbstractC272018e.A0F(c4mpA0t);
        try {
            IZF izf = new IZF(viewGroup, j8q, c6hz, null, true);
            izf.A02 = fbUserSession;
            izf.A00 = viewGroup.getContext();
            izf.A03 = j8q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42016Jtr.A05 = izf;
            A05(c42016Jtr, izf);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A03(final C42016Jtr c42016Jtr) {
        C42349K4c c42349K4c = c42016Jtr.A0A;
        ImmutableList immutableList = c42349K4c.A1D.A0B.A0I;
        C6HZ c6hz = C6HZ.A04;
        if (immutableList.contains(c6hz)) {
            ImmutableList immutableList2 = c42349K4c.A1D.A0B.A0I;
            C6HZ c6hz2 = C6HZ.A02;
            if (immutableList2.contains(c6hz2)) {
                C41977Jt8 c41977Jt8 = c42016Jtr.A0C;
                JXU jxu = c42016Jtr.A07;
                InterfaceC44294KuF interfaceC44294KuF = new InterfaceC44294KuF() { // from class: X.KDH
                    @Override // p000X.InterfaceC44294KuF
                    public final void CJ9() {
                        C42016Jtr c42016Jtr2 = this.A00;
                        C41624Jkf.A01(c42016Jtr2.A0B, "media_picker_paging_shortcut");
                        c42016Jtr2.A0C.A08(C6HZ.A04, true);
                    }
                };
                C4MP c4mpA0W = AbstractC36436HSr.A0W(jxu.A0J);
                FbUserSession fbUserSession = jxu.A01;
                ViewGroup viewGroup = jxu.A0e.A00;
                J8Q j8q = jxu.A0c;
                JEJ jejA00 = JXU.A00(jxu);
                InterfaceC165107nL interfaceC165107nL = jxu.A0g;
                AbstractC272018e.A0F(c4mpA0W);
                try {
                    IZS izs = new IZS(viewGroup, j8q, c6hz2, jejA00);
                    C271918d c271918dA00 = C271918d.A00(575);
                    izs.A04 = C271818c.A00(114892);
                    izs.A01 = null;
                    izs.A03 = null;
                    izs.A02 = fbUserSession;
                    izs.A06 = interfaceC44294KuF;
                    HTL htl = (HTL) c271918dA00.get();
                    Context context = viewGroup.getContext();
                    C40635JMd c40635JMd = new C40635JMd(izs);
                    AbstractC272018e.A0F(htl);
                    try {
                        J4G j4g = new J4G();
                        j4g.A00 = context;
                        j4g.A01 = AbstractC22352AkD.A0J(context, 100939);
                        j4g.A02 = c40635JMd;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        izs.A05 = j4g;
                        Preconditions.checkNotNull(interfaceC165107nL);
                        izs.A07 = interfaceC165107nL;
                        A06(c41977Jt8, izs);
                        if (C6HW.A02(c42016Jtr.A0D)) {
                            return;
                        }
                        InterfaceC44294KuF interfaceC44294KuF2 = new InterfaceC44294KuF() { // from class: X.KDI
                            @Override // p000X.InterfaceC44294KuF
                            public final void CJ9() {
                                C42016Jtr c42016Jtr2 = this.A00;
                                C41624Jkf.A01(c42016Jtr2.A0B, "camera_paging_shortcut");
                                c42016Jtr2.A0C.A08(C6HZ.A02, true);
                            }
                        };
                        C4MP c4mpA0W2 = AbstractC36436HSr.A0W(jxu.A0N);
                        ViewGroup viewGroup2 = jxu.A0e.A00;
                        J8Q j8q2 = jxu.A0c;
                        JEJ jejA002 = JXU.A00(jxu);
                        AbstractC272018e.A0F(c4mpA0W2);
                        IZ1 iz1 = new IZ1(viewGroup2, j8q2, c6hz, jejA002);
                        iz1.A03 = interfaceC44294KuF2;
                        iz1.A02 = 85;
                        iz1.A01 = C01892.msgr_ic_composer_nav_camera;
                        iz1.A00 = 2132027166;
                        A06(c41977Jt8, iz1);
                    } finally {
                        AbstractC272018e.A0D();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void A04(C42016Jtr c42016Jtr) {
        C40645JMn c40645JMn = new C40645JMn(c42016Jtr);
        JXU jxu = c42016Jtr.A07;
        int iA03 = AbstractC22359AkK.A03(c42016Jtr.A0D);
        EnumC39769Iuc enumC39769Iuc = iA03 != 64 ? iA03 != 65 ? EnumC39769Iuc.A04 : EnumC39769Iuc.A03 : EnumC39769Iuc.A02;
        jxu.A0P.get();
        FbUserSession fbUserSession = jxu.A01;
        ViewGroup viewGroup = jxu.A0e.A00;
        J8Q j8q = jxu.A0c;
        IZB izb = new IZB(viewGroup, j8q, C6HZ.A02);
        izb.A00 = ((AbstractC41979JtA) izb).A04.getContext();
        izb.A01 = fbUserSession;
        izb.A03 = c40645JMn;
        izb.A02 = j8q;
        izb.A04 = enumC39769Iuc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c42016Jtr.A0N = izb;
        A05(c42016Jtr, izb);
    }

    public static void A05(C42016Jtr c42016Jtr, Object obj) {
        c42016Jtr.A0C.A0A.add(obj);
    }

    public static void A06(C41977Jt8 c41977Jt8, Object obj) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC272018e.A0D();
        c41977Jt8.A0A.add(obj);
    }

    /* JADX WARN: Finally extract failed */
    public void A07() {
        C62082rd c62082rdA00;
        this.A0K = this.A09.A00.A1f;
        if (this.A0O) {
            this.A0A.A0T();
            return;
        }
        C6HV c6hv = this.A0D;
        if (C6HW.A06(c6hv)) {
            if (!this.A0K || this.A0O) {
                return;
            }
            A04(this);
            this.A0O = true;
            return;
        }
        C40644JMm c40644JMm = new C40644JMm(this);
        for (C6HZ c6hz : C6HZ.values()) {
            if (c6hz.equals(C6HZ.A06)) {
                JXU jxu = this.A07;
                C4MP c4mpA0t = AbstractC36435HSq.A0t(jxu.A0V);
                ViewGroup viewGroup = jxu.A0e.A00;
                J8Q j8q = jxu.A0c;
                AbstractC272018e.A0F(c4mpA0t);
                try {
                    CanvasOverlayWritingPrompt canvasOverlayWritingPrompt = new CanvasOverlayWritingPrompt(viewGroup, j8q, c6hz);
                    canvasOverlayWritingPrompt.A04 = null;
                    canvasOverlayWritingPrompt.A01 = C271818c.A00(16434);
                    canvasOverlayWritingPrompt.A00 = C271818c.A00(49725);
                    canvasOverlayWritingPrompt.A02 = c40644JMm;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A08 = canvasOverlayWritingPrompt;
                    A05(this, canvasOverlayWritingPrompt);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        }
        if (this.A0J) {
            this.A01.get();
            if (C18N.A1V(C1DO.A0A, C1CO.A05(this.A00), 72341328168098580L)) {
                JXU jxu2 = this.A07;
                C4c c4c = this.A0E.A01;
                jxu2.A0Y.get();
                FbUserSession fbUserSession = jxu2.A01;
                Context context = jxu2.A00;
                ViewGroup viewGroup2 = jxu2.A0e.A00;
                J8Q j8q2 = jxu2.A0c;
                C42041JuR c42041JuR = jxu2.A0a;
                C24750yX.A0G(fbUserSession, 1);
                AbstractC22363AkO.A1V(context, viewGroup2, j8q2, c42041JuR, c4c);
                C4d c4d = new C4d(viewGroup2, j8q2, null, null);
                c4d.A01 = fbUserSession;
                c4d.A00 = context;
                c4d.A03 = c42041JuR;
                c4d.A04 = c4c;
                c4d.A02 = C273318u.A01(context, 66204);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A05(this, c4d);
            }
            if (this.A0K) {
                A00(this);
                A01(this);
                A02(this);
            }
            A03(this);
            if (AbstractC36435HSq.A0v(this.A01).A0C(c6hv) && !this.A0F.contains(EnumC84593wU.A0F)) {
                C40642JMk c40642JMk = new C40642JMk(this);
                JY3 jy3 = ((AbstractC37789HxV) this.A02.A03()).A0A;
                C42349K4c c42349K4c = this.A0A;
                C6HZ c6hzA0R = c42349K4c.A0R();
                C6HZ c6hz2 = C6HZ.A05;
                if (c6hzA0R == c6hz2) {
                    A05(this, this.A07.A01(c40642JMk, c6hz2, jy3));
                } else if (!c42349K4c.A1D.A0B.A0I.isEmpty()) {
                    C4GG it = c42349K4c.A1D.A0B.A0I.iterator();
                    while (it.hasNext()) {
                        A05(this, this.A07.A01(c40642JMk, (C6HZ) it.next(), jy3));
                    }
                }
                C41977Jt8 c41977Jt8 = this.A0C;
                JXU jxu3 = this.A07;
                C4MP c4mpA0t2 = AbstractC36435HSq.A0t(jxu3.A0E);
                FbUserSession fbUserSession2 = jxu3.A01;
                ViewGroup viewGroup3 = jxu3.A0e.A00;
                J8Q j8q3 = jxu3.A0c;
                C43961wV c43961wV = jxu3.A0f.A0Q.A0L.A0X;
                Preconditions.checkNotNull(c43961wV);
                AbstractC272018e.A0F(c4mpA0t2);
                C18P.A1I(viewGroup3, j8q3);
                IZH izh = new IZH(viewGroup3, j8q3, null, null);
                izh.A01 = C271918d.A00(83179);
                izh.A00 = fbUserSession2;
                izh.A04 = c43961wV;
                A06(c41977Jt8, izh);
                C40643JMl c40643JMl = new C40643JMl(this);
                for (C6HZ c6hz3 : C6HZ.values()) {
                    C41977Jt8 c41977Jt82 = this.A0C;
                    JXU jxu4 = this.A07;
                    C4MP c4mpA0W = AbstractC36436HSr.A0W(jxu4.A0F);
                    FbUserSession fbUserSession3 = jxu4.A01;
                    ViewGroup viewGroup4 = jxu4.A0e.A00;
                    J8Q j8q4 = jxu4.A0c;
                    JEJ jejA00 = JXU.A00(jxu4);
                    AbstractC272018e.A0F(c4mpA0W);
                    C38779IYz c38779IYz = new C38779IYz(viewGroup4, j8q4, c6hz3, jejA00);
                    c38779IYz.A00 = fbUserSession3;
                    c38779IYz.A01 = c40643JMl;
                    A06(c41977Jt82, c38779IYz);
                }
                for (C6HZ c6hz4 : C6HZ.values()) {
                    JXU jxu5 = this.A07;
                    C40641JMj c40641JMj = new C40641JMj(this);
                    C4MP c4mpA0W2 = AbstractC36436HSr.A0W(jxu5.A0T);
                    ViewGroup viewGroup5 = jxu5.A0e.A00;
                    J8Q j8q5 = jxu5.A0c;
                    FbUserSession fbUserSession4 = jxu5.A01;
                    AbstractC272018e.A0F(c4mpA0W2);
                    IZE ize = new IZE(viewGroup5, j8q5, c6hz4);
                    ize.A05 = C271918d.A00(100771);
                    ize.A03 = C271818c.A00(114795);
                    ize.A02 = AbstractC93744aC.A0F();
                    ize.A04 = C271918d.A00(83179);
                    ize.A00 = 0;
                    ize.A08 = false;
                    ize.A06 = c40641JMj;
                    ize.A01 = fbUserSession4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    A05(this, ize);
                }
                C40640JMi c40640JMi = new C40640JMi(this);
                JXU jxu6 = this.A07;
                C4MP c4mpA0t3 = AbstractC36435HSq.A0t(jxu6.A05);
                FbUserSession fbUserSession5 = jxu6.A01;
                ViewGroup viewGroup6 = jxu6.A0e.A00;
                J8Q j8q6 = jxu6.A0c;
                AbstractC272018e.A0F(c4mpA0t3);
                C18P.A1I(viewGroup6, j8q6);
                IZ0 iz0 = new IZ0(viewGroup6, j8q6, null, null);
                iz0.A01 = C271918d.A00(549);
                iz0.A00 = fbUserSession5;
                iz0.A02 = j8q6;
                iz0.A03 = c40640JMi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                A05(this, iz0);
            }
        }
        if (!C6HW.A03(this.A0D)) {
            for (C6HZ c6hz5 : C6HZ.values()) {
                C41977Jt8 c41977Jt83 = this.A0C;
                JXU jxu7 = this.A07;
                FbUserSession fbUserSession6 = this.A00;
                C4MP c4mpA0W3 = AbstractC36436HSr.A0W(jxu7.A0R);
                Context context2 = jxu7.A00;
                ViewGroup viewGroup7 = jxu7.A0e.A00;
                J8Q j8q7 = jxu7.A0c;
                KDA kda = jxu7.A0f;
                JEJ jejA002 = JXU.A00(jxu7);
                AbstractC272018e.A0F(c4mpA0W3);
                IZI izi = new IZI(viewGroup7, j8q7, c6hz5, jejA002, true);
                izi.A05 = C271918d.A00(66391);
                izi.A04 = AbstractC36437HSs.A0h();
                izi.A01 = context2;
                izi.A00 = context2;
                izi.A03 = ECF.A0U(context2, 131212);
                izi.A06 = kda;
                izi.A02 = fbUserSession6;
                A06(c41977Jt83, izi);
            }
        }
        if (!C6HW.A03(this.A0D)) {
            C40902JXf c40902JXf = new C40902JXf(this);
            for (C6HZ c6hz6 : C6HZ.values()) {
                JXU jxu8 = this.A07;
                String str = this.A0G;
                C4MP c4mpA0W4 = AbstractC36436HSr.A0W(jxu8.A0C);
                FbUserSession fbUserSession7 = jxu8.A01;
                J8Q j8q8 = jxu8.A0c;
                ViewGroup viewGroup8 = jxu8.A0e.A00;
                JEJ jejA003 = JXU.A00(jxu8);
                AbstractC272018e.A0F(c4mpA0W4);
                AbstractC93764aE.A0j(1, viewGroup8, j8q8, c6hz6);
                IZT izt = new IZT(viewGroup8, j8q8, c6hz6, jejA003);
                ((IZA) izt).A00 = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                izt.A01 = fbUserSession7;
                izt.A00 = viewGroup8.getContext();
                izt.A02 = jxu8;
                izt.A03 = c40902JXf;
                izt.A04 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                A05(this, izt);
            }
        }
        C41975Jt3 c41975Jt3 = this.A09;
        c41975Jt3.getClass();
        C40638JMg c40638JMg = new C40638JMg(c41975Jt3);
        for (C6HZ c6hz7 : C6HZ.values()) {
            C41977Jt8 c41977Jt84 = this.A0C;
            JXU jxu9 = this.A07;
            C4MP c4mpA0W5 = AbstractC36436HSr.A0W(jxu9.A0B);
            FbUserSession fbUserSession8 = jxu9.A01;
            Context context3 = jxu9.A00;
            ViewGroup viewGroup9 = jxu9.A0e.A00;
            J8Q j8q9 = jxu9.A0c;
            JEJ jejA004 = JXU.A00(jxu9);
            Boolean boolValueOf = Boolean.valueOf(jxu9.A0b.A0L);
            AbstractC272018e.A0F(c4mpA0W5);
            IZG izg = new IZG(viewGroup9, j8q9, c6hz7, jejA004);
            izg.A04 = AbstractC36436HSr.A0a();
            boolean z = true;
            izg.A07 = true;
            izg.A08 = false;
            izg.A02 = fbUserSession8;
            izg.A03 = AbstractC36437HSs.A0i(context3);
            izg.A05 = j8q9;
            izg.A06 = c40638JMg;
            if (!boolValueOf.booleanValue() && !C6HW.A02(((AbstractC41979JtA) izg).A05.A01.A0A)) {
                z = false;
            }
            izg.A08 = z;
            A06(c41977Jt84, izg);
        }
        JVR jvr = new JVR(this);
        C41910JrZ c41910JrZ = this.A02;
        C6HZ c6hz8 = C6HZ.A02;
        JY3 jy32 = ((AbstractC37789HxV) c41910JrZ.A03()).A0A;
        KDA kda2 = this.A0A.A1L;
        for (C6HZ c6hz9 : C6HZ.values()) {
            JXU jxu10 = this.A07;
            ImmutableSet immutableSet = this.A0F;
            C4MP c4mpA0t4 = AbstractC36435HSq.A0t(jxu10.A0G);
            FbUserSession fbUserSession9 = jxu10.A01;
            Context context4 = jxu10.A00;
            J8Q j8q10 = jxu10.A0c;
            ViewGroup viewGroup10 = jxu10.A0e.A00;
            AbstractC272018e.A0F(c4mpA0t4);
            AbstractC93764aE.A0j(1, viewGroup10, j8q10, c6hz9);
            IZU izu = new IZU(viewGroup10, j8q10, c6hz9, null);
            ((IZA) izu).A00 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            izu.A06 = C271818c.A00(98437);
            izu.A05 = AbstractC36437HSs.A0h();
            izu.A02 = C271818c.A00(69506);
            izu.A07 = C271818c.A00(69337);
            izu.A03 = C271818c.A00(147867);
            izu.A01 = fbUserSession9;
            izu.A00 = context4;
            izu.A04 = AbstractC22352AkD.A0J(context4, 100180);
            izu.A08 = jxu10;
            izu.A0D = jy32;
            izu.A0C = kda2;
            izu.A0B = jvr;
            izu.A0E = immutableSet;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            A05(this, izu);
            this.A0H.put(c6hz9, izu);
        }
        this.A06 = (IZU) this.A0H.get(C6HZ.A06);
        if (C6HW.A03(this.A0D)) {
            C40637JMf c40637JMf = new C40637JMf(this);
            for (C6HZ c6hz10 : C6HZ.values()) {
                C41977Jt8 c41977Jt85 = this.A0C;
                JXU jxu11 = this.A07;
                C4MP c4mpA0W6 = AbstractC36436HSr.A0W(jxu11.A0K);
                FbUserSession fbUserSession10 = jxu11.A01;
                Context context5 = jxu11.A00;
                ViewGroup viewGroup11 = jxu11.A0e.A00;
                J8Q j8q11 = jxu11.A0c;
                JEJ jejA005 = JXU.A00(jxu11);
                KDA kda3 = jxu11.A0f;
                AbstractC272018e.A0F(c4mpA0W6);
                IZR izr = new IZR(viewGroup11, j8q11, c6hz10, jejA005);
                izr.A08 = AbstractC36436HSr.A0a();
                izr.A04 = C271918d.A00(114868);
                izr.A07 = AbstractC36437HSs.A0h();
                izr.A02 = null;
                izr.A03 = fbUserSession10;
                izr.A01 = context5;
                izr.A00 = context5;
                izr.A06 = AbstractC22352AkD.A0J(context5, 66204);
                izr.A05 = ECF.A0U(context5, 131212);
                izr.A09 = c40637JMf;
                izr.A0A = kda3;
                A06(c41977Jt85, izr);
            }
        }
        JXU jxu12 = this.A07;
        jxu12.A03.get();
        FbUserSession fbUserSession11 = jxu12.A01;
        Context context6 = jxu12.A00;
        ViewGroup viewGroup12 = jxu12.A0e.A00;
        J8Q j8q12 = jxu12.A0c;
        C18Q.A0J(1, fbUserSession11, context6, viewGroup12, j8q12);
        IZ2 iz2 = new IZ2(viewGroup12, j8q12, null, null);
        iz2.A00 = fbUserSession11;
        iz2.A03 = j8q12;
        iz2.A01 = C273318u.A01(context6, 66204);
        iz2.A02 = C273318u.A00(163927);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05(this, iz2);
        C41977Jt8 c41977Jt86 = this.A0C;
        JXU jxu13 = this.A07;
        C6HV c6hv2 = this.A0D;
        ViewGroup viewGroup13 = jxu13.A0e.A00;
        J8Q j8q13 = jxu13.A0c;
        JEJ jejA006 = JXU.A00(jxu13);
        AbstractC165637oT.A11(1, viewGroup13, j8q13, c6hv2);
        IYx iYx = new IYx(viewGroup13, j8q13, c6hz8, jejA006);
        iYx.A00 = c6hv2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c41977Jt86.A0A.add(iYx);
        FbUserSession fbUserSession12 = this.A00;
        J7G j7g = (J7G) C1C7.A04(fbUserSession12, 101167);
        C6HV c6hv3 = this.A0D;
        if (j7g.A00(fbUserSession12, c6hv3)) {
            C41977Jt8 c41977Jt87 = this.A0C;
            JXU jxu14 = this.A07;
            Runnable runnable = new Runnable() { // from class: X.KRi
                public static final String __redex_internal_original_name = "MontageComposerCanvasOverlayController$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    C42349K4c.A0L(this.A00.A09.A00, true);
                }
            };
            ViewGroup viewGroup14 = jxu14.A0e.A00;
            J8Q j8q14 = jxu14.A0c;
            Context context7 = jxu14.A00;
            FbUserSession fbUserSession13 = jxu14.A01;
            C43228KbF c43228KbF = new C43228KbF(runnable, 0);
            C18Q.A0J(1, viewGroup14, j8q14, context7, fbUserSession13);
            C24750yX.A0G(c6hv3, 5);
            IZ4 iz4 = new IZ4(viewGroup14, j8q14, null, null);
            iz4.A00 = fbUserSession13;
            iz4.A03 = c6hv3;
            iz4.A04 = c43228KbF;
            iz4.A01 = AbstractC29061Hl.A02(fbUserSession13, 101167);
            iz4.A02 = C273318u.A01(context7, 66204);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c41977Jt87.A0A.add(iz4);
        }
        this.A0O = true;
        this.A0A.A0T();
        C41977Jt8 c41977Jt88 = this.A0C;
        int iA0I = c41977Jt88.A09.A0I();
        C41977Jt8.A02(c41977Jt88, iA0I);
        C37443Hqk c37443Hqk = c41977Jt88.A06;
        if (c37443Hqk == null || (c62082rdA00 = C37443Hqk.A00(c37443Hqk, iA0I)) == null) {
            return;
        }
        C41977Jt8.A01(c62082rdA00, c41977Jt88);
    }
}
