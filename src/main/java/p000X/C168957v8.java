package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.stickers.model.Sticker;
import java.util.BitSet;

/* renamed from: X.7v8 */
/* loaded from: classes5.dex */
public final class C168957v8 {
    public static final C168957v8 A00 = new C168957v8();

    public final C22609AoT A00(C34631eO c34631eO, C41681s6 c41681s6, Sticker sticker, C4H5 c4h5, String str, String str2, boolean z, boolean z2) {
        int i;
        C24750yX.A0G(c4h5, 4);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(z2 ? 0.0f : EnumC45451zD.A07.A00());
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(z2 ? 0.0f : EnumC45451zD.A05.A00());
        if (z2) {
            i = C01882._name_removed__res_0x7f190019;
        } else {
            i = C01882._name_removed__res_0x7f19000d;
            if (z) {
                i = C01882._name_removed__res_0x7f19002c;
            }
        }
        C29X c29x2 = new C29X(c29x, new C61682qx(C0RG.A07, 0, AbstractC480029j.A05(new C479229a(c41681s6), i)));
        Integer num = C0RG.A1G;
        return new C22609AoT(c34631eO, new C29X(new C29X(new C29X(c29x2, new C61682qx(num, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A02, 0, jDoubleToRawLongBits2)), new C80U(num, Double.doubleToRawLongBits(EnumC45451zD.A05.A00()))), sticker, c4h5, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C168967v9 A01(Drawable drawable, C41681s6 c41681s6, C89744Gn c89744Gn, Emoji emoji, Emoji emoji2, int i, boolean z, boolean z2, boolean z3) {
        Drawable drawableA00;
        int i2;
        int i3;
        C168977vA c168977vA = new C168977vA(c41681s6, new C168967v9());
        if (z3) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            drawableA00 = AbstractC168877uz.A00(context);
        } else {
            drawableA00 = null;
        }
        c168977vA.A1Q(drawableA00);
        C168967v9 c168967v9 = c168977vA.A01;
        c168967v9.A03 = c89744Gn;
        c168977vA.A0Z(0.0f);
        c168967v9.A00 = i;
        BitSet bitSet = c168977vA.A02;
        bitSet.set(2);
        c168967v9.A04 = emoji;
        bitSet.set(0);
        c168967v9.A02 = drawable;
        bitSet.set(1);
        c168977vA.A1t(AnonymousClass277.START, z2 ? 0.0f : EnumC45451zD.A07.A00());
        c168977vA.A1t(AnonymousClass277.END, z2 ? 0.0f : EnumC45451zD.A05.A00());
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        if (z2) {
            i2 = C01882._name_removed__res_0x7f190019;
        } else {
            i2 = C01882._name_removed__res_0x7f19000d;
            if (z) {
                i2 = C01882._name_removed__res_0x7f19002c;
            }
        }
        c168977vA.A21(anonymousClass277, i2);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        if (z2) {
            i3 = C01882._name_removed__res_0x7f190019;
        } else if (emoji == null || emoji.equals(emoji2)) {
            i3 = C01882._name_removed__res_0x7f19000d;
            if (z) {
                i3 = C01882._name_removed__res_0x7f19002c;
            }
        } else {
            i3 = C01882._name_removed__res_0x7f19000a;
            if (!z) {
            }
        }
        c168977vA.A21(anonymousClass2772, i3);
        c168967v9.A01 = ((AbstractC88894Cm) c168977vA).A02.A01(EnumC45451zD.A05.A00());
        AbstractC88894Cm.A05(bitSet, c168977vA.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c168977vA.A0D();
        }
        return c168967v9;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C22553AnY A02(Drawable drawable, C41681s6 c41681s6, C89744Gn c89744Gn, Emoji emoji, Emoji emoji2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        Drawable drawableA00;
        int i2;
        int i3;
        Integer num = C0RG.A01;
        C29Y c29y = C29X.A02;
        if (z4) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            drawableA00 = AbstractC168877uz.A00(context);
        } else {
            drawableA00 = null;
        }
        C29X c29x = new C29X(new C29X(null, new C61692qy(C0RG.A00, drawableA00, 2)), new C61672qw(C0RG.A0C, 0.0f, 1));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(z3 ? 0.0f : EnumC45451zD.A07.A00());
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(z3 ? 0.0f : EnumC45451zD.A05.A00());
        if (z3) {
            i2 = C01882._name_removed__res_0x7f190019;
        } else {
            i2 = C01882._name_removed__res_0x7f19000d;
            if (z) {
                i2 = C01882._name_removed__res_0x7f19002c;
            }
        }
        long jA05 = AbstractC480029j.A05(new C479229a(c41681s6), i2);
        if (z3) {
            i3 = C01882._name_removed__res_0x7f190019;
        } else if (emoji == null || emoji.equals(emoji2)) {
            i3 = C01882._name_removed__res_0x7f19000d;
            if (z) {
                i3 = C01882._name_removed__res_0x7f19002c;
            }
        } else {
            i3 = C01882._name_removed__res_0x7f19000a;
            if (!z) {
            }
        }
        long jA052 = AbstractC480029j.A05(new C479229a(c41681s6), i3);
        Integer num2 = C0RG.A1G;
        return new C22553AnY(drawable, c89744Gn, new C29X(new C29X(new C29X(new C29X(new C29X(c29x, new C61682qx(num2, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A1O, 0, jA05)), new C61682qx(C0RG.A02, 0, jDoubleToRawLongBits2)), new C61682qx(C0RG.A03, 0, jA052)), new C80U(num2, Double.doubleToRawLongBits(EnumC45451zD.A05.A00()))), emoji, num, i, z2);
    }
}
