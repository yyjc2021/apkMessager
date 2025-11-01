package p000X;

import android.os.Looper;
import android.os.Process;
import com.facebook.appperf.loopermessages.LooperMonitor;
import com.facebook.proxygen.TraceFieldType;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Nei, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48997Nei implements InterfaceC12730ah {
    public MUA A00;
    public C0K4 A01;

    @Override // p000X.InterfaceC12730ah
    public void Bk7(C12740ai c12740ai) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (c12740ai.A01 - c12740ai.A04 > this.A00.A01) {
            C48129MuH c48129MuH = (C48129MuH) this.A01.getValue();
            C0NX c0nx = c48129MuH.A03;
            Boolean boolA0K = AnonymousClass001.A0K();
            InterfaceC09250Jq interfaceC09250JqACm = c0nx.ACm(boolA0K, "slow_dispatch", 157814631);
            if (interfaceC09250JqACm.isSampled()) {
                boolean zA09 = C19510oB.A09();
                String strA00 = AbstractC93724aA.A00(966);
                interfaceC09250JqACm.A8d(strA00, zA09);
                String strA02 = C19510oB.A02();
                String strA002 = AnonymousClass000.A00(290);
                interfaceC09250JqACm.A8c(strA002, strA02);
                interfaceC09250JqACm.A8a("reportSeq", c48129MuH.A00);
                interfaceC09250JqACm.A8c("thread", Thread.currentThread().getName());
                interfaceC09250JqACm.A8a("thread_priority", Process.getThreadPriority(Process.myTid()));
                interfaceC09250JqACm.A8b(TraceFieldType.Duration, c12740ai.A01 - c12740ai.A04);
                long j = c12740ai.A02;
                interfaceC09250JqACm.A8b("delay", j != 0 ? c12740ai.A04 - j : 0L);
                Integer num = c12740ai.A07;
                if (num != null) {
                    interfaceC09250JqACm.A8a("msgWhat", num.intValue());
                }
                Class cls = c12740ai.A06;
                if (cls != null) {
                    interfaceC09250JqACm.A8c("msgHandler", cls.getName());
                }
                Class cls2 = c12740ai.A05;
                if (cls2 != null) {
                    interfaceC09250JqACm.A8c("msgCallback", cls2.getName());
                }
                c48129MuH.A02.post(new O74(interfaceC09250JqACm));
                int i = c48129MuH.A00;
                c48129MuH.A00 = i + 1;
                int i2 = c48129MuH.A01;
                if (i >= i2) {
                    LooperMonitor.INSTANCE.stop();
                    InterfaceC09250Jq interfaceC09250JqACm2 = c0nx.ACm(boolA0K, "stop_tracing", 157814631);
                    interfaceC09250JqACm2.A8d(strA00, C19510oB.A09());
                    interfaceC09250JqACm2.A8c(strA002, C19510oB.A02());
                    interfaceC09250JqACm2.A8a("report_limit", i2);
                    interfaceC09250JqACm2.report();
                }
            }
        }
    }

    @Override // p000X.InterfaceC12730ah
    public boolean D8z() {
        return !this.A00.A04 || Looper.getMainLooper() == Looper.myLooper();
    }
}
