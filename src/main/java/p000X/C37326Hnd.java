package p000X;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.widget.LinearLayout;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hnd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37326Hnd extends LinearLayout {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public ValueAnimator A09;
    public Paint A0A;
    public LinkedList A0B;
    public List A0C;
    public List A0D;
    public Function0 A0E;
    public float[] A0F;

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1386087949);
        Iterator it = this.A0C.iterator();
        while (it.hasNext()) {
            ((C62D) it.next()).A02();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(149962218, iA06);
    }
}
