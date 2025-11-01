package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import com.facebook.rsys.chatdtransportsender.gen.ChatDTransportSenderApi;
import com.facebook.rsys.transport.gen.MetricIdentifiers;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportCallback;
import com.facebook.rsys.transport.gen.SignalingTransportCallbackExt;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.transport.gen.StatusUpdate;
import java.util.ArrayList;

/* renamed from: X.8Qw */
/* loaded from: classes5.dex */
public abstract class AbstractC177068Qw {
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8RB A00(final FbUserSession fbUserSession, AccountSession accountSession, boolean z) {
        boolean z2;
        C24750yX.A0G(fbUserSession, 1);
        C78343kV.A03.A05("UnScopedWebrtcSignalingSenderMobileConfigFactory", "Instantiating with MobileConfig and AccountSession", new Object[0]);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        ChatDTransportSenderApi chatDTransportSenderApiCreateApiJni = ChatDTransportSenderApi.CProxy.createApiJni(accountSession, (int) mobileConfigUnsafeContext.AxI(36602596059978062L), mobileConfigUnsafeContext.AxI(z ? 36602596060371284L : 36602596060305747L) / 1000.0d, (int) mobileConfigUnsafeContext.AxI(36602596060240210L), (int) mobileConfigUnsafeContext.AxI(36602596060174673L), mobileConfigUnsafeContext.AxI(36602596059912525L) != 0, mobileConfigUnsafeContext.AxI(36602596059846988L) != 0, mobileConfigUnsafeContext.AxI(36602596059781451L) != 0, mobileConfigUnsafeContext.AxI(36602596060698966L) != 0, !z ? (int) mobileConfigUnsafeContext.AxI(36602596060895576L) : 0, (int) mobileConfigUnsafeContext.AxI(36602596062468444L));
        C24750yX.A0C(chatDTransportSenderApiCreateApiJni);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        ArrayList arrayList = new ArrayList();
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean z3 = mobileConfigUnsafeContext2.AxI(36602596060109136L) != 0;
        boolean z4 = mobileConfigUnsafeContext2.AxI(36602596060043599L) != 0;
        boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36321121086031155L);
        if (!z3 || (z && !z4)) {
            z2 = false;
        } else {
            z2 = true;
            if (zAc4) {
            }
        }
        if (chatDTransportSenderApiCreateApiJni.hasChatDSender()) {
            arrayList.add(new C8R8(fbUserSession, chatDTransportSenderApiCreateApiJni, C8R6.A00, z2));
        }
        arrayList.add(((!z2 || chatDTransportSenderApiCreateApiJni.shouldCreateMqttTransport()) && !zAc4) ? new C8RA(true) : new C8RA(false));
        if (zAc4) {
            final boolean zAc42 = mobileConfigUnsafeContext2.Ac4(36321121087931714L);
            arrayList.add(new InterfaceC22231Ai9(fbUserSession, zAc42) { // from class: X.91F
                public SignalingTransportProxy A00;
                public final FbUserSession A01;

                {
                    this.A01 = fbUserSession;
                    this.A00 = zAc42 ? (SignalingTransportProxy) C1C7.A05(fbUserSession, 132604) : null;
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ boolean CvK(MetricIdentifiers metricIdentifiers, String str, String str2, byte[] bArr, boolean z5) {
                    return false;
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ boolean CvL(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, byte[] bArr, int i, boolean z5) {
                    return false;
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ boolean CvM(MetricIdentifiers metricIdentifiers, InterfaceC21897AcH interfaceC21897AcH, InterfaceC21898AcI interfaceC21898AcI, byte[] bArr, int i, boolean z5) {
                    return false;
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ void onStatusUpdate(StatusUpdate statusUpdate) {
                }

                @Override // p000X.InterfaceC22231Ai9
                public void sendSignalingMessage(SignalingMessage signalingMessage, SignalingTransportCallback signalingTransportCallback, SignalingTransportCallbackExt signalingTransportCallbackExt, int i) {
                    SignalingTransportProxy signalingTransportProxy = this.A00;
                    if (signalingTransportProxy == null) {
                        signalingTransportProxy = (SignalingTransportProxy) AbstractC29061Hl.A06(this.A01, 132604);
                        this.A00 = signalingTransportProxy;
                        if (signalingTransportProxy == null) {
                            throw AnonymousClass001.A0O();
                        }
                    }
                    signalingTransportProxy.sendSignalingMessage(signalingMessage, signalingTransportCallback, signalingTransportCallbackExt, i);
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ void setWebrtcInteractor(InterfaceC22240AiK interfaceC22240AiK) {
                }

                @Override // p000X.InterfaceC22231Ai9
                public /* synthetic */ void triggerEarlyConnection(boolean z5) {
                }
            });
        }
        return new C8RB(arrayList);
    }
}
