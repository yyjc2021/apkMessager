package p000X;

import java.util.Map;

/* renamed from: X.AEi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21253AEi implements InterfaceC22121Ag3 {
    public C2JG A00;

    @Override // p000X.InterfaceC22121Ag3
    public void AFH() {
        this.A00.A03(null);
    }

    @Override // p000X.InterfaceC22121Ag3
    public void CgK(AnonymousClass834 anonymousClass834) {
        C2JG c2jg = this.A00;
        long j = anonymousClass834.A00;
        CharSequence charSequence = anonymousClass834.A05;
        Object obj = anonymousClass834.A06;
        InterfaceC22008Ae5 interfaceC22008Ae5 = anonymousClass834.A04;
        EnumC34131dQ enumC34131dQ = anonymousClass834.A01;
        U9Q u9q = anonymousClass834.A03;
        C6GG c6gg = anonymousClass834.A02;
        Long lValueOf = Long.valueOf(j);
        AnonymousClass834 anonymousClass8342 = new AnonymousClass834(enumC34131dQ, c6gg, u9q, interfaceC22008Ae5, charSequence, lValueOf, obj, false);
        Map mapA0w = (Map) c2jg.A00();
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        mapA0w.put(lValueOf, anonymousClass8342);
        c2jg.A03(mapA0w);
    }
}
