package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62062ra extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f138$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62062ra(Object obj, Object obj2, Object obj3, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3) {
        super(0);
        this.f138$t = i3;
        this.A04 = obj;
        this.A00 = i;
        this.A03 = obj2;
        this.A02 = obj3;
        this.A08 = str;
        this.A0A = str2;
        this.A09 = str3;
        this.A06 = str4;
        this.A05 = str5;
        this.A01 = i2;
        this.A07 = str6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
    
        if ((r4 & 1024) == 0) goto L21;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        String str;
        String str2;
        C1T6 c1t6;
        C1T5 c1t5;
        int i;
        String str3;
        switch (this.f138$t) {
            case 0:
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) this.A04;
                int i2 = this.A00;
                if (!MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger).isMarkerOn(729356106, i2)) {
                    C1W0 c1w0 = (C1W0) this.A03;
                    c1w0.A00 = 0;
                    c1w0.A01 = 0;
                    c1w0.A04 = 0;
                    c1w0.A05 = 0;
                    c1w0.A02 = 0;
                    c1w0.A07 = ((C0Js) messagingConnectionBlackoutLogger.A0A.A00.get()).now();
                    c1w0.A03 = 0;
                    c1w0.A08 = null;
                    c1w0.A0A = null;
                    c1w0.A09 = null;
                    c1w0.A0B = null;
                    c1w0.A0C = null;
                }
                C1W0 c1w02 = (C1W0) this.A03;
                c1w02.A0F = "disconnected";
                Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
                while (it.hasNext()) {
                    MessagingConnectionBlackoutLogger.A07(messagingConnectionBlackoutLogger, new C57042gy((FbUserSession) this.A02, c1w02, messagingConnectionBlackoutLogger, this.A08, this.A0A, this.A09, this.A06, this.A05, this.A07, ((Number) it.next()).intValue(), i2, this.A01));
                }
                c1w02.A0G = null;
                c1w02.A06 = 0;
                c1w02.A0D = null;
                c1w02.A0E = null;
                break;
            case 1:
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger2 = (MessagingConnectionBlackoutLogger) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                int i3 = this.A00;
                C1W0 c1w03 = (C1W0) this.A03;
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerStart(729356106, i3, true);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, "instrumentation_version", ConstantsKt.CAMERA_ID_BACK);
                QuickPerformanceLogger quickPerformanceLoggerA02 = MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2);
                String strA03 = MessagingConnectionBlackoutLogger.A03(i3);
                quickPerformanceLoggerA02.markerAnnotate(729356106, i3, "transport", strA03);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, "force_refresh_network", false);
                C56902gk.A00.A02(fbUserSession, (C1GO) messagingConnectionBlackoutLogger2.A05.A00.get(), MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger2), MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2), 729356106, i3);
                QuickPerformanceLogger quickPerformanceLoggerA022 = MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2);
                if (i3 == 1) {
                    str = messagingConnectionBlackoutLogger2.A0F.A0F;
                    str2 = "chatd_connection_state";
                } else {
                    str = messagingConnectionBlackoutLogger2.A0H.A0F;
                    str2 = "mqtt_connection_state";
                }
                quickPerformanceLoggerA022.markerAnnotate(729356106, i3, str2, str);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerPoint(729356106, i3, AbstractC10760Rg.A0n("network_", MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger2).A0J(), MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger2).A0R() ? "connected" : "disconnected", '_'));
                if (messagingConnectionBlackoutLogger2.A00 != null) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, "connection_banner_content", messagingConnectionBlackoutLogger2.A00);
                }
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerPoint(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnected"));
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnect_reason"), this.A06);
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, "marker_start_reason", this.A08);
                String str4 = this.A05;
                if (str4 != null) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_connect_fail_reason"), str4);
                }
                if (i3 == 2) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_previous_winner_stream_ip_address"), c1w03.A0G);
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_previous_winner_stream_port"), c1w03.A06);
                    if (messagingConnectionBlackoutLogger2.A0J) {
                        MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_previous_connected_ip_addresses"), c1w03.A0D);
                    }
                }
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_previous_network_type"), c1w03.A0E);
                String str5 = this.A0A;
                if (str5 != null) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnect_change_source"), str5);
                }
                String str6 = this.A09;
                if (str6 != null) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnect_change_reason"), str6);
                }
                MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnected_dns_resolution_method"), this.A01);
                if (messagingConnectionBlackoutLogger2.A0J) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, AbstractC10760Rg.A0Z(strA03, "_disconnected_ip_addresses"), this.A07);
                }
                if (messagingConnectionBlackoutLogger2.A0M) {
                    MessagingConnectionBlackoutLogger.A02(messagingConnectionBlackoutLogger2).markerAnnotate(729356106, i3, "network_prop_at_marker_start", MessagingConnectionBlackoutLogger.A04(messagingConnectionBlackoutLogger2.A04.A04));
                    break;
                }
                break;
            case 2:
                c1t6 = (C1T6) this.A03;
                String str7 = this.A06;
                c1t6.A0G = str7;
                String str8 = this.A05;
                c1t6.A0F = str8;
                String str9 = this.A08;
                c1t6.A0I = str9;
                c1t5 = (C1T5) this.A04;
                i = this.A00;
                if (C1T5.A01(c1t5).isMarkerOn(729363290, i)) {
                    int i4 = c1t6.A07;
                    if (i4 <= 15) {
                        C1T5.A0A(c1t5, String.valueOf(i4), this.A0A, this.A09, str9, str7, str8, this.A07, i, this.A01);
                        C1T5.A01(c1t5).markerPoint(729363290, i, AbstractC10760Rg.A0V("disconnected_", c1t6.A07));
                    }
                    C1T5.A0A(c1t5, "last", this.A0A, this.A09, str9, str7, str8, this.A07, i, this.A01);
                    C1T5.A01(c1t5).markerPoint(729363290, i, "disconnected_last");
                    if (!c1t6.A0K) {
                        str3 = "not_connected";
                        C1T5.A09(c1t6, c1t5, str3, i);
                        break;
                    } else {
                        c1t6.A0H = "success";
                        C1T5.A08(c1t6, c1t5, i);
                        C1T5.A01(c1t5).markerEnd(729363290, i, (short) 2);
                        C1T5.A07(c1t6);
                        break;
                    }
                }
                break;
            default:
                c1t6 = (C1T6) this.A03;
                if (c1t6.A06 == 0) {
                    c1t6.A0D = ((C0Js) ((C1T5) this.A04).A09.A00.get()).now();
                }
                c1t6.A06++;
                String str10 = this.A06;
                c1t6.A0G = str10;
                String str11 = this.A05;
                c1t6.A0F = str11;
                String str12 = this.A08;
                c1t6.A0I = str12;
                c1t5 = (C1T5) this.A04;
                i = this.A00;
                if (C1T5.A01(c1t5).isMarkerOn(729363290, i)) {
                    int i5 = c1t6.A07;
                    if (i5 <= 15) {
                        C1T5.A0A(c1t5, String.valueOf(i5), this.A0A, this.A09, str12, str10, str11, this.A07, i, this.A01);
                        C1T5.A01(c1t5).markerPoint(729363290, i, AbstractC10760Rg.A0V("connect_failed_", c1t6.A07));
                    }
                    if (i == 2 && !c1t6.A0K && str10 != null) {
                        int i6 = Integer.parseInt(str10);
                        if (Integer.valueOf(i6) != null) {
                            break;
                        }
                    }
                    C1T5.A0A(c1t5, "last", this.A0A, this.A09, str12, str10, str11, this.A07, i, this.A01);
                    C1T5.A01(c1t5).markerPoint(729363290, i, "connect_failed_last");
                    str3 = "connect_failed";
                    C1T5.A09(c1t6, c1t5, str3, i);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
