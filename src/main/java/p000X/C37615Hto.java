package p000X;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* renamed from: X.Hto, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37615Hto extends AbstractC40270J7p {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public int A07;
    public String A08;
    public int[] A09;
    public final Matrix A0A;
    public final Matrix A0B;
    public final ArrayList A0C;

    /* JADX WARN: Multi-variable type inference failed */
    public C37615Hto(C06A c06a, C37615Hto c37615Hto) {
        C37616Htp c37616Htp;
        this.A0B = AbstractC36435HSq.A0T();
        this.A0C = AnonymousClass001.A0t();
        this.A02 = 0.0f;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A03 = 1.0f;
        this.A04 = 1.0f;
        this.A05 = 0.0f;
        this.A06 = 0.0f;
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        this.A0A = matrixA0T;
        this.A08 = null;
        this.A02 = c37615Hto.A02;
        this.A00 = c37615Hto.A00;
        this.A01 = c37615Hto.A01;
        this.A03 = c37615Hto.A03;
        this.A04 = c37615Hto.A04;
        this.A05 = c37615Hto.A05;
        this.A06 = c37615Hto.A06;
        this.A09 = c37615Hto.A09;
        String str = c37615Hto.A08;
        this.A08 = str;
        this.A07 = c37615Hto.A07;
        if (str != null) {
            c06a.put(str, this);
        }
        matrixA0T.set(c37615Hto.A0A);
        ArrayList arrayList = c37615Hto.A0C;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C37615Hto) {
                this.A0C.add(new C37615Hto(c06a, (C37615Hto) obj));
            } else {
                if (obj instanceof C37617Htq) {
                    C37617Htq c37617Htq = (C37617Htq) obj;
                    C37617Htq c37617Htq2 = new C37617Htq();
                    ((AbstractC37618Htr) c37617Htq2).A03 = null;
                    ((AbstractC37618Htr) c37617Htq2).A01 = 0;
                    ((AbstractC37618Htr) c37617Htq2).A02 = ((AbstractC37618Htr) c37617Htq).A02;
                    ((AbstractC37618Htr) c37617Htq2).A00 = ((AbstractC37618Htr) c37617Htq).A00;
                    ((AbstractC37618Htr) c37617Htq2).A03 = AbstractC37618Htr.A00(((AbstractC37618Htr) c37617Htq).A03);
                    c37617Htq2.A03 = 0.0f;
                    c37617Htq2.A01 = 1.0f;
                    c37617Htq2.A00 = 1.0f;
                    c37617Htq2.A06 = 0.0f;
                    c37617Htq2.A04 = 1.0f;
                    c37617Htq2.A05 = 0.0f;
                    c37617Htq2.A07 = Paint.Cap.BUTT;
                    c37617Htq2.A08 = Paint.Join.MITER;
                    c37617Htq2.A02 = 4.0f;
                    c37617Htq2.A0B = c37617Htq.A0B;
                    c37617Htq2.A0A = c37617Htq.A0A;
                    c37617Htq2.A03 = c37617Htq.A03;
                    c37617Htq2.A01 = c37617Htq.A01;
                    c37617Htq2.A09 = c37617Htq.A09;
                    ((AbstractC37618Htr) c37617Htq2).A01 = ((AbstractC37618Htr) c37617Htq).A01;
                    c37617Htq2.A00 = c37617Htq.A00;
                    c37617Htq2.A06 = c37617Htq.A06;
                    c37617Htq2.A04 = c37617Htq.A04;
                    c37617Htq2.A05 = c37617Htq.A05;
                    c37617Htq2.A07 = c37617Htq.A07;
                    c37617Htq2.A08 = c37617Htq.A08;
                    c37617Htq2.A02 = c37617Htq.A02;
                    c37616Htp = c37617Htq2;
                } else {
                    if (!(obj instanceof C37616Htp)) {
                        throw AnonymousClass001.A0P("Unknown object in the tree!");
                    }
                    AbstractC37618Htr abstractC37618Htr = (AbstractC37618Htr) obj;
                    C37616Htp c37616Htp2 = new C37616Htp();
                    c37616Htp2.A03 = null;
                    c37616Htp2.A01 = 0;
                    c37616Htp2.A02 = abstractC37618Htr.A02;
                    c37616Htp2.A00 = abstractC37618Htr.A00;
                    c37616Htp2.A03 = AbstractC37618Htr.A00(abstractC37618Htr.A03);
                    c37616Htp = c37616Htp2;
                }
                this.A0C.add(c37616Htp);
                Object obj2 = c37616Htp.A02;
                if (obj2 != null) {
                    c06a.put(obj2, c37616Htp);
                }
            }
        }
    }

    public static void A00(C37615Hto c37615Hto) {
        Matrix matrix = c37615Hto.A0A;
        matrix.reset();
        matrix.postTranslate(-c37615Hto.A00, -c37615Hto.A01);
        matrix.postScale(c37615Hto.A03, c37615Hto.A04);
        matrix.postRotate(c37615Hto.A02, 0.0f, 0.0f);
        matrix.postTranslate(c37615Hto.A05 + c37615Hto.A00, c37615Hto.A06 + c37615Hto.A01);
    }

    public String getGroupName() {
        return this.A08;
    }

    public Matrix getLocalMatrix() {
        return this.A0A;
    }

    public float getPivotX() {
        return this.A00;
    }

    public float getPivotY() {
        return this.A01;
    }

    public float getRotation() {
        return this.A02;
    }

    public float getScaleX() {
        return this.A03;
    }

    public float getScaleY() {
        return this.A04;
    }

    public float getTranslateX() {
        return this.A05;
    }

    public float getTranslateY() {
        return this.A06;
    }

    public void setPivotX(float f) {
        if (f != this.A00) {
            this.A00 = f;
            A00(this);
        }
    }

    public void setPivotY(float f) {
        if (f != this.A01) {
            this.A01 = f;
            A00(this);
        }
    }

    public void setRotation(float f) {
        if (f != this.A02) {
            this.A02 = f;
            A00(this);
        }
    }

    public void setScaleX(float f) {
        if (f != this.A03) {
            this.A03 = f;
            A00(this);
        }
    }

    public void setScaleY(float f) {
        if (f != this.A04) {
            this.A04 = f;
            A00(this);
        }
    }

    public void setTranslateX(float f) {
        if (f != this.A05) {
            this.A05 = f;
            A00(this);
        }
    }

    public void setTranslateY(float f) {
        if (f != this.A06) {
            this.A06 = f;
            A00(this);
        }
    }

    public C37615Hto() {
        this.A0B = AbstractC36435HSq.A0T();
        this.A0C = AnonymousClass001.A0t();
        this.A02 = 0.0f;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A03 = 1.0f;
        this.A04 = 1.0f;
        this.A05 = 0.0f;
        this.A06 = 0.0f;
        this.A0A = AbstractC36435HSq.A0T();
        this.A08 = null;
    }
}
