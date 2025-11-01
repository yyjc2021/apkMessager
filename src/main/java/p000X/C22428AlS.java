package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.oxygen.preloads.integration.install.fb4a.barcelonasocialproofscreen.PreloadsSocialProofInstallActivity;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.devicestats.gen.DeviceStatsApi;
import com.facebook.rtc.plugins.calllifecycle.multicall.MultiCallCallLifecycle;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.Signature;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.manifest.Manifest;
import com.facebook.xapp.messaging.composer.gif.event.GifTabTapEvent;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlS */
/* loaded from: classes6.dex */
public final class C22428AlS extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f902$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22428AlS(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(1);
        this.f902$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, C22428AlS c22428AlS) {
        C81543qS c81543qS;
        C81653qe c81653qe;
        C1GB c1gbA00;
        List list;
        C2H4 c2h4 = (C2H4) obj;
        C24750yX.A0G(c2h4, 0);
        c2h4.A00((C1GB) c22428AlS.A00);
        NotePresentationDecoration notePresentationDecoration = (NotePresentationDecoration) c22428AlS.A01;
        if (notePresentationDecoration == null || !notePresentationDecoration.A01()) {
            c81543qS = (C81543qS) c22428AlS.A03;
            Note note = c81543qS.A04;
            if ((note == null || note.A0D == null) && (c81653qe = (C81653qe) c22428AlS.A02) != null) {
                c1gbA00 = C4TW.A00(c2h4, c81653qe);
            }
            list = c81543qS.A07;
            if (list != null) {
                c2h4.A00(C81543qS.A07(c81543qS.A00, c2h4, list));
            }
            return C0Es.A00;
        }
        c81543qS = (C81543qS) c22428AlS.A03;
        c1gbA00 = new C24891Bn6(c81543qS.A00, notePresentationDecoration);
        c2h4.A00(c1gbA00);
        list = c81543qS.A07;
        if (list != null) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A01(Object obj, C22428AlS c22428AlS) {
        int i;
        int i2;
        String strA00;
        C27062CoD c27062CoD = (C27062CoD) obj;
        C24750yX.A0G(c27062CoD, 0);
        C9MY c9my = (C9MY) c22428AlS.A03;
        C479229a c479229a = (C479229a) c22428AlS.A02;
        InterfaceC30138E9y interfaceC30138E9y = c9my.A0F;
        Drawable drawable = c9my.A03;
        InterfaceC30105E8r interfaceC30105E8r = c9my.A0D;
        InterfaceC22041Aed interfaceC22041Aed = c9my.A0E;
        Emoji emoji = c9my.A0B;
        Drawable drawable2 = c9my.A05;
        boolean z = c9my.A0L;
        C23881BPi c23881BPi = c9my.A0C;
        FbUserSession fbUserSession = c9my.A06;
        boolean z2 = c9my.A0M;
        ImmutableList immutableList = (ImmutableList) c22428AlS.A00;
        String strA0x = AbstractC22356AkH.A0x(c22428AlS.A01);
        CYO cyo = c27062CoD.A00;
        if (cyo == null) {
            C24750yX.A0O("pickerContentDimensions");
            throw C0RU.createAndThrow();
        }
        int i3 = 1;
        if (c23881BPi != null) {
            i3 = 4;
            i2 = cyo.A02;
            i = i2 * 4;
        } else {
            i = cyo.A02;
            i2 = i;
        }
        if (c23881BPi != null && c23881BPi.A02) {
            strA00 = null;
        } else if (emoji == null || (strA00 = emoji.A00()) == null) {
            strA00 = "";
        }
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC22352AkD.A1I(c41681s6);
        C25614BzS c25614BzS = new C25614BzS();
        c25614BzS.A08 = interfaceC30138E9y;
        c25614BzS.A02 = drawable;
        c25614BzS.A06 = interfaceC30105E8r;
        c25614BzS.A09 = immutableList;
        int i4 = cyo.A01;
        c25614BzS.A00 = i4;
        c25614BzS.A07 = interfaceC22041Aed;
        c25614BzS.A0A = strA00;
        c25614BzS.A03 = drawable2;
        c25614BzS.A01 = i3;
        c25614BzS.A04 = fbUserSession;
        c25614BzS.A05 = c9my.A0A;
        c25614BzS.A0B = z2;
        if (c23881BPi != null) {
            int i5 = (i4 * i2) / 4;
            AbstractC22352AkD.A1I(c41681s6);
            C25629Bzh c25629Bzh = new C25629Bzh();
            c25629Bzh.A06 = c23881BPi.A02 ? emoji : null;
            c25629Bzh.A08 = c23881BPi;
            c25629Bzh.A05 = c25614BzS;
            c25629Bzh.A07 = new C28363DWg(fbUserSession, c479229a, c23881BPi, interfaceC30105E8r, interfaceC30138E9y, z2);
            c25629Bzh.A00 = i5;
            c25629Bzh.A03 = drawable2;
            c25629Bzh.A02 = interfaceC22041Aed.AVy();
            c25629Bzh.A01 = i2;
            c25629Bzh.A0A = z;
            c25629Bzh.A09 = strA0x;
            c25629Bzh.A04 = fbUserSession;
            c25614BzS = c25629Bzh;
        }
        return new C24962BoF(c25614BzS, cyo.A00, i, false);
    }

    public static Object A02(Object obj, C22428AlS c22428AlS) {
        DeviceStatsApi deviceStatsApi;
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
        C24750yX.A0G(interfaceC186928qq, 0);
        MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) c22428AlS.A03;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) c22428AlS.A02;
        CUs cUs = (CUs) c22428AlS.A00;
        Context contextA08 = AbstractC22353AkE.A08(((C23900BQd) c22428AlS.A01).A01);
        C78333kU c78333kU = C78333kU.A00;
        C78333kU.A01("MetaAiRsysSdk", "callReady");
        C27600CyN c27600CyN = metaAiRsysSdkRealTimeSession.A04;
        c27600CyN.A02 = interfaceC186928qq;
        C28347DVq c28347DVq = new C28347DVq();
        if (!(interfaceC186928qq instanceof C8PU)) {
            interfaceC186928qq.A6P(c28347DVq);
        }
        BatteryStatsReader batteryStatsReader = c27600CyN.A01;
        if (batteryStatsReader != null && (deviceStatsApi = (DeviceStatsApi) InterfaceC186928qq.A00(DeviceStatsApi.CONVERTER, interfaceC186928qq)) != null) {
            deviceStatsApi.setBatteryStatsReader(batteryStatsReader);
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = c27600CyN.A00.A01;
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            AbstractC22352AkD.A1V(it.next(), interfaceC186928qq);
        }
        concurrentLinkedQueue.clear();
        if (cUs.A03) {
            metaAiRsysSdkRealTimeSession.A05(false);
        }
        if (cUs.A01) {
            metaAiRsysSdkRealTimeSession.A04(false);
        }
        if (cUs.A02) {
            C22416AlG.A0D(contextA08, metaAiRsysSdkRealTimeSession, metaAiRsysSdkRealTimeSession.A0K, 18);
        }
        metaAiRsysSdkRealTimeSession.A02(2);
        if (cUs.A00) {
            AbstractC42681u7.A02(null, null, new C22471AmB(metaAiRsysSdkRealTimeSession, interfaceC186928qq, contextA08, null, 31), AbstractC42831uN.A02(metaAiRsysSdk.A06), 3);
        }
        E2H e2h = E2H.A00;
        InterfaceC186928qq interfaceC186928qq2 = c27600CyN.A02;
        if (interfaceC186928qq2 != null) {
            e2h.invoke(interfaceC186928qq2);
        } else {
            c78333kU.A04("MetaAiRsysSdkCall", "RemoveWhenEnded called before call object is available. Caching the action to execute later", null);
            c27600CyN.A00.A01.add(e2h);
        }
        c78333kU.A04("MetaAiRsysSdk", AbstractC10760Rg.A0Z("Monitoring started session: ", interfaceC186928qq.Awk()), null);
        InterfaceC880948m interfaceC880948m = metaAiRsysSdk.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        metaAiRsysSdk.A00 = AbstractC42681u7.A02(null, null, new C22416AlG(interfaceC186928qq, metaAiRsysSdk, null, 14), AbstractC42831uN.A02(metaAiRsysSdk.A06), 3);
        synchronized (metaAiRsysSdk) {
            Set set = metaAiRsysSdk.A05;
            String strAwk = interfaceC186928qq.Awk();
            if (set.contains(strAwk)) {
                C78333kU.A01("MetaAiRsysSdk", "Session UI closed before session ready, ending session.");
                set.remove(strAwk);
                c27600CyN.A02("call_ui_closed_before_session_ready");
            }
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22428AlS c22428AlS) {
        C78353kW c78353kW;
        String strA0Z;
        C185368ng c185368ng;
        CallModel callModelA0i;
        String str;
        AbstractC1927697e abstractC1927697e = (AbstractC1927697e) obj;
        C24750yX.A0G(abstractC1927697e, 0);
        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) c22428AlS.A00;
        boolean zBVw = interfaceC89104Dm.BVw();
        String strA00 = AbstractC165597oP.A00(355);
        if (zBVw) {
            C78343kV.A03.A06(strA00, AbstractC10760Rg.A0T("getNotificationData already resumed. Resumed with loaded data: ", '.', ((C0BN) c22428AlS.A01).element), new Object[0]);
        } else {
            BT1 bt1 = null;
            if (abstractC1927697e instanceof C184838mg) {
                AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u((HTN) c22428AlS.A02));
                if ((abstractC191478zrA00 instanceof C185368ng) && (c185368ng = (C185368ng) abstractC191478zrA00) != null && (callModelA0i = AbstractC165637oT.A0i(((C184838mg) abstractC1927697e).A00)) != null) {
                    C185518nv c185518nv = (C185518nv) c22428AlS.A03;
                    C5TN c5tnA04 = ((C5TM) C273418w.A0D(c185518nv.A0D)).A04(c185368ng.A00);
                    if (c5tnA04 == null || (str = c5tnA04.A03) == null || str.length() == 0) {
                        c78353kW = C78343kV.A03;
                        strA0Z = "Null name for ThreadNameViewData";
                    } else {
                        ((C0BN) c22428AlS.A01).element = true;
                        bt1 = new BT1(str, C185518nv.A00(callModelA0i, c185518nv), 19);
                    }
                }
                interfaceC89104Dm.resumeWith(bt1);
            } else {
                c78353kW = C78343kV.A03;
                strA0Z = AnonymousClass001.A0Z(abstractC1927697e, "ThreadInfoData never loaded: ", AnonymousClass001.A0k());
            }
            c78353kW.A05(strA00, strA0Z, new Object[0]);
            interfaceC89104Dm.resumeWith(bt1);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0041 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:23:0x0000, B:25:0x0005, B:27:0x0017, B:28:0x003d, B:29:0x0041, B:31:0x0045, B:32:0x006d), top: B:41:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(Object obj, C22428AlS c22428AlS) {
        CHM chm;
        C23105AxC c23105AxCA0k;
        QR8 cde;
        try {
            if (obj == EnumC39771Iue.A03) {
                C0K4 c0k4 = ((C23068AwZ) c22428AlS.A03).A00;
                if (C18O.A1Y(AbstractC22353AkE.A0k(c0k4).A01, false)) {
                    ((TextView) c22428AlS.A01).setText(2132035065);
                    ((TextView) c22428AlS.A02).setText(2132026913);
                    ((View) c22428AlS.A00).setVisibility(0);
                    c23105AxCA0k = AbstractC22353AkE.A0k(c0k4);
                    cde = new CDE(C0RG.A01);
                } else if (obj == EnumC39771Iue.A02) {
                    ((TextView) c22428AlS.A01).setText(2132029020);
                    ((TextView) c22428AlS.A02).setText(2132029022);
                    ((View) c22428AlS.A00).setVisibility(0);
                    c23105AxCA0k = AbstractC22353AkE.A0k(((C23068AwZ) c22428AlS.A03).A00);
                    cde = CDR.A00;
                } else {
                    ((View) c22428AlS.A00).setVisibility(8);
                }
                c23105AxCA0k.A01(cde);
            }
        } catch (Throwable th) {
            C23068AwZ c23068AwZ = (C23068AwZ) c22428AlS.A03;
            C23105AxC.A00(th, c23068AwZ.A00);
            Fragment fragment = c23068AwZ.mParentFragment;
            if ((fragment instanceof CHM) && (chm = (CHM) fragment) != null) {
                CHM.A0A(chm, ErrorType.INTERNAL_UNRECOVERABLE);
            }
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22428AlS c22428AlS) {
        Function1 function1 = (Function1) obj;
        C24750yX.A0G(function1, 0);
        int iOrdinal = ((MHC) c22428AlS.A00).ordinal();
        if (iOrdinal == 1) {
            C104654vH c104654vH = (C104654vH) c22428AlS.A03;
            List list = (List) c22428AlS.A01;
            if (list == null) {
                list = C17700kr.A00;
            }
            List list2 = (List) c22428AlS.A02;
            if (list2 == null) {
                list2 = C17700kr.A00;
            }
            c104654vH.A02.AiM(new DUA(list, list2, function1), AbstractC12100Xa.A0e(list2, list), null);
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            List list3 = (List) c22428AlS.A01;
            if (list3 == null) {
                list3 = C17700kr.A00;
            }
            List list4 = (List) c22428AlS.A02;
            if (list4 == null) {
                list4 = C17700kr.A00;
            }
            function1.invoke(new NDJ(list3, list4, null));
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22428AlS c22428AlS, int i) {
        ImagineVideoResponse.Success success;
        ImagineVideoResponse.Success success2;
        InterfaceC44077Kqi interfaceC44077Kqi;
        Context context;
        Object obj2;
        int i2;
        InterfaceC22076AfC interfaceC22076AfC;
        C41681s6 c41681s6;
        Function1 c187118rD;
        switch (i) {
            case 26:
                int iA01 = AnonymousClass001.A01(obj);
                AbstractC22353AkE.A1N((C2JG) c22428AlS.A01, iA01);
                C479229a c479229a = (C479229a) c22428AlS.A02;
                C120855mo c120855mo = (C120855mo) c22428AlS.A00;
                Integer num = C0RG.A0C;
                C24750yX.A0I(c479229a, c120855mo);
                C24750yX.A0G(num, 4);
                C24750yX.A0G(c479229a.BAl(), 1);
                c120855mo.A02(num, iA01, 0);
                C4H5 c4h5 = ((C24859Bma) c22428AlS.A03).A0B;
                C155027Lx c155027Lx = new C155027Lx();
                c155027Lx.A00 = iA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(c155027Lx);
                return C0Es.A00;
            case 27:
            default:
                Manifest manifest = (Manifest) obj;
                C24750yX.A0G(manifest, 0);
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[session=");
                ConstellationAuthentication constellationAuthentication = (ConstellationAuthentication) c22428AlS.A03;
                int i3 = ConstellationAuthentication.KEY_TAG_PREFIX_SIZE;
                sbA0k.append(constellationAuthentication.session);
                String strA0e = AnonymousClass001.A0e("] Successfully loaded manifest file", sbA0k);
                String strA00 = AbstractC36434HSp.A00(196);
                c39705ItX.mo3i(strA00, strA0e);
                byte[] byteArray = manifest.keyTag(((PrivateKey) c22428AlS.A00).recoverPublicKey()).toByteArray();
                byte[] bArr = new byte[8];
                C24750yX.A0G(byteArray, 0);
                System.arraycopy(byteArray, 0, bArr, 0, 8);
                long version = manifest.getVersion();
                StringBuilder sbA0n = AnonymousClass001.A0n("[session=");
                sbA0n.append(constellationAuthentication.session);
                c39705ItX.mo3i(strA00, AnonymousClass001.A0e("] Sending enable trust message to peer", sbA0n));
                try {
                    LocalChannel localChannel = (LocalChannel) c22428AlS.A01;
                    C51193OmM c51193OmMA01 = AbstractC51192OmL.A01(bArr, 0, 8);
                    byte[] byteArray2 = ((Signature) c22428AlS.A02).toByteArray();
                    localChannel.send(constellationAuthentication.createEnableTrustMessage(c51193OmMA01, AbstractC51192OmL.A01(byteArray2, 0, byteArray2.length), version, "7.0.0.0.0"));
                } catch (C79433mZ e) {
                    StringBuilder sbA0n2 = AnonymousClass001.A0n("[session=");
                    sbA0n2.append(constellationAuthentication.session);
                    c39705ItX.mo2e(strA00, AnonymousClass001.A0e("] Failed to send enable trust message", sbA0n2), e);
                    Function1 function1 = constellationAuthentication.onTrustEnabledCallback;
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("\n                        ACDC failed to send an EnableTrust message to the wearable during authentication \n                        due to a DataX Protocol Exception. This can happen if the link has been severed: ");
                    sbA0k2.append(e);
                    function1.invoke(AbstractC42006Jte.A01(new BT8(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\n                        ", sbA0k2)), 2002)));
                }
                return C0Es.A00;
            case 28:
                throw AnonymousClass001.A0R("renderingConfiguration");
            case 29:
                interfaceC22076AfC = (InterfaceC22076AfC) c22428AlS.A01;
                Object obj3 = c22428AlS.A03;
                c41681s6 = ((C479229a) c22428AlS.A02).A06;
                c187118rD = new C187128rE(35, obj3, c22428AlS.A00);
                interfaceC22076AfC.CQo(c41681s6, c187118rD);
                return C0Es.A00;
            case 30:
                interfaceC22076AfC = (InterfaceC22076AfC) c22428AlS.A01;
                c41681s6 = ((C479229a) c22428AlS.A03).A06;
                c187118rD = new C187118rD(c22428AlS.A02, 45);
                interfaceC22076AfC.CQo(c41681s6, c187118rD);
                return C0Es.A00;
            case 31:
                C188048ta c188048ta = (C188048ta) c22428AlS.A03;
                View viewA00 = ((C4b5) obj).A00();
                C113955Wf c113955Wf = (C113955Wf) c22428AlS.A02;
                C130906Du c130906Du = (C130906Du) c22428AlS.A00;
                if (!c188048ta.A05.Buz(viewA00, c130906Du, c113955Wf)) {
                    C18960nH.A0E("CustomTemplateXmaRenderer", AbstractC165647oU.A0a(c130906Du));
                }
                OnXmaCtaClicked.A00(c130906Du, c188048ta.A01, c113955Wf, null);
                return C0Es.A00;
            case 32:
                ((C08Q) c22428AlS.A02).invoke(AbstractC165617oR.A0F(obj).A00(), ((C25123Bqq) c22428AlS.A03).A05, c22428AlS.A01, Integer.valueOf(((C0BU) c22428AlS.A00).A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C4b5 c4b5 = (C4b5) obj;
                AnonymousClass834 anonymousClass834 = (AnonymousClass834) c22428AlS.A00;
                if (anonymousClass834 != null) {
                    ANB anb = (ANB) c22428AlS.A03;
                    C113955Wf c113955Wf2 = (C113955Wf) c22428AlS.A02;
                    if (anonymousClass834.A07) {
                        ANB.A01(c4b5.A00(), c113955Wf2.A04, c113955Wf2, anb);
                    }
                }
                return C0Es.A00;
            case 34:
                C9OQ.A05(((C4b5) obj).A00(), (InterfaceC1519178w) ((C186418px) c22428AlS.A02).A00, (C113955Wf) c22428AlS.A01, (C9OQ) c22428AlS.A03, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C42498K9w c42498K9w = (C42498K9w) obj;
                C24750yX.A0G(c42498K9w, 0);
                JA9 ja9 = (JA9) c22428AlS.A03;
                String str = ja9.A02;
                IP6 ip6 = new IP6(ja9, ((C39410Ioa) c22428AlS.A01).A05, (Function0) c22428AlS.A00, (Function0) c22428AlS.A02);
                List list = c42498K9w.A02;
                KKM kkm = new KKM();
                kkm.A00 = ip6;
                kkm.A01 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(kkm);
                return C0Es.A00;
            case 36:
                interfaceC44077Kqi = (InterfaceC44077Kqi) obj;
                C24750yX.A0G(interfaceC44077Kqi, 0);
                AbstractC22352AkD.A1T(c22428AlS.A03);
                context = (Context) c22428AlS.A01;
                obj2 = c22428AlS.A02;
                i2 = 2;
                AbstractC41129Jce.A00(context, (FrameLayout) ((KKJ) c22428AlS.A00).A00.A00(), interfaceC44077Kqi, new C36857HeS(obj2, i2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                interfaceC44077Kqi = (InterfaceC44077Kqi) obj;
                C24750yX.A0G(interfaceC44077Kqi, 0);
                AbstractC22352AkD.A1T(c22428AlS.A03);
                context = (Context) c22428AlS.A01;
                obj2 = c22428AlS.A02;
                i2 = 4;
                AbstractC41129Jce.A00(context, (FrameLayout) ((KKJ) c22428AlS.A00).A00.A00(), interfaceC44077Kqi, new C36857HeS(obj2, i2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Object obj4 = ((C0AW) obj).value;
                if (obj4 instanceof C0AK) {
                    obj4 = null;
                }
                if ((obj4 instanceof ImagineVideoResponse.Success) && (success2 = (ImagineVideoResponse.Success) obj4) != null) {
                    C39646Isa.A02((C39646Isa) c22428AlS.A03, success2, (Integer) c22428AlS.A01, (Integer) c22428AlS.A00, (Function1) c22428AlS.A02);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (AnonymousClass001.A1U(obj)) {
                    Context context2 = (Context) c22428AlS.A01;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22428AlS.A02;
                    ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) c22428AlS.A00;
                    Object obj5 = c22428AlS.A03;
                    MetaAINuxUiConfig metaAINuxUiConfig = new MetaAINuxUiConfig(context2.getString(2132026511), false, true, false, AbstractC26615Cgf.A00(context2));
                    EnumC39908Iwr enumC39908Iwr = EnumC39908Iwr.A05;
                    String string = imagineCanvasParams.A02.toString();
                    MetaAINuxArgs metaAINuxArgs = new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, imagineCanvasParams.A00, imagineCanvasParams.A08, imagineCanvasParams.A0E, imagineCanvasParams.A07, string, null, null, null, null, null), enumC39908Iwr, metaAINuxUiConfig, C0RG.A00, string, imagineCanvasParams.A0D, false, false, false, false, false);
                    LG3 lg3 = new LG3(0.75f, false);
                    CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
                    LEA lea = LEA.A03;
                    AbstractC47449MiJ.A00(context2, AbstractC44828L7k.A03(null, CdsBottomSheetDimmingBehaviour.Default.A00, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, LG4.A0a, LG4.A0b, lg3), metaAINuxArgs, anonymousClass473, new C43751KkZ(35, metaAINuxArgs, obj5));
                } else {
                    AbstractC22352AkD.A1R(c22428AlS.A03);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Object obj6 = ((C0AW) obj).value;
                if (obj6 instanceof C0AK) {
                    obj6 = null;
                }
                if ((obj6 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) obj6) != null) {
                    C39645IsZ.A02((C39645IsZ) c22428AlS.A03, success, (Integer) c22428AlS.A01, (Integer) c22428AlS.A00, (Function1) c22428AlS.A02);
                }
                return C0Es.A00;
        }
    }

    public static Object A07(C22428AlS c22428AlS) {
        C38583IQz c38583IQz = (C38583IQz) c22428AlS.A03;
        InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c22428AlS.A02;
        InterfaceC22286Aj6 interfaceC22286Aj6 = (InterfaceC22286Aj6) c22428AlS.A00;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22428AlS.A01;
        C176218Ko c176218Ko = c38583IQz.A00;
        String str = c38583IQz.A01;
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(interfaceC881248q), 66427);
        C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473, 66079);
        C24750yX.A0G(interfaceC22286Aj6, 0);
        InterfaceC22286Aj6 interfaceC22286Aj62 = ((C8GR) C176218Ko.A00(c176218Ko)).A08;
        if (interfaceC22286Aj62 != null && interfaceC22286Aj62.BY1() && !interfaceC22286Aj6.equals(((C8GR) C176218Ko.A00(c176218Ko)).A08)) {
            InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(c176218Ko.A05);
            String strB1W = interfaceC22286Aj6.B1W();
            C24750yX.A0G(strB1W, 0);
            AbstractC165637oT.A0n().A01(((C191188zH) interfaceC22288Aj8A0m).A01, new AGJ(ImmutableMap.m424of((Object) "plugin_name", (Object) strB1W), "halo_nav_button_tap"), "halo_nav_button_tap");
            int type = interfaceC22286Aj6.getType();
            if (type == 11) {
                C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(c176218Ko.A03)).A02(CO6.A01, c176218Ko.A01);
                c27792D4lA02.A01 = EnumC26023CNx.A0D;
                c27792D4lA02.A00 = CO3.A04;
                c27792D4lA02.A01();
            }
            C176218Ko.A00(c176218Ko).DAQ(type);
        }
        if (interfaceC22286Aj6.getType() == 5 && C18N.A1X(C1CO.A08(), 36315391596832474L)) {
            ((C8GT) C273418w.A0D(c273418wA02)).A02(AbstractC480329m.A00(interfaceC881248q), (C8QY) C273418w.A0D(c273418wA01), str);
        }
        return C0Es.A00;
    }

    public static Object A08(C22428AlS c22428AlS) {
        C2JG c2jg = (C2JG) c22428AlS.A01;
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c2jg.A00();
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        C2JG c2jg2 = (C2JG) c22428AlS.A00;
        c2jg2.A01();
        Iterator it = ((C27049Co0) AbstractC93744aC.A0c(AbstractC22353AkE.A0B(c22428AlS.A02), 1, 83277)).A00.iterator();
        while (it.hasNext()) {
            AbstractC22352AkD.A1R(it.next());
        }
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        c2jg.A03(AbstractC42681u7.A02(null, null, new C22689App(c2jg2, null, 24), AbstractC42831uN.A02(AbstractC42631u1.A00), 3));
        return C0Es.A00;
    }

    public static Object A09(C22428AlS c22428AlS) {
        C206459ql c206459ql = (C206459ql) c22428AlS.A00;
        BTS bts = (BTS) c22428AlS.A01;
        BQK bqk = (BQK) bts.A00;
        Integer num = ((C25052Bph) c22428AlS.A03).A02;
        C24750yX.A0I(bqk, num);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c206459ql.A00), C18M.A00(1018));
        C23234AzS c23234AzS = new C23234AzS();
        c23234AzS.A07("ui_component", AbstractC22364AkP.A0c(c23234AzS, num));
        c23234AzS.A07("quest_id", bqk.A02);
        c23234AzS.A07("quest_name", bqk.A05);
        c23234AzS.A03("quest_completed", Boolean.valueOf(bqk.A06));
        AbstractC22364AkP.A0u(c23234AzS, c62112rgA0A);
        D1A.A01(AbstractC22359AkK.A09(c22428AlS.A02), (BQK) bts.A00, C0RG.A01);
        return C0Es.A00;
    }

    public static Object A0A(C22428AlS c22428AlS) {
        GCK gck = (GCK) c22428AlS.A01;
        C24750yX.A0F(gck);
        C31788EtO c31788EtO = (C31788EtO) c22428AlS.A02;
        FND fnd = c31788EtO.A00;
        if (fnd != null) {
            ThreadKey threadKey = gck.A01;
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) gck.A00.get(), C18M.A00(1758));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f(ECE.A00(686), fnd.toString());
                c62112rgA0A.A7f("thread_type", threadKey == null ? "" : threadKey.A06.name().toLowerCase(Locale.US));
                c62112rgA0A.A7f(C18M.A00(32), ECE.A00(601));
                c62112rgA0A.A0D("is_m4");
                ThreadKey threadKey2 = gck.A01;
                AbstractC165637oT.A19(c62112rgA0A, threadKey2);
                AbstractC22358AkJ.A18(c62112rgA0A, threadKey2);
                c62112rgA0A.Beo();
            }
        }
        Function0 function0 = c31788EtO.A07;
        if (function0 != null) {
            function0.invoke();
        }
        return C0Es.A00;
    }

    public static Object A0B(C22428AlS c22428AlS) {
        AbstractC22352AkD.A1T(c22428AlS.A00);
        IRC irc = (IRC) c22428AlS.A03;
        MZH mzh = (MZH) c22428AlS.A02;
        irc.A01.A01(new CDF(c22428AlS.A01 == null ? C0RG.A0N : C0RG.A00, C05A.A0E()));
        double dCurrentTimeMillis = System.currentTimeMillis() - PreloadsSocialProofInstallActivity.A01;
        String strA0Z = AbstractC10760Rg.A0Z(irc.A02.A03, "_install");
        if (dCurrentTimeMillis < 0.0d) {
            dCurrentTimeMillis = 0.0d;
        }
        mzh.A00(Double.valueOf(dCurrentTimeMillis), strA0Z, -1L);
        return C0Es.A00;
    }

    private final void A0C(int i) {
        AbstractC22353AkE.A1N((C2JG) this.A01, i);
        C27556CxS c27556CxSA00 = ((CWQ) AbstractC165627oS.A12(AbstractC22353AkE.A0B(this.A02), 82987)).A00("stax_gif_search_key");
        if (c27556CxSA00 != null) {
            c27556CxSA00.A01(((BS2) AbstractC22352AkD.A0o(this.A00, i)).A06);
        }
        Function1 function1 = ((C25226Bsd) this.A03).A06;
        InterfaceC30058E6v interfaceC30058E6v = ((BS2) AbstractC22352AkD.A0o(this.A00, i)).A04;
        C24750yX.A0K(interfaceC30058E6v, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.gif.logging.GifSendSurface");
        COS cos = (COS) interfaceC30058E6v;
        C24750yX.A0G(cos, 0);
        GifTabTapEvent gifTabTapEvent = new GifTabTapEvent();
        gifTabTapEvent.A00 = cos;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(gifTabTapEvent);
    }

    private final void A0D(C4b5 c4b5) {
        InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A02;
        View viewA00 = c4b5.A00();
        AnonymousClass834 anonymousClass834 = (AnonymousClass834) this.A00;
        C2JG c2jg = (C2JG) this.A01;
        C24750yX.A0G(c2jg, 1);
        C21252AEh c21252AEh = new C21252AEh();
        c21252AEh.A00 = c2jg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass834.A04.Bus(viewA00, interfaceC881248q.AgU(), c21252AEh, anonymousClass834);
    }

    private final void A0E(C4b5 c4b5) {
        InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A02;
        View viewA00 = c4b5.A00();
        AnonymousClass834 anonymousClass834 = (AnonymousClass834) this.A00;
        C2JG c2jg = (C2JG) this.A01;
        C24750yX.A0G(c2jg, 1);
        C21253AEi c21253AEi = new C21253AEi();
        c21253AEi.A00 = c2jg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass834.A04.Bus(viewA00, interfaceC881248q.AgU(), c21253AEi, anonymousClass834);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i = this.f902$t;
        switch (i) {
            case 0:
                return A07(this);
            case 1:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Cn6 cn6 = (Cn6) this.A01;
                C24750yX.A0G(fbUserSession, 0);
                C28061Ce c28061CeA06 = AbstractC33637Fsw.A03;
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                if (!fbUserSessionImpl.A04) {
                    c28061CeA06 = c28061CeA06.A06(fbUserSessionImpl.A00);
                }
                C0M4 c0m4 = cn6.A00.A00;
                int iAtr = C18N.A0R(c0m4).Atr(c28061CeA06, 0);
                if (iAtr != Integer.MAX_VALUE) {
                    C18O.A1H(C18P.A0U(c0m4), c28061CeA06, iAtr);
                    break;
                }
                break;
            case 2:
                C2YD c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                Object obj2 = this.A03;
                Object obj3 = this.A00;
                c2yd.A00(C2YG.class, new C22371AkX(13, obj3, obj2));
                c2yd.A00(C2YH.class, new C22371AkX(14, obj3, obj2));
                c2yd.A00(C2YI.class, new C22472AmC(25, this.A01, this.A02, obj3));
                c2yd.A00(C2P4.class, new C22386Akm(obj3, 19));
                c2yd.A02(C2YJ.A00);
                break;
            case 3:
                C2ZP c2zp = (C2ZP) this.A03;
                C2ZP.A05((InterfaceC881248q) this.A02, c2zp.A02, (C29B) this.A01);
                break;
            case 4:
                return A0A(this);
            case 5:
                A0D((C4b5) obj);
                break;
            case 6:
                A0E((C4b5) obj);
                break;
            case 7:
                return A0B(this);
            case 8:
                return new C23135Axm((Context) this.A00, (FbUserSession) this.A01, (C23105AxC) this.A02, (C23131Axi) this.A03);
            case 9:
                return A04(obj, this);
            case 10:
                return A05(obj, this);
            case 11:
                C0M4 c0m42 = ((C273418w) this.A02).A00;
                C81443qI c81443qI = (C81443qI) c0m42.get();
                C2KO c2ko = C2KO.A0h;
                C25114Bqh c25114Bqh = (C25114Bqh) this.A03;
                EnumC131656Hr enumC131656Hr = c25114Bqh.A02;
                C2KS c2ks = C2KS.A0V;
                MusicData musicData = (MusicData) this.A01;
                long j = musicData.A01;
                C81443qI.A02(null, null, c25114Bqh.A01, null, enumC131656Hr, C2KN.A0M, c2ko, c2ks, c81443qI, null, null, Long.valueOf(j), null, null, null, null);
                C81443qI c81443qI2 = (C81443qI) c0m42.get();
                EnumC26022CNw enumC26022CNw = c25114Bqh.A03;
                String str = musicData.A07;
                String str2 = musicData.A05;
                String strValueOf = String.valueOf(j);
                String str3 = c25114Bqh.A09;
                C18P.A1I(enumC26022CNw, str);
                C24750yX.A0G(str3, 5);
                C81443qI.A05(enumC26022CNw, c81443qI2, str, str2, "track_impression", strValueOf, str3);
                break;
            case 12:
                int iA01 = AnonymousClass001.A01(obj);
                ((C1075453g) this.A01).A00();
                C25176Brh.A06((C120855mo) this.A02, iA01);
                ((C27541Cwy) this.A00).A00(C0Es.A00);
                break;
            case 13:
                return A00(obj, this);
            case 14:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C0Es c0Es = C0Es.A00;
                Object obj4 = this.A01;
                C22893AtQ c22893AtQ = (C22893AtQ) this.A02;
                c49412Fr.A02(new C22449Alp(29, obj4, c22893AtQ), new Object[]{c0Es});
                c49412Fr.A02(new C22449Alp(35, obj4, c22893AtQ), new Object[]{c22893AtQ.A08});
                c49412Fr.A02(new C22449Alp(36, obj4, c22893AtQ), new Object[]{c22893AtQ.A0H});
                c49412Fr.A02(new C22449Alp(37, obj4, c22893AtQ), new Object[]{c22893AtQ.A0G});
                c49412Fr.A02(new C22449Alp(38, obj4, c22893AtQ), new Object[]{c22893AtQ.A0F});
                c49412Fr.A02(new C22449Alp(39, obj4, c22893AtQ), new Object[]{c22893AtQ.A00});
                c49412Fr.A02(new C22461Am1(c22893AtQ, 9), new Object[]{c22893AtQ.A04});
                c49412Fr.A02(new C22449Alp(40, obj4, c22893AtQ), new Object[]{c22893AtQ.A03});
                c49412Fr.A02(new C22449Alp(41, obj4, c22893AtQ), new Object[]{c22893AtQ.A0J});
                c49412Fr.A02(new C22461Am1(c22893AtQ, 2), new Object[]{c22893AtQ.A0K});
                c49412Fr.A02(new C22449Alp(24, obj4, c22893AtQ), new Object[]{c22893AtQ.A0C});
                c49412Fr.A02(new C22449Alp(25, obj4, c22893AtQ), new Object[]{c22893AtQ.A0B, c22893AtQ.A0A});
                c49412Fr.A02(new C22449Alp(26, obj4, c22893AtQ), new Object[]{c22893AtQ.A0E});
                c49412Fr.A02(new C22449Alp(27, obj4, c22893AtQ), new Object[]{c22893AtQ.A0D});
                c49412Fr.A02(new C22449Alp(28, obj4, c22893AtQ), new Object[]{c22893AtQ.A06});
                Object[] objArr = {c22893AtQ.A07, c22893AtQ.A05, Boolean.valueOf(c22893AtQ.A0T), c22893AtQ.A0L, Boolean.valueOf(c22893AtQ.A0S), Boolean.valueOf(c22893AtQ.A0V), c22893AtQ.A01};
                Object obj5 = this.A00;
                c49412Fr.A02(new C22608AoS(31, obj4, c22893AtQ, obj5), objArr);
                c49412Fr.A02(new C22461Am1(c22893AtQ, 3), new Object[]{c22893AtQ.A0O, c22893AtQ.A0P});
                c49412Fr.A02(new C22461Am1(c22893AtQ, 4), new Object[]{c22893AtQ.A02});
                c49412Fr.A02(new C22461Am1(c22893AtQ, 5), new Object[]{c22893AtQ.A0R});
                c49412Fr.A02(new C22449Alp(30, obj4, c22893AtQ), new Object[]{c22893AtQ.A0I});
                c49412Fr.A02(new C22608AoS(32, c22893AtQ, this.A03, obj4), new Object[]{Boolean.valueOf(c22893AtQ.A0U)});
                c49412Fr.A02(new C22449Alp(32, obj4, c22893AtQ), new Object[]{c22893AtQ.A0N});
                c49412Fr.A02(new C22449Alp(33, obj4, c22893AtQ), new Object[]{c22893AtQ.A0Q});
                c49412Fr.A02(new C22461Am1(c22893AtQ, 6), new Object[]{null});
                c49412Fr.A02(new C22449Alp(34, obj5, c22893AtQ), new Object[]{c22893AtQ.A0M});
                c49412Fr.A02(new C22461Am1(obj4, 7), new Object[]{c0Es});
                c49412Fr.A02(new C22461Am1(obj4, 8), new Object[]{new Object()});
                break;
            case 15:
                return A08(this);
            case 16:
                return A02(obj, this);
            case 17:
                return A03(obj, this);
            case 18:
                C24750yX.A0G(obj, 0);
                if (!(obj instanceof C184838mg)) {
                    C78343kV.A03.A05("MultiCallCallLifecycle", AnonymousClass001.A0Z(obj, "Wait for multi-call answering failed. ", AnonymousClass001.A0k()), new Object[0]);
                    break;
                } else {
                    InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) this.A00;
                    CallModel callModel = (CallModel) this.A01;
                    MultiCallCallLifecycle multiCallCallLifecycle = (MultiCallCallLifecycle) this.A03;
                    C8SI.A00(multiCallCallLifecycle.A01, callModel, interfaceC186928qq, new C22477AmH(29, multiCallCallLifecycle, this.A02));
                    break;
                }
            case 19:
                C6J9 c6j9 = (C6J9) this.A00;
                return Boolean.valueOf(((InterfaceC44345Kv6) obj).BZZ((C6I3) this.A02, (PlayerOrigin) this.A01, c6j9));
            case 20:
                return A09(this);
            case 21:
                AbstractC167517se.A02(((C9OJ) this.A03).A06, ((C70T) this.A01).A05);
                break;
            case 22:
                C25116Bqj c25116Bqj = (C25116Bqj) this.A03;
                if (!c25116Bqj.A0A || !AbstractC22360AkL.A1X((C1075453g) this.A00)) {
                    ((C1075453g) this.A00).A00();
                    InterfaceC30135E9v interfaceC30135E9v = c25116Bqj.A06;
                    if (interfaceC30135E9v != null) {
                        interfaceC30135E9v.ASp();
                        break;
                    }
                } else {
                    C169037vG.A0A(((C479229a) this.A02).A06, (C57162hE) this.A01);
                    break;
                }
                break;
            case 23:
                A0C(AnonymousClass001.A01(obj));
                break;
            case 24:
                C9sM c9sM = (C9sM) obj;
                C24750yX.A0G(c9sM, 0);
                int i2 = c9sM.A00;
                int i3 = c9sM.A01;
                C2JG c2jg = (C2JG) this.A01;
                C2JG c2jg2 = (C2JG) this.A00;
                c2jg.A05(new C22397Akx(i2, 16));
                c2jg2.A05(new C22397Akx(i3, 17));
                break;
            case 25:
                return A01(obj, this);
            case 26:
            default:
                return A06(obj, this, i);
            case 27:
                AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
                C24750yX.A0G(anonymousClass706, 0);
                anonymousClass706.A00(C5W3.A0Z, C186848qi.A02(AnonymousClass709.A0V, new C168087te(), new C22687Apn(29, this.A01, this.A03, this.A00, this.A02)), new InterfaceC22152Agc[0]);
                break;
        }
        return C0Es.A00;
    }
}
