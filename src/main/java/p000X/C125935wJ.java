package p000X;

import android.graphics.Paint;
import android.graphics.Path;

/* renamed from: X.5wJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125935wJ {
    public int A00;
    public int A01;
    public int A02;
    public final Paint A04;
    public final Paint A05;
    public final Paint A06;
    public static final int[] A0B = new int[3];
    public static final float[] A09 = {0.0f, 0.5f, 1.0f};
    public static final int[] A0A = new int[4];
    public static final float[] A08 = {0.0f, 0.0f, 0.5f, 1.0f};
    public final Path A07 = new Path();
    public Paint A03 = new Paint();

    public C125935wJ() {
        Paint paint = new Paint();
        this.A06 = paint;
        this.A02 = 1140850688;
        this.A01 = 335544320;
        this.A00 = 0;
        paint.setColor(1140850688);
        this.A03.setColor(0);
        Paint paint2 = new Paint(4);
        this.A04 = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.A05 = new Paint(paint2);
    }
}
