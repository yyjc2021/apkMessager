package p000X;

import android.view.View;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.JFb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40458JFb {
    public static final void A00(View view, C6G2 c6g2, String str) {
        boolean zA0Q = C24750yX.A0Q(0, view, str);
        c6g2.A05(str, "Visibility", view.getVisibility() == 0 ? Property.VISIBLE : view.getVisibility() == 4 ? "invisible" : "gone");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        c6g2.A05(str, "ScreenLocation", AbstractC10760Rg.A0A(',', iArr[0], iArr[zA0Q ? 1 : 0]));
        c6g2.A05(str, "Z", String.valueOf(view.getZ()));
        c6g2.A05(str, "Width", String.valueOf(view.getWidth()));
        c6g2.A05(str, "Height", String.valueOf(view.getHeight()));
        c6g2.A05(str, "ScaleX", String.valueOf(view.getScaleX()));
        c6g2.A05(str, "ScaleY", String.valueOf(view.getScaleY()));
    }
}
