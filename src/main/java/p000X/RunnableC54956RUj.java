package p000X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.RUj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54956RUj implements Runnable {
    public static final String __redex_internal_original_name = "MediaGraphIOInput$1";
    public final /* synthetic */ QjH A00;
    public final /* synthetic */ QMX A01;
    public final /* synthetic */ R6B A02;
    public final /* synthetic */ String A03;

    public RunnableC54956RUj(QjH qjH, QMX qmx, R6B r6b, String str) {
        this.A01 = qmx;
        this.A00 = qjH;
        this.A03 = str;
        this.A02 = r6b;
    }

    @Override // java.lang.Runnable
    public void run() {
        QMX qmx = this.A01;
        QjH qjH = this.A00;
        String str = this.A03;
        R6B r6b = this.A02;
        ConcurrentHashMap concurrentHashMap = qmx.A00;
        Object obj = concurrentHashMap.get(str);
        if (obj instanceof InterfaceC55910RsC) {
            qjH.A04((InterfaceC55910RsC) obj);
        }
        if (r6b instanceof InterfaceC55910RsC) {
            qjH.A03(r6b);
        }
        if (r6b == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, r6b);
        }
    }
}
