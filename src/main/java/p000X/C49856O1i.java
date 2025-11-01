package p000X;

/* renamed from: X.O1i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49856O1i implements OXB {
    public final /* synthetic */ OXB A00;
    public final /* synthetic */ C48294Mym A01;
    public final /* synthetic */ String A02;

    public C49856O1i(OXB oxb, C48294Mym c48294Mym, String str) {
        this.A00 = oxb;
        this.A01 = c48294Mym;
        this.A02 = str;
    }

    @Override // p000X.OXB
    public void CN7(Boolean bool, Integer num, Throwable th) {
        this.A00.CN7(bool, num, th);
    }

    @Override // p000X.OXB
    public void CN9(String str) {
        this.A00.CN9(str);
        C48294Mym c48294Mym = this.A01;
        c48294Mym.A00.remove(this.A02);
    }
}
