package p000X;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.1PT */
/* loaded from: classes2.dex */
public final class C1PT implements C4Jn {
    public final C06E A00;
    public final InterfaceC17960lN A01;
    public final ReentrantLock A02;

    public C1PT(InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0G(interfaceC17960lN, 1);
        this.A01 = interfaceC17960lN;
        this.A00 = new C06E();
        this.A02 = new ReentrantLock();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00d9 A[Catch: all -> 0x014a, TryCatch #0 {all -> 0x014a, blocks: (B:76:0x0007, B:79:0x001d, B:80:0x0023, B:82:0x0029, B:84:0x0035, B:86:0x003b, B:92:0x0054, B:95:0x005d, B:132:0x0121, B:91:0x0050, B:96:0x0078, B:98:0x007e, B:99:0x0084, B:101:0x008a, B:103:0x009c, B:105:0x00a2, B:107:0x00a8, B:108:0x00aa, B:110:0x00b2, B:111:0x00b8, B:118:0x00d3, B:131:0x0112, B:114:0x00c1, B:115:0x00cc, B:121:0x00d9, B:123:0x00e1, B:126:0x00ea, B:129:0x00ef), top: B:138:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00e1 A[Catch: all -> 0x014a, TryCatch #0 {all -> 0x014a, blocks: (B:76:0x0007, B:79:0x001d, B:80:0x0023, B:82:0x0029, B:84:0x0035, B:86:0x003b, B:92:0x0054, B:95:0x005d, B:132:0x0121, B:91:0x0050, B:96:0x0078, B:98:0x007e, B:99:0x0084, B:101:0x008a, B:103:0x009c, B:105:0x00a2, B:107:0x00a8, B:108:0x00aa, B:110:0x00b2, B:111:0x00b8, B:118:0x00d3, B:131:0x0112, B:114:0x00c1, B:115:0x00cc, B:121:0x00d9, B:123:0x00e1, B:126:0x00ea, B:129:0x00ef), top: B:138:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x007e A[Catch: all -> 0x014a, TryCatch #0 {all -> 0x014a, blocks: (B:76:0x0007, B:79:0x001d, B:80:0x0023, B:82:0x0029, B:84:0x0035, B:86:0x003b, B:92:0x0054, B:95:0x005d, B:132:0x0121, B:91:0x0050, B:96:0x0078, B:98:0x007e, B:99:0x0084, B:101:0x008a, B:103:0x009c, B:105:0x00a2, B:107:0x00a8, B:108:0x00aa, B:110:0x00b2, B:111:0x00b8, B:118:0x00d3, B:131:0x0112, B:114:0x00c1, B:115:0x00cc, B:121:0x00d9, B:123:0x00e1, B:126:0x00ea, B:129:0x00ef), top: B:138:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P11 A00(String str, long j, long j2) {
        P1G p1g;
        C55832eW c55832eW;
        ReentrantLock reentrantLock = this.A02;
        reentrantLock.lock();
        try {
            long jNow = this.A01.now();
            C06E<C55832eW> c06e = this.A00;
            if (c06e.isEmpty()) {
                p1g = null;
            } else if (str != null) {
                int i = 0;
                for (C55832eW c55832eW2 : c06e) {
                    int i2 = i + 1;
                    String str2 = c55832eW2.A03;
                    if (str2 == null || !str2.equals(str)) {
                        i = i2;
                    } else {
                        long j3 = c55832eW2.A01;
                        long jMax = Math.max(j, j3);
                        long j4 = c55832eW2.A00;
                        long jMin = j4 == 0 ? j2 : Math.min(j2, j4);
                        String str3 = c55832eW2.A04;
                        String str4 = c55832eW2.A02;
                        if (str4 == null) {
                            str4 = "";
                        }
                        p1g = new P1G(C0RG.A00, Integer.valueOf(i), str3, str2, str4, j3, j4, jMin - jMax);
                    }
                }
                if (c06e.isEmpty()) {
                    int i3 = 0;
                    for (C55832eW c55832eW3 : c06e) {
                        int i4 = i3 + 1;
                        long j5 = c55832eW3.A01;
                        if (j2 - j5 > 100) {
                            Integer numValueOf = Integer.valueOf(i3);
                            Integer num = (numValueOf == null || numValueOf.intValue() != 0) ? C0RG.A0C : C0RG.A01;
                            long j6 = c55832eW3.A00;
                            long jMax2 = j6 == 0 ? j2 - Math.max(j, j5) : Math.min(j2, j6) - Math.max(j, j5);
                            String str5 = c55832eW3.A04;
                            String str6 = c55832eW3.A03;
                            if (str6 == null) {
                                str6 = "";
                            }
                            String str7 = c55832eW3.A02;
                            if (str7 == null) {
                                str7 = "";
                            }
                            p1g = new P1G(num, numValueOf, str5, str6, str7, j5, j6, jMax2);
                        } else {
                            i3 = i4;
                        }
                    }
                    c55832eW = (C55832eW) c06e.A0Q();
                    if (c55832eW == null) {
                        String str8 = c55832eW.A04;
                        String str9 = c55832eW.A03;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String str10 = c55832eW.A02;
                        if (str10 == null) {
                            str10 = "";
                        }
                        long j7 = c55832eW.A01;
                        p1g = new P1G(C0RG.A0N, 0, str8, str9, str10, j7, c55832eW.A00, j2 - Math.max(j, j7));
                    }
                } else {
                    c55832eW = (C55832eW) c06e.A0Q();
                    if (c55832eW == null) {
                    }
                }
            } else if (c06e.isEmpty()) {
            }
            C23946BRx c23946BRx = new C23946BRx(Long.valueOf(j), Long.valueOf(j2), str, jNow);
            List listA0m = AbstractC12100Xa.A0m(c06e);
            P11 p11 = new P11();
            p11.A01 = p1g;
            p11.A00 = c23946BRx;
            p11.A02 = listA0m;
            p11.A03 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return p11;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C4Jn
    public void COf(InterfaceC873144l interfaceC873144l) {
        if (interfaceC873144l instanceof C55772eQ) {
            ReentrantLock reentrantLock = this.A02;
            reentrantLock.lock();
            try {
                C55772eQ c55772eQ = (C55772eQ) interfaceC873144l;
                C06E c06e = this.A00;
                if (c06e.size() >= 3) {
                    c06e.removeLast();
                }
                if (!c06e.isEmpty()) {
                    C55832eW c55832eW = (C55832eW) c06e.removeFirst();
                    c06e.addFirst(new C55832eW(c55832eW.A04, c55832eW.A03, c55832eW.A02, c55832eW.A01, c55772eQ.A00));
                }
                c06e.addFirst(new C55832eW(c55772eQ.A03, c55772eQ.A02, c55772eQ.A01, c55772eQ.A00, 0L));
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
