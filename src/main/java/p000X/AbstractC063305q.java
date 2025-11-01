package p000X;

/* renamed from: X.05q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC063305q extends AbstractC878046y {
    public static final C063405r A00() {
        return new C063405r();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.05s] */
    public static final C063505s A01() {
        return new C4I6() { // from class: X.05s
            @Override // p000X.InterfaceC09520Lc
            public AnonymousClass055 getListenerMarkers() {
                return new AnonymousClass055(new int[]{5505032, 5505025, 5505028, 5505026, 5505060}, null);
            }

            @Override // p000X.InterfaceC09520Lc
            public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
                C0Ll c0Ll;
                C0Ll c0Ll2;
                C24750yX.A0G(interfaceC09780Mr, 0);
                int iAkm = interfaceC09780Mr.Akm();
                switch (interfaceC09780Mr.getMarkerId()) {
                    case 5505025:
                        c0Ll = C0Ll.A05;
                        long j = iAkm;
                        synchronized (c0Ll) {
                            C0JC c0jc = c0Ll.A03;
                            c0jc.numLocalMessagesSent++;
                            c0jc.localSendLatencySum += j;
                            return;
                        }
                    case 5505026:
                        c0Ll2 = C0Ll.A05;
                        long j2 = iAkm;
                        synchronized (c0Ll2) {
                            c0Ll2.A03.warmStartLatency += j2;
                            return;
                        }
                    case 5505028:
                        c0Ll2 = C0Ll.A05;
                        long j3 = iAkm;
                        synchronized (c0Ll2) {
                            c0Ll2.A03.lukeWarmStartLatency += j3;
                            return;
                        }
                    case 5505032:
                        c0Ll = C0Ll.A05;
                        long j4 = iAkm;
                        synchronized (c0Ll) {
                            C0JC c0jc2 = c0Ll.A03;
                            c0jc2.numThreadViewsSelected++;
                            c0jc2.threadListToThreadViewLatencySum += j4;
                            return;
                        }
                    case 5505060:
                        c0Ll = C0Ll.A05;
                        long j5 = iAkm;
                        synchronized (c0Ll) {
                            C0JC c0jc3 = c0Ll.A03;
                            c0jc3.numUserTypingEvent++;
                            c0jc3.userTypingLatencySum += j5;
                            return;
                        }
                    default:
                        return;
                }
            }

            @Override // p000X.InterfaceC09520Lc
            public String getName() {
                return "Experience Metrics";
            }
        };
    }
}
