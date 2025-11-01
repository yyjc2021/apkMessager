package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.R5g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54424R5g implements InterfaceC55908RsA {
    public final R71 A00;

    @NeverInline
    public C54424R5g(R71 r71) {
        C24750yX.A0G(r71, 1);
        this.A00 = r71;
    }

    @Override // p000X.InterfaceC55908RsA
    public C53536QNb AKf(QFP qfp, String str) {
        C24750yX.A0G(qfp, 1);
        return new C53536QNb(qfp, -1.0f);
    }

    @Override // p000X.InterfaceC55908RsA
    public void CAq() {
    }

    @Override // p000X.InterfaceC55908RsA
    public void DHN(C54357R2e c54357R2e, int i) {
        AbstractC50863Ofy.A1L(this.A00.A05.A07, "alpha_multiplier", c54357R2e.A00("opacity", 1.0f, i));
    }

    @Override // p000X.InterfaceC55908RsA
    public void DIK(C54357R2e c54357R2e, Map map, int i) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            ((Number) entryA13.getKey()).longValue();
            entryA13.getValue();
        }
    }
}
