package p000X;

import com.facebook.litho.ComponentsSystrace;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KGN implements C4FA {
    public static final Function2 A0K = C44026KpO.A00;
    public int A00;
    public C23930BRh A01;
    public BTS A02;
    public C1075453g A03;
    public InterfaceC44258Ktf A04;
    public AnonymousClass476 A05;
    public C873844v A06;
    public IEx A07;
    public C27557CxW A08;
    public C37521HsG A09;
    public JXF A0A;
    public C37560Hst A0B;
    public List A0C;
    public Function0 A0D;
    public Function0 A0E;
    public Function2 A0F;
    public Function2 A0G;
    public Function2 A0H;
    public Function2 A0I;
    public C08R A0J;

    public static final void A00(C2HH c2hh, Function0 function0, Object[] objArr) {
        Object obj = c2hh.A01;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.LithoExtraContextForLayoutScope");
        C2HG c2hg = (C2HG) obj;
        C2JJ c2jj = new C2JJ(AbstractC10760Rg.A0e(c2hg.A01.A0O(), ":layout", ':', AbstractC22359AkK.A05(c2hg.A00)), function0, objArr);
        List listA0t = c2hg.A00;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            c2hg.A00 = listA0t;
        }
        listA0t.add(c2jj);
    }

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019b A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:33:0x014b, B:35:0x0153, B:36:0x0156, B:39:0x0193, B:41:0x019b, B:42:0x019e, B:43:0x01a4, B:45:0x01aa, B:47:0x01b0), top: B:61:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    @Override // p000X.C4FA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA04;
        List list;
        JU9 ju9;
        long jA02;
        C27557CxW c27557CxW;
        InterfaceC44513Kxv interfaceC44513KxvAMF;
        int iMax;
        J8E j8e;
        C24750yX.A0G(c2hh, 0);
        J52 j52 = (J52) c2hh.A02;
        Object obj = c2hh.A01;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.LithoExtraContextForLayoutScope");
        C41681s6 c41681s6 = ((C2HG) obj).A01;
        C23930BRh c23930BRh = this.A01;
        int i = c23930BRh.A02;
        int i2 = c23930BRh.A05;
        int iA03 = C49502Gb.A03(j);
        int iA01 = C49502Gb.A01(j);
        int iA02 = C49502Gb.A02(j);
        int iA00 = C49502Gb.A00(j);
        if (!C49502Gb.A08(j)) {
            if (C49502Gb.A06(j)) {
            }
            if (C49502Gb.A07(j)) {
                if (C49502Gb.A05(j)) {
                }
                jA04 = AbstractC49512Gc.A04(iA03, iA01, iA02, iA00);
                if (j52 == null || this.A0A.A07 != this.A0C) {
                    list = (List) this.A02.A00;
                    if (list == null) {
                        list = this.A0A.A08;
                    }
                } else {
                    list = j52.A03;
                }
                if (j52 != null && j52.A03 == list && j52.A02 == jA04) {
                    jA02 = j52.A01;
                    if (jA02 == C2HK.A01 || j52.A00 != this.A00) {
                    }
                } else {
                    AnonymousClass476 anonymousClass476 = this.A05;
                    JXF jxf = this.A0A;
                    long j2 = jxf.A04;
                    IEx iEx = this.A07;
                    ju9 = new JU9(anonymousClass476, iEx.A07, list, jxf.A01, jA04, j2, AbstractC93754aD.A1R(iEx.A03), iEx.A0A);
                    jA02 = AbstractC41815Jo8.A02(ju9);
                    c27557CxW = this.A08;
                    if (c27557CxW.A00 == -1 && (j8e = (J8E) AbstractC12100Xa.A0V(list)) != null) {
                        long jA00 = AbstractC41815Jo8.A00(j8e, AbstractC41815Jo8.A01(j8e, ju9, jA02));
                        if (c27557CxW.A00 == -1) {
                            try {
                                if (ComponentsSystrace.A00.Bc3()) {
                                    ComponentsSystrace.A01("estimateItemsInViewPort");
                                }
                                c27557CxW.A00 = Math.max(c27557CxW.A06.A9O(C2HK.A00(jA00), (int) (jA00 & KeyPairVersion.UINT32MAX), C2HK.A00(jA02), (int) (jA02 & KeyPairVersion.UINT32MAX)), 1);
                                C18P.A0u();
                            } finally {
                                C18P.A0u();
                            }
                        }
                    }
                    C24750yX.A0G(list, 1);
                    AnonymousClass476 anonymousClass4762 = ju9.A03;
                    long j3 = ju9.A01;
                    interfaceC44513KxvAMF = anonymousClass4762.AMF(C49502Gb.A01(j3), C49502Gb.A00(j3));
                    if (ComponentsSystrace.A00.Bc3()) {
                        ComponentsSystrace.A01("prepareItemsInViewport");
                    }
                    for (iMax = Math.max(0, ju9.A00); interfaceC44513KxvAMF.DLN() && iMax < list.size(); iMax++) {
                        J8E j8e2 = (J8E) list.get(iMax);
                        long jA002 = AbstractC41815Jo8.A00(j8e2, AbstractC41815Jo8.A01(j8e2, ju9, jA02));
                        interfaceC44513KxvAMF.A4w(j8e2.A01, C2HK.A00(jA002), AbstractC36437HSs.A07(jA002));
                    }
                }
                C37521HsG c37521HsG = this.A09;
                A00(c2hh, new C36442HSy(this, 39), new Object[]{c37521HsG});
                A00(c2hh, new C36442HSy(this, 41), new Object[]{this.A05, c37521HsG});
                A00(c2hh, new C36442HSy(this, 42), new Object[]{c37521HsG, this.A0B, this.A08});
                long j4 = jA02;
                A00(c2hh, new C43755Kkd(this, jA04, j4), new Object[]{AnonymousClass001.A0S()});
                int i3 = this.A00;
                A00(c2hh, new C36442HSy(this, 43), AnonymousClass001.A1a(c37521HsG, i3));
                C24750yX.A0G(list, 4);
                J52 j522 = new J52();
                j522.A00 = i3;
                j522.A02 = jA04;
                j522.A01 = jA02;
                j522.A03 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A00(c2hh, new C43388Kea(0, jA04, j4, this, c41681s6, j522), new Object[]{this.A02});
                return new C2HS(C2HK.A00(jA02), AbstractC36437HSs.A07(jA02), j522);
            }
            iA02 = Math.max(iA02 - i2, 0);
            iA00 = Math.max(iA00 - i2, 0);
            jA04 = AbstractC49512Gc.A04(iA03, iA01, iA02, iA00);
            if (j52 == null) {
                list = (List) this.A02.A00;
                if (list == null) {
                }
            }
            if (j52 != null) {
                AnonymousClass476 anonymousClass4763 = this.A05;
                JXF jxf2 = this.A0A;
                long j22 = jxf2.A04;
                IEx iEx2 = this.A07;
                ju9 = new JU9(anonymousClass4763, iEx2.A07, list, jxf2.A01, jA04, j22, AbstractC93754aD.A1R(iEx2.A03), iEx2.A0A);
                jA02 = AbstractC41815Jo8.A02(ju9);
                c27557CxW = this.A08;
                if (c27557CxW.A00 == -1) {
                    long jA003 = AbstractC41815Jo8.A00(j8e, AbstractC41815Jo8.A01(j8e, ju9, jA02));
                    if (c27557CxW.A00 == -1) {
                    }
                }
                C24750yX.A0G(list, 1);
                AnonymousClass476 anonymousClass47622 = ju9.A03;
                long j32 = ju9.A01;
                interfaceC44513KxvAMF = anonymousClass47622.AMF(C49502Gb.A01(j32), C49502Gb.A00(j32));
                if (ComponentsSystrace.A00.Bc3()) {
                }
                while (interfaceC44513KxvAMF.DLN()) {
                    J8E j8e22 = (J8E) list.get(iMax);
                    long jA0022 = AbstractC41815Jo8.A00(j8e22, AbstractC41815Jo8.A01(j8e22, ju9, jA02));
                    interfaceC44513KxvAMF.A4w(j8e22.A01, C2HK.A00(jA0022), AbstractC36437HSs.A07(jA0022));
                }
            }
            C37521HsG c37521HsG2 = this.A09;
            A00(c2hh, new C36442HSy(this, 39), new Object[]{c37521HsG2});
            A00(c2hh, new C36442HSy(this, 41), new Object[]{this.A05, c37521HsG2});
            A00(c2hh, new C36442HSy(this, 42), new Object[]{c37521HsG2, this.A0B, this.A08});
            long j42 = jA02;
            A00(c2hh, new C43755Kkd(this, jA04, j42), new Object[]{AnonymousClass001.A0S()});
            int i32 = this.A00;
            A00(c2hh, new C36442HSy(this, 43), AnonymousClass001.A1a(c37521HsG2, i32));
            C24750yX.A0G(list, 4);
            J52 j5222 = new J52();
            j5222.A00 = i32;
            j5222.A02 = jA04;
            j5222.A01 = jA02;
            j5222.A03 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00(c2hh, new C43388Kea(0, jA04, j42, this, c41681s6, j5222), new Object[]{this.A02});
            return new C2HS(C2HK.A00(jA02), AbstractC36437HSs.A07(jA02), j5222);
        }
        iA03 = Math.max(iA03 - i, 0);
        iA01 = Math.max(iA01 - i, 0);
        if (C49502Gb.A07(j)) {
        }
        iA00 = Math.max(iA00 - i2, 0);
        jA04 = AbstractC49512Gc.A04(iA03, iA01, iA02, iA00);
        if (j52 == null) {
        }
        if (j52 != null) {
        }
        C37521HsG c37521HsG22 = this.A09;
        A00(c2hh, new C36442HSy(this, 39), new Object[]{c37521HsG22});
        A00(c2hh, new C36442HSy(this, 41), new Object[]{this.A05, c37521HsG22});
        A00(c2hh, new C36442HSy(this, 42), new Object[]{c37521HsG22, this.A0B, this.A08});
        long j422 = jA02;
        A00(c2hh, new C43755Kkd(this, jA04, j422), new Object[]{AnonymousClass001.A0S()});
        int i322 = this.A00;
        A00(c2hh, new C36442HSy(this, 43), AnonymousClass001.A1a(c37521HsG22, i322));
        C24750yX.A0G(list, 4);
        J52 j52222 = new J52();
        j52222.A00 = i322;
        j52222.A02 = jA04;
        j52222.A01 = jA02;
        j52222.A03 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00(c2hh, new C43388Kea(0, jA04, j422, this, c41681s6, j52222), new Object[]{this.A02});
        return new C2HS(C2HK.A00(jA02), AbstractC36437HSs.A07(jA02), j52222);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
