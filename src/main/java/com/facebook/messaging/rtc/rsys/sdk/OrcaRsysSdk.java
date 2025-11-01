package com.facebook.messaging.rtc.rsys.sdk;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mci.AccountSession;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.gen.PregenerateSdp;
import com.facebook.rsys.audio.gen.AudioProxy;
import com.facebook.rsys.audiomodule.gen.AudioModule;
import com.facebook.rsys.base.gen.FeatureHolder;
import com.facebook.rsys.call.datamessage.gen.DataMessage;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.CallIntentCreationResult;
import com.facebook.rsys.callintent.gen.CallIntentFactory;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.corefeature.gen.CoreFeatureFactory;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallApi;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallConfig;
import com.facebook.rsys.filelogging.gen.LogFile;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import com.facebook.rsys.groupexpansion.msys.gen.GroupExpansionMsysProxy;
import com.facebook.rsys.outgoingcallconfig.gen.OutgoingCallConfig;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import com.facebook.rsys.screenshare.gen.ScreenShareProxy;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.rsys.transport.gen.SignalingMessage;
import com.facebook.rsys.transport.gen.SignalingTransportProxy;
import com.facebook.rsys.videoscore.gen.VideoScoreProxy;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import com.facebook.webrtc.config.WebrtcConfigInterface;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.ASR;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC175988Ji;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C174148Bf;
import p000X.C174228Bp;
import p000X.C175958Jf;
import p000X.C17700kr;
import p000X.C177208Rm;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C190528y9;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C200759fm;
import p000X.C21291AFw;
import p000X.C22667ApT;
import p000X.C22685Apl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C29007Dkx;
import p000X.C40811JTm;
import p000X.C42811uK;
import p000X.C51176Olb;
import p000X.C51211Omm;
import p000X.C51730OzX;
import p000X.C78343kV;
import p000X.C8NW;
import p000X.C8PI;
import p000X.C8RC;
import p000X.C8SE;
import p000X.C8SH;
import p000X.C90X;
import p000X.C95764e4;
import p000X.C9U0;
import p000X.C9U1;
import p000X.C9U2;
import p000X.C9U6;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC186928qq;
import p000X.InterfaceC22226Ai4;

/* loaded from: classes5.dex */
public final class OrcaRsysSdk implements InterfaceC22226Ai4 {
    public static boolean A0U;
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C8SH A0C;
    public C177208Rm A0D;
    public AudioModule A0E;
    public RsysSdkImpl A0F;
    public SignalingTransportProxy A0G;
    public WebrtcConfigInterface A0H;
    public Integer A0I;
    public String A0J;
    public String A0K;
    public Map A0L;
    public Map A0M;
    public C0K4 A0N;
    public C0K4 A0O;
    public C0K4 A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A00(CallContext callContext, ArrayList arrayList) {
        if ((arrayList == null || arrayList.isEmpty()) && AbstractC16250gj.A1H(1, AbstractC165607oQ.A11()).contains(Integer.valueOf(CallingAppContextUtils.CProxy.getThreadType(callContext)))) {
            String threadId = CallingAppContextUtils.CProxy.getThreadId(callContext);
            if (threadId != null) {
                arrayList = AbstractC16250gj.A1D(threadId);
                if (arrayList != null) {
                    return arrayList;
                }
            }
        } else if (arrayList != null) {
        }
        return AnonymousClass001.A0t();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5 A[LOOP:0: B:30:0x00cf->B:32:0x00d5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(OrcaRsysSdk orcaRsysSdk, CallIntent callIntent, Function1 function1, boolean z) {
        DevXAgentCallConfig devXAgentCallConfigCopyCallConfig;
        Object objA05;
        C9U2 c9u1;
        Iterator itA0z;
        CameraProxy cameraProxy;
        AudioProxy audioProxy;
        C51176Olb c51176OlbA01;
        C51211Omm c51211OmmA01;
        FbUserSession fbUserSession = orcaRsysSdk.A02;
        GroupExpansionProxy groupExpansionProxyCreate = null;
        C40811JTm c40811JTm = (!C18N.A1X(C1CO.A08(), 36320949287863286L) || (c51176OlbA01 = ((C95764e4) C273418w.A0D(orcaRsysSdk.A0B)).A01()) == null || (c51211OmmA01 = c51176OlbA01.A01()) == null) ? null : c51211OmmA01.A00;
        C273418w.A0G(orcaRsysSdk.A04);
        Context context = orcaRsysSdk.A00;
        String str = callIntent.localCallId;
        ScreenShareProxy screenShareProxy = (ScreenShareProxy) C273418w.A0D(orcaRsysSdk.A09);
        AudioModule audioModule = orcaRsysSdk.A0E;
        C273418w.A0G(orcaRsysSdk.A08);
        C8NW c8nw = new C8NW(context, fbUserSession, c40811JTm, audioModule, screenShareProxy, C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320648636678777L) ? (VideoScoreProxy) AbstractC272018e.A05(131939) : null, str, false);
        RsysSdkImpl rsysSdkImpl = orcaRsysSdk.A0F;
        DevXAgentCallApi devXAgentCallApi = ((CallManagerCallClient) rsysSdkImpl.A0B.getValue()).getDevXAgentCallApi();
        if (devXAgentCallApi != null) {
            devXAgentCallConfigCopyCallConfig = devXAgentCallApi.copyCallConfig(null);
            if (devXAgentCallConfigCopyCallConfig != null && (audioProxy = devXAgentCallConfigCopyCallConfig.audioProxy) != null) {
                c9u1 = new C9U1(audioProxy);
            }
            C9U6 c51730OzX = (devXAgentCallConfigCopyCallConfig != null || (cameraProxy = devXAgentCallConfigCopyCallConfig.cameraProxy) == null) ? (C9U6) AbstractC272018e.A05(66448) : new C51730OzX(cameraProxy);
            if (C18N.A1X(C1CO.A08(), 36323509085360403L)) {
                Mailbox mailbox = (Mailbox) orcaRsysSdk.A0P.getValue();
                if (mailbox != null) {
                    groupExpansionProxyCreate = GroupExpansionMsysProxy.CProxy.create(mailbox);
                }
            } else {
                groupExpansionProxyCreate = GroupExpansionMsysProxy.CProxy.createWithAccountSession((AccountSession) orcaRsysSdk.A0N.getValue());
            }
            boolean z2 = !z;
            C18O.A1M(c9u1, 3, c51730OzX);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            FeatureHolder featureHolderCreate = CoreFeatureFactory.CProxy.create(c9u1, c51730OzX, groupExpansionProxyCreate);
            C24750yX.A0C(featureHolderCreate);
            arrayListA0t.add(featureHolderCreate);
            C8PI c8pi = groupExpansionProxyCreate != null ? new C8PI(groupExpansionProxyCreate) : null;
            itA0z = C18N.A0z(c8nw.createFeatureHolders());
            while (itA0z.hasNext()) {
                Object next = itA0z.next();
                C24750yX.A0C(next);
                arrayListA0t.add(next);
            }
            C1E6.A0E(new C90X(new C22667ApT(24, function1, orcaRsysSdk, c8nw), orcaRsysSdk, 8), rsysSdkImpl.A01(new C22685Apl(c9u1, callIntent, c51730OzX, c8pi, arrayListA0t, z2)), (Executor) C18N.A0q(orcaRsysSdk.A0O));
        }
        devXAgentCallConfigCopyCallConfig = null;
        if (C174148Bf.A00(orcaRsysSdk.A0A)) {
            C9U0 c9u0A01 = ((C174228Bp) AbstractC165607oQ.A13(C18P.A0H(), 66373)).A01(orcaRsysSdk.A02);
            c9u0A01.A02.A03 = true;
            objA05 = c9u0A01;
        } else {
            objA05 = AbstractC272018e.A05(67484);
        }
        c9u1 = (C9U2) objA05;
        if (devXAgentCallConfigCopyCallConfig != null) {
        }
        if (C18N.A1X(C1CO.A08(), 36323509085360403L)) {
        }
        boolean z22 = !z;
        C18O.A1M(c9u1, 3, c51730OzX);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        FeatureHolder featureHolderCreate2 = CoreFeatureFactory.CProxy.create(c9u1, c51730OzX, groupExpansionProxyCreate);
        C24750yX.A0C(featureHolderCreate2);
        arrayListA0t2.add(featureHolderCreate2);
        if (groupExpansionProxyCreate != null) {
        }
        itA0z = C18N.A0z(c8nw.createFeatureHolders());
        while (itA0z.hasNext()) {
        }
        C1E6.A0E(new C90X(new C22667ApT(24, function1, orcaRsysSdk, c8nw), orcaRsysSdk, 8), rsysSdkImpl.A01(new C22685Apl(c9u1, callIntent, c51730OzX, c8pi, arrayListA0t2, z22)), (Executor) C18N.A0q(orcaRsysSdk.A0O));
    }

    public static final void A02(OrcaRsysSdk orcaRsysSdk, InterfaceC186928qq interfaceC186928qq, Function1 function1) {
        if (AbstractC165637oT.A1W(orcaRsysSdk.A01.getLooper()) && orcaRsysSdk.A0I == C0RG.A0C) {
            C273418w.A0E(orcaRsysSdk.A06).execute(new ASR(interfaceC186928qq, function1));
        } else {
            function1.invoke(interfaceC186928qq);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    @Override // p000X.InterfaceC22226Ai4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AGD(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        OrcaRsysSdk orcaRsysSdk;
        if (C28995Dkl.A00(4, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (this.A0Q) {
                RsysSdkImpl rsysSdkImpl = this.A0F;
                String str = this.A0K;
                String strValueOf = String.valueOf(this.A0H.getAppId());
                c28995Dkl.A01 = this;
                c28995Dkl.A00 = 1;
                if (rsysSdkImpl.A02(str, strValueOf, c28995Dkl) == c0ay) {
                    return c0ay;
                }
                orcaRsysSdk = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        orcaRsysSdk = (OrcaRsysSdk) c28995Dkl.A01;
        C0AX.A01(obj);
        C78343kV.A03.A05("OrcaRsysSdk", AbstractC10760Rg.A0Z("unregistered user ", orcaRsysSdk.A0K), C18N.A1Z());
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC22226Ai4
    public AudioModule Aa3() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC22226Ai4
    public LogFile Awr(String str) {
        ArrayList recentLogFiles = ((CallManagerCallClient) this.A0F.A0B.getValue()).getRecentLogFiles(0, 1);
        if (recentLogFiles == null) {
            recentLogFiles = AnonymousClass001.A0t();
        }
        return (LogFile) AbstractC12100Xa.A0V(recentLogFiles);
    }

    @Override // p000X.InterfaceC22226Ai4
    public void CFB(SignalingMessage signalingMessage) {
        SignalingTransportProxy signalingTransportProxy = this.A0G;
        C24750yX.A0K(signalingTransportProxy, "null cannot be cast to non-null type com.facebook.messaging.rtc.rsys.network.WebRtcSignalingTransportProxy");
        C8SE c8se = ((C8RC) signalingTransportProxy).A00;
        if (c8se == null) {
            throw AnonymousClass001.A0P("Proxy hasn't registered (registerUser wasn't called)");
        }
        c8se.signalingMessageReceived(signalingMessage, null);
    }

    @Override // p000X.InterfaceC22226Ai4
    public void Cwn(C8SH c8sh) {
        this.A0C = c8sh;
    }

    @Override // p000X.InterfaceC22226Ai4
    public String DBv(C175958Jf c175958Jf) {
        CallContext callContextA00 = AbstractC175988Ji.A00(c175958Jf.A00, this.A0K, c175958Jf.A05, c175958Jf.A04, c175958Jf.A02, this.A0J, false);
        String strValueOf = String.valueOf(this.A0H.getAppId());
        String str = c175958Jf.A06;
        ArrayList arrayListA1D = null;
        String str2 = c175958Jf.A03;
        AbstractCollection abstractCollection = c175958Jf.A01;
        C24750yX.A0C(abstractCollection);
        ArrayList arrayListA0v = abstractCollection instanceof ArrayList ? (ArrayList) abstractCollection : AnonymousClass001.A0v(abstractCollection);
        boolean z = c175958Jf.A0A;
        int i = c175958Jf.A09 ? 2 : 1;
        Collection collection = c175958Jf.A07;
        if (collection == null) {
            collection = C17700kr.A00;
        }
        for (Object obj : collection) {
            C24750yX.A0C(obj);
            FbWebrtcDataMessage fbWebrtcDataMessage = (FbWebrtcDataMessage) obj;
            Collection collection2 = fbWebrtcDataMessage.A00.A02;
            if (collection2 == null) {
                collection2 = C17700kr.A00;
            }
            ArrayList arrayList = new ArrayList(collection2);
            FbWebrtcGenericDataMessage fbWebrtcGenericDataMessage = fbWebrtcDataMessage.A01;
            DataMessage dataMessage = new DataMessage(arrayList, fbWebrtcGenericDataMessage.A00, fbWebrtcGenericDataMessage.A01);
            if (arrayListA1D != null) {
                arrayListA1D.add(dataMessage);
            } else {
                arrayListA1D = AbstractC16250gj.A1D(dataMessage);
            }
        }
        CallIntentCreationResult callIntentCreationResultCreateCallIntent = ((CallIntentFactory) this.A0F.A0A.getValue()).createCallIntent(new OutgoingCallConfig(str2, strValueOf, callContextA00, A00(callContextA00, arrayListA0v), true, z, true, str, arrayListA1D, i, 0, 0, null, null, null, null));
        C24750yX.A0C(callIntentCreationResultCreateCallIntent);
        int i2 = callIntentCreationResultCreateCallIntent.statusCode;
        if (i2 != 0) {
            if (i2 != 1) {
                throw C18O.A0V("Failed to create outgoing call intent. status=", i2);
            }
            return null;
        }
        CallIntent callIntent = callIntentCreationResultCreateCallIntent.callIntent;
        if (callIntent == null) {
            throw AnonymousClass001.A0O();
        }
        A01(this, callIntent, new C190528y9(c175958Jf, 35), false);
        return callIntent.localCallId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0196  */
    @Override // p000X.InterfaceC22226Ai4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DCl(C200759fm c200759fm, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        PregenerateSdp pregenerateSdp;
        OrcaRsysSdk orcaRsysSdk;
        C0AY c0ay;
        if (C29007Dkx.A03(38, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 38);
            }
        }
        Object objA0F = c29007Dkx.A03;
        C0AY c0ay2 = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            Function0 function0 = c200759fm.A08;
            pregenerateSdp = function0 != null ? (PregenerateSdp) function0.invoke() : null;
            String strValueOf = String.valueOf(this.A0H.getAppId());
            CallContext callContext = (CallContext) c200759fm.A06.invoke();
            String str = c200759fm.A04;
            ArrayList arrayListA1D = null;
            int iA0A = AbstractC165627oS.A0A(callContext, str, 2);
            String str2 = c200759fm.A02;
            ArrayList arrayListA1D2 = AbstractC16250gj.A1D(c200759fm.A03);
            boolean z = !c200759fm.A0C;
            boolean z2 = c200759fm.A0B;
            OverlayConfigLayerInterface overlayConfigLayerInterface = c200759fm.A01;
            C24750yX.A0G(overlayConfigLayerInterface, 0);
            List list = c200759fm.A05;
            if (list != null) {
                for (Object obj : list) {
                    C24750yX.A0G(obj, 0);
                    if (arrayListA1D != null) {
                        arrayListA1D.add(obj);
                    } else {
                        arrayListA1D = AbstractC16250gj.A1D((DataMessage) obj);
                    }
                }
            }
            OutgoingCallConfig outgoingCallConfig = new OutgoingCallConfig(str2, strValueOf, callContext, A00(callContext, arrayListA1D2), z, z2, true, str, arrayListA1D, 1, 0, 0, overlayConfigLayerInterface, pregenerateSdp, null, null);
            RsysSdkImpl rsysSdkImpl = this.A0F;
            CallIntentCreationResult callIntentCreationResultCreateCallIntent = ((CallIntentFactory) rsysSdkImpl.A0A.getValue()).createCallIntent(outgoingCallConfig);
            C24750yX.A0C(callIntentCreationResultCreateCallIntent);
            int i3 = callIntentCreationResultCreateCallIntent.statusCode;
            if (i3 != 0) {
                C78343kV.A03.A05("OrcaRsysSdk", AbstractC10760Rg.A0V("Failed to create session: ", i3), new Object[0]);
                return null;
            }
            CallIntent callIntent = callIntentCreationResultCreateCallIntent.callIntent;
            if (callIntent == null) {
                throw AnonymousClass001.A0O();
            }
            DevXAgentCallApi devXAgentCallApi = ((CallManagerCallClient) rsysSdkImpl.A0B.getValue()).getDevXAgentCallApi();
            C9U2 c9u2 = (C9U2) c200759fm.A0A.invoke(devXAgentCallApi != null ? devXAgentCallApi.copyCallConfig(null) : null);
            C9U6 c9u6 = (C9U6) c200759fm.A07.invoke();
            C18O.A1M(c9u2, iA0A, c9u6);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            FeatureHolder featureHolderCreate = CoreFeatureFactory.CProxy.create(c9u2, c9u6, null);
            C24750yX.A0C(featureHolderCreate);
            arrayListA0t.add(featureHolderCreate);
            for (Object obj2 : (List) c200759fm.A09.invoke()) {
                C24750yX.A0G(obj2, 0);
                arrayListA0t.add(obj2);
            }
            C22685Apl c22685Apl = new C22685Apl(c9u2, callIntent, c9u6, (GroupExpansionProxy) null, (List) arrayListA0t, false);
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = pregenerateSdp;
            c29007Dkx.A00 = 1;
            String str3 = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c29007Dkx));
            c42811uK.A0G();
            C1E6.A0E(new C90X(c42811uK, this, 9), this.A0F.A01(c22685Apl), (Executor) C18N.A0q(this.A0O));
            objA0F = c42811uK.A0F();
            c0ay = c0ay2;
            if (objA0F != c0ay2) {
                orcaRsysSdk = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        pregenerateSdp = (PregenerateSdp) c29007Dkx.A02;
        orcaRsysSdk = (OrcaRsysSdk) c29007Dkx.A01;
        C0AX.A01(objA0F);
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) objA0F;
        c0ay = interfaceC186928qq;
        if (interfaceC186928qq != 0) {
            interfaceC186928qq.A6P(new C21291AFw(orcaRsysSdk, pregenerateSdp));
            orcaRsysSdk.A0L.put(interfaceC186928qq.Awk(), interfaceC186928qq);
            c0ay = interfaceC186928qq;
        }
        return c0ay;
    }
}
