package p000X;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class C1c extends CPO {
    public Intent A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1c) && C24750yX.areEqual(this.A00, ((C1c) obj).A00));
    }

    public int hashCode() {
        Intent intent = this.A00;
        if (intent == null) {
            return 0;
        }
        return intent.hashCode();
    }
}
