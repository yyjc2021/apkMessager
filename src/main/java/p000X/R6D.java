package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;

/* loaded from: classes10.dex */
public final class R6D implements InterfaceC55910RsC, InterfaceC55911RsD, InterfaceC55684Rml {
    public int A00;
    public int A01;
    public RectF A02;
    public InterfaceC55992Rtt A03;
    public InterfaceC55685Rmm A04;
    public int A05;
    public boolean A06;
    public final InterfaceC22256Aic A07;
    public final AbstractC54072Qnj A08;
    public final C54443R6b A0A;
    public final C54442R6a A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final float[] A0E = AbstractC50863Ofy.A1Y();
    public final InterfaceC22161Agp A09 = new R39(this);

    public R6D(InterfaceC22256Aic interfaceC22256Aic, boolean z, boolean z2) {
        this.A07 = interfaceC22256Aic;
        C54443R6b c54443R6b = new C54443R6b();
        this.A0A = c54443R6b;
        C54442R6a c54442R6a = new C54442R6a();
        this.A0B = c54442R6a;
        c54442R6a.A00 = c54443R6b;
        this.A08 = new C51793P2y();
        this.A0D = z;
        this.A0C = z2;
    }

    public InterfaceC55999Ru2 A00() {
        C54443R6b c54443R6b = this.A0A;
        c54443R6b.A07 = false;
        InterfaceC22256Aic interfaceC22256Aic = this.A07;
        c54443R6b.A04 = interfaceC22256Aic.Apq().A00();
        c54443R6b.A03 = interfaceC22256Aic.BRr() ? interfaceC22256Aic.Apq().A00 : interfaceC22256Aic.Aey().AMT();
        c54443R6b.A09 = null;
        c54443R6b.A08 = null;
        int iAf8 = interfaceC22256Aic.Af8();
        c54443R6b.A00 = iAf8;
        QPw qPw = c54443R6b.A04;
        if (qPw != null) {
            qPw.A02.A00 = iAf8;
        }
        A01();
        return this.A02 != null ? this.A0B : c54443R6b;
    }

    public C53554QNu A01() {
        int i;
        C54443R6b c54443R6b;
        boolean z;
        boolean z2;
        AbstractC54072Qnj abstractC54072Qnj;
        int i2;
        boolean zA1N = AnonymousClass001.A1N(this.A05 % 180);
        InterfaceC22256Aic interfaceC22256Aic = this.A07;
        int iAtR = interfaceC22256Aic.AtR();
        int iAtG = interfaceC22256Aic.AtG();
        int i3 = this.A01;
        if (i3 <= 0 || (i = this.A00) <= 0) {
            i3 = iAtR;
            i = iAtG;
            if (zA1N) {
                i3 = iAtG;
                i = iAtR;
            }
        }
        if (this.A0D) {
            float[] fArr = this.A0E;
            interfaceC22256Aic.BKs(fArr);
            abstractC54072Qnj = this.A08;
            abstractC54072Qnj.A0B(fArr);
            c54443R6b = this.A0A;
            c54443R6b.A00(fArr);
            int i4 = this.A05;
            QPw qPw = c54443R6b.A04;
            if (qPw != null) {
                qPw.A02.A02 = i4;
            }
            if (this.A0C) {
                i2 = iAtR;
            } else {
                i2 = iAtG;
                if (!zA1N) {
                    i2 = iAtR;
                    iAtR = iAtG;
                }
                iAtG = iAtR;
                i4 = 0;
            }
            abstractC54072Qnj.A0A(i2, iAtG, i3, i, i4, false, false);
        } else {
            c54443R6b = this.A0A;
            c54443R6b.A00(this.A0E);
            int i5 = this.A05;
            QPw qPw2 = c54443R6b.A04;
            if (qPw2 != null) {
                qPw2.A02.A02 = i5;
            }
            if (zA1N) {
                z = this.A06;
                z2 = false;
            } else {
                z = false;
                z2 = this.A06;
            }
            abstractC54072Qnj = this.A08;
            abstractC54072Qnj.A0A(iAtR, iAtG, i3, i, i5, z, z2);
        }
        C53554QNu c53554QNuA09 = abstractC54072Qnj.A09();
        c54443R6b.A05 = c53554QNuA09;
        RectF rectF = this.A02;
        if (rectF == null) {
            return c53554QNuA09;
        }
        float f = c53554QNuA09.A01;
        int iA0A = AbstractC36435HSq.A0A(f, rectF.left);
        int iA0A2 = AbstractC36435HSq.A0A(c53554QNuA09.A00, rectF.top);
        int iA0A3 = AbstractC36435HSq.A0A(f, rectF.width());
        int iA0A4 = AbstractC36435HSq.A0A(c53554QNuA09.A00, this.A02.height());
        C54442R6a c54442R6a = this.A0B;
        c54442R6a.A00(1.0f, 1.0f, 0.0f, iA0A, iA0A2, iA0A3, iA0A4);
        return c54442R6a.BOC();
    }

    public void A02(int i, boolean z) {
        float[] fArr = this.A0E;
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, -i, 0.0f, 0.0f, -1.0f);
        Matrix.scaleM(fArr, 0, 1.0f, z ? -1.0f : 1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        this.A05 = i;
        this.A06 = z;
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A03 = interfaceC55992Rtt;
        this.A07.BTK(this.A09);
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        this.A07.destroy();
        this.A03 = null;
    }

    @Override // p000X.InterfaceC55911RsD
    public /* synthetic */ InterfaceC55999Ru2 Apr(Long l) {
        return A00();
    }

    @Override // p000X.InterfaceC55911RsD
    public int AtD() {
        return this.A07.Af8();
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55911RsD
    public void Czg(C52376PmE c52376PmE) {
        this.A0A.A06 = c52376PmE;
    }

    @Override // p000X.InterfaceC55911RsD
    public void D1y(InterfaceC55685Rmm interfaceC55685Rmm) {
        this.A04 = interfaceC55685Rmm;
    }

    @Override // p000X.InterfaceC55684Rml
    public C53554QNu DIF(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.A01 = i3;
        this.A00 = i4;
        C53554QNu c53554QNuA01 = A01();
        C06D.A02(c53554QNuA01);
        return c53554QNuA01;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        this.A07.release();
    }
}
