package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class KKN implements InterfaceC44161Ks5 {
    public Iterable A00;
    public Function1 A01;
    public Function2 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KKN) {
                KKN kkn = (KKN) obj;
                if (!C24750yX.areEqual(this.A00, kkn.A00) || !C24750yX.areEqual(this.A01, kkn.A01) || !C24750yX.areEqual(this.A02, kkn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Children(items=");
        sbA0k.append(this.A00);
        sbA0k.append(", id=");
        sbA0k.append(this.A01);
        sbA0k.append(", componentFunction=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
