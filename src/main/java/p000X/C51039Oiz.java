package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.distribgw.client.presence.DgwPresenceClientImpl;
import com.facebook.distribgw.client.presence.stream.PresenceStreamSendCallback;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.presence.model.upi.AppState;
import com.facebook.presence.model.upi.PresencePollingMode;
import com.facebook.presence.model.upi.PresenceStatus;
import com.facebook.presence.model.upi.PresenceWriteRequest;
import com.facebook.presence.model.upi.PresenceWriteRequestType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oiz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51039Oiz implements C45X {
    public long A00;
    public PresenceStreamHandler A01;
    public String A02;
    public DgwPresenceClientImpl A03;
    public final long A04;
    public final PresencePollingMode A08;
    public final InterfaceC55938Rsp A0A;
    public final boolean A0B;
    public final C32011Xq A0E;
    public final boolean A0F;
    public final C1XB A0D = (C1XB) C272118f.A01(16635);
    public final PresenceStreamSendCallback A05 = new PresenceStreamSendCallback();
    public final C77713jH A0C = (C77713jH) C272118f.A01(32774);
    public final C32081Xy A06 = new C32081Xy("PresenceDgwManagerThread");
    public final C31951Xi A09 = (C31951Xi) C272118f.A01(83206);
    public final C273418w A07 = C273518x.A00(131141);

    public C51039Oiz() {
        C32011Xq c32011Xq = (C32011Xq) C272118f.A01(66952);
        this.A0E = c32011Xq;
        this.A00 = 1L;
        C16390h0 c16390h0 = c32011Xq.A00;
        long j = c16390h0.A2G;
        this.A04 = (j <= 0 || Long.valueOf(j) == null) ? 300L : j;
        boolean z = c16390h0.A7L;
        this.A0B = c16390h0.AAh;
        this.A0F = c16390h0.AAi;
        this.A0A = z ? new C3T5() : new C32021Xr();
        this.A08 = PresencePollingMode.A04;
    }

    public static final long A00(C51039Oiz c51039Oiz) {
        int iOrdinal = ((C02P) C273418w.A0D(c51039Oiz.A07)).ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? 0L : 8388608L;
        }
        return 4194304L;
    }

    public static final AnonymousClass214 A01() {
        return (AnonymousClass214) AbstractC29061Hl.A06(C1BN.A03(), 66117);
    }

    public static final AppState A02(C51039Oiz c51039Oiz) {
        return c51039Oiz.A0D.A04.isAppForegrounded() ? AppState.A04 : AppState.A03;
    }

    private final synchronized void A03() {
        if (this.A03 == null) {
            this.A03 = new DgwPresenceClientImpl();
            C32081Xy.A00(this.A06);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[Catch: all -> 0x0123, TryCatch #0 {, blocks: (B:5:0x0003, B:7:0x000b, B:8:0x0020, B:14:0x0030, B:15:0x0049, B:17:0x004d, B:19:0x0066, B:20:0x006b, B:23:0x0086, B:25:0x008a, B:26:0x008c, B:29:0x00ba, B:31:0x00c2, B:32:0x00c7, B:34:0x00da, B:37:0x00e0, B:39:0x00fb, B:41:0x0103, B:42:0x0109, B:43:0x0113, B:27:0x00b4, B:22:0x0085, B:10:0x0026, B:12:0x002a), top: B:49:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A04(C1YM c1ym, AppState appState) {
        String str;
        if (!this.A09.A07()) {
            A01().A02("PresenceDgwManager", AbstractC10760Rg.A0Z("[presence] skipping presence reporting request because presence is disabled: app_state ", "FOREGROUND"), new Object[0]);
        } else if (A06()) {
            AppState appState2 = AppState.A04;
            PresenceStatus presenceStatus = appState == appState2 ? PresenceStatus.A02 : PresenceStatus.A04;
            String strValueOf = String.valueOf(AbstractC09130Jc.A00());
            long jA00 = A00(this);
            C47R[] c47rArr = PresenceWriteRequest.A06;
            PresenceWriteRequestType presenceWriteRequestType = PresenceWriteRequestType.A05;
            Long lValueOf = Long.valueOf(jA00);
            PresencePollingMode presencePollingMode = this.A08;
            PresenceWriteRequest presenceWriteRequest = new PresenceWriteRequest();
            presenceWriteRequest.A03 = presenceWriteRequestType;
            presenceWriteRequest.A05 = strValueOf;
            presenceWriteRequest.A02 = presenceStatus;
            presenceWriteRequest.A00 = appState;
            presenceWriteRequest.A04 = lValueOf;
            presenceWriteRequest.A01 = presencePollingMode;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA00 = AbstractC53203Q6u.A00(presenceWriteRequest);
            PresenceStreamHandler presenceStreamHandler = this.A01;
            if (presenceStreamHandler != null) {
                presenceStreamHandler.publish(strA00, this.A05);
            }
            A01().A02("PresenceDgwManager", "publishing presence update: %s", strA00);
            PresenceStreamHandler presenceStreamHandler2 = this.A01;
            if (presenceStreamHandler2 == null || (str = presenceStreamHandler2.streamTraceId) == null) {
                str = "";
            }
            LinkedHashMap linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
            linkedHashMapA1F.put(TraceFieldType.RequestID, strValueOf);
            linkedHashMapA1F.put("presence_status", presenceStatus.name());
            linkedHashMapA1F.put("app_state", "FOREGROUND");
            if (appState == appState2) {
                InterfaceC55938Rsp interfaceC55938Rsp = this.A0A;
                if (!interfaceC55938Rsp.Bc2()) {
                    interfaceC55938Rsp.A6e();
                    interfaceC55938Rsp.A5K(str);
                }
                interfaceC55938Rsp.A6d(AbstractC152297Am.A00(C0RG.A0j), linkedHashMapA1F);
            } else {
                InterfaceC55938Rsp interfaceC55938Rsp2 = this.A0A;
                interfaceC55938Rsp2.A6d(AbstractC152297Am.A00(C0RG.A0u), linkedHashMapA1F);
                interfaceC55938Rsp2.A6c();
            }
        } else {
            PresenceStreamHandler presenceStreamHandler3 = this.A01;
            if (presenceStreamHandler3 != null) {
                if (presenceStreamHandler3.isConnecting()) {
                    A01().A02("PresenceDgwManager", AbstractC10760Rg.A0x("[presence] skipping presence reporting request because presence stream is connecting: app_state=", "FOREGROUND", ", user_id=", this.A02), new Object[0]);
                } else if (appState == AppState.A04) {
                    A01().A02("PresenceDgwManager", AbstractC10760Rg.A0x("[presence] creating presence stream for foreground app: app_state=", "FOREGROUND", ", user_id=", this.A02), new Object[0]);
                    if (c1ym != null) {
                        A07(c1ym);
                    }
                } else {
                    A01().A02("PresenceDgwManager", AbstractC10760Rg.A0x("[presence] skipping presence reporting for background app with uninitialized stream: app_state=", "FOREGROUND", ", user_id=", this.A02), new Object[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean A05() {
        boolean z;
        PresenceStreamHandler presenceStreamHandler = this.A01;
        z = false;
        if (presenceStreamHandler != null) {
            if (!presenceStreamHandler.isConnecting()) {
                if (presenceStreamHandler.isConnected()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final synchronized boolean A06() {
        PresenceStreamHandler presenceStreamHandler = this.A01;
        if (presenceStreamHandler == null) {
            return false;
        }
        return presenceStreamHandler.isConnected();
    }

    public final synchronized boolean A07(C1YM c1ym) {
        String str;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA03;
        String str2 = fbUserSessionImpl.A00;
        String str3 = str2;
        if (C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
            str2 = fbUserSessionImpl.A02;
            if (C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
                str2 = "";
            }
        }
        String str4 = C1CL.A02(fbUserSessionA03).mAuthToken;
        if (str4 == null) {
            str4 = "";
        }
        long jA00 = A00(this);
        if (this.A03 == null) {
            A01().A02("PresenceDgwManager", "[presence] presenceManager is null. Initializing PresenceDgwManager", new Object[0]);
            A03();
        }
        if (this.A09.A07()) {
            String str5 = this.A02;
            if (str5 == null) {
                if (C24750yX.areEqual(str3, ConstantsKt.CAMERA_ID_FRONT)) {
                    str3 = fbUserSessionImpl.A02;
                    if (C24750yX.areEqual(str3, ConstantsKt.CAMERA_ID_FRONT)) {
                        str3 = "";
                    }
                }
                this.A02 = str3;
                str5 = str3;
            }
            if (C24750yX.areEqual(str5, str2) && A05()) {
                A01().A02("PresenceDgwManager", "[presence] presenceStreamHandler is connected. ignoring establishStream request", new Object[0]);
            } else {
                AppState appStateA02 = A02(this);
                if (!this.A0F || appStateA02 != AppState.A03) {
                    String strValueOf = String.valueOf(AbstractC09130Jc.A00());
                    PresenceStatus presenceStatus = appStateA02 == AppState.A04 ? PresenceStatus.A02 : PresenceStatus.A04;
                    C47R[] c47rArr = PresenceWriteRequest.A06;
                    PresenceWriteRequestType presenceWriteRequestType = PresenceWriteRequestType.A03;
                    Long lValueOf = Long.valueOf(jA00);
                    PresencePollingMode presencePollingMode = this.A08;
                    PresenceWriteRequest presenceWriteRequest = new PresenceWriteRequest();
                    presenceWriteRequest.A03 = presenceWriteRequestType;
                    presenceWriteRequest.A05 = strValueOf;
                    presenceWriteRequest.A02 = presenceStatus;
                    presenceWriteRequest.A00 = appStateA02;
                    presenceWriteRequest.A04 = lValueOf;
                    presenceWriteRequest.A01 = presencePollingMode;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    String strA00 = AbstractC53203Q6u.A00(presenceWriteRequest);
                    if (!C24750yX.areEqual(this.A02, str2)) {
                        A01().A02("PresenceDgwManager", AbstractC10760Rg.A0x("[presence] session changed. cleaning up previous session new userid:", str2, ", old userid: ", this.A02), new Object[0]);
                        PresenceStreamHandler presenceStreamHandler = this.A01;
                        if (presenceStreamHandler != null) {
                            presenceStreamHandler.closeStream(AbstractC53116Q2l.A00(C0RG.A0u), false);
                        }
                        InterfaceC55938Rsp interfaceC55938Rsp = this.A0A;
                        if (interfaceC55938Rsp.Bc2()) {
                            PresenceStreamHandler presenceStreamHandler2 = this.A01;
                            if (presenceStreamHandler2 == null || (str = presenceStreamHandler2.streamTraceId) == null) {
                                str = "";
                            }
                            LinkedHashMap linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
                            linkedHashMapA1F.put(TraceFieldType.RequestID, str);
                            linkedHashMapA1F.put("reason", AbstractC53205Q6w.A00(C0RG.A02));
                            linkedHashMapA1F.put("is_retryable", "false");
                            linkedHashMapA1F.put("app_state", appStateA02.name());
                            interfaceC55938Rsp.A6d(AbstractC152297Am.A00(C0RG.A0N), linkedHashMapA1F);
                            interfaceC55938Rsp.A6c();
                        }
                        C32081Xy c32081Xy = this.A06;
                        synchronized (c32081Xy) {
                            Handler handlerA00 = C32081Xy.A00(c32081Xy);
                            if (handlerA00 != null) {
                                handlerA00.removeCallbacksAndMessages(null);
                            }
                            c32081Xy.A03.set(0L);
                            c32081Xy.A00 = 0L;
                        }
                        this.A02 = str2;
                    }
                    InterfaceC55938Rsp interfaceC55938Rsp2 = this.A0A;
                    C24750yX.A0G(interfaceC55938Rsp2, 2);
                    R40 r40 = new R40();
                    r40.A00 = c1ym;
                    r40.A01 = interfaceC55938Rsp2;
                    r40.A02 = strValueOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A01 = new PresenceStreamHandler(r40, new C54398R3z(c1ym, this), this.A06, strValueOf);
                    A01().A02("PresenceDgwManager", AbstractC10760Rg.A0Z("[presence] establish presence stream for user: ", str2), new Object[0]);
                    PresenceStreamHandler presenceStreamHandler3 = this.A01;
                    if (presenceStreamHandler3 != null) {
                        presenceStreamHandler3.markAsConnecting();
                    }
                    PresenceStreamHandler presenceStreamHandler4 = this.A01;
                    if (presenceStreamHandler4 != null) {
                        AnonymousClass214 anonymousClass214A01 = A01();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("[presence] create presence session request: requestId=");
                        sbA0k.append(strValueOf);
                        sbA0k.append(", appState=");
                        String strName = appStateA02.name();
                        sbA0k.append(strName);
                        sbA0k.append(", presenceStatus=");
                        sbA0k.append(presenceStatus);
                        sbA0k.append(C18M.A00(117));
                        sbA0k.append(jA00);
                        anonymousClass214A01.A02("PresenceDgwManager", C18P.A0n(", presenceRequest=", strA00, sbA0k), new Object[0]);
                        DgwPresenceClientImpl dgwPresenceClientImpl = this.A03;
                        if (dgwPresenceClientImpl != null) {
                            dgwPresenceClientImpl.establishStream(str2, str4, 1, "session", PresenceStreamHandler.STREAM_NAME, strValueOf, strA00, presenceStreamHandler4, this.A05);
                        }
                        LinkedHashMap linkedHashMapA1F2 = AbstractC50864Ofz.A1F(strValueOf);
                        linkedHashMapA1F2.put(TraceFieldType.RequestID, strValueOf);
                        linkedHashMapA1F2.put("presence_status", presenceStatus.name());
                        linkedHashMapA1F2.put("app_state", strName);
                        interfaceC55938Rsp2.A6e();
                        interfaceC55938Rsp2.A5K(strValueOf);
                        interfaceC55938Rsp2.A6d(AbstractC152297Am.A00(C0RG.A00), linkedHashMapA1F2);
                    } else {
                        A01().A03("PresenceDgwManager", "[presence] Failed to create presence stream handler", new Object[0]);
                    }
                    return true;
                }
                A01().A02("PresenceDgwManager", AbstractC10760Rg.A0Z("[presence] skipping presence stream creation for background app_state=", "BACKGROUND"), new Object[0]);
            }
        } else {
            A01().A02("PresenceDgwManager", "[presence] skipping creating presence stream because presence is disabled", new Object[0]);
        }
        return false;
    }

    @Override // p000X.C45X
    public String BEC() {
        return "PresenceDgwManager";
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-870519958);
        A03();
        C0DX.A09(-1855666644, iA03);
    }
}
