package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1HO */
/* loaded from: classes2.dex */
public final class C1HO {
    public C1HN A00;
    public QuickPerformanceLogger A01;
    public final List A02;
    public final InterfaceC12750aj A03;
    public volatile C1HQ A04;

    public C1HO(C1HN c1hn, InterfaceC12750aj interfaceC12750aj) {
        this.A02 = Collections.synchronizedList(new ArrayList());
        this.A04 = new C1HQ();
        this.A03 = interfaceC12750aj;
        this.A00 = c1hn;
    }

    public void A00(Collection collection) {
        int length;
        C1FT c1ft;
        InterfaceC09520Lc interfaceC09520LcAKq;
        ArrayList arrayList = new ArrayList(32);
        for (C4G9 c4g9 : new Collection[]{collection}[0]) {
            if (c4g9 != null && c4g9.isEnabled() && (interfaceC09520LcAKq = c4g9.AKq()) != null) {
                arrayList.add(interfaceC09520LcAKq);
            }
        }
        InterfaceC09520Lc[] interfaceC09520LcArr = (InterfaceC09520Lc[]) arrayList.toArray(new InterfaceC09520Lc[arrayList.size()]);
        synchronized (this) {
            QuickPerformanceLogger quickPerformanceLogger = this.A01;
            if (quickPerformanceLogger == null) {
                boolean z = false;
                for (InterfaceC09520Lc interfaceC09520Lc : interfaceC09520LcArr) {
                    List list = this.A02;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            list.add(interfaceC09520Lc);
                            break;
                        } else if (it.next().getClass().equals(interfaceC09520Lc.getClass())) {
                            InterfaceC12750aj interfaceC12750aj = this.A03;
                            if (interfaceC12750aj != null && !z) {
                                ((C1RQ) interfaceC12750aj.get()).A00(AbstractC10760Rg.A04("Duplicate registration of listener ", interfaceC09520Lc.getName()));
                                z = true;
                            }
                        }
                    }
                }
            } else {
                length = interfaceC09520LcArr.length;
                for (InterfaceC09520Lc interfaceC09520Lc2 : interfaceC09520LcArr) {
                    interfaceC09520Lc2.setQuickPerformanceLogger(quickPerformanceLogger);
                }
                C1HQ c1hq = this.A04;
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = c1hq.A00;
                if (awakeTimeSinceBootClock != null && (c1ft = c1hq.A06) != null) {
                    InterfaceC09520Lc[] interfaceC09520LcArr2 = c1hq.A07;
                    if (interfaceC09520LcArr2 != null) {
                        int length2 = interfaceC09520LcArr2.length;
                        InterfaceC09520Lc[] interfaceC09520LcArr3 = (InterfaceC09520Lc[]) Arrays.copyOf(interfaceC09520LcArr2, length2 + length);
                        System.arraycopy(interfaceC09520LcArr, 0, interfaceC09520LcArr3, length2, length);
                        interfaceC09520LcArr = interfaceC09520LcArr3;
                    }
                    c1hq = new C1HQ(awakeTimeSinceBootClock, c1hq.A01, c1hq.A02, c1hq.A05, c1ft, interfaceC09520LcArr);
                }
                this.A04 = c1hq;
            }
            C1HN c1hn = this.A00;
            if (c1hn != null && length != 0) {
                c1hn.A00.getAndAdd(length);
            }
        }
    }

    public C1HO() {
        this.A02 = Collections.synchronizedList(AnonymousClass001.A0t());
        this.A04 = new C1HQ();
        this.A03 = null;
    }
}
