package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class SQt extends SQu {
    public Bitmap.Config A00;
    public Canvas A01;
    public Paint A02;
    public Path A03;
    public Path A04;
    public Path A05;
    public InterfaceC60202UDh A06;
    public WeakReference A07;
    public HashMap A08;
    public float[] A09;
    public float[] A0A;

    public SQt(C58384TCk c58384TCk, InterfaceC60202UDh interfaceC60202UDh, TH2 th2) {
        ((SeZ) this).A00 = th2;
        super.A04 = c58384TCk;
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        super.A02 = paintA0V;
        Paint.Style style = Paint.Style.FILL;
        paintA0V.setStyle(style);
        ((SQx) this).A00 = AbstractC36435HSq.A0V(4);
        Paint paintA0V2 = AbstractC36435HSq.A0V(1);
        super.A03 = paintA0V2;
        paintA0V2.setColor(Color.rgb(63, 63, 63));
        super.A03.setTextAlign(Paint.Align.CENTER);
        super.A03.setTextSize(TUO.A01(9.0f));
        Paint paintA0V3 = AbstractC36435HSq.A0V(1);
        super.A01 = paintA0V3;
        AbstractC36435HSq.A1Q(paintA0V3);
        super.A01.setStrokeWidth(2.0f);
        super.A01.setColor(Color.rgb(255, 187, 115));
        ((SQw) this).A00 = new TF1(this);
        ((SQv) this).A00 = AbstractC36435HSq.A0W();
        this.A00 = Bitmap.Config.ARGB_8888;
        this.A04 = AbstractC36435HSq.A0W();
        this.A03 = AbstractC36435HSq.A0W();
        this.A0A = new float[4];
        this.A05 = AbstractC36435HSq.A0W();
        this.A08 = AnonymousClass001.A0w();
        this.A09 = new float[2];
        this.A06 = interfaceC60202UDh;
        Paint paintA0V4 = AbstractC36435HSq.A0V(1);
        this.A02 = paintA0V4;
        paintA0V4.setStyle(style);
        this.A02.setColor(-1);
    }
}
