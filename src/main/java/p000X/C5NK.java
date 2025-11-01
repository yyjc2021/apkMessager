package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.5NK */
/* loaded from: classes4.dex */
public final class C5NK implements InterfaceC161927hu {
    public final String A00;
    public final List A01;
    public final boolean A02;

    public C5NK(String str, List list, boolean z) {
        this.A00 = str;
        this.A01 = list;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        return new AnonymousClass605(c111875Me, c5mc, this, abstractC50929OhB);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("ShapeGroup{name='", this.A00, "' Shapes: ", Arrays.toString(this.A01.toArray()), '}');
    }
}
