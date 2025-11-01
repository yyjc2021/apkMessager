package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63202tV {
    public final Map A00 = new LinkedHashMap();

    public Object A00(AnonymousClass494 anonymousClass494) {
        if (this instanceof C33831cq) {
            return this.A00.get(anonymousClass494);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AbstractC63202tV) && C24750yX.areEqual(this.A00, ((AbstractC63202tV) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreationExtras(extras=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
