package p000X;

import java.util.Collections;
import java.util.Set;

/* renamed from: X.705, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass705 implements InterfaceC21900AcK {
    public static volatile CharSequence A06;
    public final C1510771f A00;
    public final CharSequence A01;
    public final Set A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public AnonymousClass705(C1510871g c1510871g) {
        this.A03 = c1510871g.A03;
        this.A01 = c1510871g.A01;
        this.A04 = c1510871g.A04;
        this.A05 = c1510871g.A05;
        this.A00 = c1510871g.A00;
        this.A02 = Collections.unmodifiableSet(c1510871g.A02);
    }

    public AnonymousClass705(CharSequence charSequence, Set set, boolean z, boolean z2) {
        this.A03 = z;
        this.A01 = charSequence;
        this.A04 = true;
        this.A05 = z2;
        this.A00 = null;
        this.A02 = Collections.unmodifiableSet(set);
    }

    public CharSequence A00() {
        if (this.A02.contains("initialText")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = "";
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass705) {
                AnonymousClass705 anonymousClass705 = (AnonymousClass705) obj;
                if (this.A03 != anonymousClass705.A03 || !C24750yX.areEqual(A00(), anonymousClass705.A00()) || this.A04 != anonymousClass705.A04 || this.A05 != anonymousClass705.A05 || !C24750yX.areEqual(this.A00, anonymousClass705.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A04(A00(), C2N6.A05(this.A03)), this.A04), this.A05));
    }
}
