package p000X;

/* loaded from: classes11.dex */
public final class TYE implements InterfaceC60150UAu {
    public long A00;
    public AbstractC57330SlU A01;
    public AbstractC57330SlU A02;
    public AbstractC57330SlU A03;
    public Object A04;
    public Object A05;
    public final AbstractC57330SlU A06;
    public final InterfaceC60042U5c A07;
    public final InterfaceC60137UAc A08;

    public TYE(U7F u7f, AbstractC57330SlU abstractC57330SlU, InterfaceC60042U5c interfaceC60042U5c, Object obj, Object obj2) {
        this.A08 = u7f.DKI(interfaceC60042U5c);
        this.A07 = interfaceC60042U5c;
        this.A05 = obj2;
        this.A04 = obj;
        this.A02 = (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(obj);
        this.A03 = (AbstractC57330SlU) ((TYT) this.A07).A01.invoke(obj2);
        this.A06 = abstractC57330SlU != null ? THY.A00(abstractC57330SlU) : THY.A01((AbstractC57330SlU) ((TYT) this.A07).A01.invoke(obj));
        this.A00 = -1L;
    }

    @Override // p000X.InterfaceC60150UAu
    public long Akn() {
        long j = this.A00;
        if (j >= 0) {
            return j;
        }
        long jAkp = this.A08.Akp(this.A02, this.A03, this.A06);
        this.A00 = jAkp;
        return jAkp;
    }

    @Override // p000X.InterfaceC60150UAu
    public Object BI2() {
        return this.A05;
    }

    @Override // p000X.InterfaceC60150UAu
    public InterfaceC60042U5c BLY() {
        return this.A07;
    }

    @Override // p000X.InterfaceC60150UAu
    public Object BMi(long j) {
        if (BXd(j)) {
            return this.A05;
        }
        AbstractC57330SlU abstractC57330SlUBMk = this.A08.BMk(this.A02, this.A03, this.A06, j);
        int iA02 = abstractC57330SlUBMk.A02();
        for (int i = 0; i < iA02; i++) {
            if (Float.isNaN(abstractC57330SlUBMk.A01(i))) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("AnimationVector cannot contain a NaN. ");
                sbA0k.append(abstractC57330SlUBMk);
                sbA0k.append(". Animation: ");
                sbA0k.append(this);
                sbA0k.append(", playTimeNanos: ");
                sbA0k.append(j);
                throw AbstractC50864Ofz.A0q(sbA0k);
            }
        }
        return ((TYT) this.A07).A00.invoke(abstractC57330SlUBMk);
    }

    @Override // p000X.InterfaceC60150UAu
    public AbstractC57330SlU BMx(long j) {
        if (!BXd(j)) {
            return this.A08.BMv(this.A02, this.A03, this.A06, j);
        }
        AbstractC57330SlU abstractC57330SlU = this.A01;
        if (abstractC57330SlU != null) {
            return abstractC57330SlU;
        }
        AbstractC57330SlU abstractC57330SlUAmI = this.A08.AmI(this.A02, this.A03, this.A06);
        this.A01 = abstractC57330SlUAmI;
        return abstractC57330SlUAmI;
    }

    @Override // p000X.InterfaceC60150UAu
    public /* synthetic */ boolean BXd(long j) {
        return j >= Akn();
    }

    @Override // p000X.InterfaceC60150UAu
    public boolean BYJ() {
        return this.A08.BYJ();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TargetBasedAnimation: ");
        sbA0k.append(this.A04);
        sbA0k.append(AnonymousClass000.A00(33));
        sbA0k.append(this.A05);
        sbA0k.append(",initial velocity: ");
        sbA0k.append(this.A06);
        sbA0k.append(", duration: ");
        sbA0k.append(Akn() / 1000000);
        sbA0k.append(" ms,animationSpec: ");
        return AnonymousClass001.A0b(this.A08, sbA0k);
    }
}
