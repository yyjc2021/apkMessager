package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.cameracore.mediapipeline.dataproviders.framebrightness.interfaces.FrameBrightnessDataProviderConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.config.DeviceConfigCache;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.cameracore.mediapipeline.services.cameracontrol.CameraControlServiceDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.EffectMetaData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.Sticker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QMT {
    public final /* synthetic */ C42349K4c A00;

    public QMT(C42349K4c c42349K4c) {
        this.A00 = c42349K4c;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0046  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.RrC, android.content.Context, com.facebook.cameracore.mediapipeline.services.externalasset.ExternalAssetLocalDataSource] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(EffectItem effectItem, C209529xi c209529xi, int i) throws JSONException {
        C43961wV c43961wV;
        Context context;
        AudioGraphClientProvider audioGraphClientProviderA03;
        C51703OyV c51703OyV;
        ?? r10;
        C53937QjI c53937QjI;
        InterfaceC50530OXb ni9;
        C42349K4c c42349K4c = this.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (i == 1) {
            if (c42349K4c.A1I == null || C42349K4c.A0Q(c42349K4c, effectItem, c209529xi)) {
                return;
            }
            c42349K4c.A1I.A07(effectItem, c209529xi);
            return;
        }
        IYw iYw = (IYw) ((AbstractC37789HxV) c42349K4c.A14.A03());
        if (iYw.A1a()) {
            if (effectItem != null) {
                boolean z = effectItem.A0o ? false : true;
                if (z && c209529xi != null) {
                    AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
                    String str = c209529xi.A0S;
                    if (str == null) {
                        str = "";
                    }
                    int iHashCode = str.hashCode();
                    QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
                    quickPerformanceLogger.markerStart(5505092, iHashCode);
                    quickPerformanceLogger.markerTag(5505092, iHashCode, AbstractC10760Rg.A0Z(AbstractC165597oP.A00(689), abstractC186918qp.A01));
                    quickPerformanceLogger.markerTag(5505092, iHashCode, AbstractC10760Rg.A0Z("type:", "mask"));
                    quickPerformanceLogger.markerTag(5505092, iHashCode, AbstractC10760Rg.A0Z("name:", str));
                }
                J3K j3k = iYw.A02;
                if (j3k == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession = iYw.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C41793Jng c41793Jng = j3k.A00;
                if (c41793Jng.A0M == null || c41793Jng.A0b == null) {
                    ((C8Ea) C273418w.A0D(c41793Jng.A0H)).A00 = true;
                    C8ES c8es = new C8ES((C8ER) C273418w.A0D(c41793Jng.A0J));
                    c8es.A01 = fbUserSession;
                    C8EY c8eyA02 = ((C8EV) C273418w.A0D(c41793Jng.A0I)).A02();
                    String str2 = c41793Jng.A0k;
                    C174838Ec c174838Ec = (C174838Ec) C273418w.A0D(c41793Jng.A0D);
                    C8Ea c8Ea = (C8Ea) C273418w.A0D(c41793Jng.A0H);
                    C273418w.A0G(c41793Jng.A0I);
                    C43961wV c43961wV2 = null;
                    c8es.A01(new C174888Ek(C8EV.A00(), C8EV.A01((C8EV) C273418w.A0D(c41793Jng.A0I), 0, false, false), new FrameBrightnessDataProviderConfig(0, 0, 0, 7, null), c174838Ec, c8Ea, C273418w.A06(c41793Jng.A0G), str2, null), c8eyA02);
                    C174978Eu c174978EuA00 = c8es.A00();
                    c41793Jng.A0b = c174978EuA00;
                    R7L r7l = c41793Jng.A07;
                    C53937QjI c53937QjI2 = ((C174808Dy) ((InterfaceC56131RwW) R7L.A02(r7l, InterfaceC56131RwW.A00))).A02;
                    C24750yX.A0K(c53937QjI2, "null cannot be cast to non-null type com.facebook.cameracore.audio.fbaaudiopipeline.AudioPipelineControllerInterface");
                    C4MP c4mp = (C4MP) C273418w.A0D(c41793Jng.A0B);
                    Context applicationContext = c41793Jng.A02.getApplicationContext();
                    C53385QEw c53385QEw = new C53385QEw(c41793Jng);
                    C273418w.A0G(c41793Jng.A0C);
                    C40761JRg c40761JRg = c41793Jng.A0X;
                    ExecutorService executorServiceA18 = ECH.A18(c41793Jng.A0K);
                    C39193IiO c39193IiO = c41793Jng.A0T;
                    if (c39193IiO != null) {
                        c43961wV = c39193IiO.A0C;
                        c43961wV2 = c39193IiO.A0D;
                    } else {
                        c43961wV = null;
                    }
                    C53386QEx c53386QEx = new C53386QEx(c53937QjI2);
                    r7l.AfK(InterfaceC22331Ajs.A00);
                    boolean zA01 = C174808Dy.A01(str2);
                    AbstractC272018e.A0F(c4mp);
                    try {
                        C24750yX.A0G(applicationContext, 2);
                        AbstractC93754aD.A1M(c40761JRg, executorServiceA18);
                        AbstractC93744aC.A1L(str2, 8, c43961wV2);
                        R3N r3n = new R3N();
                        r3n.A01 = fbUserSession;
                        r3n.A05 = C273518x.A00(132317);
                        r3n.A07 = C273518x.A00(16469);
                        r3n.A03 = C273318u.A00(114894);
                        r3n.A04 = C273318u.A00(114895);
                        r3n.A06 = C273318u.A01(applicationContext, 114896);
                        r3n.A08 = C273518x.A00(65786);
                        r3n.A09 = C18N.A0L();
                        r3n.A00 = applicationContext;
                        r3n.A0D = c53385QEw;
                        r3n.A0F = c40761JRg;
                        r3n.A0G = c174978EuA00;
                        C273418w.A0G(r3n.A03);
                        EnumC174368Cd enumC174368Cd = ((AbstractC51679OxY) R7L.A00(c53385QEw.A00.A07)).A00 == 1 ? EnumC174368Cd.FRONT : EnumC174368Cd.BACK;
                        C52447PnX c52447PnX = new C52447PnX();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        c52447PnX.A01 = mapA0w;
                        EnumC52154Pde enumC52154Pde = EnumC52154Pde.UNSPECIFIED;
                        c52447PnX.A00 = enumC52154Pde;
                        mapA0w.put(enumC52154Pde, enumC174368Cd);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r3n.A0A = c52447PnX;
                        C273418w.A0G(r3n.A04);
                        if (c43961wV == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        r3n.A0B = C41095Jc4.A00(applicationContext, c43961wV, executorServiceA18);
                        K4H k4h = new K4H();
                        k4h.A02 = r3n;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r3n.A0C = k4h;
                        r3n.A0M = str2;
                        r3n.A0H = c43961wV2;
                        r3n.A0E = c53386QEx;
                        r3n.A0N = zA01;
                        ImmutableMap immutableMap = RegularImmutableMap.A03;
                        r3n.A0J = immutableMap;
                        r3n.A0I = immutableMap;
                        r3n.A0K = C0RG.A0C;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c41793Jng.A0M = r3n;
                        InterfaceC56148Rwn interfaceC56148Rwn = (InterfaceC56148Rwn) R7L.A02(r7l, InterfaceC56148Rwn.A01);
                        c41793Jng.A06 = interfaceC56148Rwn;
                        if (interfaceC56148Rwn != null) {
                            interfaceC56148Rwn.CzT(c174978EuA00);
                        }
                    } catch (Throwable th) {
                        AbstractC272018e.A0D();
                        throw th;
                    }
                }
                R3N r3n2 = c41793Jng.A0M;
                if (r3n2 != null) {
                    C40761JRg c40761JRg2 = r3n2.A0F;
                    boolean zA1S = AnonymousClass001.A1S(c209529xi);
                    if (c40761JRg2.A00 != zA1S) {
                        c40761JRg2.A00 = zA1S;
                        c40761JRg2.A01 = zA1S && c40761JRg2.A01;
                        Iterator it = c40761JRg2.A02.iterator();
                        while (it.hasNext()) {
                            IZK izk = ((JMW) it.next()).A00;
                            IZK.A00(izk, izk.A06(), izk.A07());
                        }
                    }
                    C43961wV c43961wV3 = r3n2.A0H;
                    if (c43961wV3.A05()) {
                        ((RawTextInputView) c43961wV3.A01()).A07();
                    }
                    if (c209529xi == null || effectItem == null) {
                        C53385QEw c53385QEw2 = r3n2.A0D;
                        c53385QEw2.A00.A0c.CyR(true);
                        r3n2.A0L = null;
                        r3n2.A0I = null;
                        r3n2.A02 = null;
                        C41793Jng c41793Jng2 = c53385QEw2.A00;
                        C41694Jlv c41694Jlv = r3n2.A0B;
                        c41694Jlv.A06 = false;
                        c41694Jlv.A03.A03();
                        AHP ahp = new AHP(null, null);
                        InterfaceC56148Rwn interfaceC56148Rwn2 = c41793Jng2.A06;
                        if (interfaceC56148Rwn2 != null) {
                            interfaceC56148Rwn2.CPH(ahp);
                        }
                        InterfaceC76673fl interfaceC76673fl = ((C52448PnY) C273418w.A0D(r3n2.A06)).A00.A00.A00;
                        ((HTL) AbstractC272018e.A09(interfaceC76673fl, 502)).A0j((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), fbUserSession).AEA();
                    } else {
                        r3n2.A0J = effectItem.A0O;
                        r3n2.A0I = effectItem.A00;
                        r3n2.BSS();
                        A2S a2s = new A2S(c209529xi);
                        R3P r3p = new R3P();
                        r3p.setDeviceLocaleIdentifier(((C1D3) C273418w.A0D(r3n2.A07)).A04().toString());
                        if (R3N.A00(r3n2).A07) {
                            DeviceConfig deviceConfig = new DeviceConfig(R3N.A00(r3n2).A01, R3N.A00(r3n2).A02, R3N.A00(r3n2).A03, R3N.A00(r3n2).A04, R3N.A00(r3n2).A05, 0.0d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, R3N.A00(r3n2).A00, Boolean.valueOf(R3N.A00(r3n2).A09), Boolean.valueOf(R3N.A00(r3n2).A08), R3N.A00(r3n2).A06, true);
                            context = r3n2.A00;
                            audioGraphClientProviderA03 = null;
                            r10 = 0;
                            c51703OyV = new C51703OyV(deviceConfig, null, Build.MODEL, C063805w.A00(context) >= 2013 ? 100 : 70, C51703OyV.A00(context));
                        } else {
                            context = r3n2.A00;
                            int i2 = C063805w.A00(context) >= 2013 ? 100 : 70;
                            int iA00 = C51703OyV.A00(context);
                            String str3 = Build.MODEL;
                            audioGraphClientProviderA03 = null;
                            r10 = 0;
                            c51703OyV = new C51703OyV(DeviceConfigCache.A00(str3), null, str3, i2, iA00);
                        }
                        AbstractC53982QkK abstractC53982QkK = (AbstractC53982QkK) AbstractC272018e.A05(148443);
                        if ((!A0G.A00(context) || effectItem.A0j) && (c53937QjI = r3n2.A0E.A00) != null) {
                            audioGraphClientProviderA03 = c53937QjI.A03();
                        }
                        G7O g7o = (G7O) AbstractC272018e.A05(98659);
                        N2M n2m = (N2M) C1C7.A02(r10, fbUserSession, 131774);
                        QYq qYqA00 = C53710QYr.A00(context);
                        qYqA00.A00(C51694OyM.A01, new C51694OyM(r10));
                        C48619NCr c48619NCr = C51683OyA.A01;
                        C53385QEw c53385QEw3 = r3n2.A0D;
                        R3J r3j = new R3J();
                        C21135A9r c21135A9r = new C21135A9r();
                        c21135A9r.A00 = r3j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C51683OyA c51683OyA = new C51683OyA();
                        CameraControlServiceDelegateWrapper cameraControlServiceDelegateWrapper = new CameraControlServiceDelegateWrapper();
                        cameraControlServiceDelegateWrapper.mDelegate = c21135A9r;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c51683OyA.A00 = cameraControlServiceDelegateWrapper;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qYqA00.A00(c48619NCr, c51683OyA);
                        AbstractC53982QkK.A01(qYqA00);
                        qYqA00.A00(C51695OyN.A01, effectItem.A0u ? null : new C51695OyN(r3n2));
                        C48619NCr c48619NCr2 = C51687OyE.A01;
                        C51687OyE c51687OyE = new C51687OyE();
                        c51687OyE.A00 = r3p;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        qYqA00.A00(c48619NCr2, c51687OyE);
                        C48619NCr c48619NCr3 = C51692OyK.A01;
                        Integer num = C0RG.A00;
                        qYqA00.A00(c48619NCr3, new C51692OyK(new C58795Tcn(context, num, 1, false)));
                        qYqA00.A03 = c51703OyV;
                        C48619NCr c48619NCr4 = C51702OyU.A05;
                        C28051Cd c28051CdA00 = g7o.A00();
                        String str4 = ((BaseItem) effectItem).A09;
                        C51711Oyf c51711Oyf = new C51711Oyf(C273418w.A0B(r3n2.A09), C18O.A0K(c28051CdA00, String.valueOf(str4)));
                        C51710Oye c51710Oye = new C51710Oye();
                        C51710Oye c51710Oye2 = new C51710Oye();
                        C24750yX.A0F(str4);
                        qYqA00.A00(c48619NCr4, new C51702OyU(c51711Oyf, c51710Oye, c51710Oye2, new R3Q(str4, n2m.A01(), n2m.A02(), (AndroidAsyncExecutorFactory) C273418w.A0D(r3n2.A08)), new C51710Oye()));
                        qYqA00.A00(C51696OyO.A01, new C51696OyO(new R3O(r3n2)));
                        qYqA00.A00(AbstractC51709Oyc.A02, abstractC53982QkK);
                        qYqA00.A02 = new C47681MmR();
                        qYqA00.A05 = new C207839te(context, audioGraphClientProviderA03, r3n2.A0N);
                        AbstractC53982QkK.A02(qYqA00);
                        ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
                        if (effectItem.A0x) {
                            qYqA00.A00(C51701OyT.A05, new C51701OyT(r10, num, viewerContextA02.mUserId, viewerContextA02.mAuthToken));
                        }
                        EffectMetaData effectMetaData = effectItem.A0H;
                        if (effectMetaData != null) {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            Sticker sticker = effectMetaData.A01;
                            if (sticker != null) {
                                try {
                                    Uri uri = sticker.A01;
                                    if (uri != null) {
                                        jSONObjectA15.put(AbstractC10760Rg.A0Z("ARG", ConstantsKt.CAMERA_ID_BACK), uri);
                                    } else {
                                        Uri uri2 = sticker.A08;
                                        if (uri2 != null) {
                                            jSONObjectA15.put(AbstractC10760Rg.A0Z("ARG", ConstantsKt.CAMERA_ID_BACK), uri2);
                                        } else {
                                            Uri uri3 = sticker.A06;
                                            if (uri3 != null) {
                                                jSONObjectA15.put(AbstractC10760Rg.A0Z("ARG", ConstantsKt.CAMERA_ID_BACK), uri3);
                                            }
                                        }
                                    }
                                } catch (JSONException e) {
                                    C18960nH.A0H("CameraShareArgumentsHelper", "Failed to build JSON arguments for AR sticker!", e);
                                }
                            }
                            qYqA00.A00(C51693OyL.A01, new C51693OyL(C24750yX.A03(jSONObjectA15)));
                        }
                        K4H k4h2 = r3n2.A0C;
                        C24750yX.A0F(str4);
                        C24750yX.A0G(str4, 0);
                        qYqA00.A00(C51699OyR.A02, new C51699OyR(new R3R(), k4h2, new R3U(), k4h2, str4));
                        C52788PtO c52788PtO = effectItem.A0D;
                        if (c52788PtO != null) {
                            a2s.A0D = c52788PtO.A04;
                            a2s.A0F = c52788PtO.A05;
                        }
                        a2s.A09 = r3n2.A0M;
                        NjK njK = ((NiS) C1C7.A02(r10, fbUserSession, 131779)).A01.A08;
                        if (njK == null) {
                            C18960nH.A0G("MessengerARController", "effectManager not initialized when request bundle");
                            ni9 = new Ni8();
                        } else {
                            ni9 = new Ni9(njK);
                        }
                        a2s.A03 = ni9;
                        a2s.A04 = new C53710QYr(qYqA00);
                        AHP ahp2 = new AHP(new C209529xi(a2s), new P1u(fbUserSession, r3n2, 0));
                        InterfaceC56148Rwn interfaceC56148Rwn3 = c53385QEw3.A00.A06;
                        if (interfaceC56148Rwn3 != null) {
                            interfaceC56148Rwn3.CPH(ahp2);
                        }
                        r3n2.A0L = effectItem.A0a;
                    }
                }
                if (z && c209529xi != null) {
                    AbstractC186918qp abstractC186918qp2 = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
                    if (iYw.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str5 = c209529xi.A0S;
                    abstractC186918qp2.A00.markerEnd(5505092, (str5 != null ? str5 : "").hashCode(), (short) 2);
                }
            }
        }
        C41977Jt8 c41977Jt8 = c42349K4c.A1G;
        c41977Jt8.A07(c41977Jt8.A04(), c42349K4c.A1L.A0G.Al3());
    }
}
