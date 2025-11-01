package p000X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kes */
/* loaded from: classes8.dex */
public final class C43406Kes extends C0RQ implements Function0 {
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ InterfaceC162197iL $imageSource;
    public final /* synthetic */ C2JG $isLoading;
    public final /* synthetic */ float $reelsAvatarSize;
    public final /* synthetic */ float $reelsCardCornerRadius;
    public final /* synthetic */ float $reelsCardHeight;
    public final /* synthetic */ float $reelsCardWidth;
    public final /* synthetic */ Drawable $reelsPlaceholderDrawable;
    public final /* synthetic */ float $reelsTagIconPadding;
    public final /* synthetic */ float $reelsTagIconSize;
    public final /* synthetic */ boolean $shouldShowShimmer;
    public final /* synthetic */ Drawable $tagIconDrawable;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C40306J9b $zeroRatingPlaceholder;
    public final /* synthetic */ IPM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43406Kes(Drawable drawable, Drawable drawable2, Drawable drawable3, InterfaceC162197iL interfaceC162197iL, C479229a c479229a, C2JG c2jg, IPM ipm, C40306J9b c40306J9b, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        super(0);
        this.$reelsCardWidth = f;
        this.$reelsCardHeight = f2;
        this.$this_render = c479229a;
        this.this$0 = ipm;
        this.$shouldShowShimmer = z;
        this.$reelsPlaceholderDrawable = drawable;
        this.$reelsCardCornerRadius = f3;
        this.$imageSource = interfaceC162197iL;
        this.$reelsTagIconPadding = f4;
        this.$zeroRatingPlaceholder = c40306J9b;
        this.$isLoading = c2jg;
        this.$reelsAvatarSize = f5;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$reelsTagIconSize = f6;
        this.$tagIconDrawable = drawable3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(this.$reelsCardWidth);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA04);
        long jA042 = AbstractC22352AkD.A04(this.$reelsCardHeight);
        Integer num2 = C0RG.A0C;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165627oS.A0Y(C61682qx.A00(c29xA00, num2, 0, jA042), num, C43984Kob.A00(this.$this_render, 17)), C43987Koe.A00(this.$this_render, this.this$0, 40));
        C479229a c479229a = this.$this_render;
        boolean z = this.$shouldShowShimmer;
        Drawable drawable = this.$reelsPlaceholderDrawable;
        float f = this.$reelsCardCornerRadius;
        IPM ipm = this.this$0;
        InterfaceC162197iL interfaceC162197iL = this.$imageSource;
        float f2 = this.$reelsTagIconPadding;
        C40306J9b c40306J9b = this.$zeroRatingPlaceholder;
        C2JG c2jg = this.$isLoading;
        float f3 = this.$reelsAvatarSize;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        float f4 = this.$reelsTagIconSize;
        Drawable drawable3 = this.$tagIconDrawable;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c479229a.A06);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num3 = C0RG.A0Y;
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, num3, c2gd, 1), num, 100.0f, 0);
        Integer num4 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num4, 100.0f, 0);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        if (z) {
            drawable = null;
        }
        C53V c53vA00 = C53U.A00(AbstractC165637oT.A05(c2h4A0V, f));
        Integer num5 = IPM.A06;
        String str = ipm.A02;
        EnumC40025Iyp enumC40025Iyp = EnumC40025Iyp.A0I;
        c2h4A0V.A00(new C38594IRl(null, drawable, null, scaleType, new C42430K7g(c479229a, c2jg, c40306J9b, 1, z), c53vA00, interfaceC162197iL, null, c29xA003, str, 0, true, AbstractC42038JuL.A0E(c2h4A0V, enumC40025Iyp)));
        C28u c28u = C28u.FLEX_START;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jg)) {
            C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC36441HSw.A05(C61692qy.A01(null, num3, c2gd, 1)), num, num4, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            Float fValueOf = Float.valueOf(100.0f);
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = f;
                i++;
            } while (i < 8);
            AbstractC165627oS.A1I(new C38574IQq(null, fValueOf, fValueOf, fArr), c41681s62, c2h4A0V3, c2h4A0V2, c29xA0Q);
        } else {
            C29X c29xA012 = C61692qy.A01(null, num, c28u, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            long jA043 = AbstractC22352AkD.A04(f3);
            C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num, 0, jA043), num2, 0, jA043);
            long j = IPM.A05;
            long j2 = IPM.A04;
            Integer num6 = C0RG.A09;
            C29X c29xA005 = C61682qx.A00(c29xA004, num6, 0, j);
            Integer num7 = C0RG.A0A;
            C29X c29xA0U = AbstractC22360AkL.A0U(C61682qx.A00(c29xA005, num7, 0, j2), num2, 1);
            C42863KOl c42863KOl = ipm.A01;
            c2h4A0V4.A00(new C38594IRl(null, drawable2, null, ImageView.ScaleType.FIT_CENTER, null, C53V.A05, C5LL.A02(c42863KOl.A00, null), null, c29xA0U, str, 0, true, AbstractC42038JuL.A0E(c2h4A0V4, enumC40025Iyp)));
            String str2 = c42863KOl.A02;
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0n;
            c2h4A0V4.A00(new IQY(TextUtils.TruncateAt.END, AbstractC165637oT.A0M(C61682qx.A00(null, num6, 0, j), AbstractC165607oQ.A0s(num7, 0, j2), 0, j), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2S, enumC40028Iys, C39687ItF.A00, str2, null, null, null, 1, 0, false));
            c2h4A0V2.A00(C2H5.A0f(c41681s63, c2h4A0V4, c29xA012));
        }
        c2h4A0V.A00(C2H5.A0f(c41681s6, c2h4A0V2, c29xA01));
        C29X c29xA013 = C61692qy.A01(null, num3, c2gd, 1);
        long jA044 = AbstractC22352AkD.A04(f2);
        C29X c29xA0V = AbstractC22362AkN.A0V(c29xA013, AbstractC165607oQ.A0s(num2, 1, jA044), 1, jA044);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA014 = C61692qy.A01(null, num, C28u.FLEX_END, 1);
        long jA045 = AbstractC22352AkD.A04(f4);
        C29X c29xA006 = C61682qx.A00(C61682qx.A00(c29xA014, num, 0, jA045), num2, 0, jA045);
        C24750yX.A0G(drawable3, 0);
        AbstractC165627oS.A1H(new C38594IRl(null, null, null, scaleType, null, null, new C5M2(drawable3), null, c29xA006, str, 0, true, AbstractC42038JuL.A0E(c2h4A0V5, enumC40025Iyp)), c41681s6, c2h4A0V5, c2h4A0V, c29xA0V);
        return C2H5.A0W(c479229a.A06, c2h4A0V, c29xA0P);
    }
}
