package p000X;

import java.util.Map;
import java.util.concurrent.Executors;

/* renamed from: X.O0g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49828O0g implements InterfaceC162887jY {
    public final C0NH A00 = new C060704n(Executors.newSingleThreadExecutor());

    @Override // p000X.InterfaceC162887jY
    public void C3V(String str, String str2, String str3, Throwable th, Map map) {
        C24750yX.A0G(th, 0);
        C18Q.A0W(str, str2, str3);
        this.A00.softReport(AbstractC10760Rg.A0n("hero_", str, str2, '_'), str3, th);
    }
}
