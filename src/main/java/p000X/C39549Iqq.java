package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.Iqq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39549Iqq extends J14 {
    public final List A00;
    public final boolean A01;

    @NeverInline
    public C39549Iqq(List list, boolean z) {
        C24750yX.A0G(list, 2);
        this.A01 = z;
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39549Iqq) {
                C39549Iqq c39549Iqq = (C39549Iqq) obj;
                if (this.A01 != c39549Iqq.A01 || !C24750yX.areEqual(this.A00, c39549Iqq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FinishExtendedCapture(skipClicked=");
        sbA0k.append(this.A01);
        sbA0k.append(", pickedImages=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
