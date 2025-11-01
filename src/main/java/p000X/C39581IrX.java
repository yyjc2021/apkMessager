package p000X;

import java.util.List;

/* renamed from: X.IrX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39581IrX extends J17 {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39581IrX) && C24750yX.areEqual(this.A00, ((C39581IrX) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
