package p000X;

/* renamed from: X.O3d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49901O3d implements OVU {
    public final /* synthetic */ C47907MqH A00;
    public final /* synthetic */ String A01;

    public C49901O3d(C47907MqH c47907MqH, String str) {
        this.A00 = c47907MqH;
        this.A01 = str;
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        C24750yX.A0G(exc, 0);
        C47907MqH c47907MqH = this.A00;
        exc.getMessage();
        String str = this.A01;
        C24750yX.A0F(str);
        C24750yX.A0G(str, 1);
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A02("FAILED");
        c36443HSzA0Y.A04(str, 1);
        AbstractC36680HbT.A00(c47907MqH.A00, AbstractC44810L6p.A0a(c36443HSzA0Y, null, 2), c47907MqH.A01);
    }
}
