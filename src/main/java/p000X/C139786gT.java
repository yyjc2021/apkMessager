package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139786gT extends C0JW implements InterfaceC118405he {
    public final List A00;
    public final boolean A01;

    @NeverInline
    public C139786gT(List list, boolean z) {
        this.A00 = list;
        this.A01 = z;
        if (list.isEmpty() && !z) {
            throw AnonymousClass001.A0P("Invalid metadata if no one has seen this message");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139786gT) {
                C139786gT c139786gT = (C139786gT) obj;
                if (!C24750yX.areEqual(this.A00, c139786gT.A00) || this.A01 != c139786gT.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
