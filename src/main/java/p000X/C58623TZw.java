package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TZw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58623TZw implements U7W {
    public MutableState A00;

    @Override // p000X.U7W
    public Object Cl7(UE0 ue0) {
        return this.A00.getValue();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58623TZw) && C24750yX.areEqual(this.A00, ((C58623TZw) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DynamicValueHolder(state=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
