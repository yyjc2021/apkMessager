package p000X;

import android.os.Parcelable;
import java.io.Serializable;

/* renamed from: X.Oui */
/* loaded from: classes10.dex */
public final class C51523Oui extends AbstractC53932QjC {
    public final Class A00;

    public C51523Oui(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls) && !Serializable.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0M(" does not implement Parcelable or Serializable.", AbstractC44811L6q.A0o(cls));
        }
        this.A00 = cls;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C51523Oui) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
