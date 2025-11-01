package p000X;

/* loaded from: classes11.dex */
public final class TYW implements InterfaceC60137UAc {
    public U7G A00;
    public AbstractC57330SlU A01;
    public AbstractC57330SlU A02;
    public AbstractC57330SlU A03;

    @Override // p000X.InterfaceC60137UAc
    public long Akp(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        int iA02 = abstractC57330SlU.A02();
        long jMax = 0;
        for (int i = 0; i < iA02; i++) {
            jMax = Math.max(jMax, this.A00.AW0(i).Ako(abstractC57330SlU.A01(i), abstractC57330SlU2.A01(i), abstractC57330SlU3.A01(i)));
        }
        return jMax;
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU AmI(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        AbstractC57330SlU abstractC57330SlUA01 = this.A01;
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01(abstractC57330SlU3);
            this.A01 = abstractC57330SlUA01;
        }
        int iA02 = abstractC57330SlUA01.A02();
        int i = 0;
        while (true) {
            if (i < iA02) {
                AbstractC57330SlU abstractC57330SlU4 = this.A01;
                if (abstractC57330SlU4 == null) {
                    break;
                }
                abstractC57330SlU4.A04(i, this.A00.AW0(i).AmH(abstractC57330SlU.A01(i), abstractC57330SlU2.A01(i), abstractC57330SlU3.A01(i)));
                i++;
            } else {
                AbstractC57330SlU abstractC57330SlU5 = this.A01;
                if (abstractC57330SlU5 != null) {
                    return abstractC57330SlU5;
                }
            }
        }
        C24750yX.A0O("endVelocityVector");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMk(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        AbstractC57330SlU abstractC57330SlUA01 = this.A02;
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01(abstractC57330SlU);
            this.A02 = abstractC57330SlUA01;
        }
        int iA02 = abstractC57330SlUA01.A02();
        int i = 0;
        while (true) {
            if (i < iA02) {
                AbstractC57330SlU abstractC57330SlU4 = this.A02;
                if (abstractC57330SlU4 == null) {
                    break;
                }
                abstractC57330SlU4.A04(i, this.A00.AW0(i).BMj(abstractC57330SlU.A01(i), abstractC57330SlU2.A01(i), abstractC57330SlU3.A01(i), j));
                i++;
            } else {
                AbstractC57330SlU abstractC57330SlU5 = this.A02;
                if (abstractC57330SlU5 != null) {
                    return abstractC57330SlU5;
                }
            }
        }
        C24750yX.A0O("valueVector");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMv(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        AbstractC57330SlU abstractC57330SlUA01 = this.A03;
        if (abstractC57330SlUA01 == null) {
            abstractC57330SlUA01 = THY.A01(abstractC57330SlU3);
            this.A03 = abstractC57330SlUA01;
        }
        int iA02 = abstractC57330SlUA01.A02();
        int i = 0;
        while (true) {
            if (i < iA02) {
                AbstractC57330SlU abstractC57330SlU4 = this.A03;
                if (abstractC57330SlU4 == null) {
                    break;
                }
                abstractC57330SlU4.A04(i, this.A00.AW0(i).BMu(abstractC57330SlU.A01(i), abstractC57330SlU2.A01(i), abstractC57330SlU3.A01(i), j));
                i++;
            } else {
                AbstractC57330SlU abstractC57330SlU5 = this.A03;
                if (abstractC57330SlU5 != null) {
                    return abstractC57330SlU5;
                }
            }
        }
        C24750yX.A0O("velocityVector");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ boolean BYJ() {
        return false;
    }
}
