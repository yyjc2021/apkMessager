package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.3nd */
/* loaded from: classes3.dex */
public final class C80023nd extends C0JW {
    public static final C80023nd A02 = new C80023nd(null, C05A.A0E());
    public final AbstractC186988qx A00;
    public final Map A01;

    public C80023nd(AbstractC186988qx abstractC186988qx, Map map) {
        this.A00 = abstractC186988qx;
        this.A01 = map;
    }

    public final Object A00(Class cls) {
        AbstractC186988qx abstractC186988qx;
        C24750yX.A0G(cls, 0);
        Object obj = this.A01.get(cls);
        if (obj == null) {
            InterfaceC881448s interfaceC881448sA00 = C4NX.A00(cls);
            obj = null;
            if (interfaceC881448sA00 != null && (abstractC186988qx = this.A00) != null) {
                return abstractC186988qx.A05(interfaceC881448sA00);
            }
        }
        return obj;
    }

    @NeverInline
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C80023nd) {
                C80023nd c80023nd = (C80023nd) obj;
                if (!C24750yX.areEqual(this.A00, c80023nd.A00) || !C24750yX.areEqual(this.A01, c80023nd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RpState(rsysAppModel=");
        sbA0k.append(this.A00);
        sbA0k.append(", nonRsysStateMap=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C80023nd() {
        this(null, C05A.A0E());
    }
}
