package p000X;

/* renamed from: X.7cU */
/* loaded from: classes4.dex */
public final class C158747cU implements U9X {
    public final long A00;
    public final C273418w A01;

    public C158747cU() {
        C273418w c273418wA00 = C273518x.A00(65687);
        this.A01 = c273418wA00;
        this.A00 = AbstractC93744aC.A0O(c273418wA00).generateNewFlowId(231351591);
    }

    @Override // p000X.U9X
    public void AV0(String str, String str2) {
        C24750yX.A0I(str, str2);
        AbstractC93744aC.A0O(this.A01).flowAnnotate(this.A00, str, str2);
    }

    @Override // p000X.U9X
    public void AV3(String str) {
        C24750yX.A0G(str, 0);
        AbstractC93744aC.A0O(this.A01).flowMarkPoint(this.A00, str);
    }
}
