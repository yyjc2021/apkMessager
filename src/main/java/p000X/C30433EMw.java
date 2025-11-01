package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.EMw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30433EMw implements E6T {
    public final ThreadSummary A00;

    public /* synthetic */ C30433EMw(ThreadSummary threadSummary) {
        this.A00 = threadSummary;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C30433EMw) && C24750yX.areEqual(this.A00, ((C30433EMw) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        ThreadSummary threadSummary = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Channel(threadSummary=");
        return AnonymousClass001.A0a(threadSummary, sbA0k);
    }
}
