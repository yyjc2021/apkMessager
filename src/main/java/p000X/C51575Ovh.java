package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ovh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51575Ovh extends AbstractC50929OhB {
    public AbstractC50930OhC A00;
    public AbstractC50930OhC A01;
    public AbstractC50930OhC A02;
    public AbstractC50930OhC A03;
    public AbstractC50930OhC A04;
    public AbstractC50930OhC A05;
    public AbstractC50930OhC A06;
    public AbstractC50930OhC A07;
    public AbstractC50930OhC A08;
    public AbstractC50930OhC A09;
    public final Matrix A0A;
    public final Paint A0B;
    public final Paint A0C;
    public final RectF A0D;
    public final AnonymousClass033 A0E;
    public final C111875Me A0F;
    public final C5MC A0G;
    public final C51568Ova A0H;
    public final StringBuilder A0I;
    public final List A0J;
    public final Map A0K;

    public C51575Ovh(C5MC c5mc, C5NA c5na) {
        super(c5mc, c5na);
        this.A0I = AnonymousClass001.A0l(2);
        this.A0D = AbstractC36435HSq.A0a();
        this.A0A = AbstractC36435HSq.A0T();
        this.A0B = new C51333Oqx(this);
        this.A0C = new C51334Oqy(this);
        this.A0K = AnonymousClass001.A0w();
        this.A0E = new AnonymousClass033();
        this.A0J = AnonymousClass001.A0t();
        this.A0G = c5mc;
        this.A0F = c5na.A09;
        C51568Ova c51568Ova = new C51568Ova(c5na.A0B.A00);
        this.A0H = c51568Ova;
        c51568Ova.A0B(this);
        A0A(c51568Ova);
        C52582Ppp c52582Ppp = c5na.A0C;
        if (c52582Ppp != null) {
            C5NN c5nn = c52582Ppp.A00;
            if (c5nn != null) {
                C60B c60b = new C60B(c5nn.A00);
                this.A00 = c60b;
                c60b.A0B(this);
                A0A(this.A00);
            }
            C5NN c5nn2 = c52582Ppp.A01;
            if (c5nn2 != null) {
                C60B c60b2 = new C60B(c5nn2.A00);
                this.A02 = c60b2;
                c60b2.A0B(this);
                A0A(this.A02);
            }
            C5N0 c5n0 = c52582Ppp.A02;
            if (c5n0 != null) {
                C127705zx c127705zxA02 = AbstractC50930OhC.A02(c5n0);
                this.A04 = c127705zxA02;
                c127705zxA02.A0B(this);
                A0A(this.A04);
            }
            C5N0 c5n02 = c52582Ppp.A03;
            if (c5n02 != null) {
                C127705zx c127705zxA022 = AbstractC50930OhC.A02(c5n02);
                this.A07 = c127705zxA022;
                c127705zxA022.A0B(this);
                A0A(this.A07);
            }
        }
    }

    public static List A01(C52525Pos c52525Pos, C51575Ovh c51575Ovh, String str, float f, float f2, float f3, boolean z) {
        float fMeasureText;
        float f4 = 0.0f;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        float f5 = 0.0f;
        int i3 = 0;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                C7T6 c7t6 = (C7T6) AbstractC07690Bw.A00(c51575Ovh.A0F.A07, AbstractC93734aB.A05(c52525Pos.A02, AnonymousClass001.A04(c52525Pos.A01, cCharAt * 31)));
                if (c7t6 != null) {
                    fMeasureText = ((float) c7t6.A01) * f2 * AbstractC111935Mk.A00();
                }
            } else {
                fMeasureText = c51575Ovh.A0B.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                i3 = i4;
                f5 = f7;
                z2 = false;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                List list = c51575Ovh.A0J;
                for (int size = list.size(); size < i; size++) {
                    list.add(new QH8());
                }
                QH8 qh8 = (QH8) list.get(i - 1);
                if (i3 == i2) {
                    qh8.A01 = str.substring(i2, i4).trim();
                    qh8.A00 = (f4 - f7) - ((r2.length() - r0.length()) * f6);
                    i2 = i4;
                    i3 = i4;
                    f4 = f7;
                    f5 = f7;
                } else {
                    qh8.A01 = str.substring(i2, i3 - 1).trim();
                    qh8.A00 = ((f4 - f5) - ((r0.length() - r2.length()) * f6)) - f6;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            List list2 = c51575Ovh.A0J;
            for (int size2 = list2.size(); size2 < i; size2++) {
                list2.add(new QH8());
            }
            QH8 qh82 = (QH8) list2.get(i - 1);
            qh82.A01 = str.substring(i2);
            qh82.A00 = f4;
        }
        return c51575Ovh.A0J.subList(0, i);
    }

    public static void A02(Canvas canvas, Paint paint, Path path) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawPath(path, paint);
        }
    }

    public static void A04(Canvas canvas, Paint paint, String str) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
        }
    }

    public static boolean A05(Canvas canvas, C53565QOh c53565QOh, C51575Ovh c51575Ovh, float f, int i) {
        float f2;
        float f3;
        PointF pointF = c53565QOh.A07;
        PointF pointF2 = c53565QOh.A08;
        float fA00 = AbstractC111935Mk.A00();
        float f4 = (i * c53565QOh.A01 * fA00) + (pointF == null ? 0.0f : (c53565QOh.A01 * fA00) + pointF.y);
        if (!c51575Ovh.A0G.A0L || pointF2 == null) {
            f2 = pointF == null ? 0.0f : pointF.x;
        } else {
            if (pointF != null) {
                if (f4 >= pointF.y + pointF2.y + c53565QOh.A02) {
                    return false;
                }
            }
        }
        float f5 = pointF2 != null ? pointF2.x : 0.0f;
        int iIntValue = c53565QOh.A09.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                f3 = f2 + f5;
            } else {
                if (iIntValue != 2) {
                    return true;
                }
                f3 = f2 + (f5 / 2.0f);
                f /= 2.0f;
            }
            f2 = f3 - f;
        }
        canvas.translate(f2, f4);
        return true;
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        AbstractC50930OhC abstractC50930OhC;
        super.A7t(c50936OhI, obj);
        if (obj == InterfaceC127285z9.A0a) {
            AbstractC50930OhC abstractC50930OhC2 = this.A01;
            if (abstractC50930OhC2 != null) {
                super.A0K.remove(abstractC50930OhC2);
            }
            if (c50936OhI == null) {
                this.A01 = null;
                return;
            }
            AnonymousClass600 anonymousClass600 = new AnonymousClass600(c50936OhI, null);
            this.A01 = anonymousClass600;
            anonymousClass600.A0B(this);
            abstractC50930OhC = this.A01;
        } else if (obj == InterfaceC127285z9.A0d) {
            AbstractC50930OhC abstractC50930OhC3 = this.A03;
            if (abstractC50930OhC3 != null) {
                super.A0K.remove(abstractC50930OhC3);
            }
            if (c50936OhI == null) {
                this.A03 = null;
                return;
            }
            AnonymousClass600 anonymousClass6002 = new AnonymousClass600(c50936OhI, null);
            this.A03 = anonymousClass6002;
            anonymousClass6002.A0B(this);
            abstractC50930OhC = this.A03;
        } else if (obj == InterfaceC127285z9.A0P) {
            AbstractC50930OhC abstractC50930OhC4 = this.A05;
            if (abstractC50930OhC4 != null) {
                super.A0K.remove(abstractC50930OhC4);
            }
            if (c50936OhI == null) {
                this.A05 = null;
                return;
            }
            AnonymousClass600 anonymousClass6003 = new AnonymousClass600(c50936OhI, null);
            this.A05 = anonymousClass6003;
            anonymousClass6003.A0B(this);
            abstractC50930OhC = this.A05;
        } else if (obj == InterfaceC127285z9.A0R) {
            AbstractC50930OhC abstractC50930OhC5 = this.A08;
            if (abstractC50930OhC5 != null) {
                super.A0K.remove(abstractC50930OhC5);
            }
            if (c50936OhI == null) {
                this.A08 = null;
                return;
            }
            AnonymousClass600 anonymousClass6004 = new AnonymousClass600(c50936OhI, null);
            this.A08 = anonymousClass6004;
            anonymousClass6004.A0B(this);
            abstractC50930OhC = this.A08;
        } else if (obj == InterfaceC127285z9.A0Q) {
            AbstractC50930OhC abstractC50930OhC6 = this.A06;
            if (abstractC50930OhC6 != null) {
                super.A0K.remove(abstractC50930OhC6);
            }
            if (c50936OhI == null) {
                this.A06 = null;
                return;
            }
            AnonymousClass600 anonymousClass6005 = new AnonymousClass600(c50936OhI, null);
            this.A06 = anonymousClass6005;
            anonymousClass6005.A0B(this);
            abstractC50930OhC = this.A06;
        } else {
            if (obj != InterfaceC127285z9.A08) {
                if (obj == "dynamic_text") {
                    this.A0H.A0D(c50936OhI);
                    return;
                }
                return;
            }
            AbstractC50930OhC abstractC50930OhC7 = this.A09;
            if (abstractC50930OhC7 != null) {
                super.A0K.remove(abstractC50930OhC7);
            }
            if (c50936OhI == null) {
                this.A09 = null;
                return;
            }
            AnonymousClass600 anonymousClass6006 = new AnonymousClass600(c50936OhI, null);
            this.A09 = anonymousClass6006;
            anonymousClass6006.A0B(this);
            abstractC50930OhC = this.A09;
        }
        A0A(abstractC50930OhC);
    }

    @Override // p000X.AbstractC50929OhB, p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        super.AcQ(matrix, rectF, z);
        C111875Me c111875Me = this.A0F;
        rectF.set(0.0f, 0.0f, c111875Me.A05.width(), c111875Me.A05.height());
    }
}
