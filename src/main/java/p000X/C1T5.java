package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1T5 */
/* loaded from: classes2.dex */
public final class C1T5 implements InterfaceC09490Kz, InterfaceC90274Jd {
    public final C46Z A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C1T6 A0A;
    public final C1T6 A0B;
    public final C1T6 A0C;
    public final C4M4 A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final Context A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final boolean A0J;

    public C1T5() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A08 = c273418wA00;
        this.A0I = C273518x.A00(16494);
        this.A02 = C273518x.A00(65725);
        this.A0F = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36313287062920144L);
        this.A0E = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A08.A00.get())).Ac4(36313287065672672L);
        this.A0J = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A08.A00.get())).Ac4(36313287066459109L);
        this.A05 = C273518x.A00(65824);
        this.A09 = C273518x.A00(65750);
        this.A07 = C273518x.A00(67803);
        this.A06 = C273518x.A00(67806);
        this.A01 = C273518x.A00(67800);
        this.A0H = C273518x.A00(67798);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0G = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 65619);
        this.A04 = C273518x.A00(67666);
        this.A0A = new C1T6(new LinkedHashMap());
        this.A0C = new C1T6(new LinkedHashMap());
        this.A0B = new C1T6(new LinkedHashMap());
        this.A00 = new C62432sD(this, 0);
        this.A0D = new C4M4() { // from class: X.1T7
            public C1T7() {
            }

            @Override // p000X.C4M4
            public void BnA(long j, long j2, long j3, long j4) {
                C1T5 c1t5 = this.A00;
                C1T5.A0B(c1t5, new C79913nR(c1t5.A0A, c1t5, 2, j, j2, j3, j4));
                C1T5.A0B(c1t5, new C79913nR(c1t5.A0C, c1t5, 1, j, j2, j3, j4));
                C1T5.A0B(c1t5, new C79913nR(c1t5.A0B, c1t5, 3, j, j2, j3, j4));
            }

            @Override // p000X.C4M4
            public void BnB() {
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C1T5 c1t5 = this.A00;
                C1T5.A0B(c1t5, new C61892rJ(2, 1, c1t5.A0A, c1t5));
                C1T5.A0B(c1t5, new C61892rJ(1, 1, c1t5.A0C, c1t5));
                C1T5.A0B(c1t5, new C61892rJ(3, 1, c1t5.A0B, c1t5));
            }

            @Override // p000X.C4M4
            public void CDe(int i, int i2) {
                C1T5 c1t5 = this.A00;
                C1T5.A0B(c1t5, new C57252hN(c1t5.A0C, c1t5, 1, i, i2));
                C1T5.A0B(c1t5, new C57252hN(c1t5.A0A, c1t5, 2, i, i2));
                C1T5.A0B(c1t5, new C57252hN(c1t5.A0B, c1t5, 3, i, i2));
            }

            @Override // p000X.C4M4
            public void CDf(boolean z, int i) {
                C1BN.A0C();
                C1T5 c1t5 = this.A00;
                C1T5.A0B(c1t5, new C74833bw(c1t5.A0C, c1t5, 1, i, z));
                C1T5.A0B(c1t5, new C74833bw(c1t5.A0A, c1t5, 2, i, z));
                C1T5.A0B(c1t5, new C74833bw(c1t5.A0B, c1t5, 3, i, z));
            }

            @Override // p000X.C4M4
            public void CHj(int i) {
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C1T5 c1t5 = this.A00;
                C1T5.A0B(c1t5, new C61902rK(c1t5, 1, c1t5.A0C, i, 0));
                C1T5.A0B(c1t5, new C61902rK(c1t5, 2, c1t5.A0A, i, 0));
                C1T5.A0B(c1t5, new C61902rK(c1t5, 3, c1t5.A0B, i, 0));
            }
        };
    }

    public static final MessagingConnectionTimelineLogger A00(C1T5 c1t5) {
        return (MessagingConnectionTimelineLogger) c1t5.A0H.A00.get();
    }

    public static final QuickPerformanceLogger A01(C1T5 c1t5) {
        return (QuickPerformanceLogger) c1t5.A0I.A00.get();
    }

    public static final void A02(FbUserSession fbUserSession, C1T6 c1t6, C1T5 c1t5, String str, String str2, int i, int i2, int i3, int i4) {
        if (A00(c1t5).A0B) {
            MessagingConnectionTimelineLogger messagingConnectionTimelineLoggerA00 = A00(c1t5);
            int i5 = 1;
            if (i != 1) {
                i5 = 2;
                if (i != 2) {
                    i5 = 3;
                }
            }
            messagingConnectionTimelineLoggerA00.A00(null, null, str, i3 == -1 ? null : String.valueOf(i3), i4 != -1 ? String.valueOf(i4) : null, str2, null, null, i5, 2);
        }
        if (c1t5.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, i != 1 ? i != 2 ? "DGW" : "CHATD" : "MQTT", "CONNECTED");
        }
        A0B(c1t5, new C62042rY(c1t5, c1t6, str, str2, i, i2, i3, i4, 0));
    }

    public static final void A03(FbUserSession fbUserSession, C1T6 c1t6, C1T5 c1t5, String str, String str2, String str3, int i) {
        if (A00(c1t5).A0B) {
            MessagingConnectionTimelineLogger messagingConnectionTimelineLoggerA00 = A00(c1t5);
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                }
            }
            messagingConnectionTimelineLoggerA00.A00(null, null, null, null, null, null, null, null, i2, 1);
        }
        if (c1t5.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, i != 1 ? i != 2 ? "DGW" : "CHATD" : "MQTT", "CONNECTING");
        }
        A0B(c1t5, new C41991sf(fbUserSession, c1t6, c1t5, str3, str, str2, i));
    }

    public static final void A04(FbUserSession fbUserSession, C1T6 c1t6, C1T5 c1t5, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2) {
        if (A00(c1t5).A0B) {
            MessagingConnectionTimelineLogger messagingConnectionTimelineLoggerA00 = A00(c1t5);
            int i3 = 1;
            if (i != 1) {
                i3 = 2;
                if (i != 2) {
                    i3 = 3;
                }
            }
            messagingConnectionTimelineLoggerA00.A00(str, str2, null, null, i2 == -1 ? null : String.valueOf(i2), str6, str5, str4, i3, 3);
        }
        if (c1t5.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, i != 1 ? i != 2 ? "DGW" : "CHATD" : "MQTT", "DISCONNECTED");
        }
        A0B(c1t5, new C62062ra(c1t5, c1t6, fbUserSession, str3, str, str2, str4, str5, str6, i, i2, 2));
    }

    private final void A05(FbUserSession fbUserSession, C1T6 c1t6, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2) {
        if (A00(this).A0B) {
            A00(this).A00(str, str2, null, null, i2 == -1 ? null : String.valueOf(i2), str6, str5, str4, i != 1 ? 2 : 1, 3);
        }
        if (this.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, i != 1 ? "CHATD" : "MQTT", "DISCONNECTED");
        }
        A0B(this, new C62062ra(this, c1t6, fbUserSession, str3, str, str2, str4, str5, str6, i, i2, 3));
    }

    public static final void A06(FbUserSession fbUserSession, C1T5 c1t5) {
        if (A00(c1t5).A0B) {
            MessagingConnectionTimelineLogger messagingConnectionTimelineLoggerA00 = A00(c1t5);
            NetworkInfo networkInfoA0B = ((FbNetworkManager) c1t5.A05.A00.get()).A0B(null, false);
            messagingConnectionTimelineLoggerA00.A00(networkInfoA0B != null ? networkInfoA0B.toString() : null, null, null, null, null, null, null, null, 4, 2);
        }
        if (c1t5.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, "MOBILE", "CONNECTED");
        }
    }

    public static final void A07(C1T6 c1t6) {
        c1t6.A0K = false;
        c1t6.A07 = 0;
        c1t6.A0J = null;
        c1t6.A0E = null;
        c1t6.A02 = 0;
        c1t6.A03 = 0;
        c1t6.A04 = 0;
        c1t6.A05 = 0;
        c1t6.A0L.clear();
        c1t6.A00 = 0;
        c1t6.A0B = 0L;
        c1t6.A08 = 0L;
        c1t6.A0A = 0L;
        c1t6.A09 = 0L;
    }

    public static final void A08(C1T6 c1t6, C1T5 c1t5, int i) {
        A01(c1t5).markerAnnotate(729363290, i, "mailbox_sync_count", c1t6.A02);
        A01(c1t5).markerAnnotate(729363290, i, "non_mailbox_sync_count", c1t6.A05);
        A01(c1t5).markerAnnotate(729363290, i, "mailbox_sync_paging_total", c1t6.A04);
        A01(c1t5).markerAnnotate(729363290, i, "mailbox_sync_paging_progress_count", c1t6.A03);
        Iterator it = c1t6.A0L.entrySet().iterator();
        int iA01 = 0;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0V("non_mailbox_sync_group_", AnonymousClass001.A01(entryA13.getKey())), AnonymousClass001.A01(entryA13.getValue()));
            iA01 += AnonymousClass001.A01(entryA13.getValue());
        }
        A01(c1t5).markerAnnotate(729363290, i, "non_mailbox_sync_group_total", iA01);
        A01(c1t5).markerAnnotate(729363290, i, "act_sync_count", c1t6.A00);
        A01(c1t5).markerAnnotate(729363290, i, "act_sync_preview_total_count", c1t6.A0B);
        A01(c1t5).markerAnnotate(729363290, i, "act_sync_preview_message_count", c1t6.A08);
        A01(c1t5).markerAnnotate(729363290, i, "act_sync_preview_receipt_count", c1t6.A0A);
        A01(c1t5).markerAnnotate(729363290, i, "act_sync_preview_notification_count", c1t6.A09);
        A01(c1t5).markerAnnotate(729363290, i, "sequence_step_count", c1t6.A07);
        C56902gk.A01((C1GO) c1t5.A02.A00.get(), (FbNetworkManager) c1t5.A05.A00.get(), A01(c1t5), 729363290, i);
    }

    @NeverInline
    public static final void A09(C1T6 c1t6, C1T5 c1t5, String str, int i) {
        A01(c1t5).markerAnnotate(729363290, i, "fail_reason", str);
        c1t6.A0H = str;
        A08(c1t6, c1t5, i);
        A01(c1t5).markerEnd(729363290, i, c1t6.A0K ? (short) 3 : (short) 4);
        A07(c1t6);
    }

    public static final void A0A(C1T5 c1t5, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2) {
        if (i == 2) {
            if (str2 != null) {
                A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("disconnect_change_source_", str), str2);
            }
            if (str3 != null) {
                A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("disconnect_change_reason_", str), str3);
            }
            A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("disconnect_dns_resolution_method_", str), i2);
            if (c1t5.A0E) {
                A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("disconnect_ip_addresses_", str), str7);
            }
            A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("sequence_state_", str), str4);
        }
        A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("disconnect_reason_", str), str5);
        if (str6 != null) {
            A01(c1t5).markerAnnotate(729363290, i, AbstractC10760Rg.A0Z("connect_fail_reason_", str), str6);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.1T5) */
    public static final synchronized void A0B(C1T5 c1t5, Function0 function0) {
        synchronized (c1t5) {
            if (c1t5.A0F) {
                function0.invoke();
            }
        }
    }

    public final void A0C(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (A00(this).A0B) {
            MessagingConnectionTimelineLogger messagingConnectionTimelineLoggerA00 = A00(this);
            NetworkInfo networkInfoA0B = ((FbNetworkManager) this.A05.A00.get()).A0B(null, false);
            messagingConnectionTimelineLoggerA00.A00(networkInfoA0B != null ? networkInfoA0B.toString() : null, null, null, null, null, null, null, null, 4, 3);
        }
        if (this.A0J) {
            ((C48705NLs) C272118f.A01(98851)).A02(fbUserSession, "MOBILE", "DISCONNECTED");
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu8(String str, int i, String str2) {
    }

    @Override // p000X.InterfaceC90274Jd
    public void Bu9() {
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuA(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C1T6 c1t6 = this.A0A;
        String strValueOf = String.valueOf(i);
        String strValueOf2 = String.valueOf(i2);
        String strValueOf3 = String.valueOf(i4);
        String strValueOf4 = String.valueOf(i3);
        if (i4 == 0) {
            A04(fbUserSessionA06, c1t6, this, strValueOf, strValueOf2, str, strValueOf3, strValueOf4, str2, 2, i5);
        } else {
            A05(fbUserSessionA06, c1t6, strValueOf, strValueOf2, str, strValueOf3, strValueOf4, str2, 2, i5);
        }
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuB(int i, int i2, int i3) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A03(C1BN.A06(interfaceC90234Iy), this.A0A, this, String.valueOf(i), String.valueOf(i2), String.valueOf(i3), 2);
    }

    @Override // p000X.InterfaceC90274Jd
    public void BuC(int i, int i2, String str, int i3, String str2) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A02(C1BN.A06(interfaceC90234Iy), this.A0A, this, str, str2, 2, i, i2, i3);
    }

    @Override // p000X.InterfaceC09490Kz
    public void CG9(String str) {
        C24750yX.A0G(str, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A05(C1BN.A06(interfaceC90234Iy), this.A0C, null, null, null, null, str, null, 1, -1);
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGA(String str) {
        C24750yX.A0G(str, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A03(C1BN.A06(interfaceC90234Iy), this.A0C, this, null, null, str, 1);
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGB() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A02(C1BN.A06(interfaceC90234Iy), this.A0C, this, null, null, 1, -1, -1, -1);
    }

    @Override // p000X.InterfaceC09490Kz
    public void CGC(String str) {
        C24750yX.A0G(str, 0);
        A04(C1BN.A05(C18N.A0D()), this.A0C, this, null, null, null, str, null, null, 1, -1);
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1V(String str) {
        C24750yX.A0G(str, 0);
        A0B(this, new C22410AlA(str, this.A0C, 10));
    }

    @Override // p000X.InterfaceC09490Kz
    public void D1W(int i, String str) {
        C24750yX.A0G(str, 1);
        C1BN.A0C();
        A0B(this, new C74853by(this, this.A0C, str, i, 1));
    }
}
