package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.systrace.Systrace;

/* renamed from: X.1HR */
/* loaded from: classes2.dex */
public final class C1HR extends AbstractC88764Bu {
    public boolean A00;
    public boolean A01;
    public final AwakeTimeSinceBootClock A02;
    public final C1HN A03;

    public C1HR(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C1HN c1hn, InterfaceC25060zl interfaceC25060zl, QuickPerformanceLoggerGKs quickPerformanceLoggerGKs, C1FT c1ft, InterfaceC09520Lc[] interfaceC09520LcArr) {
        boolean zShouldCheckIsTracing;
        super(interfaceC25060zl, c1ft, interfaceC09520LcArr);
        this.A02 = awakeTimeSinceBootClock;
        this.A03 = c1hn;
        if (quickPerformanceLoggerGKs != null) {
            this.A00 = quickPerformanceLoggerGKs.shouldAllowTracer();
            zShouldCheckIsTracing = quickPerformanceLoggerGKs.shouldCheckIsTracing();
        } else {
            this.A00 = true;
            zShouldCheckIsTracing = false;
        }
        this.A01 = zShouldCheckIsTracing;
    }

    public static void A00(C0FE c0fe, InterfaceC09780Mr interfaceC09780Mr, C1HR c1hr, int i) {
        long jA01;
        long jA012;
        long jA02;
        InterfaceC09520Lc[] interfaceC09520LcArr;
        boolean z;
        AbstractC28911Gu.A02("qpl.QuickEventListenersList.notify");
        try {
            C063105o c063105oB5l = interfaceC09780Mr.B5l();
            if (c063105oB5l == null) {
                jA02 = i != 6 ? c1hr.A02(interfaceC09780Mr.getMarkerId(), interfaceC09780Mr.getFlags()) : c1hr.A01(interfaceC09780Mr.getMarkerId());
            } else {
                if (i != 6) {
                    jA01 = c1hr.A02(c063105oB5l.A00, interfaceC09780Mr.getFlags());
                    jA012 = c1hr.A02(c063105oB5l.A01, interfaceC09780Mr.getFlags());
                } else {
                    jA01 = c1hr.A01(c063105oB5l.A00);
                    jA012 = c1hr.A01(c063105oB5l.A01);
                }
                jA02 = jA01 | jA012;
            }
            if (jA02 != 0 && (interfaceC09520LcArr = ((AbstractC88764Bu) c1hr).A02) != null) {
                int i2 = 0;
                z = c1hr.A00 && (!c1hr.A01 || Systrace.A0F(32L));
                long jNowNanos = c0fe == null ? 0L : c1hr.A02.nowNanos();
                long j = 1;
                int i3 = 0;
                while (i2 < interfaceC09520LcArr.length) {
                    if ((jA02 & j) != 0) {
                        AbstractC28911Gu.A04("qpl.listener.notify(%s)", interfaceC09520LcArr[i2].getName());
                        if (z) {
                            C02M.A03(interfaceC09520LcArr[i2].getName(), Integer.valueOf(interfaceC09780Mr.getMarkerId()), Integer.valueOf(i), "QuickEventListenersList::notify [%s %d %d]", -2133951513);
                        }
                        switch (i) {
                            case 1:
                                interfaceC09520LcArr[i2].onMarkerStart(interfaceC09780Mr);
                                break;
                            case 2:
                                interfaceC09520LcArr[i2].onMarkerStop(interfaceC09780Mr);
                                break;
                            case 3:
                                interfaceC09520LcArr[i2].onMarkerRestart(interfaceC09780Mr);
                                break;
                            case 4:
                                interfaceC09520LcArr[i2].onMarkerDrop(interfaceC09780Mr);
                                break;
                            case 5:
                                interfaceC09520LcArr[i2].onMarkerAnnotate(interfaceC09780Mr);
                                break;
                            default:
                                interfaceC09520LcArr[i2].onMarkEvent(interfaceC09780Mr);
                                break;
                        }
                        i3++;
                        if (c0fe != null) {
                            long jNowNanos2 = c1hr.A02.nowNanos();
                            String name = interfaceC09520LcArr[i2].getName();
                            C24750yX.A0G(name, 0);
                            c0fe.A0O.add(name);
                            C18N.A1R(c0fe.A0P, jNowNanos2 - jNowNanos);
                            jNowNanos = jNowNanos2;
                        }
                        if (z) {
                            C02M.A00(-1670938798);
                        }
                        AbstractC28911Gu.A00();
                    }
                    i2++;
                    j <<= 1;
                }
                C1HN c1hn = c1hr.A03;
                if (c1hn != null && i3 != 0) {
                    c1hn.A06.getAndAdd(i3);
                }
            }
        } catch (Throwable th) {
            if (z) {
                C02M.A00(-1037984516);
            }
            throw th;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // p000X.AbstractC88764Bu
    public int A03(InterfaceC09520Lc interfaceC09520Lc) {
        AnonymousClass058 listenerFlags = interfaceC09520Lc.getListenerFlags();
        if (listenerFlags == null) {
            return 0;
        }
        return listenerFlags.A00;
    }

    @Override // p000X.AbstractC88764Bu
    public int[] A04(InterfaceC09520Lc interfaceC09520Lc) {
        AnonymousClass055 listenerMarkers = interfaceC09520Lc.getListenerMarkers();
        if (listenerMarkers == null) {
            return null;
        }
        return listenerMarkers.A00;
    }
}
