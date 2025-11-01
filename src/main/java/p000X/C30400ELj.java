package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ELj */
/* loaded from: classes7.dex */
public final class C30400ELj {
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public static final C30400ELj A00() {
        return new C30400ELj();
    }

    public int A01(ThreadKey threadKey) {
        if (ThreadKey.A0a(threadKey)) {
            threadKey = ThreadKey.A0A(threadKey.A04);
        }
        C28051Cd c28051Cd = C1DM.A08;
        C28051Cd c28051CdA06 = C5S3.A06(threadKey);
        C0M4 c0m4 = this.A00;
        if (C18N.A0Q(c0m4).BRj(c28051CdA06)) {
            return C18N.A0Q(c0m4).Atr(c28051CdA06, 0);
        }
        return 0;
    }

    public void A02(ThreadKey threadKey, int i) {
        if (ThreadKey.A0a(threadKey)) {
            threadKey = ThreadKey.A0A(threadKey.A04);
        }
        C28051Cd c28051Cd = C1DM.A08;
        C28051Cd c28051CdA06 = C5S3.A06(threadKey);
        C48c c48cA0V = C18P.A0V(this.A00);
        c48cA0V.Ck8(c28051CdA06, i);
        c48cA0V.commit();
    }
}
