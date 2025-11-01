package p000X;

import android.os.Binder;
import java.util.Arrays;

/* renamed from: X.13o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C260413o {
    public final int A00;
    public final int A01;

    public boolean equals(Object obj) {
        if (obj != null) {
            return obj == this || this.A01 == obj.hashCode();
        }
        return false;
    }

    public int hashCode() {
        return this.A01;
    }

    public C260413o() {
        int callingUid = Binder.getCallingUid();
        this.A00 = callingUid;
        this.A01 = Arrays.hashCode(AnonymousClass001.A1a(Integer.valueOf(callingUid), Binder.getCallingPid()));
    }
}
