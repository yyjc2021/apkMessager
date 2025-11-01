package p000X;

import android.os.SystemClock;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.AFd */
/* loaded from: classes5.dex */
public final class C21274AFd implements InterfaceC22202Aha {
    public final /* synthetic */ InterfaceC22013AeB A00;
    public final /* synthetic */ InterfaceC22248AiS A01;
    public final /* synthetic */ C21275AFe A02;
    public final /* synthetic */ AtomicBoolean A03;
    public final /* synthetic */ C0BN A04;
    public final /* synthetic */ C0BN A05;
    public final /* synthetic */ C0BN A06;
    public final /* synthetic */ C03G A07;
    public final /* synthetic */ C03G A08;
    public final /* synthetic */ C03G A09;

    public C21274AFd(InterfaceC22013AeB interfaceC22013AeB, InterfaceC22248AiS interfaceC22248AiS, C21275AFe c21275AFe, AtomicBoolean atomicBoolean, C0BN c0bn, C0BN c0bn2, C0BN c0bn3, C03G c03g, C03G c03g2, C03G c03g3) {
        this.A04 = c0bn;
        this.A06 = c0bn2;
        this.A02 = c21275AFe;
        this.A07 = c03g;
        this.A08 = c03g2;
        this.A09 = c03g3;
        this.A05 = c0bn3;
        this.A01 = interfaceC22248AiS;
        this.A03 = atomicBoolean;
        this.A00 = interfaceC22013AeB;
    }

    public static final void A00(InterfaceC22248AiS interfaceC22248AiS, C21274AFd c21274AFd, long j, long j2) {
        C21275AFe c21275AFe = c21274AFd.A02;
        C200739fk c200739fk = c21275AFe.A03;
        if (c200739fk != null) {
            long j3 = j - j2;
            C8EM c8emBLP = interfaceC22248AiS.BLP();
            if (j3 > 0) {
                InterfaceC22229Ai7 interfaceC22229Ai7 = c200739fk.A0B;
                if (c8emBLP != C8EM.VIDEO) {
                    j3 = -j3;
                }
                interfaceC22229Ai7.A8h("audio_video_lag_ns", String.valueOf(j3));
                interfaceC22229Ai7.A8h("synchronizer_tthd", String.valueOf(c200739fk.A06 - c200739fk.A07));
                interfaceC22229Ai7.A8h("synchronizer_have_data_ts_diff_ms", String.valueOf(c200739fk.A05));
                interfaceC22229Ai7.A8h("synchronizer_tts", String.valueOf(System.currentTimeMillis() - c200739fk.A06));
            }
        }
        interfaceC22248AiS.DC5(new AFT(c21275AFe));
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0031, code lost:
    
        if (r19.A06.element != false) goto L78;
     */
    @Override // p000X.InterfaceC22202Aha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean ADq(C8EM c8em, long j, long j2) {
        long jA0B;
        AWu aWu;
        AXF axf;
        Object objValueOf;
        Object obj;
        C03G c03g;
        C24750yX.A0G(c8em, 0);
        String strName = c8em.name();
        Long lValueOf = Long.valueOf(j);
        SystemClock.elapsedRealtimeNanos();
        System.nanoTime();
        SystemClock.elapsedRealtimeNanos();
        System.nanoTime();
        C8EM c8em2 = C8EM.AUDIO;
        if (c8em != c8em2 || !this.A04.element) {
            C8EM c8em3 = C8EM.VIDEO;
            if (c8em != c8em3) {
                if (c8em != c8em2) {
                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("This synchronizer does not support ", strName));
                }
            }
            C21275AFe c21275AFe = this.A02;
            C200739fk c200739fk = c21275AFe.A03;
            if (c200739fk != null) {
                if (c8em == c8em3) {
                    c200739fk.A04 = (System.nanoTime() - j) / 1000000;
                    c200739fk.A03 = AbstractC93734aB.A07(j2);
                    c200739fk.A0A++;
                    c200739fk.A09 = System.currentTimeMillis();
                } else if (c8em == c8em2) {
                    c200739fk.A02++;
                    c200739fk.A01 = System.currentTimeMillis();
                }
            }
            C03G c03g2 = this.A07;
            if (c03g2.element == null) {
                if (c8em == c8em2) {
                    c03g = this.A08;
                } else if (c8em == c8em3) {
                    c03g = this.A09;
                }
                c03g.element = lValueOf;
            }
            C0BN c0bn = this.A05;
            if (!c0bn.element && (obj = this.A08.element) != null) {
                C03G c03g3 = this.A09;
                if (c03g3.element != null) {
                    c0bn.element = true;
                    if (c200739fk != null) {
                        long jA07 = AnonymousClass001.A07(obj) - AnonymousClass001.A07(c03g3.element);
                        c200739fk.A06 = System.currentTimeMillis();
                        c200739fk.A05 = jA07 / 1000000;
                    }
                }
            }
            if (!c0bn.element) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('(');
                sbA0k.append(c8em);
                C18960nH.A0F("TimestampAVSynchronizer", AnonymousClass001.A0e(") *** Still waiting for each data...", sbA0k));
                return false;
            }
            if (c8em == c8em2) {
                jA0B = AbstractC165647oU.A0B(this.A08);
                aWu = new AWu(this, 2);
                axf = new AXF(this, 0);
            } else {
                jA0B = AbstractC165647oU.A0B(this.A09);
                aWu = new AWu(this, 3);
                axf = new AXF(this, 1);
            }
            long j3 = c21275AFe.A00;
            if (j3 > 0) {
                C03G c03g4 = this.A08;
                long jA0B2 = AbstractC165647oU.A0B(c03g4);
                C03G c03g5 = this.A09;
                if (Math.abs(jA0B2 - AbstractC165647oU.A0B(c03g5)) > j3) {
                    axf.invoke(lValueOf, Long.valueOf(Math.min(AnonymousClass001.A07(c03g4.element), AnonymousClass001.A07(c03g5.element))));
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append('(');
                    sbA0k2.append(c8em);
                    C18960nH.A0O("TimestampAVSynchronizer", AnonymousClass001.A0e(") Desync is too big (%s [ms], limit=%s [ms]), enabling encoding without synchronizing", sbA0k2), Long.valueOf((AnonymousClass001.A07(c03g4.element) - AnonymousClass001.A07(c03g5.element)) / 1000000), Long.valueOf(j3 / 1000000));
                    return true;
                }
            }
            if (AbstractC165627oS.A1a(aWu)) {
                C24750yX.A0C(c8em.toString().toLowerCase(Locale.ROOT));
                if (jA0B != j) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append('(');
                    sbA0k3.append(c8em);
                    C18960nH.A0E("TimestampAVSynchronizer", AnonymousClass001.A0e(") Not possible 1", sbA0k3));
                    throw AnonymousClass001.A0T("Not possible 1");
                }
                objValueOf = Long.valueOf(jA0B);
                c03g2.element = objValueOf;
            } else {
                Object obj2 = c03g2.element;
                if (obj2 == null) {
                    C24750yX.A0C(c8em.toString().toLowerCase(Locale.ROOT));
                    return false;
                }
                if (j < AnonymousClass001.A07(obj2)) {
                    C24750yX.A0C(c8em.toString().toLowerCase(Locale.ROOT));
                    ((Number) c03g2.element).longValue();
                    return false;
                }
                objValueOf = c03g2.element;
            }
            axf.invoke(lValueOf, objValueOf);
            return true;
        }
        return true;
    }

    @Override // p000X.InterfaceC22202Aha
    public void Cax(C8EM c8em) {
        C24750yX.A0G(c8em, 0);
    }

    @Override // p000X.InterfaceC22202Aha
    public void Cay(C8EM c8em) {
        C24750yX.A0G(c8em, 0);
    }

    @Override // p000X.InterfaceC22202Aha
    public void Caz(C9TU c9tu) {
        C21275AFe c21275AFe = this.A02;
        C8E6 c8e6 = c21275AFe.A02;
        if (c8e6 != null) {
            c8e6.A00.A06(c9tu);
        }
        C8E6 c8e62 = c21275AFe.A02;
        if (c8e62 != null) {
            c8e62.A00(this.A00);
            throw C0RU.createAndThrow();
        }
    }
}
