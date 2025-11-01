package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kp5 */
/* loaded from: classes8.dex */
public final class C44010Kp5 extends C0RQ implements Function2 {
    public final /* synthetic */ Function0 $accountRowOnClick;
    public final /* synthetic */ C41968Jsf $actionHelper;
    public final /* synthetic */ Drawable $appIcon;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C41870Jqq $eventLogger;
    public final /* synthetic */ C42644KFn $firstDrawReporter;
    public final /* synthetic */ C2JG $hasLoginStarted;
    public final /* synthetic */ boolean $isSingleProfile;
    public final /* synthetic */ C2JG $isUserInputEnabled;
    public final /* synthetic */ boolean $layeredDesign;
    public final /* synthetic */ String $offlineExperimentGroup;
    public final /* synthetic */ Function0 $onLoginFailure;
    public final /* synthetic */ Function0 $onLoginFinished;
    public final /* synthetic */ Function0 $onLoginStarted;
    public final /* synthetic */ AbstractC40091J0f $sectionContentStyle;
    public final /* synthetic */ List $userAccounts;
    public final /* synthetic */ IK9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44010Kp5(Context context, Drawable drawable, C2JG c2jg, C2JG c2jg2, C42644KFn c42644KFn, AbstractC40091J0f abstractC40091J0f, IK9 ik9, C41870Jqq c41870Jqq, C41968Jsf c41968Jsf, String str, List list, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, boolean z2) {
        super(2);
        this.$layeredDesign = z;
        this.this$0 = ik9;
        this.$userAccounts = list;
        this.$isSingleProfile = z2;
        this.$eventLogger = c41870Jqq;
        this.$actionHelper = c41968Jsf;
        this.$context = context;
        this.$offlineExperimentGroup = str;
        this.$firstDrawReporter = c42644KFn;
        this.$isUserInputEnabled = c2jg;
        this.$onLoginStarted = function0;
        this.$onLoginFinished = function02;
        this.$hasLoginStarted = c2jg2;
        this.$appIcon = drawable;
        this.$sectionContentStyle = abstractC40091J0f;
        this.$accountRowOnClick = function03;
        this.$onLoginFailure = function04;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f5  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.29X, X.2H6, java.lang.Object, java.lang.String] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Integer num;
        C29X c29xA00;
        C29X c29xA0T;
        C61682qx c61682qxA0s;
        Integer num2;
        C08R c08r;
        IQF iqf;
        C81583qW c81583qW = (C81583qW) obj;
        J6K j6k = (J6K) C2J4.A00(c81583qW, new C43370KeI(c81583qW, this.$userAccounts, ((C49502Gb) obj2).A00, this.$layeredDesign), AbstractC22352AkD.A1b(c81583qW));
        int i = this.$layeredDesign ? 2132035064 : 2132024862;
        int size = this.$userAccounts.size();
        C29Y c29y = C29X.A02;
        Integer num3 = C0RG.A08;
        C29X c29xA0V = AbstractC165637oT.A0V(num3, "aymh_secondary_btn", 2);
        if (size != 1) {
            C24750yX.A0K(j6k, "null cannot be cast to non-null type com.meta.foa.fallbacklogin.AymhMultipleProfileLayoutSpecs");
            C39410Ioa c39410Ioa = (C39410Ioa) j6k;
            if (size > c39410Ioa.A01) {
                long j = c39410Ioa.A04;
                long j2 = c39410Ioa.A02;
                num = C0RG.A1O;
                c29xA0T = AbstractC165637oT.A0K(c29xA0V, AbstractC165607oQ.A0s(num, 0, j), 0, j2);
                c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0u, 0, c39410Ioa.A03);
            } else {
                long jA0G = AbstractC165627oS.A0G();
                num = C0RG.A1O;
                c29xA00 = C61682qx.A00(c29xA0V, num, 0, jA0G);
                if (size > 1) {
                    C24750yX.A0K(j6k, "null cannot be cast to non-null type com.meta.foa.fallbacklogin.AymhMultipleProfileLayoutSpecs");
                    long jA04 = AbstractC22352AkD.A04(((C39410Ioa) j6k).A00 * (-1.0f));
                    long jA08 = AbstractC22358AkJ.A08();
                    c29xA0T = AbstractC22360AkL.A0T(c29xA00, 0, jA04);
                    c61682qxA0s = AbstractC165607oQ.A0s(num, 0, jA08);
                }
            }
            c29xA00 = AbstractC165607oQ.A0d(c29xA0T, c61682qxA0s);
        }
        C28u c28u = C28u.STRETCH;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        boolean z = this.$isSingleProfile;
        C41870Jqq c41870Jqq = this.$eventLogger;
        C41968Jsf c41968Jsf = this.$actionHelper;
        Context context = this.$context;
        boolean z2 = this.$layeredDesign;
        String str = this.$offlineExperimentGroup;
        C41681s6 c41681s6AgU = c81583qW.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        if (z) {
            Integer num4 = j6k.A07;
            num2 = C0RG.A00;
            Integer num5 = num4 == num2 ? C0RG.A01 : num2;
            C43391Ked c43391Ked = new C43391Ked(c41870Jqq, context, c41968Jsf, str, 2, z2);
            c08r = 0;
            C41835JqF c41835JqF = C41835JqF.A00;
            C18O.A1L(num5, 2, num2);
            C24750yX.A0G(c41835JqF, 5);
            IN4 in4 = new IN4();
            in4.A01 = strA08;
            in4.A03 = num5;
            in4.A02 = num2;
            in4.A04 = c43391Ked;
            in4.A00 = c41835JqF;
            in4.A05 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iqf = in4;
        } else {
            Integer num6 = j6k.A07;
            Integer num7 = C0RG.A01;
            num2 = C0RG.A00;
            C43391Ked c43391Ked2 = new C43391Ked(c41870Jqq, context, c41968Jsf, str, 3, z2);
            c08r = 0;
            iqf = new IQF(EnumC40080Izu.FILLED, null, C39390IoG.A00, strA08, num6, num7, num2, c43391Ked2, true);
        }
        c2h4A0V.A00(iqf);
        C26T c26tA0L = C2H5.A0L(c41681s6AgU, c2h4A0V, c29xA00, c28u, enumC49622Gn);
        Integer num8 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(null, num8, 1.0f, 1);
        C42644KFn c42644KFn = this.$firstDrawReporter;
        C41968Jsf c41968Jsf2 = this.$actionHelper;
        Context context2 = this.$context;
        List<JA9> list = this.$userAccounts;
        IK9 ik9 = this.this$0;
        C2JG c2jg = this.$isUserInputEnabled;
        boolean z3 = this.$isSingleProfile;
        boolean z4 = this.$layeredDesign;
        Function0 function0 = this.$onLoginStarted;
        Function0 function02 = this.$onLoginFinished;
        C2JG c2jg2 = this.$hasLoginStarted;
        Drawable drawable = this.$appIcon;
        AbstractC40091J0f abstractC40091J0f = this.$sectionContentStyle;
        Function0 function03 = this.$accountRowOnClick;
        Function0 function04 = this.$onLoginFailure;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        EnumC40077Izr enumC40077Izr = EnumC40077Izr.A0P;
        EnumC40080Izu enumC40080Izu = EnumC40080Izu.FILLED;
        String strA082 = AbstractC480029j.A08(c2h4A0V3, 2132032924);
        C22687Apn c22687Apn = new C22687Apn(37, context2, ik9, c41968Jsf2, list);
        C24750yX.A0G(num2, 3);
        C40230J5t c40230J5t = new C40230J5t();
        c40230J5t.A00 = enumC40077Izr;
        c40230J5t.A01 = enumC40080Izu;
        c40230J5t.A02 = num2;
        c40230J5t.A05 = true;
        c40230J5t.A03 = strA082;
        c40230J5t.A04 = c22687Apn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA07 = C24750yX.A07(c40230J5t);
        C38411IKi c38411IKi = new C38411IKi();
        c38411IKi.A00 = num2;
        c38411IKi.A01 = listA07;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1G(c38411IKi, c41681s6, c2h4A0V3, c2h4A0V2);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
        long j3 = j6k.A04;
        long jA042 = j6k.A03;
        long jA043 = AbstractC165617oR.A04();
        if (jA042 == jA043) {
            jA042 = AbstractC22352AkD.A04(AbstractC41928Jrt.A00(j6k.A05, C0RG.A0t));
        }
        Integer num9 = C0RG.A06;
        C29X c29xA003 = C61682qx.A00(null, num9, 0, j3);
        Integer num10 = C0RG.A03;
        C29X c29xA004 = AbstractC41085Jbu.A00(AbstractC22361AkM.A0M(c29xA003, AbstractC165607oQ.A0s(num10, 0, jA042), num8, 1.0f, 1), c42644KFn);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA005 = C61672qw.A00(null, num8, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        if (!z4) {
            z4 = false;
            C29X c29xA006 = C61672qw.A00(C61682qx.A00(C61682qx.A00(null, num, 0, j6k.A02), num10, 0, j6k.A00), num8, 20.0f, 0);
            C41681s6 c41681s63 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
            long j4 = j6k.A01;
            AbstractC22358AkJ.A1C(new C25269BtP(drawable, scaleType, C61682qx.A00(AbstractC36438HSt.A0i(c08r, 0, j4), C0RG.A0u, 0, j4)), c41681s63, c2h4A0V6, c2h4A0V5, c29xA006);
        }
        if (z3) {
            C39411Iob c39411Iob = (C39411Iob) j6k;
            JA9 ja9 = (JA9) list.get(0);
            C24750yX.A0G(ja9, 1);
            C24750yX.A0G(c39411Iob, 2);
            C18O.A1M(function0, 3, function02);
            IMK imk = new IMK();
            imk.A01 = ja9;
            imk.A00 = c39411Iob;
            imk.A03 = function0;
            imk.A02 = function02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V5.A00(imk);
            boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
            boolean zA1Y2 = AbstractC165627oS.A1Y(c2jg2);
            INM inm = new INM();
            inm.A01 = ja9;
            inm.A00 = c39411Iob;
            inm.A06 = zA1Y;
            inm.A04 = zA1Y2;
            inm.A05 = z4;
            inm.A03 = function0;
            inm.A02 = function02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V5.A00(inm);
            c2h4A0V5.A00(c26tA0L);
        } else {
            C39410Ioa c39410Ioa2 = (C39410Ioa) j6k;
            C29X c29xA01 = C61692qy.A01(AbstractC22361AkM.A0O(AbstractC22362AkN.A0Q(c08r, c39410Ioa2.A00, 0), num8, 1), num3, "aymh_account_list", 2);
            C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V5, c08r, AbstractC36437HSs.A0n(-12.0d), c08r, c08r);
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s64 = c2h4A0V5.A00;
            AnonymousClass050 anonymousClass050 = c41681s64.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z5 = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s64);
            for (JA9 ja92 : list) {
                if (z4) {
                    String str2 = ja92.A02;
                    C29X c29xA0L = AbstractC165637oT.A0L(c08r, AbstractC165607oQ.A0s(num9, 0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0B());
                    C41681s6 c41681s65 = anonymousClass655A0Y.A00;
                    AnonymousClass655.A00(AbstractC165617oR.A0J(new IP6(ja92, c39410Ioa2.A05, function03, function04), c41681s65, AbstractC165627oS.A0V(c41681s65), c29xA0L), anonymousClass655A0Y, str2, false);
                } else {
                    z4 = false;
                    AbstractC41125Jca.A01(anonymousClass655A0Y, abstractC40091J0f, new C22428AlS(35, function03, c39410Ioa2, function04, ja92));
                }
            }
            z3 = false;
            if (list.size() <= c39410Ioa2.A01) {
                AnonymousClass655.A00(c26tA0L, anonymousClass655A0Y, c08r, false);
            }
            c2h4A0V5.A00(new C120995n2(c4fk, c23198AyqA00, c08r, c08r, c08r, c29xA01, c08r, AnonymousClass657.A05(c41681s64, c77983jn, AbstractC165617oR.A02(c2h4A0V5, jA043), z5), anonymousClass655A0Y.A01, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, c08r, true, true, true, true, true, false, false));
        }
        c2h4A0V4.A00(C2H5.A0L(c41681s62, c2h4A0V5, c29xA005, c28u, enumC49622Gn2));
        if (list.size() > 1 && list.size() > ((C39410Ioa) j6k).A01) {
            c2h4A0V4.A00(c26tA0L);
        }
        boolean zA1Y3 = AbstractC165627oS.A1Y(c2jg);
        String str3 = z3 ? "SINGLE_PROFILE_AYMH_SCREEN" : "MULTI_PROFILE_AYMH_SCREEN";
        JR2 jr2 = j6k.A06;
        IPS ips = new IPS();
        ips.A04 = zA1Y3;
        ips.A01 = str3;
        ips.A00 = jr2;
        ips.A03 = true;
        ips.A02 = c08r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V4.A00(ips);
        Integer num11 = num2;
        if (z4) {
            num11 = num8;
        }
        C29X c29xA0O = AbstractC165637oT.A0O(c08r, num3, 12.0d, 0);
        C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s62);
        C24750yX.A0G(num11, 1);
        C38434ILf c38434ILf = new C38434ILf();
        c38434ILf.A00 = num11;
        c38434ILf.A01 = num2;
        c38434ILf.A02 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1B(c38434ILf, c41681s62, c2h4A0V7, c2h4A0V4, c29xA0O);
        return AbstractC165607oQ.A0Y(C2H5.A0L(c41681s6, c2h4A0V4, c29xA004, c28u, enumC49622Gn2), c41681s6AgU, c2h4A0V2, c29xA002);
    }
}
