package p000X;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.93D */
/* loaded from: classes5.dex */
public final class C93D implements InterfaceC21880Abz {
    public static volatile List A05;
    public final InterfaceC22286Aj6 A00;
    public final List A01;
    public final Set A02;
    public final boolean A03;
    public final boolean A04;

    public C93D(C93C c93c) {
        this.A00 = c93c.A00;
        this.A01 = c93c.A01;
        this.A03 = c93c.A03;
        this.A04 = c93c.A04;
        this.A02 = Collections.unmodifiableSet(c93c.A02);
    }

    public List A00() {
        if (this.A02.contains("availablePlugins")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    C17700kr c17700kr = C17700kr.A00;
                    C24750yX.A0G(c17700kr, 1);
                    A05 = c17700kr;
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C93D) {
                C93D c93d = (C93D) obj;
                if (!C24750yX.areEqual(this.A00, c93d.A00) || !C24750yX.areEqual(A00(), c93d.A00()) || this.A03 != c93d.A03 || this.A04 != c93d.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A04(A00(), C2N6.A03(this.A00)), this.A03), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DrawerContentPagerViewState{activeDrawerPlugin=");
        sbA0k.append(this.A00);
        sbA0k.append(", availablePlugins=");
        sbA0k.append(A00());
        sbA0k.append(", isBottomNavVisible=");
        sbA0k.append(this.A03);
        sbA0k.append(", isOnScreen=");
        return AbstractC165647oU.A0c(sbA0k, this.A04);
    }
}
