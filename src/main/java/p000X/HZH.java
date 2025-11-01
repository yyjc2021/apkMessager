package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Base64;
import androidx.fragment.app.Fragment;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.orca.R;
import com.facebook.wearable.airshield.security.PrivateKey;
import com.facebook.wearable.airshield.security.PublicKey;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.mfa.platform.MfaPlatformCreateCredentialHandler;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudio;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancerRecorder;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatar;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCore;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDevice;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HZH extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2158$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HZH(Object obj, int i) {
        super(0);
        this.f2158$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws KeyStoreException {
        Object obj;
        byte[] bArrDecode;
        Object objInvoke;
        LithoScrollView lithoScrollView;
        Function1 function1;
        Object c39594Irk;
        String str;
        C51179Olz c51179Olz;
        int i;
        C51220OnS c51220OnS;
        switch (this.f2158$t) {
            case 0:
                C39658Ism.A02((C39658Ism) this.A00);
                return C0Es.A00;
            case 1:
                C39658Ism c39658Ism = (C39658Ism) this.A00;
                AbstractC41978Jt9.A06(null, c39658Ism, c39658Ism.A0G(), "WriteWithAIFeedbackBottomSheet", C43982KoZ.A00(c39658Ism, 40));
                C39658Ism.A03(c39658Ism);
                return C0Es.A00;
            case 2:
                function1 = ((C39658Ism) this.A00).A09;
                if (function1 != null) {
                    c39594Irk = new C39594Irk(null);
                    function1.invoke(c39594Irk);
                }
                return C0Es.A00;
            case 3:
                ((C41715JmL) ((C39658Ism) this.A00).A08.getValue()).A02();
                return C0Es.A00;
            case 4:
                C39658Ism c39658Ism2 = (C39658Ism) this.A00;
                C37463HrA c37463HrA = c39658Ism2.A02;
                if (c37463HrA != null) {
                    c37463HrA.A07(C39658Ism.A00(c39658Ism2), C39658Ism.A01(c39658Ism2));
                    return C0Es.A00;
                }
                str = "feedbackViewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                WriteWithAICreationViewModel writeWithAICreationViewModel = ((C39658Ism) this.A00).A06;
                str = "viewModel";
                if (writeWithAICreationViewModel != null) {
                    writeWithAICreationViewModel.A0A(((C40959JZo) writeWithAICreationViewModel.A0D.getValue()).A04);
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 6:
                ((C120855mo) this.A00).A01(0, 0);
                return C0Es.A00;
            case 7:
                C41862Jqi c41862Jqi = ((C38477IMw) this.A00).A00.A02;
                C41803Jns.A01(EnumC40067Izh.WRITE, AbstractC41151Jd0.A00(c41862Jqi.A05.A05), c41862Jqi.A04, "error_toast_impression", null, null, C05A.A0E());
                return C0Es.A00;
            case 8:
                C41862Jqi c41862Jqi2 = ((C38477IMw) this.A00).A00.A02;
                C41862Jqi.A00(null, EnumC40065Izf.SUGGESTED_PROMPT, c41862Jqi2, null, "composer_impression", null, null, c41862Jqi2.A05.A02.A03);
                return C0Es.A00;
            case 9:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 10:
                return C36894Hf4.A00(this.A00);
            case 11:
                return C24750yX.A03(UUID.randomUUID());
            case 12:
                MfaPlatformCreateCredentialHandler mfaPlatformCreateCredentialHandler = (MfaPlatformCreateCredentialHandler) this.A00;
                return mfaPlatformCreateCredentialHandler.A0B.invoke(mfaPlatformCreateCredentialHandler.A08.getValue(), AnonymousClass001.A0K());
            case 13:
                AbstractC22361AkM.A1K((C1075453g) this.A00);
                return C0Es.A00;
            case 14:
                JLH jlh = ((C25183Bro) this.A00).A04;
                if (jlh != null && (lithoScrollView = jlh.A00) != null) {
                    lithoScrollView.A0N(130);
                }
                return C43742KkQ.A00(13);
            case 15:
                C42890KPp c42890KPp = (C42890KPp) this.A00;
                if (c42890KPp.A04.AP5()) {
                    function1 = c42890KPp.A03;
                    c39594Irk = EnumC39757IuQ.A03;
                    function1.invoke(c39594Irk);
                }
                return C0Es.A00;
            case 16:
                C52742Psc c52742PscA04 = ((LinkConnectionJob) this.A00).A06.A04();
                if (c52742PscA04 != null) {
                    c52742PscA04.A00();
                }
                return C0Es.A00;
            case 17:
                C41713JmJ c41713JmJ = (C41713JmJ) this.A00;
                obj = C41713JmJ.A04;
                synchronized (obj) {
                    PrivateKey privateKey = null;
                    String string = c41713JmJ.A00.getString("acdc-app-private-key", null);
                    if (string != null) {
                        C40462JFf c40462JFf = PrivateKey.Companion;
                        byte[] bArrDecode2 = Base64.decode(string, 2);
                        C24750yX.A0C(bArrDecode2);
                        privateKey = new PrivateKey();
                        privateKey.setRaw(bArrDecode2);
                    }
                    objInvoke = new C22571Anq(privateKey, 27);
                    return objInvoke;
                }
            case 18:
                C41601JkH c41601JkH = (C41601JkH) this.A00;
                obj = C41601JkH.A03;
                synchronized (obj) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    String string2 = c41601JkH.A00.getString("acdc-device-uuid-map", null);
                    objInvoke = linkedHashMapA10;
                    if (string2 != null) {
                        objInvoke = linkedHashMapA10;
                        if (string2.length() != 0) {
                            try {
                                Map map = (Map) new Gson().A07(string2, new C39343InQ().type);
                                objInvoke = linkedHashMapA10;
                                if (map != null) {
                                    linkedHashMapA10.putAll(map);
                                    objInvoke = linkedHashMapA10;
                                }
                            } catch (C79503mi e) {
                                C39705ItX.A00.mo5w("DeviceRecordStore", "Failed to parse device UUID map from SharedPreferences", e);
                                objInvoke = linkedHashMapA10;
                            }
                        }
                    }
                    return objInvoke;
                }
            case 19:
                SharedPreferences sharedPreferences = ((C41905JrR) this.A00).A00;
                PublicKey publicKey = null;
                String string3 = sharedPreferences.getString("acdc-constellation-manifest-file", null);
                if (string3 == null || (bArrDecode = Base64.decode(string3, 2)) == null) {
                    bArrDecode = new byte[0];
                }
                String string4 = sharedPreferences.getString("acdc-constellation-manifest-authority-public-key", null);
                if (string4 != null) {
                    C40463JFg c40463JFg = PublicKey.Companion;
                    byte[] bArrDecode3 = Base64.decode(string4, 2);
                    C24750yX.A0C(bArrDecode3);
                    PublicKey publicKey2 = new PublicKey(null);
                    publicKey2.setRaw(bArrDecode3);
                    publicKey = publicKey2;
                }
                return new BTI(publicKey, bArrDecode);
            case 20:
                JUa jUa = (JUa) this.A00;
                JUa.A00(jUa, "DataX Channel Closed");
                Function0 function0 = jUa.A07;
                if (function0 != null) {
                    function0.invoke();
                }
                jUa.A03 = null;
                jUa.A06 = null;
                return C0Es.A00;
            case 21:
                WarpLog.Companion.m483i("WARP.ACDCPeerBuildInfo", "channel closed");
                ((C40801JTc) this.A00).A02 = null;
                return C0Es.A00;
            case 22:
                JUI jui = (JUI) this.A00;
                InterfaceC880948m interfaceC880948m = jui.A05;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                jui.A05 = null;
                JUI.A00(jui, "SNAM channel closed");
                jui.A01 = null;
                return C0Es.A00;
            case 23:
                Transport transport = (Transport) this.A00;
                return AbstractC40527JHu.A00(transport.A05.A01, (C41877Jqx) transport.A0F.getValue());
            case 24:
                return ((Transport) this.A00).A05.A05.invoke();
            case 25:
                Context context = ((KQ4) this.A00).A00;
                PackageManager packageManager = context.getPackageManager();
                C24750yX.A0C(packageManager);
                String packageName = context.getPackageName();
                C24750yX.A0C(packageName);
                String strA00 = KQ4.A00(packageManager, packageName);
                if (strA00 == null) {
                    strA00 = "";
                }
                if (strA00.length() != 0) {
                    return strA00;
                }
                WarpLog.Companion.m481e("VersionEnforcingBase", "Failed to get app version", new String[0]);
                return strA00;
            case 26:
                throw AnonymousClass001.A0R("appContext");
            case 27:
                throw AnonymousClass001.A0R("appContext");
            case 28:
                throw AnonymousClass001.A0R("appContext");
            case 29:
                throw AnonymousClass001.A0R("appContext");
            case 30:
                try {
                    throw AnonymousClass001.A0R("context");
                } catch (IOException e2) {
                    C18960nH.A0H("EncryptedSharedPrefSecureStore", "error creating master key", e2);
                    throw new KeyStoreException(e2);
                } catch (GeneralSecurityException e3) {
                    C18960nH.A0H("EncryptedSharedPrefSecureStore", "error creating master key", e3);
                    throw new KeyStoreException(e3);
                } catch (Throwable th) {
                    C18960nH.A0H("EncryptedSharedPrefSecureStore", "error creating master key", th);
                    throw new KeyStoreException(th);
                }
            case 31:
                return AbstractC10760Rg.A0Z("Unexpected end of input: yet to parse ", C43265Kbu.A00((C43265Kbu) this.A00));
            case 32:
                return AbstractC10760Rg.A0a("Unexpected end of input: yet to parse '", ((C43264Kbt) this.A00).A00, '\'');
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((Fragment) this.A00).requireView().findViewById(R.id._name_removed__res_0x7f0b0581);
            case 34:
                return new C48659NEy(((C50393OQd) ((AbstractC47876Mpl) this.A00)).A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                HTN htn = (HTN) this.A00;
                obj = htn.A01;
                synchronized (obj) {
                    objInvoke = htn.A03.AqB().invoke();
                    return objInvoke;
                }
            case 36:
                return FeatureAudio.CppProxy.createStandardApi(((C51221OnT) this.A00).A01.A00());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C51221OnT c51221OnT = (C51221OnT) this.A00;
                c51179Olz = c51221OnT.A01;
                i = 36;
                c51220OnS = c51221OnT;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return ((C51179Olz) this.A00).A00().getStateBlocking();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                EngineEnhancerRecorder engineEnhancerRecorder = ((HZB) this.A00).A00;
                if (engineEnhancerRecorder != null) {
                    return engineEnhancerRecorder.getHistory();
                }
                str = "recorder";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                HZB hzb = (HZB) this.A00;
                c51179Olz = hzb.A01;
                i = 39;
                c51220OnS = hzb;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return FeatureCamera.CppProxy.createStandardApi(((C51227Onf) this.A00).A02.A00());
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C51227Onf c51227Onf = (C51227Onf) this.A00;
                c51179Olz = c51227Onf.A02;
                i = 41;
                c51220OnS = c51227Onf;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return FeatureCodecAvatar.CppProxy.createStandardApi(((C51226One) this.A00).A01.A00());
            case 44:
                C51226One c51226One = (C51226One) this.A00;
                c51179Olz = c51226One.A01;
                i = 43;
                c51220OnS = c51226One;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
            case 45:
                return FeatureCore.CppProxy.createStandardApi(((C51220OnS) this.A00).A01.A00());
            case 46:
                C51220OnS c51220OnS2 = (C51220OnS) this.A00;
                c51179Olz = c51220OnS2.A01;
                i = 45;
                c51220OnS = c51220OnS2;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
            case 47:
                return FeatureDevice.CppProxy.createStandardApi(((C51219OnR) this.A00).A01.A00());
            default:
                C51219OnR c51219OnR = (C51219OnR) this.A00;
                c51179Olz = c51219OnR.A01;
                i = 47;
                c51220OnS = c51219OnR;
                return c51179Olz.DLL(new HZH(c51220OnS, i));
        }
    }
}
