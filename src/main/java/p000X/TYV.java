package p000X;

/* loaded from: classes11.dex */
public final class TYV implements InterfaceC60137UAc {
    public long A00;
    public InterfaceC60158UBn A01;
    public Integer A02;

    @Override // p000X.InterfaceC60137UAc
    public long Akp(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return Long.MAX_VALUE;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ AbstractC57330SlU AmI(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, Long.MAX_VALUE);
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMk(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        long j2;
        AbstractC57330SlU abstractC57330SlUBMv = abstractC57330SlU3;
        InterfaceC60158UBn interfaceC60158UBn = this.A01;
        if (j <= 0) {
            j2 = 0;
        } else {
            long j3 = this.A00;
            long j4 = j / j3;
            j2 = (this.A02 == C0RG.A00 || j4 % 2 == 0) ? j - (j4 * j3) : ((j4 + 1) * j3) - j;
        }
        long j5 = this.A00;
        if (j > j5) {
            abstractC57330SlUBMv = interfaceC60158UBn.BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlUBMv, j5);
        }
        return interfaceC60158UBn.BMk(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlUBMv, j2);
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMv(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        long j2;
        AbstractC57330SlU abstractC57330SlUBMv = abstractC57330SlU3;
        InterfaceC60158UBn interfaceC60158UBn = this.A01;
        if (j <= 0) {
            j2 = 0;
        } else {
            long j3 = this.A00;
            long j4 = j / j3;
            j2 = (this.A02 == C0RG.A00 || j4 % 2 == 0) ? j - (j4 * j3) : ((j4 + 1) * j3) - j;
        }
        long j5 = this.A00;
        if (j > j5) {
            abstractC57330SlUBMv = interfaceC60158UBn.BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlUBMv, j5);
        }
        return interfaceC60158UBn.BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlUBMv, j2);
    }

    @Override // p000X.InterfaceC60137UAc
    public boolean BYJ() {
        return true;
    }
}
