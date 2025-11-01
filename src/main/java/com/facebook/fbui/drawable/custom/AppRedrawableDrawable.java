package com.facebook.fbui.drawable.custom;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.Executor;
import org.xmlpull.v1.XmlPullParser;
import p000X.AbstractC28031Ca;
import p000X.AbstractC43441vY;
import p000X.AbstractC45871zv;
import p000X.AbstractC481129z;
import p000X.C02M;
import p000X.C272118f;
import p000X.C2DT;
import p000X.C2FW;
import p000X.C480929v;

/* loaded from: classes2.dex */
public final class AppRedrawableDrawable extends AbstractC45871zv {
    @Override // p000X.AbstractC45871zv
    public void A00(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Paint paint;
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC43441vY.A1m);
        try {
            int dimensionPixelSize = typedArrayObtainAttributes.getDimensionPixelSize(1, 0);
            int dimensionPixelSize2 = typedArrayObtainAttributes.getDimensionPixelSize(0, 0);
            int integer = typedArrayObtainAttributes.getInteger(3, 0);
            String strA00 = C480929v.A00(typedArrayObtainAttributes.getString(2));
            if (strA00 == null) {
                strA00 = typedArrayObtainAttributes.getString(4);
            }
            C480929v c480929v = (C480929v) AbstractC481129z.A00.A00.get();
            float f = resources.getDisplayMetrics().densityDpi / integer;
            int iCeil = (int) Math.ceil(dimensionPixelSize * f);
            int iCeil2 = (int) Math.ceil(dimensionPixelSize2 * f);
            TriState triStateAcA = c480929v.A01;
            if (triStateAcA == TriState.UNSET) {
                triStateAcA = ((FbSharedPreferences) c480929v.A04.get()).AcA(AbstractC28031Ca.A0H);
                c480929v.A01 = triStateAcA;
            }
            if (triStateAcA == TriState.YES) {
                paint = c480929v.A00;
                if (paint == null) {
                    paint = new Paint();
                    paint.setColor(-1996553985);
                    c480929v.A00 = paint;
                }
            } else {
                paint = null;
            }
            try {
                C02M.A05("create_network_drawable", -535737923);
                C2FW c2fw = new C2FW(paint, (C2DT) C272118f.A01(32785), (Executor) C272118f.A01(16440));
                c2fw.A0B(iCeil, strA00, iCeil2, null);
                C02M.A00(1316559302);
                this.A00 = c2fw;
                c2fw.setCallback(this);
            } catch (Throwable th) {
                C02M.A00(-1430026212);
                throw th;
            }
        } finally {
            typedArrayObtainAttributes.recycle();
        }
    }
}
