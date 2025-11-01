package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetContextJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.GetGrantedPermissionsJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.CanMakePaymentJSBridgeCall;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestEffect;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.business.messengerextensions.permission.PlatformAskPermissionActivity;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWe */
/* loaded from: classes9.dex */
public final class C45184LWe extends C45I {

    /* renamed from: $t */
    public final int f2738$t;
    public final Object A00;
    public final Object A01;

    public C45184LWe(Object obj, Object obj2, int i) {
        this.f2738$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:510:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:708:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:924:0x0a02  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws JSONException {
        Throwable thA0T;
        InterfaceC09350Kg interfaceC09350Kg;
        C0AK c0akA0u;
        InterfaceC09350Kg interfaceC09350Kg2;
        Object obj2;
        InterfaceC50803OeX interfaceC50803OeXAof;
        String id;
        InterfaceC50691Ocj interfaceC50691OcjAbP;
        InterfaceC50819Oen interfaceC50819OenA9c;
        ARRequestAsset aRRequestAssetA00;
        InterfaceC50827Oev interfaceC50827OevB49;
        Throwable thA0T2;
        C0AK c0akA0u2;
        InterfaceC09350Kg interfaceC09350Kg3;
        InterfaceC09350Kg interfaceC09350Kg4;
        Object obj3;
        InterfaceC50803OeX interfaceC50803OeXAof2;
        String id2;
        InterfaceC50691Ocj interfaceC50691OcjAbP2;
        InterfaceC50819Oen interfaceC50819OenA9c2;
        ARRequestAsset aRRequestAssetA002;
        CanMakePaymentJSBridgeCall canMakePaymentJSBridgeCall;
        boolean z;
        Object obj4;
        String[] strArr;
        BrowserLiteJSBridgeCall browserLiteJSBridgeCall;
        Bundle bundleA0G;
        String str;
        C58462jc c58462jcA0K;
        String strA0t;
        C45781Lk0 c45781Lk0;
        OWw oWw;
        Object obj5;
        Object obj6;
        Integer num;
        Object obj7;
        Integer num2;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        AbstractC62122ri abstractC62122riA00;
        String[] strArr2;
        PaymentItemType paymentItemType;
        String string;
        int i;
        String str2;
        switch (this.f2738$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null) {
                    InterfaceC09350Kg interfaceC09350Kg5 = (InterfaceC09350Kg) this.A00;
                    thA0T = AnonymousClass001.A0T("No results found");
                    interfaceC09350Kg2 = interfaceC09350Kg5;
                } else {
                    InterfaceC50693Ocl interfaceC50693Ocl = (InterfaceC50693Ocl) obj2;
                    if (interfaceC50693Ocl == null || (interfaceC50803OeXAof = interfaceC50693Ocl.Aof()) == null || (id = interfaceC50803OeXAof.getId()) == null) {
                        InterfaceC09350Kg interfaceC09350Kg6 = (InterfaceC09350Kg) this.A00;
                        thA0T = AnonymousClass001.A0T("No effect found");
                        interfaceC09350Kg2 = interfaceC09350Kg6;
                    } else {
                        InterfaceC50803OeX interfaceC50803OeXAof3 = interfaceC50693Ocl.Aof();
                        if (interfaceC50803OeXAof3 != null && (interfaceC50691OcjAbP = interfaceC50803OeXAof3.AbP()) != null && (interfaceC50819OenA9c = interfaceC50691OcjAbP.A9c()) != null && interfaceC50819OenA9c.getId() != null && interfaceC50819OenA9c.B49() != null) {
                            InterfaceC50827Oev interfaceC50827OevB492 = interfaceC50819OenA9c.B49();
                            if (interfaceC50827OevB492 == null || interfaceC50827OevB492.Ad3() == null || interfaceC50827OevB492.Afe() == null || interfaceC50827OevB492.getUri() == null) {
                                InterfaceC09350Kg interfaceC09350Kg7 = (InterfaceC09350Kg) this.A00;
                                c0akA0u = C0AX.A00(C18O.A0W("bestInstance asset fragment is missing critical data. instance id:", interfaceC50819OenA9c.getId()));
                                interfaceC09350Kg = interfaceC09350Kg7;
                            } else {
                                ArrayList arrayListA1R = null;
                                if (interfaceC50819OenA9c.getName() == null || interfaceC50819OenA9c.getId() == null || (interfaceC50827OevB49 = interfaceC50819OenA9c.B49()) == null || interfaceC50827OevB49.getFilename() == null || interfaceC50827OevB49.getUri() == null) {
                                    aRRequestAssetA00 = null;
                                } else {
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator<E> it = interfaceC50819OenA9c.Ae4().iterator();
                                    while (it.hasNext()) {
                                        InterfaceC50787OeH interfaceC50787OeH = (InterfaceC50787OeH) it.next();
                                        VersionedCapability versionedCapabilityA00 = AbstractC47105McN.A00(interfaceC50787OeH.Ae5());
                                        if (versionedCapabilityA00 != null) {
                                            arrayListA0t.add(new ARCapabilityMinVersionModeling(versionedCapabilityA00, interfaceC50787OeH.B0V()));
                                        }
                                    }
                                    String name = interfaceC50819OenA9c.getName();
                                    String filename = interfaceC50827OevB49.getFilename();
                                    String uri = interfaceC50827OevB49.getUri();
                                    String id3 = interfaceC50819OenA9c.getId();
                                    String strAyE = interfaceC50827OevB49.AyE();
                                    String strBAb = interfaceC50819OenA9c.BAb();
                                    long jAon = interfaceC50827OevB49.Aon();
                                    long jBLj = interfaceC50827OevB49.BLj();
                                    MIV mivAfe = interfaceC50827OevB49.Afe();
                                    ARRequestAsset.CompressionMethod compressionMethodA00 = (mivAfe == null || mivAfe == MIV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) ? null : AbstractC47115Mcb.A00(MIJ.valueOf(mivAfe.name()), ARAssetType.EFFECT);
                                    String strAd3 = interfaceC50827OevB49.Ad3();
                                    InterfaceC50827Oev interfaceC50827OevB493 = interfaceC50819OenA9c.B49();
                                    if (interfaceC50827OevB493 != null) {
                                        ImmutableList immutableListAl8 = interfaceC50827OevB493.Al8();
                                        arrayListA1R = AnonymousClass177.A1R(immutableListAl8);
                                        Iterator<E> it2 = immutableListAl8.iterator();
                                        while (it2.hasNext()) {
                                            InterfaceC50816Oek interfaceC50816Oek = (InterfaceC50816Oek) it2.next();
                                            String id4 = interfaceC50816Oek.getId();
                                            if (id4 == null) {
                                                id4 = "";
                                            }
                                            String strAd32 = interfaceC50816Oek.Ad3();
                                            if (strAd32 == null) {
                                                strAd32 = "";
                                            }
                                            ImmutableList immutableListBGO = interfaceC50816Oek.BGO();
                                            String uri2 = interfaceC50816Oek.getUri();
                                            if (uri2 == null) {
                                                uri2 = "";
                                            }
                                            MIV mivAfe2 = interfaceC50816Oek.Afe();
                                            arrayListA1R.add(new AREffectAsyncAsset(id4, strAd32, immutableListBGO, uri2, (mivAfe2 == null || mivAfe2 == MIV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) ? ARRequestAsset.CompressionMethod.NONE : AbstractC47115Mcb.A00(MIJ.valueOf(mivAfe2.name()), ARAssetType.EFFECT), true));
                                        }
                                    }
                                    C24750yX.A0K(arrayListA1R, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset>");
                                    aRRequestAssetA00 = ARRequestAsset.A00(compressionMethodA00, null, name, filename, uri, id, id3, strAyE, strBAb, strAd3, null, arrayListA0t, arrayListA1R, jAon, jBLj, false, false, false, false);
                                }
                                InterfaceC09350Kg interfaceC09350Kg8 = (InterfaceC09350Kg) this.A00;
                                if (aRRequestAssetA00 == null) {
                                    thA0T = AnonymousClass001.A0P("Could not create ArRequestAsset from Model");
                                    interfaceC09350Kg2 = interfaceC09350Kg8;
                                } else {
                                    C17700kr c17700kr = C17700kr.A00;
                                    InterfaceC50692Ock interfaceC50692OckBJR = interfaceC50803OeXAof.BJR();
                                    String uri3 = interfaceC50692OckBJR != null ? interfaceC50692OckBJR.getUri() : null;
                                    ARRequestEffect aRRequestEffect = new ARRequestEffect();
                                    aRRequestEffect.A00 = aRRequestAssetA00;
                                    aRRequestEffect.A05 = c17700kr;
                                    aRRequestEffect.A02 = aRRequestAssetA00.A02.A09;
                                    aRRequestEffect.A04 = uri3;
                                    aRRequestEffect.A01 = C0RG.A00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c0akA0u = aRRequestEffect;
                                    interfaceC09350Kg = interfaceC09350Kg8;
                                }
                            }
                            interfaceC09350Kg.resumeWith(c0akA0u);
                            return;
                        }
                        InterfaceC09350Kg interfaceC09350Kg9 = (InterfaceC09350Kg) this.A00;
                        thA0T = C18O.A0W("bestInstance fragment is missing critical data. effect id:", id);
                        interfaceC09350Kg2 = interfaceC09350Kg9;
                    }
                }
                c0akA0u = AbstractC22352AkD.A0u(thA0T);
                interfaceC09350Kg = interfaceC09350Kg2;
                interfaceC09350Kg.resumeWith(c0akA0u);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj3 = abstractC1519679d2.A03) == null) {
                    InterfaceC09350Kg interfaceC09350Kg10 = (InterfaceC09350Kg) this.A00;
                    thA0T2 = AnonymousClass001.A0T("No results found");
                    interfaceC09350Kg4 = interfaceC09350Kg10;
                } else {
                    InterfaceC50693Ocl interfaceC50693Ocl2 = (InterfaceC50693Ocl) obj3;
                    if (interfaceC50693Ocl2 == null || (interfaceC50803OeXAof2 = interfaceC50693Ocl2.Aof()) == null || (id2 = interfaceC50803OeXAof2.getId()) == null) {
                        InterfaceC09350Kg interfaceC09350Kg11 = (InterfaceC09350Kg) this.A00;
                        thA0T2 = AnonymousClass001.A0T("No effect found");
                        interfaceC09350Kg4 = interfaceC09350Kg11;
                    } else {
                        InterfaceC50803OeX interfaceC50803OeXAof4 = interfaceC50693Ocl2.Aof();
                        if (interfaceC50803OeXAof4 != null && (interfaceC50691OcjAbP2 = interfaceC50803OeXAof4.AbP()) != null && (interfaceC50819OenA9c2 = interfaceC50691OcjAbP2.A9c()) != null && interfaceC50819OenA9c2.getId() != null && interfaceC50819OenA9c2.B49() != null) {
                            InterfaceC50827Oev interfaceC50827OevB494 = interfaceC50819OenA9c2.B49();
                            if (interfaceC50827OevB494 == null || interfaceC50827OevB494.Ad3() == null || interfaceC50827OevB494.Afe() == null || interfaceC50827OevB494.getUri() == null) {
                                interfaceC09350Kg3 = (InterfaceC09350Kg) this.A00;
                                c0akA0u2 = C0AX.A00(C18O.A0W("bestInstance asset fragment is missing critical data. instance id:", interfaceC50819OenA9c2.getId()));
                            } else {
                                InterfaceC50827Oev interfaceC50827OevB495 = interfaceC50819OenA9c2.B49();
                                if (interfaceC50827OevB495 == null || interfaceC50819OenA9c2.getName() == null || interfaceC50819OenA9c2.getId() == null || interfaceC50827OevB495.getFilename() == null || interfaceC50827OevB495.getUri() == null) {
                                    aRRequestAssetA002 = null;
                                } else {
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    Iterator<E> it3 = interfaceC50819OenA9c2.Ae4().iterator();
                                    while (it3.hasNext()) {
                                        InterfaceC50787OeH interfaceC50787OeH2 = (InterfaceC50787OeH) it3.next();
                                        VersionedCapability versionedCapabilityA002 = AbstractC47105McN.A00(interfaceC50787OeH2.Ae5());
                                        if (versionedCapabilityA002 != null) {
                                            arrayListA0t2.add(new ARCapabilityMinVersionModeling(versionedCapabilityA002, interfaceC50787OeH2.B0V()));
                                        }
                                    }
                                    String name2 = interfaceC50819OenA9c2.getName();
                                    String filename2 = interfaceC50827OevB495.getFilename();
                                    String uri4 = interfaceC50827OevB495.getUri();
                                    String id5 = interfaceC50819OenA9c2.getId();
                                    String strAyE2 = interfaceC50827OevB495.AyE();
                                    String strBAb2 = interfaceC50819OenA9c2.BAb();
                                    long jAon2 = interfaceC50827OevB495.Aon();
                                    long jBLj2 = interfaceC50827OevB495.BLj();
                                    MIV mivAfe3 = interfaceC50827OevB495.Afe();
                                    aRRequestAssetA002 = ARRequestAsset.A00((mivAfe3 == null || mivAfe3 == MIV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) ? null : AbstractC47115Mcb.A00(MIJ.valueOf(mivAfe3.name()), ARAssetType.EFFECT), null, name2, filename2, uri4, id2, id5, strAyE2, strBAb2, interfaceC50827OevB495.Ad3(), null, arrayListA0t2, null, jAon2, jBLj2, false, false, false, false);
                                }
                                InterfaceC09350Kg interfaceC09350Kg12 = (InterfaceC09350Kg) this.A00;
                                if (aRRequestAssetA002 == null) {
                                    thA0T2 = AnonymousClass001.A0P("Could not create ArRequestAsset from Model");
                                    interfaceC09350Kg4 = interfaceC09350Kg12;
                                } else {
                                    C17700kr c17700kr2 = C17700kr.A00;
                                    InterfaceC50692Ock interfaceC50692OckBJR2 = interfaceC50803OeXAof2.BJR();
                                    String uri5 = interfaceC50692OckBJR2 != null ? interfaceC50692OckBJR2.getUri() : null;
                                    ARRequestEffect aRRequestEffect2 = new ARRequestEffect();
                                    aRRequestEffect2.A00 = aRRequestAssetA002;
                                    aRRequestEffect2.A05 = c17700kr2;
                                    aRRequestEffect2.A02 = aRRequestAssetA002.A02.A09;
                                    aRRequestEffect2.A04 = uri5;
                                    aRRequestEffect2.A01 = C0RG.A00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC09350Kg3 = interfaceC09350Kg12;
                                    c0akA0u2 = aRRequestEffect2;
                                }
                            }
                            interfaceC09350Kg3.resumeWith(c0akA0u2);
                            return;
                        }
                        InterfaceC09350Kg interfaceC09350Kg13 = (InterfaceC09350Kg) this.A00;
                        thA0T2 = C18O.A0W("bestInstance fragment is missing critical data. effect id:", id2);
                        interfaceC09350Kg4 = interfaceC09350Kg13;
                    }
                }
                interfaceC09350Kg3 = interfaceC09350Kg4;
                c0akA0u2 = AbstractC22352AkD.A0u(thA0T2);
                interfaceC09350Kg3.resumeWith(c0akA0u2);
                return;
            case 2:
                MQY mqy = (MQY) obj;
                JXP jxp = (JXP) this.A00;
                if (jxp.A0B || jxp.A0A != null) {
                    return;
                }
                Preconditions.checkNotNull(mqy);
                Integer num3 = mqy.A01;
                int iIntValue = num3.intValue();
                if (iIntValue == 0) {
                    num = C0RG.A0C;
                } else if (iIntValue != 2) {
                    num = C0RG.A0N;
                } else {
                    FbFragmentActivity fbFragmentActivity = jxp.A00;
                    if (num3 == C0RG.A0C) {
                        mqy.A01 = C0RG.A0N;
                        try {
                            mqy.A00.A00.A00(fbFragmentActivity, 4975);
                            jxp.A0B = true;
                            return;
                        } catch (IntentSender.SendIntentException e) {
                            C18960nH.A08(J4E.class, "Error starting google play services location dialog", e, new Object[0]);
                        }
                    }
                    num = C0RG.A0Y;
                }
                JXP.A00(jxp, num);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (obj7 = abstractC1519679d3.A03) == null) {
                    return;
                }
                HT4 ht4 = (HT4) obj7;
                if (ht4.A0L(-1375306337, Lh3.class, -109579906) != null) {
                    HT4 ht4A0J3 = C18N.A0J(ht4, Lh3.class, -1375306337, -109579906);
                    PIIActivity pIIActivity = (PIIActivity) this.A00;
                    pIIActivity.A0L = ht4A0J3.A0t(3450462);
                    int intValue = ht4A0J3.getIntValue(55126294);
                    pIIActivity.A03 = intValue;
                    String str3 = pIIActivity.A0L;
                    String str4 = pIIActivity.A0K;
                    String str5 = pIIActivity.A0H;
                    Integer num4 = (Integer) this.A01;
                    String strA00 = C48730NNz.A00(num4, str3, str4, str5, null, null, intValue);
                    if (TextUtils.isEmpty(strA00)) {
                        return;
                    }
                    String strA0t2 = ht4A0J3.A0t(-1795577699);
                    String strA0t3 = ht4A0J3.A0t(1052716846);
                    if (!TextUtils.isEmpty(strA0t2) && !TextUtils.isEmpty(strA0t3)) {
                        pIIActivity.A0F.A01(null, num4, strA00, strA0t2, strA0t3, true);
                    }
                    String strA0t4 = ht4A0J3.A0t(2142875991);
                    String strA0t5 = ht4A0J3.A0t(-578937240);
                    if (TextUtils.isEmpty(strA0t4) || TextUtils.isEmpty(strA0t5)) {
                        return;
                    }
                    pIIActivity.A0F.A01(null, num4, strA00, strA0t4, strA0t5, true);
                    return;
                }
                return;
            case 4:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 != null && (obj4 = abstractC1519679d4.A03) != null) {
                    HT4 ht42 = (HT4) obj4;
                    canMakePaymentJSBridgeCall = ((C47925Mqa) this.A00).A01;
                    if (ht42 != null && ht42.A0U(Lh5.class, 1095400006) != null) {
                        TreeJNI treeJNIA0U = ht42.A0U(Lh5.class, 1095400006);
                        if (treeJNIA0U != null) {
                            boolean booleanValue = treeJNIA0U.getBooleanValue(2065348735);
                            if (Boolean.valueOf(booleanValue) != null) {
                                z = true;
                                if (!booleanValue) {
                                }
                            }
                        }
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC47182Mdp.A00(canMakePaymentJSBridgeCall, z);
                    return;
                }
                canMakePaymentJSBridgeCall = ((C47925Mqa) this.A00).A01;
                z = false;
                AbstractC47182Mdp.A00(canMakePaymentJSBridgeCall, z);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                ((OWT) this.A00).CHK(abstractC1519679d5 != null ? (C58462jc) abstractC1519679d5.A03 : null);
                return;
            case 6:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                C48096Mta c48096Mta = (C48096Mta) this.A00;
                HT4 ht43 = abstractC1519679d6 != null ? (HT4) abstractC1519679d6.A03 : null;
                C49140NhP c49140NhP = c48096Mta.A02;
                C49149NhZ c49149NhZ = (C49149NhZ) C273418w.A0D(c49140NhP.A04);
                AskPermissionJSBridgeCall askPermissionJSBridgeCall = c48096Mta.A01;
                c49149NhZ.A00 = askPermissionJSBridgeCall;
                if (ht43 == null || (ht4A0J = C18N.A0J(ht43, C58462jc.class, 625409519, -1586007609)) == null) {
                    num2 = C0RG.A0J;
                } else {
                    ImmutableList immutableListA0c = ht4A0J.A0c(704191545, C58462jc.class, -1784841380);
                    if (immutableListA0c == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (!immutableListA0c.isEmpty()) {
                        if (((TreeJNI) immutableListA0c.get(0)).getBooleanValue(1780605094)) {
                            C58462jc c58462jcA0K2 = C18N.A0K(ht43, 625409519, -1586007609);
                            if (c58462jcA0K2 != null) {
                                ImmutableList immutableListA1K = c58462jcA0K2.A1K(-303113191, 2014742715);
                                if (immutableListA1K.isEmpty()) {
                                    strArr2 = new String[0];
                                } else {
                                    int size = immutableListA1K.size();
                                    strArr2 = new String[size];
                                    for (int i2 = 0; i2 < size; i2++) {
                                        strArr2[i2] = AbstractC165607oQ.A0G(immutableListA1K, i2).A0t(-1621505110);
                                    }
                                }
                            }
                            askPermissionJSBridgeCall.AH7(askPermissionJSBridgeCall.A06(strArr2));
                            return;
                        }
                        String str6 = c48096Mta.A03;
                        HT4 ht4A0J4 = C18N.A0J(ht43, C58462jc.class, 625409519, -1586007609);
                        if (ht4A0J4 != null) {
                            ImmutableList immutableListA0c2 = ht4A0J4.A0c(704191545, C58462jc.class, -1784841380);
                            if (!immutableListA0c2.isEmpty() && (ht4A0J2 = C18N.A0J(AbstractC165607oQ.A0G(immutableListA0c2, 0), C58462jc.class, 23407941, 578811059)) != null) {
                                Context context = c49140NhP.A00;
                                Intent intentA0E = C18N.A0E(context, PlatformAskPermissionActivity.class);
                                HT4 ht4A0J5 = C18N.A0J(ht4A0J2, C58462jc.class, -724044987, -1611443706);
                                String strA0n = ht4A0J5 != null ? ht4A0J5.A0n() : null;
                                String strA0q = ht4A0J2.A0q();
                                String strA0j = ht4A0J2.A0j();
                                String strA0t6 = ht4A0J2.A0t(-1126520037);
                                String strA0t7 = ht4A0J2.A0t(337895802);
                                String str7 = (String) askPermissionJSBridgeCall.A03("JS_BRIDGE_THREAD_KEY_STRING");
                                String str8 = (String) askPermissionJSBridgeCall.A03("JS_BRIDGE_PAGE_ID");
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putString("profile_image_uri_string", strA0n);
                                bundleA0G2.putString("title", strA0q);
                                bundleA0G2.putString("description", strA0j);
                                bundleA0G2.putString(AbstractC76793hO.A00(56), strA0t6);
                                bundleA0G2.putString(AbstractC22351AkC.A00(22), strA0t7);
                                bundleA0G2.putString("selected_permission", str6);
                                bundleA0G2.putString(C18M.A00(114), str7);
                                bundleA0G2.putString("page_id", str8);
                                bundleA0G2.putParcelable("js_bridge_call", askPermissionJSBridgeCall);
                                intentA0E.putExtras(bundleA0G2);
                                intentA0E.addFlags(268435456);
                                AbstractC22362AkN.A15(context, intentA0E, c49140NhP.A06);
                                J6L j6lA02 = c49140NhP.A02.A02((Context) AbstractC93744aC.A0f(c49140NhP.A03, 66026), askPermissionJSBridgeCall.A01);
                                c49140NhP.A01 = j6lA02;
                                List listA0y = AbstractC93744aC.A0y(str6);
                                for (C49150Nha c49150Nha : j6lA02.A08) {
                                    if (c49150Nha.BRt(askPermissionJSBridgeCall.A01) && (abstractC62122riA00 = C49150Nha.A00(askPermissionJSBridgeCall.A01, c49150Nha, "browser_extensions_permission_dialog_shown")) != null) {
                                        abstractC62122riA00.A09("api_endpoint", askPermissionJSBridgeCall.A05);
                                        abstractC62122riA00.A09("permission_requested", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0y));
                                        abstractC62122riA00.A03();
                                    }
                                }
                                return;
                            }
                        }
                        num2 = C0RG.A03;
                    }
                }
                AbstractC48424N4m.A01(askPermissionJSBridgeCall, num2);
                return;
            case 7:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                C47926Mqb c47926Mqb = (C47926Mqb) this.A00;
                HT4 ht44 = abstractC1519679d7 != null ? (HT4) abstractC1519679d7.A03 : null;
                if (ht44 == null || (c58462jcA0K = C18N.A0K(ht44, 625409519, -1935221110)) == null) {
                    strArr = new String[0];
                    browserLiteJSBridgeCall = c47926Mqb.A01;
                    bundleA0G = C18N.A0G();
                    bundleA0G.putString("callbackID", browserLiteJSBridgeCall.AdQ());
                    try {
                        JSONArray jSONArray = new JSONArray(strArr);
                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("permissions", jSONArray);
                        AbstractC44814L6t.A13(bundleA0G, jSONObjectA15, "callback_result");
                    } catch (JSONException e2) {
                        e = e2;
                        str = "getGrantedPermissions";
                        C18960nH.A0Q(str, e, "Exception serializing return params!");
                        browserLiteJSBridgeCall.AH7(bundleA0G);
                        return;
                    }
                } else {
                    ImmutableList immutableListA1K2 = c58462jcA0K.A1K(-303113191, 874920303);
                    if (!immutableListA1K2.isEmpty()) {
                        int size2 = immutableListA1K2.size();
                        strArr = new String[size2];
                        for (int i3 = 0; i3 < size2; i3++) {
                            strArr[i3] = AbstractC165607oQ.A0G(immutableListA1K2, i3).A0t(-1621505110);
                        }
                    }
                    browserLiteJSBridgeCall = c47926Mqb.A01;
                    bundleA0G = C18N.A0G();
                    bundleA0G.putString("callbackID", browserLiteJSBridgeCall.AdQ());
                    JSONArray jSONArray2 = new JSONArray(strArr);
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    jSONObjectA152.put("permissions", jSONArray2);
                    AbstractC44814L6t.A13(bundleA0G, jSONObjectA152, "callback_result");
                }
                browserLiteJSBridgeCall.AH7(bundleA0G);
                return;
            case 8:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d8, 0);
                C47927Mqc c47927Mqc = (C47927Mqc) this.A00;
                Object obj8 = abstractC1519679d8.A03;
                if (obj8 == null) {
                    throw AnonymousClass001.A0O();
                }
                HT4 ht45 = (HT4) obj8;
                C24750yX.A0G(ht45, 0);
                browserLiteJSBridgeCall = c47927Mqc.A01;
                HT4 ht4A0J6 = C18N.A0J(ht45, C58462jc.class, 2102165926, -1787001444);
                String strA0t8 = ht4A0J6 != null ? ht4A0J6.A0t(1991322732) : null;
                if (strA0t8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (ht4A0J6 == null || (strA0t = ht4A0J6.A0t(114831)) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t9 = ht4A0J6.A0t(3450462);
                if (strA0t9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t10 = ht4A0J6.A0t(-1679569615);
                if (strA0t10 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableList immutableListA0Z = ht4A0J6.A0Z(1106441079);
                if (immutableListA0Z == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t11 = ht4A0J6.A0t(1931046991);
                if (strA0t11 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                bundleA0G = C18N.A0G();
                bundleA0G.putString("callbackID", browserLiteJSBridgeCall.AdQ());
                try {
                    JSONObject jSONObjectA153 = AnonymousClass001.A15();
                    jSONObjectA153.put("signed_request", strA0t8);
                    jSONObjectA153.put("tid", strA0t);
                    jSONObjectA153.put("psid", strA0t9);
                    jSONObjectA153.put("community_id", strA0t10);
                    if (!immutableListA0Z.isEmpty()) {
                        jSONObjectA153.put("thread_participant_ids", immutableListA0Z);
                    }
                    jSONObjectA153.put("thread_type", strA0t11);
                    AbstractC44814L6t.A13(bundleA0G, jSONObjectA153, "callback_result");
                } catch (JSONException e3) {
                    e = e3;
                    str = "getContext";
                    C18960nH.A0Q(str, e, "Exception serializing return params!");
                    browserLiteJSBridgeCall.AH7(bundleA0G);
                    return;
                }
                browserLiteJSBridgeCall.AH7(bundleA0G);
                return;
            case 9:
                NOm nOm = (NOm) this.A00;
                NNb nNb = nOm.A06;
                MV9 mv9 = nOm.A07;
                nNb.A06(PaymentsFlowStep.A1K, mv9.A02, mv9.A03);
                nOm.A0D = (FbpayPin) obj;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                MV9 mv92 = nOm.A07;
                if (mv92 == null || mv92.A03 != PaymentItemType.A0C || !NOr.A02()) {
                    boolean zA02 = NOr.A02();
                    FbpayPin fbpayPin = nOm.A0D;
                    if (!zA02 ? !(fbpayPin == null || !"ACTIVE".equals(fbpayPin.A00)) : !(fbpayPin == null || fbpayPin.A00 == null)) {
                        MV9 mv93 = nOm.A07;
                        if (mv93 != null && (paymentItemType = mv93.A03) != null && paymentItemType == PaymentItemType.A0C) {
                            C1BN.A0A();
                            if (C18N.A1X(C1CO.A08(), 36314450999386575L)) {
                                if (NOm.A05(nOm, fbUserSession, "PIN")) {
                                    return;
                                }
                            }
                        }
                        nOm.A07.A04.A00.A0A.set(MG4.SUCCESS);
                        return;
                    }
                    if (nOm.A0N.getAndSet(true) || NOm.A05(nOm, fbUserSession, "BIO_OR_PIN")) {
                        return;
                    }
                    if (NOr.A02()) {
                        FbpayPin fbpayPin2 = nOm.A0D;
                        if (fbpayPin2 != null && (str2 = fbpayPin2.A00) != null) {
                            if ("LOCKED".equals(str2)) {
                                MV9 mv94 = nOm.A07;
                                C62082rd c62082rd = mv94.A00;
                                Context context2 = c62082rd.getContext();
                                EnumC46577MGe enumC46577MGe = EnumC46577MGe.A07;
                                PaymentsDecoratorAnimation paymentsDecoratorAnimation = PaymentsDecoratorAnimation.A01;
                                new PaymentsDecoratorParams(paymentsDecoratorAnimation, null, null, null, null, null, false);
                                AbstractC10200Or.A04(PaymentPinV2Activity.A1A(context2, new PaymentPinParams(NOm.A00(nOm), enumC46577MGe, new PaymentsDecoratorParams(paymentsDecoratorAnimation, PaymentsTitleBarStyle.A05, null, null, null, null, false), mv94.A02, mv94.A03, "LOCKED_PIN_RECOVER_WITH_PASSWORD_TO_PAY", null, null, -1.0f)), c62082rd, 5001);
                                return;
                            }
                        }
                    }
                    if (nOm.A0B.A01(fbUserSession)) {
                        C46974MYt c46974MYt = nOm.A0A;
                        N2O n2o = nOm.A0C;
                        Integer numA00 = c46974MYt.A00(fbUserSession, n2o);
                        nOm.A06.A09(nOm.A07.A02, AbstractC47303Mfq.A00(numA00));
                        int iIntValue2 = numA00.intValue();
                        if (iIntValue2 == 0) {
                            string = nOm.A07.A00.getString(2132030218);
                            i = 5001;
                        } else if (iIntValue2 == 1) {
                            nOm.A0B.A00(fbUserSession, false);
                        } else {
                            if (iIntValue2 != 2 && n2o.A01(fbUserSession)) {
                                MV9 mv95 = nOm.A07;
                                C62082rd c62082rd2 = mv95.A00;
                                c62082rd2.A1T(nOm.A04);
                                String string2 = nOm.A00.getString(2132022664);
                                C2N6.A07(string2, "description");
                                BioPromptContent bioPromptContent = new BioPromptContent("", string2, "");
                                PaymentsLoggingSessionData paymentsLoggingSessionData = mv95.A02;
                                PaymentItemType paymentItemType2 = mv95.A03;
                                Bundle bundleA0G3 = C18N.A0G();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                bundleA0G3.putString("BUNDLE_KEY_PAYMENT_TYPE", (paymentItemType2 != null ? paymentItemType2 : PaymentItemType.A0A).mValue);
                                bundleA0G3.putString("BUNDLE_KEY_PRIMARY_FLOW_TYPE", "VERIFY_BIO_TO_PAY");
                                bundleA0G3.putString("BUNDLE_KEY_PRIMARY_FLOW_STEP_TYPE", "VERIFY_BIO");
                                AuthenticationParams authenticationParams = new AuthenticationParams(null, new Bundle(AbstractC47144Md4.A00(bundleA0G3).A00), bioPromptContent, paymentsLoggingSessionData, paymentItemType2, null, "", null, false, false);
                                Preconditions.checkNotNull(c62082rd2.getContext());
                                nOm.A08.A03(c62082rd2, c62082rd2, fbUserSession, authenticationParams, nOm.A09, true);
                                return;
                            }
                            string = nOm.A07.A00.getString(2132030217);
                            i = 5002;
                        }
                        NOm.A04(nOm, string, i);
                        return;
                    }
                    NOm.A03(nOm, "VERIFY_PIN_TO_PAY");
                    return;
                }
                MV9 mv96 = nOm.A07;
                C62082rd c62082rd3 = mv96.A00;
                c62082rd3.A1T(nOm.A03);
                Context context3 = c62082rd3.getContext();
                C48205Mvu c48205Mvu = new C48205Mvu(EnumC46577MGe.A06);
                c48205Mvu.A09 = mv96.A02;
                c48205Mvu.A0A = mv96.A03;
                c48205Mvu.A02 = NOm.A00(nOm);
                c48205Mvu.A0B = "CREATE_PIN_FROM_PAYMENT";
                nOm.A0K.A06().A0D(AbstractC44812L6r.A08(context3, c48205Mvu), c62082rd3, 131);
                return;
            case 10:
                FbpayPin fbpayPin3 = (FbpayPin) obj;
                C46899MVk c46899MVk = (C46899MVk) this.A00;
                NNb nNb2 = (NNb) c46899MVk.A01.get();
                PaymentPinParams paymentPinParams = (PaymentPinParams) this.A01;
                nNb2.A06(PaymentsFlowStep.A1K, paymentPinParams.A09, paymentPinParams.A0A);
                C47792MoL c47792MoL = c46899MVk.A06;
                if (c47792MoL != null) {
                    LTY lty = c47792MoL.A00;
                    lty.A05 = fbpayPin3;
                    LTY.A06(lty);
                    return;
                }
                return;
            case 11:
                C48053Msn c48053Msn = (C48053Msn) this.A00;
                if (!c48053Msn.A01) {
                    ((C4LW) this.A01).onSuccess(obj);
                    return;
                }
                LinkedList linkedList = c48053Msn.A00;
                C4LW c4lw = (C4LW) this.A01;
                C46841MSj c46841MSj = new C46841MSj();
                c46841MSj.A01 = obj;
                c46841MSj.A02 = null;
                c46841MSj.A00 = c4lw;
                linkedList.add(c46841MSj);
                return;
            case 12:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj;
                if (abstractC1519679d9 == null || (obj5 = abstractC1519679d9.A03) == null) {
                    c45781Lk0 = null;
                    oWw = (OWw) this.A01;
                    if (c45781Lk0 == null) {
                        oWw.onFailure(ECF.A1I("Empty result"));
                        return;
                    }
                } else {
                    HT4 ht46 = (HT4) obj5;
                    if (ht46.A0T(Lk1.class, -468708251) != null && AbstractC22353AkE.A0N(ht46, Lk1.class, -468708251).A0W(C45781Lk0.class, -1164932365, 1833294841, -35878956) != null) {
                        c45781Lk0 = (C45781Lk0) AbstractC22353AkE.A0N(ht46, Lk1.class, -468708251).A0W(C45781Lk0.class, -1164932365, 1833294841, -35878956);
                    }
                    oWw = (OWw) this.A01;
                    if (c45781Lk0 == null) {
                    }
                }
                oWw.CXz(AbstractC47360Mgp.A00(c45781Lk0));
                return;
            case 13:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj;
                if (abstractC1519679d10 == null || (obj6 = abstractC1519679d10.A03) == null) {
                    c45781Lk0 = null;
                    oWw = (OWw) this.A01;
                    if (c45781Lk0 == null) {
                        oWw.onFailure(ECF.A1I("Empty result"));
                        return;
                    }
                } else {
                    HT4 ht47 = (HT4) obj6;
                    if (ht47.A0L(1256642012, C45806LkU.class, -1192084375) != null) {
                        AbstractC44811L6q.A10(C18N.A0J(ht47, C45806LkU.class, 1256642012, -1192084375), C45781Lk0.class, -1164932365, -35878956);
                        c45781Lk0 = (C45781Lk0) AbstractC165607oQ.A0H(C18N.A0J(ht47, C45806LkU.class, 1256642012, -1192084375), C45781Lk0.class, -1164932365, -35878956);
                    }
                    oWw = (OWw) this.A01;
                    if (c45781Lk0 == null) {
                    }
                }
                oWw.CXz(AbstractC47360Mgp.A00(c45781Lk0));
                return;
            case 14:
                ((N0N) this.A00).A00 = null;
                InterfaceC50482OUt interfaceC50482OUt = (InterfaceC50482OUt) this.A01;
                if (interfaceC50482OUt != null) {
                    interfaceC50482OUt.COL(null);
                    return;
                }
                return;
            default:
                AbstractC1519679d abstractC1519679d11 = (AbstractC1519679d) obj;
                ((OX7) this.A01).CY4(abstractC1519679d11 != null ? (C45853LlI) abstractC1519679d11.A03 : null);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C0NH c0nhA06;
        String str;
        String str2;
        AskPermissionJSBridgeCall askPermissionJSBridgeCall;
        int iA00;
        String strA03;
        int iA002;
        String strA032;
        int iA003;
        String strA033;
        switch (this.f2738$t) {
            case 0:
            case 1:
                C24750yX.A0G(th, 0);
                ((InterfaceC09350Kg) this.A00).resumeWith(AbstractC22352AkD.A0u(th));
                return;
            case 2:
                JXP.A00((JXP) this.A00, C0RG.A0Y);
                return;
            case 3:
                return;
            case 4:
                AbstractC47182Mdp.A00(((C47925Mqa) this.A00).A01, false);
                c0nhA06 = C273418w.A06(((C57135SgK) this.A01).A02);
                str = "MessengerExtensionPaymentFetcher";
                str2 = "Get payment info GQL query fails";
                break;
            case 5:
                C24750yX.A0G(th, 0);
                ((OWT) this.A00).C4H(th);
                c0nhA06 = C273418w.A06(((MXC) this.A01).A02);
                str = "PlatformPermissionGQLController";
                str2 = "Ask permission mutation GQL query fails";
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C48096Mta c48096Mta = (C48096Mta) this.A00;
                if (GraphServicesExceptionMigrationAdapter.isGraphServicesError(th)) {
                    GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                    if (graphQLErrorFromException != null) {
                        askPermissionJSBridgeCall = c48096Mta.A01;
                        iA00 = graphQLErrorFromException.code;
                        strA03 = graphQLErrorFromException.A03();
                    }
                    c0nhA06 = C273418w.A06(((MXC) this.A01).A02);
                    str = "PlatformPermissionGQLController";
                    str2 = "Get ask permission display info GQL query fails";
                    break;
                } else {
                    askPermissionJSBridgeCall = c48096Mta.A01;
                    iA00 = AbstractC48424N4m.A00(C0RG.A0J);
                    strA03 = null;
                }
                askPermissionJSBridgeCall.A05(iA00, strA03);
                c0nhA06 = C273418w.A06(((MXC) this.A01).A02);
                str = "PlatformPermissionGQLController";
                str2 = "Get ask permission display info GQL query fails";
            case 7:
                C24750yX.A0G(th, 0);
                C47926Mqb c47926Mqb = (C47926Mqb) this.A00;
                GraphQLError graphQLErrorFromException2 = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                GetGrantedPermissionsJSBridgeCall getGrantedPermissionsJSBridgeCall = c47926Mqb.A01;
                if (graphQLErrorFromException2 != null) {
                    iA002 = graphQLErrorFromException2.code;
                    strA032 = graphQLErrorFromException2.A03();
                } else {
                    iA002 = AbstractC48424N4m.A00(C0RG.A0J);
                    strA032 = null;
                }
                getGrantedPermissionsJSBridgeCall.A05(iA002, strA032);
                c0nhA06 = C273418w.A06(((MXC) this.A01).A02);
                str = "PlatformPermissionGQLController";
                str2 = "Get granted permissions GQL query fails";
                break;
            case 8:
                C24750yX.A0G(th, 0);
                C47927Mqc c47927Mqc = (C47927Mqc) this.A00;
                GraphQLError graphQLErrorFromException3 = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                GetContextJSBridgeCall getContextJSBridgeCall = c47927Mqc.A01;
                if (graphQLErrorFromException3 != null) {
                    iA003 = graphQLErrorFromException3.code;
                    strA033 = graphQLErrorFromException3.A03();
                } else {
                    iA003 = AbstractC48424N4m.A00(C0RG.A0J);
                    strA033 = null;
                }
                getContextJSBridgeCall.A05(iA003, strA033);
                c0nhA06 = C273418w.A06(((MSM) this.A01).A02);
                str = "PlatformGetContextGQLController";
                str2 = "Get granted permissions GQL query fails";
                break;
            case 9:
                NOm nOm = (NOm) this.A00;
                NNb nNb = nOm.A06;
                MV9 mv9 = nOm.A07;
                nNb.A08(PaymentsFlowStep.A1K, mv9.A02, mv9.A03, th);
                NEb nEb = nOm.A07.A04;
                ServiceException.A00(th);
                nEb.A00.A08.A00();
                return;
            case 10:
                C46899MVk c46899MVk = (C46899MVk) this.A00;
                NNb nNb2 = (NNb) c46899MVk.A01.get();
                PaymentPinParams paymentPinParams = (PaymentPinParams) this.A01;
                nNb2.A08(PaymentsFlowStep.A1K, paymentPinParams.A09, paymentPinParams.A0A, th);
                C47792MoL c47792MoL = c46899MVk.A06;
                if (c47792MoL != null) {
                    c47792MoL.A00.A02.setVisibility(8);
                    C47792MoL c47792MoL2 = c46899MVk.A06;
                    ServiceException serviceExceptionA00 = ServiceException.A00(th);
                    LTY lty = c47792MoL2.A00;
                    FbUserSession fbUserSession = lty.A03;
                    Preconditions.checkNotNull(fbUserSession);
                    AbstractC48732NOf.A00(lty.A01, fbUserSession, serviceExceptionA00, new C46344Lxa(c47792MoL2, 1));
                    return;
                }
                return;
            case 11:
                C48053Msn c48053Msn = (C48053Msn) this.A00;
                if (!c48053Msn.A01) {
                    ((C4LW) this.A01).onFailure(th);
                    return;
                }
                LinkedList linkedList = c48053Msn.A00;
                C4LW c4lw = (C4LW) this.A01;
                C46841MSj c46841MSj = new C46841MSj();
                c46841MSj.A01 = null;
                c46841MSj.A02 = th;
                c46841MSj.A00 = c4lw;
                linkedList.add(c46841MSj);
                return;
            case 12:
            case 13:
            default:
                ((OWw) this.A01).onFailure(th);
                return;
            case 14:
                N0N n0n = (N0N) this.A00;
                n0n.A00 = null;
                C18N.A0I(n0n.A02).softReport(AbstractC165597oP.A00(378), "Updating recent stickers failed", th);
                return;
            case 15:
                ((OX7) this.A01).C4t();
                return;
        }
        c0nhA06.DBI(str, str2);
    }
}
