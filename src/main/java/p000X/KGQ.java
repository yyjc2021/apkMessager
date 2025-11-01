package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class KGQ implements InterfaceC44133Krd {
    public Paint A00;
    public Paint A01;
    public C40231J5u A02;
    public C40231J5u A03;

    public static final void A00(Canvas canvas, Paint paint, C40231J5u c40231J5u) {
        int width = canvas.getWidth();
        String str = c40231J5u.A04;
        float fMin = Math.min(Math.max(0.0f, (C24750yX.areEqual(str, "start") ? 0 : C24750yX.areEqual(str, "end") ? width : width / 2) + c40231J5u.A00), width);
        int height = canvas.getHeight();
        String str2 = c40231J5u.A06;
        float fMin2 = Math.min(Math.max(0.0f, (C24750yX.areEqual(str2, "start") ? 0 : C24750yX.areEqual(str2, "end") ? height : height / 2) + c40231J5u.A02), height);
        if (C24750yX.areEqual(c40231J5u.A05, "circle")) {
            canvas.drawCircle(fMin, fMin2, c40231J5u.A01, paint);
        }
    }
}
