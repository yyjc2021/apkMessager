package p000X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Keq */
/* loaded from: classes8.dex */
public final class C43404Keq extends C0RQ implements Function0 {
    public final /* synthetic */ Drawable $avatarPlaceholderDrawable;
    public final /* synthetic */ InterfaceC162197iL $imageSource;
    public final /* synthetic */ C2JG $isLoading;
    public final /* synthetic */ float $postAvatarSize;
    public final /* synthetic */ float $postCardCornerRadius;
    public final /* synthetic */ float $postCardHeight;
    public final /* synthetic */ float $postCardWidth;
    public final /* synthetic */ Drawable $postPlaceholderDrawable;
    public final /* synthetic */ boolean $shouldShowShimmer;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C40306J9b $zeroRatingPlaceholder;
    public final /* synthetic */ IPL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43404Keq(Drawable drawable, Drawable drawable2, InterfaceC162197iL interfaceC162197iL, C479229a c479229a, C2JG c2jg, IPL ipl, C40306J9b c40306J9b, float f, float f2, float f3, float f4, boolean z) {
        super(0);
        this.$postCardWidth = f;
        this.$postCardHeight = f2;
        this.$this_render = c479229a;
        this.this$0 = ipl;
        this.$shouldShowShimmer = z;
        this.$postPlaceholderDrawable = drawable;
        this.$imageSource = interfaceC162197iL;
        this.$isLoading = c2jg;
        this.$postCardCornerRadius = f3;
        this.$postAvatarSize = f4;
        this.$avatarPlaceholderDrawable = drawable2;
        this.$zeroRatingPlaceholder = c40306J9b;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C1GB iqy;
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(this.$postCardWidth);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA04);
        long jA042 = AbstractC22352AkD.A04(this.$postCardHeight);
        Integer num2 = C0RG.A0C;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165627oS.A0Y(C61682qx.A00(c29xA00, num2, 0, jA042), num, C43984Kob.A00(this.$this_render, 16)), C43987Koe.A00(this.$this_render, this.this$0, 39));
        C479229a c479229a = this.$this_render;
        boolean z = this.$shouldShowShimmer;
        Drawable drawable = this.$postPlaceholderDrawable;
        IPL ipl = this.this$0;
        InterfaceC162197iL interfaceC162197iL = this.$imageSource;
        C2JG c2jg = this.$isLoading;
        float f = this.$postCardCornerRadius;
        float f2 = this.$postAvatarSize;
        Drawable drawable2 = this.$avatarPlaceholderDrawable;
        C40306J9b c40306J9b = this.$zeroRatingPlaceholder;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c479229a.A06);
        C28u c28u = C28u.FLEX_START;
        C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0O(C61692qy.A01(null, num, c28u, 1), num2, AbstractC42038JuL.A01(c2h4A0V, EnumC40029Iyt.A14), 0), num2, 0.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jg)) {
            C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1)), num, 100.0f, 0);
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
            C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            long jA043 = AbstractC22352AkD.A04(f2);
            C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num, 0, jA043), num2, 0, jA043);
            long j = IPL.A05;
            long j2 = IPL.A04;
            Integer num3 = C0RG.A09;
            C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, j);
            Integer num4 = C0RG.A0A;
            C29X c29xA0M = AbstractC22361AkM.A0M(c29xA004, AbstractC165607oQ.A0s(num4, 0, j2), num2, 0.0f, 1);
            C42857KOf c42857KOf = ipl.A01;
            c2h4A0V4.A00(new C38594IRl(null, drawable2, null, ImageView.ScaleType.FIT_CENTER, null, C53V.A05, C5LL.A02(c42857KOf.A02, null), null, c29xA0M, ipl.A02, 0, true, AbstractC42038JuL.A0E(c2h4A0V4, EnumC40025Iyp.A0I)));
            String str = c42857KOf.A04;
            c2h4A0V4.A00(new IQY(TextUtils.TruncateAt.END, AbstractC165637oT.A0M(C61682qx.A00(null, num3, 0, j), AbstractC165607oQ.A0s(num4, 0, j2), 0, j), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A07, C39687ItF.A00, str, null, null, null, 1, 0, false));
            c2h4A0V2.A00(C2H5.A0f(c41681s63, c2h4A0V4, c29xA01));
        }
        c2h4A0V.A00(C2H5.A0f(c41681s6, c2h4A0V2, c29xA002));
        C29X c29xA005 = C61672qw.A00(null, num, 100.0f, 0);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        Drawable drawable3 = z ? null : drawable;
        Integer num5 = IPL.A06;
        c2h4A0V.A00(new C38594IRl(null, drawable3, null, scaleType, new C42430K7g(c479229a, c2jg, c40306J9b, 0, z), null, interfaceC162197iL, null, c29xA005, ipl.A02, 0, true, AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0I)));
        C29X c29xA0M2 = AbstractC22361AkM.A0M(C61692qy.A01(null, num, c28u, 1), AbstractC165607oQ.A0s(num2, 0, AbstractC42038JuL.A05(c2h4A0V, EnumC40029Iyt.A11)), num2, 0.0f, 1);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jg)) {
            int i2 = 0;
            C29X c29xA0Q2 = AbstractC22363AkO.A0Q(AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1)), num, 100.0f, 0);
            C41681s6 c41681s64 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
            Float fValueOf2 = Float.valueOf(100.0f);
            float[] fArr2 = new float[8];
            do {
                fArr2[i2] = f;
                i2++;
            } while (i2 < 8);
            iqy = AbstractC165607oQ.A0Y(new C38574IQq(null, fValueOf2, fValueOf2, fArr2), c41681s64, c2h4A0V6, c29xA0Q2);
        } else {
            String str2 = ipl.A01.A00;
            if (str2 != null) {
                iqy = new IQY(TextUtils.TruncateAt.END, AbstractC22362AkN.A0X(null, AbstractC22354AkF.A0o(0, IPL.A05), 0, IPL.A04), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A07, C39687ItF.A00, str2, null, null, null, 1, 0, false);
            } else {
                iqy = null;
            }
        }
        c2h4A0V5.A00(iqy);
        c2h4A0V.A00(C2H5.A0d(c41681s6, c2h4A0V5, c29xA0M2));
        return C2H5.A0E(c479229a.A06, c2h4A0V, c29xA0P);
    }
}
