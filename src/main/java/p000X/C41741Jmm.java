package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Jmm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41741Jmm {
    public final String A00;
    public final Function0 A01;

    public C41741Jmm(String str, Function0 function0) {
        this.A00 = str;
        this.A01 = function0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41741Jmm) {
                C41741Jmm c41741Jmm = (C41741Jmm) obj;
                if (!C24750yX.areEqual(this.A00, c41741Jmm.A00) || !C24750yX.areEqual(this.A01, c41741Jmm.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C18P.A05(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ErrorMessage(message=");
        sbA0k.append(this.A00);
        sbA0k.append(", retryFunction=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C41741Jmm() {
        this(null, null);
    }
}
