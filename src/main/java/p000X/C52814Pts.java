package p000X;

import android.util.Log;

/* renamed from: X.Pts */
/* loaded from: classes10.dex */
public final class C52814Pts {
    public Exception A00;
    public String A01;

    public final boolean A00() {
        return this.A00 == null && !C18M.A00(62).equals(this.A01);
    }

    public String toString() {
        Exception exc = this.A00;
        if (exc == null) {
            return this.A01;
        }
        String stackTraceString = Log.getStackTraceString(exc);
        C24750yX.A0C(stackTraceString);
        return stackTraceString;
    }
}
