package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.TZv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58622TZv implements U7W {
    public Function1 A00;

    @Override // p000X.U7W
    public Object Cl7(UE0 ue0) {
        return this.A00.invoke(ue0);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58622TZv) && C24750yX.areEqual(this.A00, ((C58622TZv) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComputedValueHolder(compute=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
