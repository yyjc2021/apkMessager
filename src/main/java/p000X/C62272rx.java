package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.2rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62272rx implements InterfaceC90274Jd {

    /* renamed from: $t */
    public final int f147$t;
    public final Object A00;

    public C62272rx(Object obj, int i) {
        this.f147$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu8(String str, int i, String str2) {
        switch (this.f147$t) {
            case 0:
                C24750yX.A0H(str, 0, str2);
                FbUserSession fbUserSessionA03 = C1BN.A03();
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) this.A00;
                C24750yX.A0G(fbUserSessionA03, 0);
                messagingStateChangePerformanceLogger.A01 = str;
                messagingStateChangePerformanceLogger.A0Q = "Login Completed";
                C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(messagingStateChangePerformanceLogger.A0J);
                synchronized (c31461Sv) {
                    boolean z = c31461Sv.A04;
                    boolean z2 = c31461Sv.A05;
                    if (z) {
                        if (!z2) {
                            C31461Sv.A01(fbUserSessionA03, c31461Sv, "chatd_loging_complete");
                        }
                        C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_chatd_login_complete");
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "login_type", i);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "registration_result", str2);
                    }
                }
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "chatd_login_completed");
                if (C2UG.A00()) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "debug_message", str);
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                C24750yX.A0H(str, 0, str2);
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(abstractC22375Akb, new C2R0(abstractC22375Akb, str, str2, i));
                return;
            default:
                C1SL c1sl = (C1SL) this.A00;
                C30651Ow c30651Ow = c1sl.A04;
                if (c30651Ow != null) {
                    MarkerEditor markerEditorWithMarker = C273418w.A0C(c1sl.A09).withMarker(c30651Ow.A01, c30651Ow.A00);
                    markerEditorWithMarker.point("chatd_login_end");
                    markerEditorWithMarker.annotate("chatd_login_type", i);
                    markerEditorWithMarker.markerEditingCompleted();
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu9() {
        switch (this.f147$t) {
            case 0:
                C1BN.A09();
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) this.A00;
                messagingStateChangePerformanceLogger.A0Q = "Started";
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "chatd_started");
                break;
            case 1:
                break;
            case 2:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(abstractC22375Akb, new C22392Aks(abstractC22375Akb, 48));
                break;
            default:
                C1SL c1sl = (C1SL) this.A00;
                C30651Ow c30651Ow = c1sl.A04;
                if (c30651Ow != null) {
                    ((QuickPerformanceLogger) c1sl.A09.A00.get()).markerPoint(c30651Ow.A01, c30651Ow.A00, "chatd_login_start");
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        switch (this.f147$t) {
            case 0:
                FbUserSession fbUserSessionA03 = C1BN.A03();
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) this.A00;
                C24750yX.A0G(fbUserSessionA03, 0);
                C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(messagingStateChangePerformanceLogger.A0J);
                synchronized (c31461Sv) {
                    boolean z = c31461Sv.A04;
                    boolean z2 = c31461Sv.A05;
                    c31461Sv.A08 = false;
                    if (z && z2) {
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_disconnect_change_source", i);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_disconnect_change_reason", i2);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connection_failure", i3);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_disconnect_reason", i4);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_disconnected_dns_resolution_method", i5);
                        if (C18N.A1X(C1CO.A08(), 36313287065672672L)) {
                            C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_disconnected_ip_addresses", str2);
                        }
                        C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_chatd_disconnected");
                        C31461Sv.A02(c31461Sv, "chatd_disconnected");
                    }
                }
                messagingStateChangePerformanceLogger.A0Q = "Disconnected";
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "chatd_disconnected");
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_disconnect_reason", i4);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connection_failure", i3);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_disconnect_change_source", i);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_disconnect_change_reason", i2);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_disconnected_dns_resolution_method", i5);
                if (str2 != null && C18N.A1X(MessagingStateChangePerformanceLogger.A00(messagingStateChangePerformanceLogger), 36313287065672672L)) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "chatd_disconnected_ip_addresses", str2);
                }
                messagingStateChangePerformanceLogger.A01 = null;
                return;
            case 1:
                return;
            case 2:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(abstractC22375Akb, new C64192vW(abstractC22375Akb, i, i2, 0));
                return;
            default:
                C1SL c1sl = (C1SL) this.A00;
                int i6 = c1sl.A00;
                if (i6 <= 5) {
                    C1SL.A00(c1sl, "chatd_disconnected_", i6);
                }
                c1sl.A00++;
                return;
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuB(int i, int i2, int i3) {
        switch (this.f147$t) {
            case 0:
                FbUserSession fbUserSessionA03 = C1BN.A03();
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) this.A00;
                C24750yX.A0G(fbUserSessionA03, 0);
                C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(messagingStateChangePerformanceLogger.A0J);
                synchronized (c31461Sv) {
                    boolean z = c31461Sv.A04;
                    boolean z2 = c31461Sv.A05;
                    c31461Sv.A08 = false;
                    if (z) {
                        if (!z2) {
                            C31461Sv.A01(fbUserSessionA03, c31461Sv, "chatd_connecting");
                        }
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connect_change_source", i);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connect_change_reason", i2);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connect_reason", i3);
                        C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_chatd_connecting");
                    }
                }
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "chatd_connecting");
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connect_reason", i3);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connect_change_source", i);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connect_change_reason", i2);
                return;
            case 1:
                C31441St.A00((C31441St) this.A00);
                return;
            case 2:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(abstractC22375Akb, new C64192vW(abstractC22375Akb, i, i2, 1));
                return;
            default:
                C1SL c1sl = (C1SL) this.A00;
                int i4 = c1sl.A00;
                if (i4 <= 5) {
                    C1SL.A00(c1sl, "chatd_connecting_", i4);
                    return;
                }
                return;
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuC(int i, int i2, String str, int i3, String str2) {
        switch (this.f147$t) {
            case 0:
                FbUserSession fbUserSessionA03 = C1BN.A03();
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) this.A00;
                C24750yX.A0G(fbUserSessionA03, 0);
                C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(messagingStateChangePerformanceLogger.A0J);
                synchronized (c31461Sv) {
                    boolean z = c31461Sv.A04;
                    boolean z2 = c31461Sv.A05;
                    c31461Sv.A08 = true;
                    if (z && z2) {
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connection_id", i);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_winner_stream_ip_address", str);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_winner_stream_port", i2);
                        C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connected_dns_resolution_method", i3);
                        if (C18N.A1X(C1CO.A08(), 36313287065672672L)) {
                            C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "chatd_connected_ip_addresses", str2);
                        }
                        C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_chatd_connected");
                    }
                }
                messagingStateChangePerformanceLogger.A0Q = "Connected";
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connection_id", i);
                if (str != null) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "chatd_winner_stream_ip_address", str);
                }
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_winner_stream_port", i2);
                MessagingStateChangePerformanceLogger.A05(messagingStateChangePerformanceLogger, "chatd_connected_dns_resolution_method", i3);
                if (str2 != null && C18N.A1X(MessagingStateChangePerformanceLogger.A00(messagingStateChangePerformanceLogger), 36313287065672672L)) {
                    MessagingStateChangePerformanceLogger.A07(messagingStateChangePerformanceLogger, "chatd_connected_ip_addresses", str2);
                }
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "chatd_connected");
                messagingStateChangePerformanceLogger.A01 = null;
                return;
            case 1:
                return;
            case 2:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A00;
                C273418w c273418w = C1WD.A05;
                AbstractC22375Akb.A01(abstractC22375Akb, new C22392Aks(abstractC22375Akb, 49));
                return;
            default:
                C1SL c1sl = (C1SL) this.A00;
                int i4 = c1sl.A00;
                if (i4 <= 5) {
                    C1SL.A00(c1sl, "chatd_connected_", i4);
                    return;
                }
                return;
        }
    }
}
