package p000X;

import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IR8 extends C1H4 {
    public final C1GB A00;
    public final Function0 A01;
    public final Function0 A02;
    public final Function0 A03;
    public final Function1 A04;
    public final int A05;
    public final long A06;
    public final ImageView.ScaleType A07;
    public final InterfaceC162197iL A08;
    public final C29X A09;
    public final InterfaceC44191KsZ A0A;
    public final C37262Hm3 A0B;
    public final K7Z A0C;
    public final Integer A0D;
    public final boolean A0E;
    public final boolean A0F;

    public IR8(ImageView.ScaleType scaleType, InterfaceC162197iL interfaceC162197iL, C1GB c1gb, C29X c29x, InterfaceC44191KsZ interfaceC44191KsZ, C37262Hm3 c37262Hm3, K7Z k7z, Integer num, Function0 function0, Function0 function02, Function0 function03, Function1 function1, int i, long j, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC44191KsZ, 3);
        this.A08 = interfaceC162197iL;
        this.A06 = j;
        this.A0A = interfaceC44191KsZ;
        this.A09 = c29x;
        this.A07 = scaleType;
        this.A0D = num;
        this.A05 = i;
        this.A0F = z;
        this.A0E = z2;
        this.A01 = function0;
        this.A02 = function02;
        this.A03 = function03;
        this.A00 = c1gb;
        this.A0C = k7z;
        this.A0B = c37262Hm3;
        this.A04 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A05(Drawable drawable, C1GB c1gb, InterfaceC881248q interfaceC881248q, C2JG c2jg, C29X c29x, IR8 ir8, Function1 function1) {
        Object objA0P;
        InterfaceC162197iL interfaceC162197iL;
        IM9 im9;
        C29X c29xA0X;
        InterfaceC44191KsZ interfaceC44191KsZ = ir8.A0A;
        if ((interfaceC44191KsZ instanceof C42877KOz) && function1 != null) {
            objA0P = function1.invoke(c29x);
        } else if (!(interfaceC44191KsZ instanceof KP0) || (interfaceC162197iL = ir8.A08) == null) {
            objA0P = AbstractC22352AkD.A0P();
        } else {
            Integer num = C0RG.A00;
            boolean zA0Q = C24750yX.A0Q(0, c2jg, num);
            C40306J9b c40306J9bA00 = AbstractC40525JHs.A00(num);
            Integer num2 = c40306J9bA00.A01;
            Drawable drawable2 = c40306J9bA00.A00;
            if (drawable2 == null || num2 == null || !AbstractC165627oS.A1Y(c2jg)) {
                im9 = null;
                if (!AbstractC165627oS.A1Y(c2jg) && im9 != null) {
                    return im9;
                }
                C53V c53vA00 = !ir8.A0E ? C53U.A00(AbstractC22356AkH.A02(interfaceC881248q, ir8.A06)) : null;
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                if (ir8.A0D == null) {
                    C29Y c29y = C29X.A02;
                    c29xA0X = AbstractC165627oS.A0X(c2h4A0V.A00, null, EnumC51922Rv.LOCAL, "image_fade_in_transition");
                } else {
                    c29xA0X = null;
                }
                ImageView.ScaleType scaleType = ir8.A07;
                K7Z k7z = ir8.A0C;
                int i = ir8.A05;
                C29Y c29y2 = C29X.A02;
                c2h4A0V.A00(new C38594IRl(null, drawable, null, scaleType, k7z, c53vA00, interfaceC162197iL, null, AbstractC22363AkO.A0Q(AbstractC165627oS.A0Y(null, C0RG.A0Y, C43984Kob.A00(ir8, 9)), num, 100.0f, 0).A00(c29xA0X), "MetaAiImageComponent", i, false, zA0Q));
                objA0P = AbstractC165617oR.A0J(c1gb, c41681s6AgU, c2h4A0V, c29x);
            } else {
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36310632789050406L)) {
                    HK8 hk8 = new HK8(c2jg, C273318u.A00(115075), "semi_free_messenger_placeholder", 32);
                    int iIntValue = num2.intValue();
                    im9 = new IM9();
                    im9.A00 = iIntValue;
                    im9.A01 = drawable2;
                    im9.A02 = hk8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (!AbstractC165627oS.A1Y(c2jg)) {
                }
                if (!ir8.A0E) {
                }
                C41681s6 c41681s6AgU2 = interfaceC881248q.AgU();
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
                if (ir8.A0D == null) {
                }
                ImageView.ScaleType scaleType2 = ir8.A07;
                K7Z k7z2 = ir8.A0C;
                int i2 = ir8.A05;
                C29Y c29y22 = C29X.A02;
                c2h4A0V2.A00(new C38594IRl(null, drawable, null, scaleType2, k7z2, c53vA00, interfaceC162197iL, null, AbstractC22363AkO.A0Q(AbstractC165627oS.A0Y(null, C0RG.A0Y, C43984Kob.A00(ir8, 9)), num, 100.0f, 0).A00(c29xA0X), "MetaAiImageComponent", i2, false, zA0Q));
                objA0P = AbstractC165617oR.A0J(c1gb, c41681s6AgU2, c2h4A0V2, c29x);
            }
        }
        return (C1GB) objA0P;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43660Kj4.A00);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(c479229a, 25), AbstractC22352AkD.A1a());
        boolean z = !(this.A01 == null && this.A02 == null) && (this.A0A instanceof KP0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("image_fade_in_transition");
        c51932RwA0P.A01(0.0f);
        AbstractC22358AkJ.A14(new AccelerateDecelerateInterpolator(), c479229a, c51932RwA0P, C18P.A03(this.A0D));
        long jA04 = (this.A0E || !(!(this.A0A instanceof KP0) || this.A08 == null || this.A0F)) ? AbstractC165617oR.A04() : this.A06;
        C37262Hm3 c37262Hm3 = this.A0B;
        C29Y c29y = C29X.A02;
        IPD ipd = new IPD(c29y.A00(this.A09), c37262Hm3, new C22687Apn(48, c2jgA00, this, drawableA00, c479229a), jA04);
        return z ? AbstractC36435HSq.A16(ipd, c29y, new KKZ(C0RG.A01, C0RG.A00, C0RG.A0C), C43762Kkk.A01(this, 23), C43762Kkk.A01(this, 24)) : ipd;
    }
}
