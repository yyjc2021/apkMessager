package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Cw8 */
/* loaded from: classes6.dex */
public final class C27496Cw8 {
    public final C273418w A00 = AbstractC165607oQ.A0L();
    public final AtomicBoolean A01 = AbstractC93744aC.A10();

    public final void A00(int i) {
        if (this.A01.getAndSet(false)) {
            C0M4 c0m4 = this.A00.A00;
            C18N.A0W(c0m4).markerAnnotate(91363813, "feed_item_count_cached_content", i);
            C18N.A0W(c0m4).markerEnd(91363813, (short) 2);
        }
    }
}
