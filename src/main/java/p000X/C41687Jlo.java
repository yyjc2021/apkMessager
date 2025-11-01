package p000X;

import kotlin.Deprecated;

@Deprecated(message = "Please DO NOT ADD NEW METHODS to WatchConfig. See this post for details: https://fb.workplace.com/groups/165884147430674/permalink/716435922375491")
/* renamed from: X.Jlo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41687Jlo {
    public boolean A00;
    public boolean A01;
    public final C273418w A02;
    public final InterfaceC90164Io A03;
    public final C0K4 A04;

    public C41687Jlo(int i) {
        this.A02 = AbstractC93734aB.A0b();
        this.A04 = AnonymousClass016.A01(new C50888OgQ(this, 42));
    }

    public boolean A00() {
        if (this.A00) {
            return this.A01;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, this.A03, 36310877647668867L);
        this.A01 = zA1V;
        this.A00 = true;
        return zA1V;
    }

    public C41687Jlo() {
        this(0);
        this.A00 = false;
        this.A03 = C1CO.A08();
    }
}
