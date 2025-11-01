package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U3G extends C0RQ implements Function1 {
    public static final U3G A00 = new U3G();

    public U3G() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        C56353S2i c56353S2i = new C56353S2i();
        Drawable drawable = context.getDrawable(C01892.ig_msgr_power_ups_giftbox_bow_knot);
        C24750yX.A0F(drawable);
        c56353S2i.A0B = drawable;
        Drawable drawable2 = context.getDrawable(C01892.ig_msgr_power_ups_giftbox_bow_left);
        C24750yX.A0F(drawable2);
        c56353S2i.A0C = drawable2;
        Drawable drawable3 = context.getDrawable(C01892.ig_msgr_power_ups_giftbox_ribbon_horiz);
        C24750yX.A0F(drawable3);
        c56353S2i.A0D = drawable3;
        Drawable drawable4 = context.getDrawable(C01892.ig_msgr_power_ups_giftbox_ribbon_horiz);
        C24750yX.A0F(drawable4);
        c56353S2i.A0E = drawable4;
        c56353S2i.A06 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190004);
        c56353S2i.A03 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190001);
        c56353S2i.A04 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f1900fe);
        c56353S2i.A05 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190008);
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        paintA0V.setColor(context.getColor(C01872._name_removed__res_0x7f1802ea));
        c56353S2i.A08 = paintA0V;
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        paintA0V2.setColor(context.getColor(C01872._name_removed__res_0x7f1802e9));
        c56353S2i.A07 = paintA0V2;
        c56353S2i.A09 = new RectF();
        c56353S2i.A0A = new RectF();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56353S2i;
    }
}
