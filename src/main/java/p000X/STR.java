package p000X;

/* loaded from: classes11.dex */
public final class STR extends AbstractC59549Ts9 {
    public S0C A00;
    public C59550TsA A01;
    public C59550TsA A02;
    public STU A03;
    public volatile boolean A04;

    @Override // p000X.InterfaceC60122U8z
    public void dispose() throws Throwable {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        this.A01.dispose();
    }
}
