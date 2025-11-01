package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8iU */
/* loaded from: classes5.dex */
public final class C182538iU {
    public long A00;
    public ThreadKey A01;
    public boolean A02;
    public final C273418w A03 = C273518x.A00(65687);

    public final void A00() {
        if (this.A00 != 0 && !this.A02) {
            AbstractC93744aC.A0O(this.A03).flowDrop(this.A00);
            this.A00 = 0L;
        }
        this.A02 = false;
    }
}
