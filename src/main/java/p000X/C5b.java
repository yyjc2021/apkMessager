package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class C5b extends AbstractC26050CPt {
    public List A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5b) && C24750yX.areEqual(this.A00, ((C5b) obj).A00));
    }

    public int hashCode() {
        List list = this.A00;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }
}
