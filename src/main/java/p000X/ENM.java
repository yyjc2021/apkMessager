package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ENM implements HON {
    public static final HashSet A0B = C18N.A0y(AbstractC16250gj.A1E("t_rtc", "t_rtc_multi"));
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;

    public ENM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 131306);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65548);
        this.A03 = C273518x.A00(82986);
        this.A08 = C273518x.A00(67805);
        this.A02 = C273518x.A00(131140);
        this.A05 = C273318u.A00(67575);
        this.A06 = C273518x.A00(67574);
        this.A01 = C273318u.A00(100713);
        this.A04 = AbstractC93764aE.A0F();
        this.A0A = C273518x.A00(68228);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02bc A[Catch: all -> 0x0380, TryCatch #0 {all -> 0x0380, blocks: (B:178:0x01f7, B:181:0x0207, B:183:0x020d, B:186:0x021b, B:187:0x022c, B:200:0x0291, B:202:0x0297, B:203:0x02bc, B:205:0x02c6, B:207:0x02c9, B:211:0x02d1, B:213:0x02d7, B:214:0x02da, B:220:0x02ef, B:221:0x0303, B:215:0x02e0, B:217:0x02e6, B:222:0x030c, B:223:0x0310, B:224:0x0311), top: B:236:0x01f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e0 A[Catch: all -> 0x0380, TryCatch #0 {all -> 0x0380, blocks: (B:178:0x01f7, B:181:0x0207, B:183:0x020d, B:186:0x021b, B:187:0x022c, B:200:0x0291, B:202:0x0297, B:203:0x02bc, B:205:0x02c6, B:207:0x02c9, B:211:0x02d1, B:213:0x02d7, B:214:0x02da, B:220:0x02ef, B:221:0x0303, B:215:0x02e0, B:217:0x02e6, B:222:0x030c, B:223:0x0310, B:224:0x0311), top: B:236:0x01f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e6 A[Catch: all -> 0x0380, TryCatch #0 {all -> 0x0380, blocks: (B:178:0x01f7, B:181:0x0207, B:183:0x020d, B:186:0x021b, B:187:0x022c, B:200:0x0291, B:202:0x0297, B:203:0x02bc, B:205:0x02c6, B:207:0x02c9, B:211:0x02d1, B:213:0x02d7, B:214:0x02da, B:220:0x02ef, B:221:0x0303, B:215:0x02e0, B:217:0x02e6, B:222:0x030c, B:223:0x0310, B:224:0x0311), top: B:236:0x01f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ef A[Catch: all -> 0x0380, TryCatch #0 {all -> 0x0380, blocks: (B:178:0x01f7, B:181:0x0207, B:183:0x020d, B:186:0x021b, B:187:0x022c, B:200:0x0291, B:202:0x0297, B:203:0x02bc, B:205:0x02c6, B:207:0x02c9, B:211:0x02d1, B:213:0x02d7, B:214:0x02da, B:220:0x02ef, B:221:0x0303, B:215:0x02e0, B:217:0x02e6, B:222:0x030c, B:223:0x0310, B:224:0x0311), top: B:236:0x01f7 }] */
    @Override // p000X.HON
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHs(C186418px c186418px, PushProperty pushProperty) {
        String strA0q;
        String str;
        C5v7 c5v7;
        long jLongValue;
        Integer num;
        int i;
        boolean z;
        ENL enl;
        AbstractC38141kx abstractC38141kxA00;
        int length;
        C273418w.A0G(this.A02);
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
        Long lValueOf = abstractC38141kx.A0d("flow_id") ? Long.valueOf(AbstractC93754aD.A08(abstractC38141kx, "flow_id")) : null;
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G == null) {
            AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) C273418w.A0D(this.A08);
            AbstractC22375Akb.A01(abstractC22375Akb, new C22410AlA("Ignoring for empty params.", abstractC22375Akb, 14));
            if (lValueOf == null) {
                return;
            }
            c5v7 = (C5v7) C273418w.A0D(this.A05);
            jLongValue = lValueOf.longValue();
            num = C0RG.A0E;
        } else {
            FbUserSession fbUserSession = this.A00;
            String str2 = ((FbUserSessionImpl) fbUserSession).A00;
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A04);
            String strA0J = C0FA.A0J(abstractC38141kx.A0G("target_uid"), null);
            c0m4A0I.get();
            AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
            if (abstractC38141kxA0G2 != null) {
                c0m4A0I.get();
                strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G2, "tvid", null);
            } else {
                strA0q = null;
            }
            if (strA0J != null) {
                if (!str2.equals(strA0J)) {
                    C273418w.A0G(this.A01);
                    str = ((C18P.A1O() && strA0J.equals(C1CL.A01(fbUserSession).mUserId)) || (str2.equals(strA0q) && C18N.A1X((C4A5) C273418w.A0D(((C469524r) C273418w.A0D(this.A0A)).A02), 72340112692351252L))) ? "target_uid_null" : "logged_in_user_mismatch";
                }
                NotificationType notificationType = NotificationType.A6O;
                String str3 = pushProperty.A0D;
                if (notificationType.A00(str3)) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    if (mobileConfigUnsafeContext.Ac4(36321121088259398L) && mobileConfigUnsafeContext.Ac4(36321121086031155L)) {
                        AbstractC29061Hl.A06(fbUserSession, 132604);
                    } else if (mobileConfigUnsafeContext.Ac4(2342164130298283302L) && mobileConfigUnsafeContext.Ac4(36321121085048107L)) {
                        ((C1XT) C273418w.A0D(this.A09)).A08();
                    }
                    ((C125785w0) C273418w.A0D(this.A06)).A01(EnumC78313kS.A0h, null, lValueOf, null, null);
                    LCi lCi = (LCi) C273418w.A0D(this.A07);
                    byte[] bArrA02 = (byte[]) c186418px.A00;
                    EnumC110885Ia enumC110885Ia = pushProperty.A04;
                    long j = pushProperty.A01;
                    int iA1Y = AbstractC22357AkI.A1Y(enumC110885Ia);
                    C02M.A05("RtcSignalingLauncherImpl.onC2dmLikePushFromPeer", 1390007907);
                    try {
                        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "trace_info", null);
                        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0G, "topic", null);
                        if (strA0q3 == null || strA0q3.length() == 0) {
                            LCi.A01(lCi, C0RG.A15, lValueOf);
                            C78343kV.A03.A06("RtcSignalingLauncherImpl", "Missing topic type for gcm webrtc push message", new Object[iA1Y]);
                            ((ENL) C273418w.A0D(lCi.A0B)).A01(strA0q2, "push_missing_topic");
                            i = -964080760;
                        } else {
                            String strA0t = AbstractC93754aD.A0t(strA0q3);
                            if (!strA0t.equals("T_RTC_MULTI")) {
                                throw AnonymousClass001.A0L(strA0t);
                            }
                            if (lValueOf != null) {
                                ((C5v7) C273418w.A0D(lCi.A07)).A04(lValueOf.longValue(), "onC2dmLikePushFromPeerMW");
                            }
                            long appId = ((C177008Qq) C273418w.A0D(lCi.A0D)).getAppId();
                            String deviceId = ((C177008Qq) C273418w.A0D(lCi.A0D)).getDeviceId();
                            long userId = ((C177008Qq) C273418w.A0D(lCi.A0D)).getUserId();
                            long jA03 = C0FA.A03(abstractC38141kxA0G.A0G("app_id"), 0L);
                            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0G, "device_id", null);
                            long jA032 = C0FA.A03(abstractC38141kxA0G.A0G("id"), 0L);
                            if (C18N.A1X(C1CO.A08(), 2342166380859642046L) || userId == 0) {
                                z = true;
                                if (jA03 != 0 || strA0q4 == null || (z && jA03 == appId && strA0q4.equals(deviceId))) {
                                    enl = (ENL) C273418w.A0D(lCi.A0B);
                                    if (bArrA02 != null || (length = bArrA02.length) == 0) {
                                        abstractC38141kxA00 = enl.A00(abstractC38141kxA0G, lValueOf, strA0q2);
                                        if (abstractC38141kxA00 != null) {
                                            bArrA02 = enl.A02(abstractC38141kxA00, strA0q2);
                                            if (bArrA02 == null) {
                                                C273418w.A0G(lCi.A08);
                                                LCi.A00(lCi, C125785w0.A00(enumC110885Ia), lValueOf, bArrA02, j);
                                                i = -1414794886;
                                            }
                                        }
                                        LCi.A01(lCi, C0RG.A02, lValueOf);
                                        i = -1325416043;
                                    } else {
                                        byte[] bArr = ENL.A04;
                                        int length2 = bArr.length;
                                        if (length >= length2) {
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 >= length2) {
                                                    bArrA02 = AbstractC12580aL.A01(bArrA02, length2, length - length2);
                                                    break;
                                                } else if (bArrA02[i2] != bArr[i2]) {
                                                    break;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        }
                                        if (bArrA02 != null) {
                                            if (bArrA02 == null) {
                                                LCi.A01(lCi, C0RG.A02, lValueOf);
                                                i = -1325416043;
                                            }
                                        }
                                    }
                                } else {
                                    LCi.A01(lCi, C0RG.A04, lValueOf);
                                    C78343kV.A03.A08("RtcSignalingLauncherImpl", "GCM payload received for incorrect (app id, device id, user id) triple. Expected (%d, %s, %d) but received (%d, %s, %d)", Long.valueOf(appId), deviceId, Long.valueOf(userId), Long.valueOf(jA03), strA0q4, Long.valueOf(jA032));
                                    i = 363650986;
                                }
                            } else {
                                z = false;
                                if (jA032 == userId) {
                                }
                                if (jA03 != 0) {
                                    enl = (ENL) C273418w.A0D(lCi.A0B);
                                    if (bArrA02 != null) {
                                        abstractC38141kxA00 = enl.A00(abstractC38141kxA0G, lValueOf, strA0q2);
                                        if (abstractC38141kxA00 != null) {
                                        }
                                        LCi.A01(lCi, C0RG.A02, lValueOf);
                                        i = -1325416043;
                                    }
                                }
                            }
                        }
                        C02M.A00(i);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC93744aC.A0K(this.A03).A08), "rtc_debug");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("event_type", "voip_delivered");
                            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, enumC110885Ia.toString());
                            c62112rgA0A.A7f("notif_type", str3);
                            c62112rgA0A.A7f("push_id", pushProperty.A0C);
                            c62112rgA0A.Beo();
                        }
                        AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) C273418w.A0D(this.A08);
                        AbstractC22375Akb.A01(abstractC22375Akb2, new C22392Aks(abstractC22375Akb2, 46));
                        return;
                    } catch (Throwable th) {
                        C02M.A00(-1108442812);
                        throw th;
                    }
                }
                ((C125785w0) C273418w.A0D(this.A06)).A01(EnumC78313kS.A1c, null, lValueOf, null, C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("reason", "non_rtc_payload")}));
                ((AbstractC22375Akb) C273418w.A0D(this.A08)).A03("non_rtc_payload");
                if (lValueOf == null) {
                    return;
                }
                c5v7 = (C5v7) C273418w.A0D(this.A05);
                jLongValue = lValueOf.longValue();
                num = C0RG.A0D;
            }
            if (lValueOf != null) {
                long jLongValue2 = lValueOf.longValue();
                AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("params");
                if (abstractC38141kxA0G3 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0G3, "topic", null);
                if (strA0q5 != null && A0B.contains(strA0q5)) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("error_reason", str);
                    ((C5v7) C273418w.A0D(this.A05)).A0B(C0RG.A0N, mapA0w, jLongValue2);
                }
            }
            ((C125785w0) C273418w.A0D(this.A06)).A01(EnumC78313kS.A0l, null, lValueOf, null, C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("reason", str)}));
            ((AbstractC22375Akb) C273418w.A0D(this.A08)).A03(str);
            if (lValueOf == null) {
                return;
            }
            c5v7 = (C5v7) C273418w.A0D(this.A05);
            jLongValue = lValueOf.longValue();
            num = C0RG.A0F;
        }
        c5v7.A09(num, jLongValue);
    }
}
