package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nmq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49366Nmq implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2883$t;
    public final Object A00;
    public final Object A01;

    public C49366Nmq(Object obj, Object obj2, int i) {
        this.f2883$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        if (this.f2883$t != 0) {
            C5H9 c5h9 = (C5H9) this.A00;
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
            C18N.A0I(c5h9.A09).DBK(AbstractC93724aA.A00(112), "Error executing FetchZeroDualTokenQuery", th, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            abstractC62992t9.setException(th);
            return;
        }
        if (th instanceof C123815sG) {
            Summary summary = ((C123815sG) th).summary;
            if (summary != null) {
                AnonymousClass229.A00((AnonymousClass229) this.A01, summary, 231356437);
            }
        } else if (th instanceof LGD) {
            AnonymousClass229.A00((AnonymousClass229) this.A01, ((LGD) th).summary, 231356437);
        }
        ((Function1) this.A00).invoke(th.toString());
    }
}
