package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.0cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13870cY implements InterfaceC13250bX {
    public long A00;
    public C0NX A01;

    @Override // p000X.InterfaceC13250bX
    public void Bk8(C13320be c13320be) {
        List list;
        List list2;
        StackTraceElement[] stackTraceElementArr;
        StackTraceElement stackTraceElement;
        if (!c13320be.A05(this.A00) || (list = c13320be.A0A) == null || list.size() == 0 || !C13130bL.A02.A01.get() || (list2 = c13320be.A0A) == null || list2.isEmpty()) {
            return;
        }
        String strA0w = AbstractC10760Rg.A0w("Main thread stalled for ", " ms. (cpu time was ", " ms)", c13320be.A01(), c13320be.A00());
        ListIterator listIterator = list2.listIterator();
        int size = list2.size();
        String string = size > 1 ? AbstractC066106z.A00().toString() : null;
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (listIterator.hasNext()) {
            C13280ba c13280ba = (C13280ba) listIterator.next();
            i++;
            if (c13280ba != null && (stackTraceElementArr = c13280ba.A07) != null && (stackTraceElementArr.length == 0 || (stackTraceElement = stackTraceElementArr[0]) == null || !stackTraceElement.isNativeMethod() || !"nativePollOnce".equals(stackTraceElement.getMethodName()))) {
                InterfaceC09250Jq interfaceC09250JqACm = this.A01.ACm(true, "MainThreadStall", 817894971);
                StringBuilder sbA0n = AnonymousClass001.A0n(strA0w);
                sbA0n.append(" Record # ");
                sbA0n.append(i);
                sbA0n.append(" stalled for ");
                sbA0n.append(c13280ba.A02 - ((C13160bO) c13320be).A02);
                sbA0n.append(" ms.");
                AbstractC13570c4 abstractC13570c4 = c13280ba.A03;
                interfaceC09250JqACm.A8a("record_count", size);
                interfaceC09250JqACm.A8a("record_index", i);
                if (string != null) {
                    interfaceC09250JqACm.A8c("record_join_id", string);
                }
                interfaceC09250JqACm.A8b(TraceFieldType.Duration, c13320be.A01());
                long j3 = ((C13160bO) c13320be).A06;
                interfaceC09250JqACm.A8b("delay", j3 > 0 ? ((C13160bO) c13320be).A02 - j3 : -1L);
                interfaceC09250JqACm.A8b("cpu_time", c13320be.A00());
                if (abstractC13570c4 != null) {
                    long j4 = abstractC13570c4.A08;
                    if (j4 != -1) {
                        interfaceC09250JqACm.A8b("total_memory", j4);
                        interfaceC09250JqACm.A8b("max_memory", abstractC13570c4.A07);
                        interfaceC09250JqACm.A8b("free_memory", abstractC13570c4.A03);
                        if (i == 1) {
                            j = abstractC13570c4.A03;
                        }
                        if (j > 0) {
                            interfaceC09250JqACm.A8b("memory_usage_in_between", abstractC13570c4.A03 - j);
                        }
                    }
                    if (abstractC13570c4.A05 > 0) {
                        interfaceC09250JqACm.A8b("gc_time", abstractC13570c4.A06);
                        interfaceC09250JqACm.A8b("gc_time_blocking", abstractC13570c4.A02);
                        j2 += abstractC13570c4.A02;
                        interfaceC09250JqACm.A8b("gc_time_blocking_total", j2);
                    }
                }
                C16900jJ c16900jJ = new C16900jJ(sbA0n.toString());
                c16900jJ.mFillInStackTrace = false;
                c16900jJ.setStackTrace(stackTraceElementArr);
                interfaceC09250JqACm.CxF(c16900jJ);
                interfaceC09250JqACm.report();
            }
        }
    }

    @Override // p000X.InterfaceC13250bX
    public String getName() {
        return "StallReporter";
    }

    @Override // p000X.InterfaceC13250bX
    public void BkD(C13320be c13320be) {
    }
}
