package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class LAH {
    public boolean A00;
    public final C273418w A01 = AbstractC165607oQ.A0P();
    public final Map A02 = AnonymousClass001.A0w();

    public final void A00(String str) {
        if (this.A00 || str == null) {
            return;
        }
        Map map = this.A02;
        map.get(str);
        ((C0Js) C273418w.A0D(this.A01)).now();
        map.put(str, new C46716MMw());
        this.A00 = C18O.A1U(map.size(), 25);
    }
}
