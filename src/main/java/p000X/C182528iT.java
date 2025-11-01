package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CancellationException;

/* renamed from: X.8iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182528iT {
    public C182548iV A00;
    public C182538iU A01;
    public final FbUserSession A02;

    public C182528iT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
    }

    public final void A00(Throwable th, int i, boolean z) {
        C182538iU c182538iU = this.A01;
        if (c182538iU != null) {
            if (z && i == 0) {
                c182538iU.A00();
            }
            if (c182538iU.A00 != 0) {
                AbstractC93744aC.A0O(c182538iU.A03).flowAnnotate(c182538iU.A00, "context_lines_fetch_succeed", z);
            }
            if (c182538iU.A00 != 0) {
                AbstractC93744aC.A0O(c182538iU.A03).flowAnnotate(c182538iU.A00, "context_lines_count", i);
            }
            if (!z && !(th instanceof CancellationException)) {
                String strValueOf = String.valueOf(th);
                if (c182538iU.A00 != 0) {
                    AbstractC93744aC.A0O(c182538iU.A03).flowEndFail(c182538iU.A00, "fail_to_fetch", strValueOf);
                    c182538iU.A00 = 0L;
                }
            }
        }
        C182548iV c182548iV = this.A00;
        if (c182548iV != null) {
            if (z) {
                if (i == 0) {
                    c182548iV.A01();
                } else if (C182548iV.A00(c182548iV)) {
                    C273418w.A0C(c182548iV.A01).markerPoint(431691035, "context_lines_fetch_succeed");
                }
            }
            if (C182548iV.A00(c182548iV)) {
                C273418w.A0C(c182548iV.A01).markerAnnotate(431691035, "context_lines_fetch_succeed", z);
            }
            if (C182548iV.A00(c182548iV)) {
                C273418w.A0C(c182548iV.A01).markerAnnotate(431691035, "context_lines_count", i);
            }
        }
    }
}
