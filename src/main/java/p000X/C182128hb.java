package p000X;

import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C182128hb {
    public final C182108hZ A00;

    public C182128hb(C182108hZ c182108hZ) {
        this.A00 = c182108hZ;
    }

    public void A00() {
        C182118ha c182118ha = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c182118ha.A1H;
        c1ye.A05("messaging.threadview.hintcard.HintCardInterfaceSpec", "onTearDown");
        try {
            if (C182118ha.A0F(c182118ha)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.wellbeing.enforcementfairness.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation", "onTearDown");
                try {
                    try {
                        ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = c182118ha.A0Q;
                        List listA00 = ReadOnlyFeatureLimitHintCardImplementation.A00(readOnlyFeatureLimitHintCardImplementation, EnumC79923nS.A04);
                        if (!ReadOnlyFeatureLimitHintCardImplementation.A03(listA00) && !ReadOnlyFeatureLimitHintCardImplementation.A02(readOnlyFeatureLimitHintCardImplementation, listA00)) {
                            C207469sz c207469sz = (C207469sz) C273418w.A0D(readOnlyFeatureLimitHintCardImplementation.A05);
                            A11 a11 = (A11) c207469sz.A02.get(readOnlyFeatureLimitHintCardImplementation.A0B);
                            if (a11 != null) {
                                if (A11.A00(a11) && a11.A00) {
                                    AbstractC93744aC.A0O(a11.A04.A01).flowEndSuccess(a11.A01);
                                    a11.A00 = false;
                                }
                                C207469sz c207469sz2 = a11.A04;
                                String str = a11.A03;
                                Map map = c207469sz2.A02;
                                synchronized (map) {
                                    map.remove(str);
                                }
                            }
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
