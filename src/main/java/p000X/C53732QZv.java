package p000X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import redex.C$StoreFenceHelper;

/* renamed from: X.QZv */
/* loaded from: classes10.dex */
public final class C53732QZv {
    public static final C52379PmH A0M;
    public static final C52379PmH A0N;
    public static final C52379PmH A0O;
    public static final C52379PmH A0P;
    public static final QFg A0Q;
    public static final QFg A0R;
    public static final QFg A0S;
    public static final QFg A0T;
    public static final QFg A0U;
    public static final QFg A0V;
    public static final QFg A0W;
    public static final QFg A0X;
    public static final QFg A0Y;
    public static final QFg A0Z;
    public static final QFg A0a;
    public static final QFg A0b;
    public static final QFg A0c;
    public static final QFg A0d;
    public static final QFg A0e;
    public static final QFg A0f;
    public static final QFg A0g;
    public static final QFg A0h;
    public static final QFg A0i;
    public final int A00;
    public final int A01;
    public final Bitmap A02;
    public final Rect A03;
    public final Rect A04;
    public final Rect A05;
    public final C53726QZp A06;
    public final C53732QZv A07;
    public final Boolean A08;
    public final Float A09;
    public final Float A0A;
    public final Integer A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Long A0H;
    public final Long A0I;
    public final byte[] A0J;
    public final byte[] A0K;
    public final float[] A0L;

    static {
        C52379PmH c52379PmH = new C52379PmH();
        c52379PmH.A00 = 4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0O = c52379PmH;
        C52379PmH c52379PmH2 = new C52379PmH();
        c52379PmH2.A00 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0P = c52379PmH2;
        C52379PmH c52379PmH3 = new C52379PmH();
        c52379PmH3.A00 = 5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0N = c52379PmH3;
        C52379PmH c52379PmH4 = new C52379PmH();
        c52379PmH4.A00 = 6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0M = c52379PmH4;
        A0a = new QFg(0);
        A0f = new QFg(19);
        A0b = new QFg(1);
        A0h = new QFg(2);
        A0V = new QFg(7);
        A0d = new QFg(8);
        A0Q = new QFg(9);
        A0R = new QFg(10);
        A0X = new QFg(11);
        A0Y = new QFg(12);
        A0T = new QFg(13);
        A0S = new QFg(14);
        A0e = new QFg(15);
        A0i = new QFg(16);
        A0U = new QFg(17);
        A0g = new QFg(18);
        A0W = new QFg(20);
        A0Z = new QFg(21);
        A0c = new QFg(22);
    }

    public C53732QZv(C53731QZu c53731QZu) {
        this.A03 = c53731QZu.A01;
        this.A04 = c53731QZu.A0L;
        this.A01 = c53731QZu.A0K;
        this.A00 = c53731QZu.A0J;
        this.A0J = c53731QZu.A0G;
        this.A0K = c53731QZu.A0H;
        this.A06 = c53731QZu.A03;
        this.A05 = c53731QZu.A02;
        this.A0H = c53731QZu.A0E;
        this.A0D = c53731QZu.A0A;
        this.A09 = c53731QZu.A06;
        this.A0B = c53731QZu.A08;
        this.A0A = c53731QZu.A07;
        this.A0I = c53731QZu.A0F;
        this.A07 = c53731QZu.A04;
        this.A0E = c53731QZu.A0B;
        this.A0G = c53731QZu.A0D;
        this.A08 = c53731QZu.A05;
        this.A0F = c53731QZu.A0C;
        this.A0C = c53731QZu.A09;
        this.A02 = c53731QZu.A00;
        this.A0L = c53731QZu.A0I;
    }

    public Object A00(C52379PmH c52379PmH) {
        int i;
        int i2 = c52379PmH.A00;
        if (i2 == 3) {
            return this.A04;
        }
        if (i2 == 4) {
            return this.A03;
        }
        if (i2 == 5) {
            i = this.A01;
        } else {
            if (i2 != 6) {
                throw AbstractC50864Ofz.A11("Invalid required photo capture result key: ", i2);
            }
            i = this.A00;
        }
        return Integer.valueOf(i);
    }

    public Object A01(QFg qFg) {
        int i = qFg.A00;
        if (i == 0) {
            return this.A0J;
        }
        if (i == 1) {
            return this.A06;
        }
        if (i == 2) {
            return this.A05;
        }
        if (i == 3) {
            return this.A04;
        }
        switch (i) {
            case 7:
                return this.A0H;
            case 8:
                return this.A0D;
            case 9:
                return this.A09;
            case 10:
                return this.A0B;
            case 11:
                return this.A0A;
            case 12:
                return this.A0I;
            case 13:
                return null;
            case 14:
                return this.A07;
            case 15:
                return this.A0E;
            case 16:
                return this.A0G;
            case 17:
                return this.A08;
            case 18:
                return this.A0F;
            case 19:
                return this.A0K;
            case 20:
                return this.A0C;
            case 21:
                return this.A02;
            case 22:
                return this.A0L;
            default:
                throw AbstractC50864Ofz.A11("Invalid photo capture result key: ", i);
        }
    }
}
