package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.IEs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38283IEs extends C0JW {
    public String A00;
    public String A01;
    public Function1 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38283IEs) {
                C38283IEs c38283IEs = (C38283IEs) obj;
                if (!C24750yX.areEqual(this.A01, c38283IEs.A01) || !C24750yX.areEqual(this.A02, c38283IEs.A02) || !C24750yX.areEqual(this.A00, c38283IEs.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A01));
        int iA00 = AbstractC56782gY.A00();
        return (((((iA03 + iA00) * 31) + iA00) * 31) + C18P.A05(this.A00)) * 31;
    }
}
