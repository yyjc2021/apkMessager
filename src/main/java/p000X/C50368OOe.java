package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.security.keystore.KeyGenParameterSpec;
import android.view.Choreographer;
import androidx.compose.runtime.MutableState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.google.common.collect.ImmutableSet;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import dalvik.annotation.optimization.NeverInline;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.Cipher;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.OOe */
/* loaded from: classes9.dex */
public final class C50368OOe extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3053$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C50368OOe(Object obj, int i) {
        super(0);
        this.f3053$t = i;
        this.A00 = obj;
    }

    public static C4JC A00(C50368OOe c50368OOe) {
        return (C4JC) ((AnonymousClass498) c50368OOe.A00).A03.getValue();
    }

    public static C03b A01(Object obj, int i) {
        return AnonymousClass016.A01(new C50368OOe(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:452:0x03fb A[PHI: r1
      0x03fb: PHI (r1v34 java.lang.Object) = (r1v15 java.lang.Object), (r1v16 java.lang.Object), (r1v29 java.lang.Object), (r1v35 java.lang.Object) binds: [B:451:0x03f9, B:443:0x03d1, B:427:0x036e, B:405:0x02e7] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        MsgCdsBottomSheetFragment msgCdsBottomSheetFragment;
        boolean z;
        C56418S5m c56418S5m;
        Object value;
        Object obj;
        Object value2;
        Object obj2;
        Object obj3;
        Object obj4;
        C48196Mvl c48196Mvl;
        String str;
        String str2;
        C4JC c4jcA00;
        String str3;
        switch (this.f3053$t) {
            case 0:
                c4jcA00 = A00(this);
                str3 = "cleared_cache";
                C4JC c4jcA06 = c4jcA00.A06(str3);
                C24750yX.A0C(c4jcA06);
                return c4jcA06;
            case 1:
                c4jcA00 = A00(this);
                str3 = "switcher_free_info_tooltip_impression_count";
                C4JC c4jcA062 = c4jcA00.A06(str3);
                C24750yX.A0C(c4jcA062);
                return c4jcA062;
            case 2:
                c4jcA00 = A00(this);
                str3 = "switcher_paid_info_tooltip_impression_count";
                C4JC c4jcA0622 = c4jcA00.A06(str3);
                C24750yX.A0C(c4jcA0622);
                return c4jcA0622;
            case 3:
                c4jcA00 = A00(this);
                str3 = "dialtone_upgrade_interstitial_impression";
                C4JC c4jcA06222 = c4jcA00.A06(str3);
                C24750yX.A0C(c4jcA06222);
                return c4jcA06222;
            case 4:
                c4jcA00 = A00(this);
                str3 = "wifi_banner_dismiss_timestamp";
                C4JC c4jcA062222 = c4jcA00.A06(str3);
                C24750yX.A0C(c4jcA062222);
                return c4jcA062222;
            case 5:
                ((O1R) this.A00).A05.getValue();
                return null;
            case 6:
                KeyStore keyStore = AbstractC48603NBv.A01;
                String str4 = "keyStore";
                value2 = null;
                if (keyStore != null) {
                    if (keyStore.containsAlias("ecp-40bbaf72-50a8-11ec-bf63-0242ac130002")) {
                        KeyStore keyStore2 = AbstractC48603NBv.A01;
                        if (keyStore2 != null) {
                            PrivateKey privateKey = (PrivateKey) keyStore2.getKey("ecp-40bbaf72-50a8-11ec-bf63-0242ac130002", null);
                            KeyStore keyStore3 = AbstractC48603NBv.A01;
                            if (keyStore3 != null) {
                                Certificate certificate = keyStore3.getCertificate("ecp-40bbaf72-50a8-11ec-bf63-0242ac130002");
                                PublicKey publicKey = certificate != null ? certificate.getPublicKey() : null;
                                if (privateKey != null && publicKey != null) {
                                    Cipher cipher = AbstractC48603NBv.A02;
                                    if (cipher != null) {
                                        cipher.init(2, privateKey);
                                        return new KeyPair(publicKey, privateKey);
                                    }
                                    str4 = "cipher";
                                }
                            }
                        }
                    }
                    return value2;
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 7:
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                C24750yX.A0F(keyPairGenerator);
                KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder("ecp-40bbaf72-50a8-11ec-bf63-0242ac130002", 3).setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding");
                C24750yX.A0C(encryptionPaddings);
                keyPairGenerator.initialize(encryptionPaddings.build());
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                C24750yX.A0C(keyPairGenerateKeyPair);
                return keyPairGenerateKeyPair;
            case 8:
                Object obj5 = this.A00;
                Object objA00 = AbstractC48603NBv.A00(new C50368OOe(obj5, 6));
                if (objA00 != null) {
                    return objA00;
                }
                AbstractC48603NBv.A00(OOP.A00);
                return AbstractC48603NBv.A00(new C50368OOe(obj5, 7));
            case 9:
                value = ((C48196Mvl) this.A00).A01;
                obj = null;
                return value instanceof M7K ? value : obj;
            case 10:
                C48196Mvl c48196Mvl2 = (C48196Mvl) this.A00;
                HashSet hashSet = C48196Mvl.A0C;
                M7K m7k = (M7K) c48196Mvl2.A02.getValue();
                return (m7k == null || (str2 = m7k.userMessage) == null || str2.length() <= 0) ? AbstractC93744aC.A0k(c48196Mvl2.A00.getResources(), 2132030174) : str2;
            case 11:
                C48196Mvl c48196Mvl3 = (C48196Mvl) this.A00;
                HashSet hashSet2 = C48196Mvl.A0C;
                M7K m7k2 = (M7K) c48196Mvl3.A02.getValue();
                return (m7k2 == null || (str = m7k2.title) == null || str.length() <= 0) ? AbstractC93744aC.A0k(c48196Mvl3.A00.getResources(), 2132030175) : str;
            case 12:
                c48196Mvl = (C48196Mvl) this.A00;
                HashSet hashSet3 = C48196Mvl.A0B;
                OKO oko = (OKO) c48196Mvl.A02.getValue();
                if (!AbstractC12100Xa.A15(hashSet3, oko != null ? Integer.valueOf(oko.errorCode) : null)) {
                    return null;
                }
                return c48196Mvl.A03.getValue();
            case 13:
                C48196Mvl c48196Mvl4 = (C48196Mvl) this.A00;
                HashSet hashSet4 = C48196Mvl.A0C;
                M7K m7k3 = (M7K) c48196Mvl4.A02.getValue();
                obj = null;
                if ((m7k3 != null ? m7k3.appTag : null) == MFU.A02) {
                    value2 = c48196Mvl4.A05.getValue();
                    if (value2 == null) {
                        return c48196Mvl4.A07.getValue();
                    }
                    return value2;
                }
            case 14:
                c48196Mvl = (C48196Mvl) this.A00;
                HashSet hashSet5 = C48196Mvl.A0A;
                OKO oko2 = (OKO) c48196Mvl.A02.getValue();
                if (!AbstractC12100Xa.A15(hashSet5, oko2 != null ? Integer.valueOf(oko2.errorCode) : null)) {
                    return null;
                }
                return c48196Mvl.A03.getValue();
            case 15:
                HashSet hashSet6 = C48196Mvl.A0A;
                OKO oko3 = (OKO) ((C48196Mvl) this.A00).A02.getValue();
                return Boolean.valueOf(AbstractC12100Xa.A15(hashSet6, oko3 != null ? Integer.valueOf(oko3.errorCode) : null));
            case 16:
                C48196Mvl c48196Mvl5 = (C48196Mvl) this.A00;
                HashSet hashSet7 = C48196Mvl.A0C;
                M7K m7k4 = (M7K) c48196Mvl5.A02.getValue();
                boolean z2 = false;
                if (m7k4 != null && m7k4.attemptsRemaining > 0 && C18O.A1Z(C48196Mvl.A0C, m7k4.errorCode)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 17:
                C061604x c061604x = new C061604x();
                C48123MuB c48123MuB = (C48123MuB) this.A00;
                c061604x.A03(c48123MuB.A00, c48123MuB.A01);
                c061604x.A02(C48123MuB.A04, "com.android.chrome");
                c061604x.A01();
                return c061604x.A00();
            case 18:
                C061604x c061604x2 = new C061604x();
                C48123MuB c48123MuB2 = (C48123MuB) this.A00;
                c061604x2.A03(c48123MuB2.A00, c48123MuB2.A01);
                c061604x2.A01();
                return c061604x2.A00();
            case 19:
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A00;
                C24750yX.A0G(interfaceC12750aj, 1);
                C48357Mzv c48357Mzv = new C48357Mzv();
                c48357Mzv.A02 = interfaceC12750aj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48357Mzv;
            case 20:
                MT9 mt9 = ((NDW) this.A00).A00;
                if (mt9 == null) {
                    throw AnonymousClass001.A0P("W3C Client SDK has not been configured yet");
                }
                InterfaceC12750aj interfaceC12750aj2 = mt9.A00;
                if (interfaceC12750aj2 == null || (obj4 = interfaceC12750aj2.get()) == null) {
                    throw AnonymousClass001.A0P("Provider is not available in the configuration");
                }
                return obj4;
            case 21:
                MT9 mt92 = ((NDW) this.A00).A00;
                if (mt92 == null) {
                    throw AnonymousClass001.A0P("W3C Client SDK has not been configured yet");
                }
                InterfaceC12750aj interfaceC12750aj3 = mt92.A01;
                if (interfaceC12750aj3 == null || (obj3 = interfaceC12750aj3.get()) == null) {
                    throw AnonymousClass001.A0P("Provider is not available in the configuration");
                }
                return obj3;
            case 22:
                MT9 mt93 = ((NDW) this.A00).A00;
                if (mt93 == null) {
                    throw AnonymousClass001.A0P("W3C Client SDK has not been configured yet");
                }
                InterfaceC12750aj interfaceC12750aj4 = mt93.A02;
                if (interfaceC12750aj4 == null || (obj2 = interfaceC12750aj4.get()) == null) {
                    throw AnonymousClass001.A0P("Provider is not available in the configuration");
                }
                return obj2;
            case 23:
                HYI hyi = (HYI) this.A00;
                ((Handler) hyi.A05.getValue()).removeCallbacks(hyi.A03);
                Choreographer.getInstance().removeFrameCallback(hyi.A02);
                return C0Es.A00;
            case 24:
                ((AbstractC36581HZq) this.A00).D40(null);
                return C0Es.A00;
            case 25:
                C118825ig c118825ig = (C118825ig) this.A00;
                C24750yX.A0G(c118825ig, 1);
                C46818MRi c46818MRi = new C46818MRi();
                c46818MRi.A01 = c118825ig;
                c46818MRi.A00 = new LE5(c46818MRi, 4);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46818MRi;
            case 26:
                Set<String> categories = ((Intent) this.A00).getCategories();
                if (categories != null) {
                    return ImmutableSet.A08(categories);
                }
                return null;
            case 27:
                Boolean boolValueOf = null;
                try {
                    Bundle extras = ((Intent) this.A00).getExtras();
                    if (extras != null) {
                        boolValueOf = Boolean.valueOf(extras.getBoolean("InstagramUrlLaunchConstants.EXTRA_IS_ARMADILLO_EXPRESS_MESSAGE"));
                    }
                } catch (BadParcelableException unused) {
                }
                return Boolean.valueOf(AbstractC22358AkJ.A1a(boolValueOf));
            case 28:
                Uri data = ((Intent) this.A00).getData();
                if (data == null || (value = data.toString()) == null) {
                    return "";
                }
                break;
            case 29:
                Choreographer choreographer = MNZ.A00;
                if (choreographer == null) {
                    choreographer = Choreographer.getInstance();
                    MNZ.A00 = choreographer;
                    C24750yX.A0C(choreographer);
                }
                C175438Gx c175438GxA00 = new C175428Gw(new C175418Gv(choreographer)).A00();
                ReboundViewPager reboundViewPager = (ReboundViewPager) this.A00;
                c175438GxA00.A04((C175458Gz) reboundViewPager.A0l.get(EnumC39873IwI.A02));
                c175438GxA00.A00 = 0.001d;
                c175438GxA00.A02 = 0.005d;
                c175438GxA00.A05(reboundViewPager);
                return c175438GxA00;
            case 30:
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A00;
                MDCoreDeltaHandlingOrchestrator.A03(mDCoreDeltaHandlingOrchestrator, EnumC39901Iwk.A04.value, new C36872Heh(mDCoreDeltaHandlingOrchestrator, 31), C43852KmO.A00, false);
                return C0Es.A00;
            case 31:
                ((C48911NdC) this.A00).A00.ASU();
                return C0Es.A00;
            case 32:
                ((C48907Nd8) this.A00).A00.ABQ();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                S74 s74 = (S74) this.A00;
                AbstractC57405Smj.A00(T9S.A03, s74);
                return ((double) TSS.A00(((TVs) AbstractC57405Smj.A00(T9S.A02, s74)).A00)) > 0.5d ? T9S.A00 : T9S.A01;
            case 34:
                S74 s742 = (S74) this.A00;
                if (AbstractC57405Smj.A00(T9S.A03, s742) != null) {
                    if (s742.A03 == null) {
                        C58651TaO c58651TaO = new C58651TaO(s742);
                        C50368OOe c50368OOe = new C50368OOe(s742, 33);
                        InterfaceC60051U5l interfaceC60051U5l = s742.A01;
                        boolean z3 = s742.A04;
                        float f = s742.A00;
                        TYM tym = AbstractC57749SuX.A00;
                        c56418S5m = new C56418S5m();
                        c56418S5m.A04 = interfaceC60051U5l;
                        c56418S5m.A0A = z3;
                        c56418S5m.A00 = f;
                        c56418S5m.A08 = c58651TaO;
                        c56418S5m.A09 = c50368OOe;
                        c56418S5m.A02 = 0L;
                        c56418S5m.A03 = new C56376S3v(16);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s742.A0F(c56418S5m);
                    }
                    return C0Es.A00;
                }
                U6A u6a = s742.A03;
                if (u6a != null) {
                    s742.A0G(u6a);
                }
                c56418S5m = null;
                s742.A03 = c56418S5m;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((AnchoredDraggableState) this.A00).A03.getValue();
            case 36:
                AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) this.A00;
                return C18N.A17(anchoredDraggableState.A03.getValue(), anchoredDraggableState.A08.getValue());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AnchoredDraggableState anchoredDraggableState2 = (AnchoredDraggableState) this.A00;
                value2 = anchoredDraggableState2.A05.getValue();
                if (value2 == null) {
                    float fAp9 = anchoredDraggableState2.A02.Ap9();
                    boolean zIsNaN = Float.isNaN(fAp9);
                    value2 = anchoredDraggableState2.A04.getValue();
                    if (!zIsNaN) {
                        JBB jbb = (JBB) anchoredDraggableState2.A03.getValue();
                        float fA01 = jbb.A01(value2);
                        if (fA01 != fAp9 && !Float.isNaN(fA01)) {
                            value = jbb.A03(fAp9, AbstractC93754aD.A1S((fA01 > fAp9 ? 1 : (fA01 == fAp9 ? 0 : -1))));
                            if (value == null) {
                                return value2;
                            }
                        }
                    }
                }
                return value2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AnchoredDraggableState anchoredDraggableState3 = (AnchoredDraggableState) this.A00;
                float fA012 = ((JBB) anchoredDraggableState3.A03.getValue()).A01(anchoredDraggableState3.A04.getValue());
                float fA013 = ((JBB) anchoredDraggableState3.A03.getValue()).A01(anchoredDraggableState3.A06.getValue()) - fA012;
                float fAbs = Math.abs(fA013);
                float f2 = 1.0f;
                if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                    float fA04 = (anchoredDraggableState3.A04() - fA012) / fA013;
                    if (fA04 < 1.0E-6f) {
                        f2 = 0.0f;
                    } else if (fA04 <= 0.999999f) {
                        f2 = fA04;
                    }
                }
                return Float.valueOf(f2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AnchoredDraggableState anchoredDraggableState4 = (AnchoredDraggableState) this.A00;
                value = anchoredDraggableState4.A05.getValue();
                if (value == null) {
                    float fAp92 = anchoredDraggableState4.A02.Ap9();
                    boolean zIsNaN2 = Float.isNaN(fAp92);
                    MutableState mutableState = anchoredDraggableState4.A04;
                    return !zIsNaN2 ? AnchoredDraggableState.A03(anchoredDraggableState4, mutableState.getValue(), fAp92, 0.0f) : mutableState.getValue();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC22352AkD.A1R(this.A00);
                return AnonymousClass001.A0K();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((JYC) this.A00).A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return JGL.A00(((KKK) this.A00).A04);
            case 44:
            default:
                return this.A00;
            case 45:
                msgCdsBottomSheetFragment = (MsgCdsBottomSheetFragment) this.A00;
                z = true;
                MsgCdsBottomSheetFragment.A08(msgCdsBottomSheetFragment, z);
                return C0Es.A00;
            case 46:
                msgCdsBottomSheetFragment = (MsgCdsBottomSheetFragment) this.A00;
                z = false;
                MsgCdsBottomSheetFragment.A08(msgCdsBottomSheetFragment, z);
                return C0Es.A00;
            case 47:
                ((IN5) this.A00).A00.A07();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return ((J9C) this.A00).A01;
        }
    }
}
