package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.ixt.mqtt.helper.IXTTriggerTopicData;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LCU {
    public LCH A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public LCU() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A01 = contextA0H;
        this.A05 = C273318u.A00(49419);
        this.A06 = C273518x.A00(131654);
        this.A04 = AbstractC22354AkF.A0M();
        this.A03 = AbstractC44810L6p.A0I();
        this.A02 = C273318u.A00(131655);
    }

    public void A00(FbUserSession fbUserSession, byte[] bArr) {
        String strA00;
        C24750yX.A0G(fbUserSession, 0);
        if (((C1GO) C272118f.A01(65725)).A0I()) {
            return;
        }
        C18960nH.A0E("QPIXTTriggerMqttHandler", AbstractC93724aA.A00(1474));
        try {
            IXTTriggerTopicData iXTTriggerTopicData = (IXTTriggerTopicData) C37991kY.A00().A0R(IXTTriggerTopicData.class, bArr);
            if (iXTTriggerTopicData == null) {
                strA00 = AbstractC93724aA.A00(830);
            } else {
                String str = iXTTriggerTopicData.mDeeplinkUrl;
                String str2 = iXTTriggerTopicData.mSerializedState;
                C24750yX.A0C(str2);
                String str3 = iXTTriggerTopicData.mTriggerEventType;
                C24750yX.A0C(str3);
                String str4 = iXTTriggerTopicData.mSessionID;
                C24750yX.A0C(str4);
                String str5 = iXTTriggerTopicData.mQuickPromotionId;
                C24750yX.A0C(str5);
                String str6 = iXTTriggerTopicData.mThreadId;
                C24750yX.A0C(str6);
                String str7 = iXTTriggerTopicData.mGroupId;
                C24750yX.A0C(str7);
                String str8 = iXTTriggerTopicData.mCommunityId;
                C24750yX.A0C(str8);
                C24750yX.A0C(iXTTriggerTopicData.mNuxID);
                String str9 = iXTTriggerTopicData.mTrigger;
                C24750yX.A0C(str9);
                Map mapA0D = C05A.A0D(C18N.A17("communityId", str8), C18N.A17("groupId", str7), C18N.A17("threadId", str6));
                if (str9.equals("messenger_cm_event_creation_intent_detected")) {
                    LCH lch = this.A00;
                    if (lch != null && mapA0D.containsKey("threadId") && C24750yX.areEqual(String.valueOf(lch.A01.A02.A04), mapA0D.get("threadId"))) {
                        lch.A00.DFw(AbstractC464322m.A03, C0RG.A05, mapA0D);
                        return;
                    }
                    return;
                }
                if (str5.length() == 0) {
                    strA00 = "quick_promotion_id parameter is empty in mqtt payload";
                } else {
                    C48345Mzi c48345Mzi = (C48345Mzi) C1C7.A02(null, fbUserSession, 131657);
                    if (!c48345Mzi.A02.compareAndSet(false, true)) {
                        C18960nH.A0F("QPIXTTriggerMqttHandler", AbstractC93724aA.A00(562));
                        return;
                    }
                    if (str != null) {
                        AbstractC10200Or.A09(this.A01, AbstractC23600vQ.A00(str));
                        return;
                    }
                    C29931Lm c29931Lm = new C29931Lm(fbUserSession, 131949);
                    InterstitialTrigger interstitialTrigger = new InterstitialTrigger(1022, (String) null);
                    String strA0d = AbstractC44813L6s.A0d(this.A04);
                    String strA03 = ((C30841Pv) C273418w.A0D(this.A03)).A03(C1QL.A0w);
                    NyO nyO = new NyO();
                    nyO.A02 = str3;
                    nyO.A06 = str4;
                    nyO.A01 = str2;
                    nyO.A05 = "bloks";
                    nyO.A03 = str5;
                    nyO.A00 = strA0d;
                    nyO.A04 = strA03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    HXU.A00(this.A01);
                    EnumC46596MHe enumC46596MHe = ((C47719Mn4) C273418w.A0D(this.A06)).A00.A00;
                    if (enumC46596MHe != null) {
                        String strA0i = C18P.A0i();
                        N1k n1kA00 = ((C118995iy) C273418w.A0D(this.A02)).A00(fbUserSession);
                        if (n1kA00 != null) {
                            n1kA00.A01("TRIGGER", strA0i, AbstractC93754aD.A0y(Property.SYMBOL_Z_ORDER_SOURCE, "qp_ixt_trigger_mqtt_handler", C18N.A17("trigger_id", C23Z.A0A(1022))), null, Long.parseLong(enumC46596MHe.nuxId));
                        }
                        Object obj = c29931Lm.get();
                        NyW nyW = new NyW(fbUserSession, interstitialTrigger, this, c48345Mzi, enumC46596MHe, strA0i);
                        C43081up c43081upA10 = AbstractC93754aD.A10();
                        AbstractC42681u7.A02(null, null, new C55248Rdy(enumC46596MHe, interstitialTrigger, c43081upA10, nyO, obj, nyW, strA0i, (InterfaceC09350Kg) null, 2), c43081upA10, 3);
                        return;
                    }
                    strA00 = "Current app Messenger on Android has no QP Server Driven Prompt (IXT) support";
                }
            }
            C18960nH.A0E("QPIXTTriggerMqttHandler", strA00);
        } catch (IOException e) {
            C18960nH.A0H("QPIXTTriggerMqttHandler", AbstractC93724aA.A00(663), e);
        }
    }
}
