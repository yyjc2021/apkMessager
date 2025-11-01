package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8ex */
/* loaded from: classes5.dex */
public final class C180798ex {
    public final C273418w A00 = C273518x.A00(131160);
    public final AtomicInteger A01;
    public final AtomicInteger A02;
    public final AtomicLong A03;
    public final AtomicLong A04;
    public final AtomicLong A05;
    public final AtomicReference A06;
    public final AtomicReference A07;

    public C180798ex() {
        EnumC180808ey enumC180808ey = EnumC180808ey.A07;
        this.A07 = new AtomicReference(enumC180808ey);
        this.A06 = new AtomicReference(enumC180808ey);
        this.A05 = new AtomicLong(Long.MAX_VALUE);
        this.A04 = new AtomicLong(Long.MAX_VALUE);
        this.A01 = new AtomicInteger(0);
        this.A02 = new AtomicInteger(-1);
        this.A03 = new AtomicLong(0L);
    }

    public final void A00(C2S9 c2s9, ThreadKey threadKey, InterfaceC22166Agu interfaceC22166Agu, C5OS c5os, boolean z) {
        AtomicReference atomicReference;
        AtomicLong atomicLong;
        C24750yX.A0G(c2s9, 3);
        if (z) {
            atomicReference = this.A06;
            atomicLong = this.A04;
        } else {
            atomicReference = this.A07;
            atomicLong = this.A05;
        }
        long j = atomicLong.get();
        EnumC180808ey enumC180808ey = (EnumC180808ey) atomicReference.get();
        int iOrdinal = enumC180808ey == null ? -1 : enumC180808ey.ordinal();
        if (iOrdinal == 1) {
            if (c5os == null) {
                interfaceC22166Agu.CId("Null currentObserver loadMoreMessages error");
                return;
            } else {
                interfaceC22166Agu.CIc();
                c5os.A02(z ? 1 : 0).D4A(new C187358rd(interfaceC22166Agu, 12));
                return;
            }
        }
        if (iOrdinal == 2) {
            AbstractC202639jL.A00(c2s9, threadKey, new ACT(interfaceC22166Agu, c5os, z), j, z);
        } else {
            if (iOrdinal == 4 || iOrdinal == 3 || iOrdinal == 5) {
                return;
            }
            C18960nH.A0E("MsysThreadViewLoadMoreMessagesController", "MessageLoadMoreState.UNKNOWN - ignoring load more request");
        }
    }
}
