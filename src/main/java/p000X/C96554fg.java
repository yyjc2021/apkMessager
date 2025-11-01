package p000X;

import java.util.Map;

/* renamed from: X.4fg */
/* loaded from: classes4.dex */
public final class C96554fg {
    public final C27U A00;
    public final InterfaceC17960lN A03;
    public final Map A02 = AnonymousClass001.A0w();
    public final Map A04 = AnonymousClass001.A0w();
    public final Map A01 = AnonymousClass001.A0w();

    public C96554fg() {
        C27U c27u = (C27U) C272118f.A01(16750);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        this.A00 = c27u;
        this.A03 = interfaceC17960lN;
    }

    public synchronized void A00(GDR gdr) {
        this.A01.put(gdr, Boolean.TRUE);
    }

    public synchronized void A01(GDR gdr) {
        AnonymousClass001.A1B(gdr, this.A03.now(), this.A04);
        A00(gdr);
    }

    public synchronized void A02(GDR gdr, long j) {
        AnonymousClass001.A1B(gdr, j, this.A02);
        this.A01.remove(gdr);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A03(GDR gdr) {
        boolean z;
        Long l = (Long) this.A02.get(gdr);
        long jLongValue = l == null ? -1L : l.longValue();
        C27U c27u = this.A00;
        if (c27u.A03()) {
            if (Boolean.TRUE.equals(this.A01.get(gdr)) || c27u.A00() >= jLongValue) {
                z = false;
            } else {
                z = true;
                if (this.A03.now() >= jLongValue + 1200000) {
                }
            }
        }
        return z;
    }

    public synchronized boolean A04(GDR gdr) {
        Map map = this.A04;
        Long l = (Long) map.get(gdr);
        if (l != null) {
            if (this.A03.now() <= l.longValue() + 60000) {
                return true;
            }
            map.remove(gdr);
        }
        return false;
    }
}
