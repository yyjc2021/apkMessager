package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kp4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44009Kp4 extends C0RQ implements Function2 {
    public final /* synthetic */ long $cameraRollHScrollContainerHeight;
    public final /* synthetic */ long $cornerRadius;
    public final /* synthetic */ int $firstVScrollIndex;
    public final /* synthetic */ C4CK $hScrollItemDecoration;
    public final /* synthetic */ float $hScrollItemSize;
    public final /* synthetic */ C29X $hScrollItemStyle;
    public final /* synthetic */ Drawable $hScrollSuggestionBackground;
    public final /* synthetic */ C03G $moreContentHeader;
    public final /* synthetic */ Function0 $onCameraPermissionsItemClick;
    public final /* synthetic */ long $sectionHeaderBottomMargin;
    public final /* synthetic */ long $sectionHeaderTopMargin;
    public final /* synthetic */ long $textHScrollContainerHeight;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ float $vScrollItemSize;
    public final /* synthetic */ Drawable $vScrollSuggestionBackground;
    public final /* synthetic */ C38524IOr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44009Kp4(Drawable drawable, Drawable drawable2, C4CK c4ck, C479229a c479229a, C29X c29x, C38524IOr c38524IOr, Function0 function0, C03G c03g, float f, float f2, int i, long j, long j2, long j3, long j4, long j5) {
        super(2);
        this.$firstVScrollIndex = i;
        this.$moreContentHeader = c03g;
        this.$vScrollItemSize = f;
        this.this$0 = c38524IOr;
        this.$this_render = c479229a;
        this.$cornerRadius = j;
        this.$vScrollSuggestionBackground = drawable;
        this.$onCameraPermissionsItemClick = function0;
        this.$sectionHeaderTopMargin = j2;
        this.$sectionHeaderBottomMargin = j3;
        this.$textHScrollContainerHeight = j4;
        this.$cameraRollHScrollContainerHeight = j5;
        this.$hScrollItemSize = f2;
        this.$hScrollItemDecoration = c4ck;
        this.$hScrollItemStyle = c29x;
        this.$hScrollSuggestionBackground = drawable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e8  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C29X c29xA0U;
        C120995n2 c120995n2;
        C120955my c120955my = (C120955my) obj;
        C0BU c0bu = (C0BU) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c120955my, c0bu);
        AbstractC40180J3u abstractC40180J3u = (AbstractC40180J3u) c0bu.A01;
        if (!(abstractC40180J3u instanceof C39478Iph)) {
            if (!(abstractC40180J3u instanceof C39477Ipg)) {
                throw C18N.A16();
            }
            int i = (abstractC40180J3u.A00 - this.$firstVScrollIndex) % 2;
            C41774JnK c41774JnK = ((C39477Ipg) abstractC40180J3u).A00;
            String str = (String) this.$moreContentHeader.element;
            int i2 = c0bu.A00;
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC165617oR.A07((int) this.$vScrollItemSize));
            Integer num = C0RG.A0Y;
            C29X c29xA002 = C61672qw.A00(c29xA00, num, 1.0f, zA0Q ? 1 : 0);
            if (this.$firstVScrollIndex < 0) {
                c29xA0U = null;
            } else if (i == 0) {
                c29xA0U = AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0F());
            } else {
                long jA0F = AbstractC165627oS.A0F();
                c29xA0U = i == zA0Q ? AbstractC22362AkN.A0U(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA0F), 0, AbstractC165617oR.A06()) : AbstractC22360AkL.A0T(null, 0, jA0F);
            }
            return C38524IOr.A05(this.$vScrollSuggestionBackground, this.$this_render, c29xA002.A00(c29xA0U), AbstractC22361AkM.A0M(null, AbstractC22355AkG.A0f(C0RG.A00, 0), num, 1.0f, zA0Q ? 1 : 0), this.this$0, c41774JnK, EnumC39811IvI.A03, str, i2, this.$cornerRadius);
        }
        C23206Ayy c23206Ayy = new C23206Ayy(abstractC40180J3u, this.this$0, 3);
        C29Y c29y2 = C29X.A02;
        Integer num2 = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), 100.0f, 0);
        long j = this.$cornerRadius;
        Function0 function0 = this.$onCameraPermissionsItemClick;
        long j2 = this.$sectionHeaderTopMargin;
        long j3 = this.$sectionHeaderBottomMargin;
        long j4 = this.$textHScrollContainerHeight;
        long jA07 = this.$cameraRollHScrollContainerHeight;
        float f = this.$hScrollItemSize;
        C4CK c4ck = this.$hScrollItemDecoration;
        C03G c03g = this.$moreContentHeader;
        C29X c29x = this.$hScrollItemStyle;
        C38524IOr c38524IOr = this.this$0;
        C479229a c479229a = this.$this_render;
        Drawable drawable = this.$hScrollSuggestionBackground;
        C41681s6 c41681s6 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C39478Iph c39478Iph = (C39478Iph) abstractC40180J3u;
        C40955JZk c40955JZk = c39478Iph.A00;
        EnumC39811IvI enumC39811IvI = c40955JZk.A01;
        if (enumC39811IvI != EnumC39811IvI.A02) {
            String str2 = c40955JZk.A06;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0I;
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A0E;
            C29X c29xA0X = AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, AbstractC165617oR.A06()), 0, j2);
            Integer num3 = C0RG.A0D;
            c2h4A0V.A00(new IQY(null, C61682qx.A00(c29xA0X, num3, 0, j3), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, str2, null, null, null, 0, 0, false));
            C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, 0);
            int iOrdinal = enumC39811IvI.ordinal();
            if (iOrdinal == 0) {
                jA07 = j4;
            } else if (iOrdinal != 2) {
                jA07 = AbstractC165617oR.A07((int) f);
            }
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC36438HSt.A0i(c29xA003, 0, jA07), num3, 8.0d, 0);
            Integer numA0s = AbstractC22354AkF.A0s();
            long jA04 = AbstractC165617oR.A04();
            C4FK c4fk = C120885mr.A0S;
            C41681s6 c41681s62 = c2h4A0V.A00;
            AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
            C77983jn c77983jn = anonymousClass050.A02;
            boolean z = anonymousClass050.A0Y;
            AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
            AnonymousClass655.A02(anonymousClass655A0Y, AbstractC12100Xa.A11(c40955JZk.A07), C43920KnU.A00, new E4F(zA0Q ? 1 : 0, j, drawable, c38524IOr, abstractC40180J3u, c479229a, c29x));
            c120995n2 = new C120995n2(c4fk, c4ck, null, c23206Ayy, null, c29xA0O, null, AnonymousClass657.A07(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, false, false, null, numA0s, null, null, null, null, null, null, null, zA0Q, zA0Q, zA0Q, zA0Q, zA0Q, false, false);
        } else {
            C41774JnK c41774JnK2 = (C41774JnK) AbstractC12100Xa.A0V(c40955JZk.A07);
            if ((c41774JnK2 != null ? c41774JnK2.A01 : null) == C0RG.A0N) {
                C24750yX.A0G(function0, 2);
                C38420IKr c38420IKr = new C38420IKr();
                c38420IKr.A00 = j;
                c38420IKr.A01 = function0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c120995n2 = c38420IKr;
            }
        }
        c2h4A0V.A00(c120995n2);
        String str3 = c39478Iph.A01;
        if (str3 == null) {
            str3 = "";
        }
        c03g.element = str3;
        if (str3.length() > 0) {
            EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A0I;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A0E;
            long jA06 = AbstractC165617oR.A06();
            c2h4A0V.A00(new IQY(null, AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, jA06), AbstractC22353AkE.A0m(0, jA06), 0, j3), EnumC65342xb.TEXT_START, null, enumC40033Iyx2, enumC40028Iys2, C39687ItF.A00, str3, null, null, null, 0, 0, false));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0S);
    }
}
