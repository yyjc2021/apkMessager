package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;

/* renamed from: X.8ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C185368ng extends AbstractC191478zr {
    public final ThreadSummary A00;
    public final Map A01;

    public C185368ng(ThreadSummary threadSummary, Map map) {
        super(threadSummary.A0i);
        this.A00 = threadSummary;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C185368ng) {
                C185368ng c185368ng = (C185368ng) obj;
                if (!C24750yX.areEqual(this.A00, c185368ng.A00) || !C24750yX.areEqual(this.A01, c185368ng.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Loaded(threadSummary=");
        sbA0k.append(this.A00);
        sbA0k.append(", nicknames=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
