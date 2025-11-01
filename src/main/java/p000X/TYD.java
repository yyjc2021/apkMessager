package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYD implements InterfaceC60150UAu {
    public long A00;
    public AbstractC57330SlU A01;
    public AbstractC57330SlU A02;
    public AbstractC57330SlU A03;
    public InterfaceC60042U5c A04;
    public U7I A05;
    public Object A06;
    public Object A07;

    @Override // p000X.InterfaceC60150UAu
    public long Akn() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60150UAu
    public Object BI2() {
        return this.A07;
    }

    @Override // p000X.InterfaceC60150UAu
    public InterfaceC60042U5c BLY() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60150UAu
    public Object BMi(long j) {
        if (BXd(j)) {
            return this.A07;
        }
        Function1 function1 = ((TYT) this.A04).A00;
        U7I u7i = this.A05;
        AbstractC57330SlU abstractC57330SlU = this.A02;
        AbstractC57330SlU abstractC57330SlU2 = this.A03;
        TYX tyx = (TYX) u7i;
        AbstractC57330SlU abstractC57330SlUA01 = tyx.A01;
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01(abstractC57330SlU);
            tyx.A01 = abstractC57330SlUA01;
        }
        int iA02 = abstractC57330SlUA01.A02();
        int i = 0;
        while (true) {
            if (i < iA02) {
                AbstractC57330SlU abstractC57330SlU3 = tyx.A01;
                if (abstractC57330SlU3 == null) {
                    break;
                }
                InterfaceC60041U5b interfaceC60041U5b = tyx.A03;
                float fA01 = abstractC57330SlU.A01(i);
                float fA012 = abstractC57330SlU2.A01(i);
                long j2 = j / 1000000;
                double dA00 = TCN.A00(((TYS) interfaceC60041U5b).A00, fA012);
                double d = AbstractC57737SuL.A00;
                double d2 = d - 1.0d;
                float fExp = (float) (r0.A00 * r0.A01 * Math.exp((d / d2) * dA00));
                long jExp = (long) (Math.exp(dA00 / d2) * 1000.0d);
                float f = jExp > 0 ? j2 / jExp : 1.0f;
                float fSignum = fExp * Math.signum(fA012);
                float f2 = 1.0f;
                float fA013 = AbstractC066207a.A01(f, 0.0f, 1.0f);
                int i2 = (int) (100.0f * fA013);
                if (i2 < 100) {
                    float f3 = i2 / 100.0f;
                    int i3 = i2 + 1;
                    float[] fArr = AbstractC57735SuJ.A00;
                    float f4 = fArr[i2];
                    f2 = ((fA013 - f3) * ((fArr[i3] - f4) / ((i3 / 100.0f) - f3))) + f4;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC57330SlU3.A04(i, fA01 + (fSignum * f2));
                i++;
            } else {
                AbstractC57330SlU abstractC57330SlU4 = tyx.A01;
                if (abstractC57330SlU4 != null) {
                    return function1.invoke(abstractC57330SlU4);
                }
            }
        }
        C24750yX.A0O("valueVector");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60150UAu
    public AbstractC57330SlU BMx(long j) {
        return !BXd(j) ? this.A05.BMw(this.A02, this.A03, j) : this.A01;
    }

    @Override // p000X.InterfaceC60150UAu
    public /* synthetic */ boolean BXd(long j) {
        return j >= this.A00;
    }

    @Override // p000X.InterfaceC60150UAu
    public boolean BYJ() {
        return false;
    }
}
