package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.ADi */
/* loaded from: classes5.dex */
public final class C21227ADi implements InterfaceC21880Abz {
    public static volatile ImmutableList A04;
    public int A00;
    public ImmutableList A01;
    public Set A02;
    public boolean A03;

    public ImmutableList A00() {
        if (this.A02.contains("tabList")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = C18N.A0c();
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21227ADi) {
                C21227ADi c21227ADi = (C21227ADi) obj;
                if (this.A03 != c21227ADi.A03 || this.A00 != c21227ADi.A00 || !C24750yX.areEqual(A00(), c21227ADi.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), (C2N6.A05(this.A03) * 31) + this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExpressionListControlViewState{areTabsVisible=");
        sbA0k.append(this.A03);
        sbA0k.append(", selectedTabIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", tabList=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }
}
