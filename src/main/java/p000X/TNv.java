package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TNv {
    public static final TD5 A00(Context context, SUO suo, int i) {
        Resources resources = context.getResources();
        Drawable drawable = context.getDrawable(i);
        if (drawable == null) {
            return null;
        }
        SUO suo2 = SUO.A02;
        C24750yX.A0F(resources);
        InterfaceC44540KyM interfaceC44540KyMA00 = AbstractC40475JFu.A00(resources, drawable, 1);
        C57146Sgy c57146Sgy = new C57146Sgy();
        c57146Sgy.A01 = interfaceC44540KyMA00;
        c57146Sgy.A02 = new int[]{0};
        c57146Sgy.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return suo == suo2 ? new TD5(c57146Sgy, suo2) : new TD5(c57146Sgy, suo);
    }

    public static final ArrayList A01(Context context) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        TD5 td5A00 = A00(context, SUO.A02, R.drawable.powerup_confetti_1);
        if (td5A00 != null) {
            arrayListA0t.add(td5A00);
        }
        TD5 td5A002 = A00(context, SUO.A03, R.drawable.powerup_confetti_2);
        if (td5A002 != null) {
            arrayListA0t.add(td5A002);
        }
        TD5 td5A003 = A00(context, SUO.A04, R.drawable.powerup_confetti_3);
        if (td5A003 != null) {
            arrayListA0t.add(td5A003);
        }
        TD5 td5A004 = A00(context, SUO.A05, R.drawable.powerup_confetti_4);
        if (td5A004 != null) {
            arrayListA0t.add(td5A004);
        }
        TD5 td5A005 = A00(context, SUO.A07, R.drawable.powerup_confetti_5);
        if (td5A005 != null) {
            arrayListA0t.add(td5A005);
        }
        return arrayListA0t;
    }

    public static final List A02(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        List<ColorFilter> listA1H = AbstractC16250gj.A1H(new PorterDuffColorFilter(Color.rgb(255, 215, 0), mode), new PorterDuffColorFilter(Color.rgb(255, 122, 0), mode), new PorterDuffColorFilter(Color.rgb(255, 0, 105), mode), new PorterDuffColorFilter(Color.rgb(211, 0, 197), mode), new PorterDuffColorFilter(Color.rgb(118, 56, 250), mode));
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1H);
        for (ColorFilter colorFilter : listA1H) {
            Paint paintA0V = AbstractC36435HSq.A0V(6);
            paintA0V.setColorFilter(colorFilter);
            paintA0V.setAlpha(i);
            arrayListA1R.add(paintA0V);
        }
        return arrayListA1R;
    }
}
