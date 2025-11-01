package com.facebook.p104rp.platform.metaai.rsys;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRsysDelegate;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MetaAiVoiceStateProxyImpl;
import com.facebook.rsys.call.datamessage.gen.DataMessage;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC07270Ab;
import p000X.AbstractC12100Xa;
import p000X.AbstractC12320Yq;
import p000X.AbstractC12330Yr;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC186988qx;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22363AkO;
import p000X.AbstractC23750vr;
import p000X.AbstractC26055CPy;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC44809L6o;
import p000X.AbstractC63382tr;
import p000X.AbstractC75223cg;
import p000X.AbstractC79973nY;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass189;
import p000X.BRT;
import p000X.C05A;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C185608o7;
import p000X.C18O;
import p000X.C194979Hm;
import p000X.C21806Aah;
import p000X.C22689App;
import p000X.C23900BQd;
import p000X.C24750yX;
import p000X.C25814CEa;
import p000X.C25818CEe;
import p000X.C26171CVt;
import p000X.C27191CqM;
import p000X.C27600CyN;
import p000X.C29001Dkr;
import p000X.C29056DmN;
import p000X.C37991kY;
import p000X.C42451tj;
import p000X.C43081up;
import p000X.C55248Rdy;
import p000X.C78333kU;
import p000X.C8QV;
import p000X.CEW;
import p000X.CEX;
import p000X.CEY;
import p000X.CEZ;
import p000X.CUs;
import p000X.E27;
import p000X.IFC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC186928qq;
import p000X.InterfaceC880948m;
import p000X.Rfp;
import p000X.RunnableC59719TwF;
import p000X.TFD;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAiRsysSdk {
    public InterfaceC880948m A00;
    public final MessengerMetaAiRsysDelegate A01;
    public final BatteryStatsReader A02;
    public final C185608o7 A03;
    public final String A04;
    public final Set A05;
    public final InterfaceC09530Lf A06;
    public final Function1 A07;
    public final Function1 A08;
    public final Function1 A09;
    public volatile MetaAiRsysSdkRealTimeSession A0A;

    public /* synthetic */ MetaAiRsysSdk(MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate, BatteryStatsReader batteryStatsReader, String str, InterfaceC09530Lf interfaceC09530Lf) {
        E27 e27 = E27.A00;
        C21806Aah c21806Aah = C21806Aah.A00;
        Rfp rfp = Rfp.A00;
        C185608o7 c185608o7 = new C185608o7();
        C24750yX.A0J(interfaceC09530Lf, messengerMetaAiRsysDelegate);
        AbstractC93764aE.A14(e27, c21806Aah, rfp);
        this.A04 = str;
        this.A06 = interfaceC09530Lf;
        this.A01 = messengerMetaAiRsysDelegate;
        this.A02 = batteryStatsReader;
        this.A07 = e27;
        this.A09 = c21806Aah;
        this.A08 = rfp;
        this.A03 = c185608o7;
        this.A05 = AbstractC165607oQ.A1B();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0068, code lost:
    
        if (r6.A00.A00 == false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized CEX A00(C23900BQd c23900BQd) {
        State stateA00;
        C24750yX.A0G(c23900BQd, 0);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = this.A0A;
        if (metaAiRsysSdkRealTimeSession != null && c23900BQd.A05 == null && C24750yX.areEqual(metaAiRsysSdkRealTimeSession.A01(), String.valueOf(c23900BQd.A00))) {
            C27600CyN c27600CyN = metaAiRsysSdkRealTimeSession.A04;
            InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
            if (interfaceC186928qq == null) {
                C78333kU.A00.A04("MetaAiRsysSdkCall", "IsEndingEndedOrIdle called before call object is available. Returning cached value", null);
            } else if (!interfaceC186928qq.BYC()) {
                Set setA07 = AbstractC23750vr.A07(3, 4, 0);
                AbstractC186988qx abstractC186988qxAZP = interfaceC186928qq.AZP();
                if (AbstractC12100Xa.A15(setA07, (abstractC186988qxAZP == null || (stateA00 = C8QV.A00(abstractC186988qxAZP)) == null) ? null : Integer.valueOf(stateA00.callState))) {
                }
                C78333kU.A00.A04("MetaAiRsysSdk", "MetaAI session already active", null);
                CEX cex = new CEX();
                cex.A00 = metaAiRsysSdkRealTimeSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cex;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0102 A[Catch: all -> 0x0456, TryCatch #1 {all -> 0x0456, blocks: (B:266:0x01e9, B:267:0x01ec, B:269:0x01f2, B:271:0x020a, B:272:0x0213, B:274:0x0217, B:275:0x021c, B:277:0x0220, B:278:0x0225, B:280:0x0229, B:281:0x022e, B:283:0x0232, B:284:0x023b, B:286:0x023f, B:287:0x0244, B:289:0x0248, B:290:0x024d, B:292:0x0251, B:293:0x0256, B:295:0x025a, B:296:0x025f, B:298:0x0263, B:299:0x0270, B:301:0x0274, B:302:0x027d, B:304:0x0281, B:305:0x0286, B:308:0x028c, B:311:0x029d, B:313:0x02a6, B:316:0x02b6, B:317:0x02ba, B:319:0x02cc, B:320:0x02d5, B:322:0x0303, B:324:0x0317, B:326:0x03eb, B:327:0x0406, B:329:0x0410, B:331:0x0413, B:332:0x0414, B:335:0x041e, B:338:0x044d, B:339:0x044e, B:211:0x00ec, B:212:0x00ef, B:216:0x0102, B:217:0x0106, B:219:0x0115, B:221:0x0123, B:226:0x012d, B:227:0x0131, B:229:0x0135, B:231:0x0139, B:233:0x014f, B:234:0x0159, B:235:0x015c, B:248:0x018e, B:250:0x0192, B:251:0x01a6, B:253:0x01ac, B:255:0x01be, B:258:0x01c6, B:260:0x01d6, B:263:0x01e4, B:214:0x00f5, B:195:0x006c, B:197:0x0087, B:198:0x008d, B:200:0x0098, B:202:0x00a4, B:205:0x00bd, B:207:0x00c8, B:208:0x00cc, B:330:0x0411), top: B:349:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0106 A[Catch: all -> 0x0456, PHI: r5 r6 r7 r8 r12
      0x0106: PHI (r5v4 com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk) = 
      (r5v0 com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk)
      (r5v0 com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk)
      (r5v5 com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk)
     binds: [B:199:0x0096, B:204:0x00bb, B:215:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:199:0x0096, B:204:0x00bb, B:215:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r7v3 X.CUs) = (r7v0 X.CUs), (r7v0 X.CUs), (r7v4 X.CUs) binds: [B:199:0x0096, B:204:0x00bb, B:215:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r8v3 X.BQd) = (r8v0 X.BQd), (r8v0 X.BQd), (r8v4 X.BQd) binds: [B:199:0x0096, B:204:0x00bb, B:215:0x0100] A[DONT_GENERATE, DONT_INLINE]
      0x0106: PHI (r12v3 X.TFD) = (r12v0 X.TFD), (r12v0 X.TFD), (r12v4 X.TFD) binds: [B:199:0x0096, B:204:0x00bb, B:215:0x0100] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0456, blocks: (B:266:0x01e9, B:267:0x01ec, B:269:0x01f2, B:271:0x020a, B:272:0x0213, B:274:0x0217, B:275:0x021c, B:277:0x0220, B:278:0x0225, B:280:0x0229, B:281:0x022e, B:283:0x0232, B:284:0x023b, B:286:0x023f, B:287:0x0244, B:289:0x0248, B:290:0x024d, B:292:0x0251, B:293:0x0256, B:295:0x025a, B:296:0x025f, B:298:0x0263, B:299:0x0270, B:301:0x0274, B:302:0x027d, B:304:0x0281, B:305:0x0286, B:308:0x028c, B:311:0x029d, B:313:0x02a6, B:316:0x02b6, B:317:0x02ba, B:319:0x02cc, B:320:0x02d5, B:322:0x0303, B:324:0x0317, B:326:0x03eb, B:327:0x0406, B:329:0x0410, B:331:0x0413, B:332:0x0414, B:335:0x041e, B:338:0x044d, B:339:0x044e, B:211:0x00ec, B:212:0x00ef, B:216:0x0102, B:217:0x0106, B:219:0x0115, B:221:0x0123, B:226:0x012d, B:227:0x0131, B:229:0x0135, B:231:0x0139, B:233:0x014f, B:234:0x0159, B:235:0x015c, B:248:0x018e, B:250:0x0192, B:251:0x01a6, B:253:0x01ac, B:255:0x01be, B:258:0x01c6, B:260:0x01d6, B:263:0x01e4, B:214:0x00f5, B:195:0x006c, B:197:0x0087, B:198:0x008d, B:200:0x0098, B:202:0x00a4, B:205:0x00bd, B:207:0x00c8, B:208:0x00cc, B:330:0x0411), top: B:349:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01e4 A[Catch: all -> 0x0456, TryCatch #1 {all -> 0x0456, blocks: (B:266:0x01e9, B:267:0x01ec, B:269:0x01f2, B:271:0x020a, B:272:0x0213, B:274:0x0217, B:275:0x021c, B:277:0x0220, B:278:0x0225, B:280:0x0229, B:281:0x022e, B:283:0x0232, B:284:0x023b, B:286:0x023f, B:287:0x0244, B:289:0x0248, B:290:0x024d, B:292:0x0251, B:293:0x0256, B:295:0x025a, B:296:0x025f, B:298:0x0263, B:299:0x0270, B:301:0x0274, B:302:0x027d, B:304:0x0281, B:305:0x0286, B:308:0x028c, B:311:0x029d, B:313:0x02a6, B:316:0x02b6, B:317:0x02ba, B:319:0x02cc, B:320:0x02d5, B:322:0x0303, B:324:0x0317, B:326:0x03eb, B:327:0x0406, B:329:0x0410, B:331:0x0413, B:332:0x0414, B:335:0x041e, B:338:0x044d, B:339:0x044e, B:211:0x00ec, B:212:0x00ef, B:216:0x0102, B:217:0x0106, B:219:0x0115, B:221:0x0123, B:226:0x012d, B:227:0x0131, B:229:0x0135, B:231:0x0139, B:233:0x014f, B:234:0x0159, B:235:0x015c, B:248:0x018e, B:250:0x0192, B:251:0x01a6, B:253:0x01ac, B:255:0x01be, B:258:0x01c6, B:260:0x01d6, B:263:0x01e4, B:214:0x00f5, B:195:0x006c, B:197:0x0087, B:198:0x008d, B:200:0x0098, B:202:0x00a4, B:205:0x00bd, B:207:0x00c8, B:208:0x00cc, B:330:0x0411), top: B:349:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x01e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01f2 A[Catch: all -> 0x0456, TryCatch #1 {all -> 0x0456, blocks: (B:266:0x01e9, B:267:0x01ec, B:269:0x01f2, B:271:0x020a, B:272:0x0213, B:274:0x0217, B:275:0x021c, B:277:0x0220, B:278:0x0225, B:280:0x0229, B:281:0x022e, B:283:0x0232, B:284:0x023b, B:286:0x023f, B:287:0x0244, B:289:0x0248, B:290:0x024d, B:292:0x0251, B:293:0x0256, B:295:0x025a, B:296:0x025f, B:298:0x0263, B:299:0x0270, B:301:0x0274, B:302:0x027d, B:304:0x0281, B:305:0x0286, B:308:0x028c, B:311:0x029d, B:313:0x02a6, B:316:0x02b6, B:317:0x02ba, B:319:0x02cc, B:320:0x02d5, B:322:0x0303, B:324:0x0317, B:326:0x03eb, B:327:0x0406, B:329:0x0410, B:331:0x0413, B:332:0x0414, B:335:0x041e, B:338:0x044d, B:339:0x044e, B:211:0x00ec, B:212:0x00ef, B:216:0x0102, B:217:0x0106, B:219:0x0115, B:221:0x0123, B:226:0x012d, B:227:0x0131, B:229:0x0135, B:231:0x0139, B:233:0x014f, B:234:0x0159, B:235:0x015c, B:248:0x018e, B:250:0x0192, B:251:0x01a6, B:253:0x01ac, B:255:0x01be, B:258:0x01c6, B:260:0x01d6, B:263:0x01e4, B:214:0x00f5, B:195:0x006c, B:197:0x0087, B:198:0x008d, B:200:0x0098, B:202:0x00a4, B:205:0x00bd, B:207:0x00c8, B:208:0x00cc, B:330:0x0411), top: B:349:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03eb A[Catch: all -> 0x0456, TryCatch #1 {all -> 0x0456, blocks: (B:266:0x01e9, B:267:0x01ec, B:269:0x01f2, B:271:0x020a, B:272:0x0213, B:274:0x0217, B:275:0x021c, B:277:0x0220, B:278:0x0225, B:280:0x0229, B:281:0x022e, B:283:0x0232, B:284:0x023b, B:286:0x023f, B:287:0x0244, B:289:0x0248, B:290:0x024d, B:292:0x0251, B:293:0x0256, B:295:0x025a, B:296:0x025f, B:298:0x0263, B:299:0x0270, B:301:0x0274, B:302:0x027d, B:304:0x0281, B:305:0x0286, B:308:0x028c, B:311:0x029d, B:313:0x02a6, B:316:0x02b6, B:317:0x02ba, B:319:0x02cc, B:320:0x02d5, B:322:0x0303, B:324:0x0317, B:326:0x03eb, B:327:0x0406, B:329:0x0410, B:331:0x0413, B:332:0x0414, B:335:0x041e, B:338:0x044d, B:339:0x044e, B:211:0x00ec, B:212:0x00ef, B:216:0x0102, B:217:0x0106, B:219:0x0115, B:221:0x0123, B:226:0x012d, B:227:0x0131, B:229:0x0135, B:231:0x0139, B:233:0x014f, B:234:0x0159, B:235:0x015c, B:248:0x018e, B:250:0x0192, B:251:0x01a6, B:253:0x01ac, B:255:0x01be, B:258:0x01c6, B:260:0x01d6, B:263:0x01e4, B:214:0x00f5, B:195:0x006c, B:197:0x0087, B:198:0x008d, B:200:0x0098, B:202:0x00a4, B:205:0x00bd, B:207:0x00c8, B:208:0x00cc, B:330:0x0411), top: B:349:0x0027, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0411 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(TFD tfd, C23900BQd c23900BQd, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        String str;
        CUs cUs;
        boolean zA1U;
        Object objA00;
        Boolean bool;
        String str2;
        NetworkInfo activeNetworkInfo;
        AbstractC26055CPy abstractC26055CPy;
        BRT brt;
        C23900BQd c23900BQd2 = c23900BQd;
        TFD tfd2 = tfd;
        MetaAiRsysSdk metaAiRsysSdk = this;
        if (C29001Dkr.A00(5, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(metaAiRsysSdk, interfaceC09350Kg, 5);
            }
        }
        Object objA002 = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA002);
                AbstractC12320Yq.A01("MetaAiRsysSdk.startSession");
                str = c23900BQd2.A09;
                cUs = c23900BQd2.A02;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Starting call with localCallId ");
                sbA0k.append(str);
                sbA0k.append(" and useCase ");
                BRT brt2 = c23900BQd2.A03;
                C78333kU.A01("MetaAiRsysSdk", AnonymousClass001.A0b(brt2 != null ? AbstractC22352AkD.A0k(brt2.A00) : null, sbA0k));
                if (cUs instanceof CEW) {
                    boolean zA1O = AnonymousClass001.A1O(c23900BQd2.A01.checkSelfPermission("android.permission.RECORD_AUDIO"));
                    Map mapA0x = C18O.A0x(AbstractC22352AkD.A0k(11), Boolean.valueOf(zA1O));
                    C24750yX.A0G(str, 0);
                    ConnectFunnel.CProxy.annotateMultipleTyped(str, null, mapA0x, null);
                    if (zA1O) {
                        Context context = c23900BQd2.A01;
                        boolean z = true;
                        if (context.checkSelfPermission(AnonymousClass000.A00(111)) == 0 && ((activeNetworkInfo = ((ConnectivityManager) metaAiRsysSdk.A07.invoke(context)).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected())) {
                            z = false;
                        }
                        if (z) {
                            BRT brt3 = c23900BQd2.A03;
                            if (brt3 != null && (str2 = brt3.A05) != null) {
                                LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b(AbstractC22352AkD.A0k(40), str2));
                                C24750yX.A0G(str, 0);
                                ConnectFunnel.CProxy.annotateMultipleTyped(str, linkedHashMapA07, null, null);
                            }
                            if (brt3 != null) {
                                int i3 = brt3.A00;
                                Integer numA0k = AbstractC22352AkD.A0k(45);
                                String str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                switch (i3) {
                                    case 1:
                                        str3 = "META_AI";
                                        break;
                                    case 2:
                                        str3 = "UGC";
                                        break;
                                    case 3:
                                        str3 = "BIZ_AGENT";
                                        break;
                                    case 4:
                                        str3 = "FLASH_STREAMING";
                                        break;
                                    case 5:
                                        str3 = "UGC_IMMERSIVE";
                                        break;
                                    case 6:
                                        str3 = "LLAMA_API";
                                        break;
                                    case 7:
                                        str3 = "SMART_GLASSES_AI_PHONE_CALL";
                                        break;
                                    case 8:
                                        str3 = "SMART_GLASSES_CHAT_SESSION";
                                        break;
                                    case 9:
                                        str3 = "SMART_GLASSES_LIVE_AI";
                                        break;
                                    case 12:
                                        str3 = "UGC_ACTIVITY_ONE_TO_ONE";
                                        break;
                                    case 13:
                                        str3 = "UGC_ACTIVITY_GROUP";
                                        break;
                                }
                                LinkedHashMap linkedHashMapA072 = C05A.A07(AbstractC93754aD.A1b(numA0k, str3));
                                C24750yX.A0G(str, 0);
                                ConnectFunnel.CProxy.annotateMultipleTyped(str, linkedHashMapA072, null, null);
                            }
                            if (brt3 != null && (bool = brt3.A02) != null) {
                                LinkedHashMap linkedHashMapA073 = C05A.A07(AbstractC93754aD.A1b(AbstractC22352AkD.A0k(44), bool));
                                C24750yX.A0G(str, 0);
                                ConnectFunnel.CProxy.annotateMultipleTyped(str, null, linkedHashMapA073, null);
                            }
                            AbstractC26055CPy abstractC26055CPyA00 = metaAiRsysSdk.A00(c23900BQd2);
                            abstractC26055CPy = abstractC26055CPyA00;
                            if (abstractC26055CPyA00 == null) {
                                c29001Dkr.A01 = metaAiRsysSdk;
                                c29001Dkr.A02 = c23900BQd2;
                                c29001Dkr.A03 = tfd2;
                                c29001Dkr.A04 = str;
                                c29001Dkr.A05 = cUs;
                                c29001Dkr.A06 = null;
                                c29001Dkr.A00 = 2;
                                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = metaAiRsysSdk.A0A;
                                if (metaAiRsysSdkRealTimeSession == null || (AnonymousClass001.A1T(c23900BQd2.A05) && C24750yX.areEqual(metaAiRsysSdkRealTimeSession.A01(), String.valueOf(c23900BQd2.A00)))) {
                                    objA00 = C0Es.A00;
                                    if (objA00 == c0ay) {
                                        return c0ay;
                                    }
                                    brt = c23900BQd2.A03;
                                    ArrayList arrayList = null;
                                    if (brt != null) {
                                    }
                                    C24750yX.A0G(str, 1);
                                    MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl = new MetaAiVoiceStateProxyImpl();
                                    C0VW c0vwA00 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl.A02 = c0vwA00;
                                    metaAiVoiceStateProxyImpl.A05 = AbstractC22352AkD.A0z(c0vwA00);
                                    C0VW c0vwA002 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl.A01 = c0vwA002;
                                    metaAiVoiceStateProxyImpl.A04 = AbstractC22352AkD.A0z(c0vwA002);
                                    metaAiVoiceStateProxyImpl.A03 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl.A00 = AbstractC79973nY.A01(null, str, false);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    BatteryStatsReader batteryStatsReader = metaAiRsysSdk.A02;
                                    C27600CyN c27600CyN = new C27600CyN();
                                    c27600CyN.A04 = str;
                                    c27600CyN.A01 = batteryStatsReader;
                                    c27600CyN.A00 = new C27191CqM();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    BRT brt4 = c23900BQd2.A03;
                                    C185608o7 c185608o7 = metaAiRsysSdk.A03;
                                    InterfaceC09530Lf interfaceC09530Lf = metaAiRsysSdk.A06;
                                    String str4 = c23900BQd2.A0A;
                                    CUs cUs2 = c23900BQd2.A02;
                                    C24750yX.A0G(c185608o7, 4);
                                    C24750yX.A0G(str4, 9);
                                    C24750yX.A0G(cUs2, 10);
                                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = new MetaAiRsysSdkRealTimeSession();
                                    metaAiRsysSdkRealTimeSession2.A04 = c27600CyN;
                                    metaAiRsysSdkRealTimeSession2.A09 = str;
                                    metaAiRsysSdkRealTimeSession2.A08 = c185608o7;
                                    metaAiRsysSdkRealTimeSession2.A00 = tfd2;
                                    metaAiRsysSdkRealTimeSession2.A05 = metaAiVoiceStateProxyImpl;
                                    metaAiRsysSdkRealTimeSession2.A0J = interfaceC09530Lf;
                                    metaAiRsysSdkRealTimeSession2.A02 = brt4;
                                    metaAiRsysSdkRealTimeSession2.A0A = str4;
                                    metaAiRsysSdkRealTimeSession2.A01 = cUs2;
                                    C43081up c43081upA02 = AbstractC42831uN.A02(new C42451tj(null).plus(interfaceC09530Lf));
                                    metaAiRsysSdkRealTimeSession2.A0K = c43081upA02;
                                    C26171CVt c26171CVt = new C26171CVt();
                                    c26171CVt.A02 = c27600CyN;
                                    c26171CVt.A03 = AbstractC79973nY.A01(null, c27600CyN.A04, false);
                                    c26171CVt.A05 = AbstractC42831uN.A02(interfaceC09530Lf);
                                    C0VW c0vwA10 = AbstractC22352AkD.A10(new IFC(0, 0, 7));
                                    c26171CVt.A08 = c0vwA10;
                                    c26171CVt.A07 = new AnonymousClass189(new C29056DmN(c26171CVt, null, 12), new AnonymousClass189((Function2) new C22689App(c26171CVt, null, 25), (InterfaceC17500kW) c0vwA10, 1), 0);
                                    c26171CVt.A01 = 16L;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    metaAiRsysSdkRealTimeSession2.A03 = c26171CVt;
                                    Integer num = C0RG.A00;
                                    metaAiRsysSdkRealTimeSession2.A0G = AbstractC22363AkO.A0t(num, metaAiRsysSdkRealTimeSession2, 21);
                                    metaAiRsysSdkRealTimeSession2.A0H = AbstractC22363AkO.A0t(num, metaAiRsysSdkRealTimeSession2, 22);
                                    metaAiRsysSdkRealTimeSession2.A0B = new AtomicInteger(1);
                                    metaAiRsysSdkRealTimeSession2.A0C = AbstractC22363AkO.A0t(C0RG.A0C, metaAiRsysSdkRealTimeSession2, 17);
                                    metaAiRsysSdkRealTimeSession2.A0E = AbstractC22363AkO.A0t(num, metaAiRsysSdkRealTimeSession2, 19);
                                    metaAiRsysSdkRealTimeSession2.A0D = AbstractC22363AkO.A0t(num, metaAiRsysSdkRealTimeSession2, 18);
                                    metaAiRsysSdkRealTimeSession2.A0F = AbstractC22363AkO.A0t(num, metaAiRsysSdkRealTimeSession2, 20);
                                    metaAiRsysSdkRealTimeSession2.A0I = new C06E(10);
                                    if (tfd2 != null) {
                                    }
                                    C22689App.A01(metaAiRsysSdkRealTimeSession2, c43081upA02, 31);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    synchronized (metaAiRsysSdk) {
                                    }
                                } else {
                                    C78333kU.A01("MetaAiRsysSdk", "Ending existing session to start new session with different bot");
                                    objA00 = metaAiRsysSdkRealTimeSession.A00(null, c29001Dkr);
                                    if (objA00 == c0ay) {
                                    }
                                    if (objA00 == c0ay) {
                                    }
                                    brt = c23900BQd2.A03;
                                    ArrayList arrayList2 = null;
                                    if (brt != null) {
                                    }
                                    C24750yX.A0G(str, 1);
                                    MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl2 = new MetaAiVoiceStateProxyImpl();
                                    C0VW c0vwA003 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl2.A02 = c0vwA003;
                                    metaAiVoiceStateProxyImpl2.A05 = AbstractC22352AkD.A0z(c0vwA003);
                                    C0VW c0vwA0022 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl2.A01 = c0vwA0022;
                                    metaAiVoiceStateProxyImpl2.A04 = AbstractC22352AkD.A0z(c0vwA0022);
                                    metaAiVoiceStateProxyImpl2.A03 = AbstractC07270Ab.A00(null);
                                    metaAiVoiceStateProxyImpl2.A00 = AbstractC79973nY.A01(null, str, false);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    BatteryStatsReader batteryStatsReader2 = metaAiRsysSdk.A02;
                                    C27600CyN c27600CyN2 = new C27600CyN();
                                    c27600CyN2.A04 = str;
                                    c27600CyN2.A01 = batteryStatsReader2;
                                    c27600CyN2.A00 = new C27191CqM();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    BRT brt42 = c23900BQd2.A03;
                                    C185608o7 c185608o72 = metaAiRsysSdk.A03;
                                    InterfaceC09530Lf interfaceC09530Lf2 = metaAiRsysSdk.A06;
                                    String str42 = c23900BQd2.A0A;
                                    CUs cUs22 = c23900BQd2.A02;
                                    C24750yX.A0G(c185608o72, 4);
                                    C24750yX.A0G(str42, 9);
                                    C24750yX.A0G(cUs22, 10);
                                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession22 = new MetaAiRsysSdkRealTimeSession();
                                    metaAiRsysSdkRealTimeSession22.A04 = c27600CyN2;
                                    metaAiRsysSdkRealTimeSession22.A09 = str;
                                    metaAiRsysSdkRealTimeSession22.A08 = c185608o72;
                                    metaAiRsysSdkRealTimeSession22.A00 = tfd2;
                                    metaAiRsysSdkRealTimeSession22.A05 = metaAiVoiceStateProxyImpl2;
                                    metaAiRsysSdkRealTimeSession22.A0J = interfaceC09530Lf2;
                                    metaAiRsysSdkRealTimeSession22.A02 = brt42;
                                    metaAiRsysSdkRealTimeSession22.A0A = str42;
                                    metaAiRsysSdkRealTimeSession22.A01 = cUs22;
                                    C43081up c43081upA022 = AbstractC42831uN.A02(new C42451tj(null).plus(interfaceC09530Lf2));
                                    metaAiRsysSdkRealTimeSession22.A0K = c43081upA022;
                                    C26171CVt c26171CVt2 = new C26171CVt();
                                    c26171CVt2.A02 = c27600CyN2;
                                    c26171CVt2.A03 = AbstractC79973nY.A01(null, c27600CyN2.A04, false);
                                    c26171CVt2.A05 = AbstractC42831uN.A02(interfaceC09530Lf2);
                                    C0VW c0vwA102 = AbstractC22352AkD.A10(new IFC(0, 0, 7));
                                    c26171CVt2.A08 = c0vwA102;
                                    c26171CVt2.A07 = new AnonymousClass189(new C29056DmN(c26171CVt2, null, 12), new AnonymousClass189((Function2) new C22689App(c26171CVt2, null, 25), (InterfaceC17500kW) c0vwA102, 1), 0);
                                    c26171CVt2.A01 = 16L;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    metaAiRsysSdkRealTimeSession22.A03 = c26171CVt2;
                                    Integer num2 = C0RG.A00;
                                    metaAiRsysSdkRealTimeSession22.A0G = AbstractC22363AkO.A0t(num2, metaAiRsysSdkRealTimeSession22, 21);
                                    metaAiRsysSdkRealTimeSession22.A0H = AbstractC22363AkO.A0t(num2, metaAiRsysSdkRealTimeSession22, 22);
                                    metaAiRsysSdkRealTimeSession22.A0B = new AtomicInteger(1);
                                    metaAiRsysSdkRealTimeSession22.A0C = AbstractC22363AkO.A0t(C0RG.A0C, metaAiRsysSdkRealTimeSession22, 17);
                                    metaAiRsysSdkRealTimeSession22.A0E = AbstractC22363AkO.A0t(num2, metaAiRsysSdkRealTimeSession22, 19);
                                    metaAiRsysSdkRealTimeSession22.A0D = AbstractC22363AkO.A0t(num2, metaAiRsysSdkRealTimeSession22, 18);
                                    metaAiRsysSdkRealTimeSession22.A0F = AbstractC22363AkO.A0t(num2, metaAiRsysSdkRealTimeSession22, 20);
                                    metaAiRsysSdkRealTimeSession22.A0I = new C06E(10);
                                    if (tfd2 != null) {
                                    }
                                    C22689App.A01(metaAiRsysSdkRealTimeSession22, c43081upA022, 31);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    synchronized (metaAiRsysSdk) {
                                    }
                                }
                            }
                        } else {
                            abstractC26055CPy = C25814CEa.A00;
                        }
                    } else if (AbstractC165627oS.A1a(((CEW) cUs).A00)) {
                        abstractC26055CPy = CEZ.A00;
                    } else {
                        try {
                            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                            AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                            C22689App c22689App = new C22689App(cUs, null, 30);
                            c29001Dkr.A01 = metaAiRsysSdk;
                            c29001Dkr.A02 = c23900BQd2;
                            c29001Dkr.A03 = tfd2;
                            c29001Dkr.A04 = null;
                            c29001Dkr.A05 = str;
                            c29001Dkr.A06 = cUs;
                            c29001Dkr.A00 = 1;
                            objA002 = AbstractC42681u7.A00(c29001Dkr, abstractC75223cg, c22689App);
                            if (objA002 == c0ay) {
                                return c0ay;
                            }
                        } catch (CancellationException unused) {
                            metaAiRsysSdk = metaAiRsysSdk;
                            C24750yX.A0G(str, 0);
                            ConnectFunnel.CProxy.fail(str, "start_session_failure", "coroutine_job_cancelled_during_permission_request");
                            zA1U = false;
                            if (!zA1U) {
                            }
                            return abstractC26055CPy;
                        }
                    }
                }
                return abstractC26055CPy;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                cUs = (CUs) c29001Dkr.A05;
                str = (String) c29001Dkr.A04;
                tfd2 = (TFD) c29001Dkr.A03;
                c23900BQd2 = (C23900BQd) c29001Dkr.A02;
                metaAiRsysSdk = (MetaAiRsysSdk) c29001Dkr.A01;
                C0AX.A01(objA002);
                brt = c23900BQd2.A03;
                ArrayList arrayList22 = null;
                if (brt != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C37991kY c37991kYA00 = C37991kY.A00();
                    LinkedHashMap linkedHashMapA074 = C05A.A07(AbstractC93754aD.A1b("entry_point", brt.A0B));
                    String str5 = brt.A0C;
                    if (str5 != null) {
                        linkedHashMapA074.put("entry_point_raw_value", String.valueOf(str5));
                    }
                    String str6 = brt.A06;
                    if (str6 != null) {
                        linkedHashMapA074.put("meta_ai_ephemeral_thread_id", str6);
                    }
                    String str7 = brt.A0D;
                    if (str7 != null) {
                        linkedHashMapA074.put("thread_session_id", str7);
                    }
                    String str8 = brt.A0A;
                    if (str8 != null) {
                        linkedHashMapA074.put("prompt_session_id", str8);
                    }
                    String str9 = brt.A03;
                    if (str9 != null) {
                        linkedHashMapA074.put(AnonymousClass000.A00(43), str9);
                    }
                    String str10 = brt.A09;
                    if (str10 != null) {
                        linkedHashMapA074.put("proactive_voice_prompt", str10);
                    }
                    String str11 = brt.A04;
                    if (str11 != null) {
                        linkedHashMapA074.put("convo_starter_prompt", str11);
                    }
                    String str12 = brt.A05;
                    if (str12 != null) {
                        linkedHashMapA074.put("convo_starter_prompt_id", str12);
                    }
                    String str13 = brt.A08;
                    if (str13 != null) {
                        linkedHashMapA074.put("model_overrides", str13);
                    }
                    Boolean bool2 = brt.A02;
                    if (bool2 != null) {
                        linkedHashMapA074.put("is_auto_start", String.valueOf(bool2.booleanValue()));
                    }
                    String str14 = brt.A07;
                    if (str14 != null) {
                        linkedHashMapA074.put(AbstractC44809L6o.A00(123), str14);
                    }
                    String str15 = brt.A0E;
                    if (str15 != null) {
                        linkedHashMapA074.put("voice_id", str15);
                    }
                    linkedHashMapA074.put("is_experimental_mode", brt.A0F ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                    linkedHashMapA074.put("psi_query_enabled", metaAiRsysSdk.A01.A00().A01 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                    int i4 = brt.A00;
                    if (i4 != 0) {
                        linkedHashMapA074.put("use_case", String.valueOf(i4));
                    }
                    try {
                        arrayListA0t.add(new DataMessage(AnonymousClass001.A0t(), "meta_ai_session_metadata", c37991kYA00.A0Z(linkedHashMapA074)));
                        arrayList22 = arrayListA0t;
                    } catch (Exception e) {
                        C78333kU.A00.A05("MetaAiRsysSdk", "Failed to serialize metadata", e);
                    }
                }
                C24750yX.A0G(str, 1);
                MetaAiVoiceStateProxyImpl metaAiVoiceStateProxyImpl22 = new MetaAiVoiceStateProxyImpl();
                C0VW c0vwA0032 = AbstractC07270Ab.A00(null);
                metaAiVoiceStateProxyImpl22.A02 = c0vwA0032;
                metaAiVoiceStateProxyImpl22.A05 = AbstractC22352AkD.A0z(c0vwA0032);
                C0VW c0vwA00222 = AbstractC07270Ab.A00(null);
                metaAiVoiceStateProxyImpl22.A01 = c0vwA00222;
                metaAiVoiceStateProxyImpl22.A04 = AbstractC22352AkD.A0z(c0vwA00222);
                metaAiVoiceStateProxyImpl22.A03 = AbstractC07270Ab.A00(null);
                metaAiVoiceStateProxyImpl22.A00 = AbstractC79973nY.A01(null, str, false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                BatteryStatsReader batteryStatsReader22 = metaAiRsysSdk.A02;
                C27600CyN c27600CyN22 = new C27600CyN();
                c27600CyN22.A04 = str;
                c27600CyN22.A01 = batteryStatsReader22;
                c27600CyN22.A00 = new C27191CqM();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                BRT brt422 = c23900BQd2.A03;
                C185608o7 c185608o722 = metaAiRsysSdk.A03;
                InterfaceC09530Lf interfaceC09530Lf22 = metaAiRsysSdk.A06;
                String str422 = c23900BQd2.A0A;
                CUs cUs222 = c23900BQd2.A02;
                C24750yX.A0G(c185608o722, 4);
                C24750yX.A0G(str422, 9);
                C24750yX.A0G(cUs222, 10);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession222 = new MetaAiRsysSdkRealTimeSession();
                metaAiRsysSdkRealTimeSession222.A04 = c27600CyN22;
                metaAiRsysSdkRealTimeSession222.A09 = str;
                metaAiRsysSdkRealTimeSession222.A08 = c185608o722;
                metaAiRsysSdkRealTimeSession222.A00 = tfd2;
                metaAiRsysSdkRealTimeSession222.A05 = metaAiVoiceStateProxyImpl22;
                metaAiRsysSdkRealTimeSession222.A0J = interfaceC09530Lf22;
                metaAiRsysSdkRealTimeSession222.A02 = brt422;
                metaAiRsysSdkRealTimeSession222.A0A = str422;
                metaAiRsysSdkRealTimeSession222.A01 = cUs222;
                C43081up c43081upA0222 = AbstractC42831uN.A02(new C42451tj(null).plus(interfaceC09530Lf22));
                metaAiRsysSdkRealTimeSession222.A0K = c43081upA0222;
                C26171CVt c26171CVt22 = new C26171CVt();
                c26171CVt22.A02 = c27600CyN22;
                c26171CVt22.A03 = AbstractC79973nY.A01(null, c27600CyN22.A04, false);
                c26171CVt22.A05 = AbstractC42831uN.A02(interfaceC09530Lf22);
                C0VW c0vwA1022 = AbstractC22352AkD.A10(new IFC(0, 0, 7));
                c26171CVt22.A08 = c0vwA1022;
                c26171CVt22.A07 = new AnonymousClass189(new C29056DmN(c26171CVt22, null, 12), new AnonymousClass189((Function2) new C22689App(c26171CVt22, null, 25), (InterfaceC17500kW) c0vwA1022, 1), 0);
                c26171CVt22.A01 = 16L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                metaAiRsysSdkRealTimeSession222.A03 = c26171CVt22;
                Integer num22 = C0RG.A00;
                metaAiRsysSdkRealTimeSession222.A0G = AbstractC22363AkO.A0t(num22, metaAiRsysSdkRealTimeSession222, 21);
                metaAiRsysSdkRealTimeSession222.A0H = AbstractC22363AkO.A0t(num22, metaAiRsysSdkRealTimeSession222, 22);
                metaAiRsysSdkRealTimeSession222.A0B = new AtomicInteger(1);
                metaAiRsysSdkRealTimeSession222.A0C = AbstractC22363AkO.A0t(C0RG.A0C, metaAiRsysSdkRealTimeSession222, 17);
                metaAiRsysSdkRealTimeSession222.A0E = AbstractC22363AkO.A0t(num22, metaAiRsysSdkRealTimeSession222, 19);
                metaAiRsysSdkRealTimeSession222.A0D = AbstractC22363AkO.A0t(num22, metaAiRsysSdkRealTimeSession222, 18);
                metaAiRsysSdkRealTimeSession222.A0F = AbstractC22363AkO.A0t(num22, metaAiRsysSdkRealTimeSession222, 20);
                metaAiRsysSdkRealTimeSession222.A0I = new C06E(10);
                if (tfd2 != null) {
                    String str16 = metaAiRsysSdkRealTimeSession222.A09;
                    C194979Hm c194979Hm = new C194979Hm(true, false, 7);
                    C25818CEe c25818CEe = new C25818CEe(metaAiRsysSdkRealTimeSession222);
                    C24750yX.A0G(str16, 0);
                    tfd2.A05.execute(new RunnableC59719TwF(c194979Hm, tfd2, c25818CEe, str16));
                }
                C22689App.A01(metaAiRsysSdkRealTimeSession222, c43081upA0222, 31);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (metaAiRsysSdk) {
                    metaAiRsysSdk.A0A = metaAiRsysSdkRealTimeSession222;
                }
                ConnectFunnel.CProxy.annotateMultipleTyped(str, C18O.A0x(AbstractC22352AkD.A0k(41), tfd2 == null ? ConstantsKt.CAMERA_ID_FRONT : ConstantsKt.CAMERA_ID_BACK), null, null);
                AbstractC42681u7.A02(null, interfaceC09530Lf22, new C55248Rdy(tfd2, cUs, c23900BQd2, metaAiRsysSdk, metaAiRsysSdkRealTimeSession222, metaAiVoiceStateProxyImpl22, str, arrayList22, (InterfaceC09350Kg) null), c23900BQd2.A0D, 2);
                CEY cey = new CEY();
                cey.A00 = metaAiRsysSdkRealTimeSession222;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC26055CPy = cey;
                return abstractC26055CPy;
            }
            cUs = (CUs) c29001Dkr.A06;
            str = (String) c29001Dkr.A05;
            tfd2 = (TFD) c29001Dkr.A03;
            c23900BQd2 = (C23900BQd) c29001Dkr.A02;
            metaAiRsysSdk = (MetaAiRsysSdk) c29001Dkr.A01;
            try {
                C0AX.A01(objA002);
            } catch (CancellationException unused2) {
                C24750yX.A0G(str, 0);
                ConnectFunnel.CProxy.fail(str, "start_session_failure", "coroutine_job_cancelled_during_permission_request");
                zA1U = false;
                if (!zA1U) {
                }
                return abstractC26055CPy;
            }
            zA1U = AnonymousClass001.A1U(objA002);
            if (!zA1U) {
                abstractC26055CPy = CEZ.A00;
            }
            return abstractC26055CPy;
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
