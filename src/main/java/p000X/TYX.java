package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYX implements U7I {
    public AbstractC57330SlU A00;
    public AbstractC57330SlU A01;
    public AbstractC57330SlU A02;
    public InterfaceC60041U5b A03;

    @Override // p000X.U7I
    public AbstractC57330SlU BMw(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, long j) {
        AbstractC57330SlU abstractC57330SlUA01 = this.A02;
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01(abstractC57330SlU);
            this.A02 = abstractC57330SlUA01;
        }
        int iA02 = abstractC57330SlUA01.A02();
        int i = 0;
        while (true) {
            if (i < iA02) {
                AbstractC57330SlU abstractC57330SlU3 = this.A02;
                if (abstractC57330SlU3 == null) {
                    break;
                }
                InterfaceC60041U5b interfaceC60041U5b = this.A03;
                float fA01 = abstractC57330SlU2.A01(i);
                long j2 = j / 1000000;
                double dA00 = TCN.A00(((TYS) interfaceC60041U5b).A00, fA01);
                double d = AbstractC57737SuL.A00;
                double d2 = d - 1.0d;
                float fExp = (float) (r0.A00 * r0.A01 * Math.exp((d / d2) * dA00));
                long jExp = (long) (Math.exp(dA00 / d2) * 1000.0d);
                float f = 0.0f;
                int iA01 = (int) (AbstractC066207a.A01(jExp > 0 ? j2 / jExp : 1.0f, 0.0f, 1.0f) * 100.0f);
                if (iA01 < 100) {
                    int i2 = iA01 + 1;
                    float[] fArr = AbstractC57735SuJ.A00;
                    f = (fArr[i2] - fArr[iA01]) / ((i2 / 100.0f) - (iA01 / 100.0f));
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC57330SlU3.A04(i, (((f * Math.signum(fA01)) * fExp) / jExp) * 1000.0f);
                i++;
            } else {
                AbstractC57330SlU abstractC57330SlU4 = this.A02;
                if (abstractC57330SlU4 != null) {
                    return abstractC57330SlU4;
                }
            }
        }
        C24750yX.A0O("velocityVector");
        throw C0RU.createAndThrow();
    }
}
