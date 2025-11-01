package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;

/* renamed from: X.QZu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53731QZu {
    public Bitmap A00;
    public Rect A01;
    public Rect A02;
    public C53726QZp A03;
    public C53732QZv A04;
    public Boolean A05;
    public Float A06;
    public Float A07;
    public Integer A08;
    public Integer A09;
    public Integer A0A;
    public Integer A0B;
    public Integer A0C;
    public Integer A0D;
    public Long A0E;
    public Long A0F;
    public byte[] A0G;
    public byte[] A0H;
    public float[] A0I;
    public final int A0J;
    public final int A0K;
    public final Rect A0L;

    public C53731QZu(C53732QZv c53732QZv) {
        this.A01 = (Rect) c53732QZv.A00(C53732QZv.A0O);
        this.A0L = (Rect) c53732QZv.A00(C53732QZv.A0P);
        this.A0K = AnonymousClass001.A01(c53732QZv.A00(C53732QZv.A0N));
        this.A0J = AnonymousClass001.A01(c53732QZv.A00(C53732QZv.A0M));
        this.A0G = (byte[]) c53732QZv.A01(C53732QZv.A0a);
        this.A0H = (byte[]) c53732QZv.A01(C53732QZv.A0f);
        this.A03 = (C53726QZp) c53732QZv.A01(C53732QZv.A0b);
        this.A02 = (Rect) c53732QZv.A01(C53732QZv.A0h);
        this.A0E = (Long) c53732QZv.A01(C53732QZv.A0V);
        this.A0A = (Integer) c53732QZv.A01(C53732QZv.A0d);
        this.A06 = (Float) c53732QZv.A01(C53732QZv.A0Q);
        this.A08 = (Integer) c53732QZv.A01(C53732QZv.A0R);
        this.A07 = (Float) c53732QZv.A01(C53732QZv.A0X);
        this.A0F = (Long) c53732QZv.A01(C53732QZv.A0Y);
        c53732QZv.A01(C53732QZv.A0T);
        this.A04 = (C53732QZv) c53732QZv.A01(C53732QZv.A0S);
        this.A0B = (Integer) c53732QZv.A01(C53732QZv.A0e);
        this.A0D = (Integer) c53732QZv.A01(C53732QZv.A0i);
        this.A05 = (Boolean) c53732QZv.A01(C53732QZv.A0U);
        this.A0C = (Integer) c53732QZv.A01(C53732QZv.A0g);
        this.A09 = (Integer) c53732QZv.A01(C53732QZv.A0W);
        this.A00 = (Bitmap) c53732QZv.A01(C53732QZv.A0Z);
        this.A0I = (float[]) c53732QZv.A01(C53732QZv.A0c);
    }

    public Object A00(QFg qFg) {
        int i = qFg.A00;
        if (i == 0) {
            return this.A0G;
        }
        if (i == 1) {
            return this.A03;
        }
        if (i == 2) {
            return this.A02;
        }
        switch (i) {
            case 7:
                return this.A0E;
            case 8:
                return this.A0A;
            case 9:
                return this.A06;
            case 10:
                return this.A08;
            case 11:
                return this.A07;
            case 12:
                return this.A0F;
            case 13:
                return null;
            case 14:
                return this.A04;
            case 15:
                return this.A0B;
            case 16:
                return this.A0D;
            case 17:
                return this.A05;
            case 18:
                return this.A0C;
            case 19:
                return this.A0H;
            default:
                throw AbstractC50864Ofz.A11("Failed to get photo capture value: ", i);
        }
    }

    public void A01(QFg qFg, Object obj) {
        int i = qFg.A00;
        if (i == 0) {
            this.A0G = (byte[]) obj;
            return;
        }
        if (i == 1) {
            this.A03 = (C53726QZp) obj;
            return;
        }
        if (i == 2) {
            this.A02 = (Rect) obj;
            return;
        }
        switch (i) {
            case 7:
                this.A0E = (Long) obj;
                return;
            case 8:
                this.A0A = (Integer) obj;
                return;
            case 9:
                this.A06 = (Float) obj;
                return;
            case 10:
                this.A08 = (Integer) obj;
                return;
            case 11:
                this.A07 = (Float) obj;
                return;
            case 12:
                this.A0F = (Long) obj;
                return;
            case 13:
                return;
            case 14:
                this.A04 = (C53732QZv) obj;
                return;
            case 15:
                this.A0B = (Integer) obj;
                return;
            case 16:
                this.A0D = (Integer) obj;
                return;
            case 17:
                this.A05 = (Boolean) obj;
                return;
            case 18:
                this.A0C = (Integer) obj;
                return;
            case 19:
                this.A0H = (byte[]) obj;
                return;
            case 20:
                this.A09 = (Integer) obj;
                return;
            case 21:
                this.A00 = (Bitmap) obj;
                return;
            case 22:
                this.A0I = (float[]) obj;
                return;
            default:
                throw AbstractC50864Ofz.A11("Failed to set photo capture value: ", i);
        }
    }

    public C53731QZu(Rect rect, Rect rect2, int i, int i2) {
        this.A01 = rect;
        this.A0L = rect2;
        this.A0K = i;
        this.A0J = i2;
    }
}
