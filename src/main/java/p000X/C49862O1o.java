package p000X;

/* renamed from: X.O1o, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49862O1o implements OVC {
    public final /* synthetic */ C46983MZd A00;
    public final /* synthetic */ N3G A01;

    public C49862O1o(C46983MZd c46983MZd, N3G n3g) {
        this.A00 = c46983MZd;
        this.A01 = n3g;
    }

    @Override // p000X.OVC
    public /* bridge */ /* synthetic */ void CQ7(Object obj, Throwable th) {
        String str = (String) obj;
        C46983MZd c46983MZd = this.A00;
        C48170MvC c48170MvC = c46983MZd.A02.A02;
        c48170MvC.A03.remove(this.A01);
        if (str != null) {
            c46983MZd.A01.CN9(str);
            return;
        }
        OX8 ox8 = c46983MZd.A01;
        if (th == null) {
            th = new C46677MLf("An unknown error was thrown during the authorization process");
        }
        ox8.CN8(th);
    }
}
