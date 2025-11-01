package p000X;

/* loaded from: classes6.dex */
public final class DMP implements U9X {
    public boolean A00;
    public final long A01;
    public final C273418w A02;

    public DMP() {
        C273418w c273418wA0B = AbstractC22354AkF.A0B();
        this.A02 = c273418wA0B;
        this.A01 = AbstractC93744aC.A0O(c273418wA0B).generateNewFlowId(231347808);
    }

    @Override // p000X.U9X
    public void AV0(String str, String str2) {
        C24750yX.A0I(str, str2);
        AbstractC93744aC.A0O(this.A02).flowAnnotate(this.A01, str, str2);
    }

    @Override // p000X.U9X
    public void AV3(String str) {
        C24750yX.A0G(str, 0);
        AbstractC93744aC.A0O(this.A02).flowMarkPoint(this.A01, str);
    }
}
