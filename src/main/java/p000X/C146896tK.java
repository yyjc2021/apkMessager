package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6tK */
/* loaded from: classes4.dex */
public final class C146896tK implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C141056il A02;
    public final C146906tL A03;
    public final C146906tL A04;
    public final C146906tL A05;
    public final C146886tJ A06;
    public final InterfaceC36410HRk A07;
    public final Long A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    /* JADX WARN: Multi-variable type inference failed */
    public C146896tK(C146876tI c146876tI) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = 0L;
        this.A04 = c146906tL;
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = 0;
        this.A05 = c146906tL2;
        C146906tL c146906tL3 = new C146906tL();
        c146906tL3.A00 = 0L;
        this.A03 = c146906tL3;
        this.A02 = c146876tI.A00;
        boolean z = c146876tI.A08;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean bool = boolValueOf;
        if (boolValueOf != null) {
            this.A0D = z;
            InterfaceC36410HRk interfaceC36410HRk = c146876tI.A02;
            bool = interfaceC36410HRk;
            if (interfaceC36410HRk != 0) {
                this.A07 = interfaceC36410HRk;
                this.A06 = c146876tI.A01;
                boolean z2 = c146876tI.A06;
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                bool = boolValueOf2;
                if (boolValueOf2 != null) {
                    this.A0B = z2;
                    this.A08 = c146876tI.A03;
                    this.A09 = c146876tI.A04;
                    boolean z3 = c146876tI.A07;
                    Boolean boolValueOf3 = Boolean.valueOf(z3);
                    bool = boolValueOf3;
                    if (boolValueOf3 != null) {
                        this.A0C = z3;
                        boolean z4 = c146876tI.A05;
                        Boolean boolValueOf4 = Boolean.valueOf(z4);
                        bool = boolValueOf4;
                        if (boolValueOf4 != null) {
                            this.A0A = z4;
                            this.A00 = null;
                            return;
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(bool);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, C72I.class, C1513672j.class, C72k.class, C1513872m.class, C72n.class, C1513972o.class, PauseActivityEvent.class, C1514872z.class, C1516573r.class, C1516673t.class, C1516773u.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SendSpeedLoggingPlugin";
    }

    /* JADX WARN: Code restructure failed: missing block: B:215:0x01a8, code lost:
    
        if (r8 != false) goto L216;
     */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:315:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        PerformanceLoggingEvent performanceLoggingEvent;
        InterfaceC36410HRk interfaceC36410HRk;
        int i;
        String str;
        String strValueOf;
        String str2;
        C1515073b c1515073b;
        Long l;
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C60X c60x = (C60X) obj;
                String str3 = this.A09;
                C146906tL c146906tL = this.A05;
                C146906tL c146906tL2 = this.A03;
                C146906tL c146906tL3 = this.A04;
                C24750yX.A0G(c60x, 0);
                C24750yX.A0G(c146906tL, 2);
                C24750yX.A0G(c146906tL2, 3);
                C24750yX.A0G(c146906tL3, 4);
                c146906tL.A00 = Integer.valueOf(c60x.A04.size() + 1);
                if (C24750yX.areEqual(C2M9.A01.toString(), str3) || C24750yX.areEqual(C2M9.A0D.toString(), str3)) {
                    HeterogeneousMap heterogeneousMapA00 = c60x.A00();
                    c146906tL2.A00 = Long.valueOf((heterogeneousMapA00 == null || (c1515073b = (C1515073b) heterogeneousMapA00.A00(C1515073b.A01)) == null || (l = c1515073b.A00) == null) ? 0L : l.longValue());
                }
                c146906tL3.A00 = Long.valueOf(((C73N) c60x.A00().A01(C73N.A02, C73N.A01)).A00);
                return;
            }
        }
        if (!(composerEvent instanceof C1513872m)) {
            if (composerEvent instanceof C1516573r) {
                if (!this.A01) {
                    this.A01 = true;
                }
                performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                interfaceC36410HRk = this.A07;
                C24750yX.A0G(performanceLoggingEvent, 0);
                C24750yX.A0G(interfaceC36410HRk, 1);
                i = performanceLoggingEvent.A00;
                str = "SEND_START";
            } else if (composerEvent instanceof C1513972o) {
                if (!this.A01) {
                    this.A01 = true;
                }
                performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                interfaceC36410HRk = this.A07;
                C24750yX.A0G(performanceLoggingEvent, 0);
                C24750yX.A0G(interfaceC36410HRk, 1);
                i = performanceLoggingEvent.A00;
                str = "audio_pre_process_start";
            } else if (composerEvent instanceof C1514872z) {
                if (!this.A01) {
                    this.A01 = true;
                }
                performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                interfaceC36410HRk = this.A07;
                C24750yX.A0G(performanceLoggingEvent, 0);
                C24750yX.A0G(interfaceC36410HRk, 1);
                i = performanceLoggingEvent.A00;
                str = "audio_pre_process_end";
            } else if (composerEvent instanceof C1516673t) {
                if (!this.A01) {
                    this.A01 = true;
                }
                performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                interfaceC36410HRk = this.A07;
                C24750yX.A0G(performanceLoggingEvent, 0);
                C24750yX.A0G(interfaceC36410HRk, 1);
                i = performanceLoggingEvent.A00;
                str = "create_message_list_start";
            } else {
                if (!(composerEvent instanceof C1516773u)) {
                    if (composerEvent instanceof C1513672j) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        C1513672j c1513672j = (C1513672j) composerEvent;
                        InterfaceC36410HRk interfaceC36410HRk2 = this.A07;
                        C24750yX.A0G(c1513672j, 0);
                        C24750yX.A0G(interfaceC36410HRk2, 1);
                        List list = c1513672j.A00;
                        if (list.isEmpty()) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (interfaceC36410HRk2.Bed(iIntValue, c1513672j.A02)) {
                                C18960nH.A0F("SendSpeedLoggingPlugin", AbstractC10760Rg.A0V("EndSendMessageLoggingEvent for instanceKey: ", iIntValue));
                            }
                        }
                        return;
                    }
                    if (composerEvent instanceof C72k) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        C72k c72k = (C72k) composerEvent;
                        InterfaceC36410HRk interfaceC36410HRk3 = this.A07;
                        C24750yX.A0G(c72k, 0);
                        C24750yX.A0G(interfaceC36410HRk3, 1);
                        interfaceC36410HRk3.Bee(c72k.A01, c72k.A00, ((PerformanceLoggingEvent) c72k).A00, ((PerformanceLoggingEvent) c72k).A02, c72k.A02);
                        return;
                    }
                    if (composerEvent instanceof PauseActivityEvent) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        InterfaceC36410HRk interfaceC36410HRk4 = this.A07;
                        C24750yX.A0G(interfaceC36410HRk4, 0);
                        interfaceC36410HRk4.ARG();
                        return;
                    }
                    if (composerEvent instanceof C72n) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        C72n c72n = (C72n) composerEvent;
                        InterfaceC36410HRk interfaceC36410HRk5 = this.A07;
                        C24750yX.A0G(c72n, 0);
                        C24750yX.A0G(interfaceC36410HRk5, 1);
                        Iterator it2 = c72n.A01.iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            AbstractC113835Vp.A00(interfaceC36410HRk5, "MESSAGE_RENDER_START", iIntValue2);
                            interfaceC36410HRk5.A8U(iIntValue2, "rendered_message_size", String.valueOf(c72n.A00));
                        }
                        return;
                    }
                    return;
                }
                if (!this.A01) {
                    this.A01 = true;
                }
                performanceLoggingEvent = (PerformanceLoggingEvent) composerEvent;
                interfaceC36410HRk = this.A07;
                C24750yX.A0G(performanceLoggingEvent, 0);
                C24750yX.A0G(interfaceC36410HRk, 1);
                i = performanceLoggingEvent.A00;
                str = "create_message_list_end";
            }
            interfaceC36410HRk.A7I(i, str, performanceLoggingEvent.A02);
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        C1513872m c1513872m = (C1513872m) composerEvent;
        InterfaceC36410HRk interfaceC36410HRk6 = this.A07;
        String str4 = this.A09;
        C141056il c141056il = this.A02;
        C146886tJ c146886tJ = this.A06;
        boolean z = this.A0B;
        boolean z2 = this.A0A;
        boolean z3 = this.A0C;
        boolean z4 = this.A0D;
        Long l2 = this.A08;
        Object obj2 = this.A05.A00;
        Number number = (Number) this.A03.A00;
        Number number2 = (Number) this.A04.A00;
        C24750yX.A0G(c1513872m, 0);
        C24750yX.A0G(interfaceC36410HRk6, 1);
        String str5 = c1513872m.A06;
        AbstractC16250gj.A1H(Long.valueOf(C24750yX.areEqual(str5, "text") ? 21L : -1L), Long.valueOf(str4 == null ? -1L : (AbstractC18130li.A0V(str4, "ADVANCED_CRYPTO", true) || AbstractC18130li.A0V(str4, "TINCAN", true)) ? 999L : 1001L));
        Long l3 = c1513872m.A04;
        int i2 = ((PerformanceLoggingEvent) c1513872m).A00;
        long j = ((PerformanceLoggingEvent) c1513872m).A02;
        int i3 = c1513872m.A01;
        interfaceC36410HRk6.DBn(l3, str5, i2, i3, j);
        interfaceC36410HRk6.A8U(i2, "thread_type", str4 == null ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : str4);
        interfaceC36410HRk6.A8U(i2, "send_type", str5);
        interfaceC36410HRk6.A8U(i2, "send_trigger", c1513872m.A07);
        interfaceC36410HRk6.A8U(i2, "is_thumbnail_prefetch", String.valueOf(c1513872m.A00));
        interfaceC36410HRk6.A8U(i2, "send_media_count", String.valueOf(i3));
        interfaceC36410HRk6.A8U(i2, "send_media_size_sum", String.valueOf(c1513872m.A02));
        interfaceC36410HRk6.A8U(i2, "message_life_time_ms", String.valueOf(number2));
        interfaceC36410HRk6.A8U(i2, "is_disappearing_message", String.valueOf(number2 == null || number2.longValue() != 0));
        interfaceC36410HRk6.A8U(i2, "is_view_once_message", String.valueOf(c1513872m.A03));
        if ("bump".equals(str5) && (str2 = c1513872m.A05) != null) {
            interfaceC36410HRk6.A8U(i2, "send_sub_message_type", str2);
        }
        if (!C24750yX.areEqual(C2M9.A01.toString(), str4)) {
            if (C24750yX.areEqual(C2M9.A0D.toString(), str4)) {
                interfaceC36410HRk6.A8U(i2, "group_size", String.valueOf(obj2));
                if (z3) {
                    interfaceC36410HRk6.A8U(i2, "thread_fbid", String.valueOf(l2));
                    strValueOf = (number == null || number.longValue() != 0) ? String.valueOf(number) : String.valueOf(l2);
                }
            }
            if (c141056il != null) {
                interfaceC36410HRk6.A8U(i2, "chatd_connection_state", ((C31461Sv) c141056il.A01.A00.get()).A03());
                interfaceC36410HRk6.A8U(i2, "mqtt_connection_state", c141056il.A00());
                interfaceC36410HRk6.A8U(i2, "network_state_is_connected", String.valueOf(((FbNetworkManager) c141056il.A00.A00.get()).A0R()));
            }
            if (c146886tJ == null) {
                AtomicInteger atomicInteger = c146886tJ.A00;
                interfaceC36410HRk6.A8U(i2, "event_count_since_start", String.valueOf(atomicInteger.get()));
                atomicInteger.incrementAndGet();
                return;
            }
            return;
        }
        interfaceC36410HRk6.A8U(i2, "group_size", String.valueOf(obj2));
        if (z) {
            interfaceC36410HRk6.A8U(i2, "thread_fbid", z4 ? String.valueOf(number) : String.valueOf(l2));
        }
        interfaceC36410HRk6.A8U(i2, "consistent_thread_fbid", strValueOf);
        if (c141056il != null) {
        }
        if (c146886tJ == null) {
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
