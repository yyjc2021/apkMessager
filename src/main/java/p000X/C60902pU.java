package p000X;

import java.util.Set;

/* renamed from: X.2pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60902pU {
    public final Integer A00;
    public final Set A01;

    public C60902pU(Integer num, Set set) {
        C24750yX.A0G(set, 1);
        C24750yX.A0G(num, 2);
        this.A01 = set;
        this.A00 = num;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RequestAction{modules=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC93724aA.A00(52));
        sbA0k.append(AbstractC69043Ec.A00(this.A00));
        return AnonymousClass001.A0f(sbA0k);
    }
}
