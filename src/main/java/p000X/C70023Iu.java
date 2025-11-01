package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.3Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70023Iu {
    public final void A00(Context context, FbUserSession fbUserSession, C45631zX c45631zX, C42281tR c42281tR, C45611zV c45611zV, C42301tT c42301tT, Integer num, String str) {
        String str2;
        String str3;
        boolean z;
        G9P g9pA01;
        StringBuilder sbA0k;
        String str4;
        ListenableFuture listenableFutureA00;
        String str5;
        String str6;
        boolean z2;
        G9P g9pA012;
        StringBuilder sbA0k2;
        String str7;
        ListenableFuture listenableFutureA002;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, context, c45611zV, num, c42281tR);
        C24750yX.A0G(str, 7);
        String str8 = null;
        Intent intentA08 = null;
        String str9 = null;
        if (C18N.A1X(C1CO.A03(), 72341229383588507L)) {
            if (C18N.A1X(C1CO.A03(), 72342947371492643L)) {
                boolean z3 = C18N.A1X(C1CO.A03(), 72342947371033889L);
                str5 = C33651cP.A0o;
                str9 = str5;
                str8 = "com.facebook.katana.activity.FbMainTabActivity";
                Bundle bundleA0G = C18N.A0G();
                i = z3 ? 335544320 : 0;
                intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                bundleA0G.putLong("target_tab_id", 1603421209951282L);
                str6 = "https://m.facebook.com/notifications";
                z2 = true;
            } else {
                str5 = C33651cP.A0o;
                str6 = "https://m.facebook.com/notifications";
                z2 = false;
            }
            Uri uriA04 = C0C4.A04(str5);
            C24750yX.A0C(uriA04);
            Uri uriA042 = C0C4.A04(str6);
            Intent intent = new Intent("android.intent.action.VIEW", uriA04);
            C7Zk.A01(intent, str);
            String strA00 = C7Zk.A00(intent);
            C45651zZ c45651zZA00 = C45611zV.A00(c45611zV);
            Integer num2 = C0RG.A0j;
            C45651zZ.A02(c45651zZA00, num, num2, strA00, "from_deeplink_launcher", c45651zZA00.A02);
            long jA00 = C62162rm.A00(C45611zV.A01(c45611zV), c45611zV, num, AbstractC10760Rg.A0Z("Start launchSameKeyActivity. deepLinkLauncherSource: ", AbstractC34255GEz.A01(num)));
            String str10 = ((FbUserSessionImpl) fbUserSession).A00;
            C45611zV.A00(c45611zV).A09(num2);
            C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), context.getPackageManager());
            boolean z4 = !c08060DlA00.isEmpty();
            boolean zA1P = AnonymousClass001.A1P(c08060DlA00.size(), 1);
            C45611zV.A07(context, intent);
            C34226GDj c34226GDjA00 = ((C34162G9z) C273418w.A0D(c45611zV.A02)).A00(str10);
            String strA0k = C18O.A0k(C1CO.A08(), 36875803226866297L);
            if (c34226GDjA00.A00.asBoolean(false)) {
                C62162rm.A06(c45611zV, num, jA00);
            }
            C8VQ c8vq = C8VP.A00;
            C18Q.A0M(intent, c45611zV, c8vq, strA0k);
            String strA002 = AbstractC34255GEz.A00(num);
            intent.putExtra("deepLink_launcher_source", strA002);
            boolean z5 = c34226GDjA00.A05;
            String strA03 = C62162rm.A03(C62172rn.A00(c45611zV, jA00, z5, z4), c45611zV, num, z5, z4);
            C4A5 c4a5A03 = C1CO.A03();
            Intent intent2 = C18N.A1X(((C32652FTm) C1C7.A01(null, null, fbUserSession, 101209)).A00, 72342504988549966L) ? intent : null;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
            if (mobileConfigUnsafeContext.Ac4(72342947371492643L) && z2 && c45611zV.A0H()) {
                if (z5) {
                    try {
                        Uri uriA043 = C0C4.A04(str9);
                        C24750yX.A0C(uriA043);
                        intentA08.setData(uriA043);
                        if (c8vq.A00()) {
                            intentA08.putExtra("ap_plus_id", strA0k);
                            C45611zV.A01(c45611zV).A00("DeepLinkLauncher", AbstractC10760Rg.A0Z("launchFB4aExplicitly isViewProfileEnabled: apPlusId: ", strA0k));
                        }
                        intentA08.putExtra("deepLink_launcher_source", strA002);
                        intentA08.setComponent(new ComponentName(strA03, str8));
                        intentA08.setFlags(i);
                        G9P g9pA013 = C62162rm.A01(c45611zV, num);
                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                        sbA0k3.append("Launching explicit intent, launchSameKeyActivity: openApp: ");
                        sbA0k3.append(strA03);
                        sbA0k3.append(", deepLinkIntent:");
                        sbA0k3.append(intentA08);
                        sbA0k3.append(", intentUri: ");
                        g9pA013.A00("DeepLinkLauncher", AnonymousClass001.A0e(intentA08.getDataString(), sbA0k3));
                        C45651zZ.A01(context, intentA08, c45611zV, num);
                    } catch (Exception e) {
                        G9P g9pA014 = C45611zV.A01(c45611zV);
                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                        sbA0k4.append("Launching explicit intent failed, launchSameKeyActivity: intentUri: ");
                        sbA0k4.append(intentA08);
                        g9pA014.A00("DeepLinkLauncher", AnonymousClass001.A0Z(e, " exception : ", sbA0k4));
                    }
                    listenableFutureA002 = C45651zZ.A00(c45611zV, jA00);
                }
                listenableFutureA002 = C45611zV.A04(fbUserSession, new C35179Glt(context, intent, uriA04, uriA042, fbUserSession, c45611zV, num, str10, jA00, zA1P), c45611zV);
            } else {
                if (z5) {
                    if (z4 && mobileConfigUnsafeContext.Ac4(72340434814309379L)) {
                        if (!mobileConfigUnsafeContext.Ac4(72340434814374916L)) {
                            g9pA012 = C62162rm.A01(c45611zV, num);
                            sbA0k2 = AnonymousClass001.A0k();
                            str7 = "launchSameKeyActivity. deepLinkIntent:";
                        } else if (c45611zV.A0H()) {
                            C45611zV.A00(c45611zV).A09(num2);
                            intent.setPackage(strA03);
                            g9pA012 = C62162rm.A01(c45611zV, num);
                            sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("launchSameKeyActivity: openApp: ");
                            sbA0k2.append(strA03);
                            str7 = ", deepLinkIntent:";
                        }
                        sbA0k2.append(str7);
                        sbA0k2.append(intent2);
                        sbA0k2.append(", intentUri: ");
                        g9pA012.A00("DeepLinkLauncher", AnonymousClass001.A0e(intent2 != null ? intent2.getDataString() : null, sbA0k2));
                        C45651zZ.A01(context, intent, c45611zV, num);
                        listenableFutureA002 = C45651zZ.A00(c45611zV, jA00);
                    }
                }
                listenableFutureA002 = C45611zV.A04(fbUserSession, new C35179Glt(context, intent, uriA04, uriA042, fbUserSession, c45611zV, num, str10, jA00, zA1P), c45611zV);
            }
            C1E6.A0D(new C3VF(1, jA00, fbUserSession, c45611zV, num), listenableFutureA002);
            return;
        }
        if (c42301tT != null && c45631zX != null) {
            C42271tO c42271tO = ((C4C0) c42301tT).A00;
            C273418w.A0G(c45631zX.A03);
            if (C18N.A1X(C1CO.A03(), 72341229383916189L) && c42271tO.A00 != 0) {
                long jA002 = C273418w.A00(c45631zX.A00);
                C48c c48cA0A = C273418w.A0A(c45631zX.A02);
                c48cA0A.CkB(C45631zX.A04, jA002);
                c48cA0A.commit();
            }
        }
        if (C18N.A1X(C1CO.A03(), 72342947371492643L)) {
            boolean z6 = C18N.A1X(C1CO.A03(), 72342947371033889L);
            str2 = C33651cP.A0F;
            str9 = str2;
            str8 = "com.facebook.katana.activity.FbMainTabActivity";
            Bundle bundleA0G2 = C18N.A0G();
            i = z6 ? 335544320 : 0;
            intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
            bundleA0G2.putLong("target_tab_id", 4748854339L);
            str3 = "https://m.facebook.com/";
            z = true;
        } else {
            str2 = C33651cP.A0F;
            str3 = "https://m.facebook.com/";
            z = false;
        }
        Uri uriA044 = C0C4.A04(str2);
        C24750yX.A0C(uriA044);
        Uri uriA045 = C0C4.A04(str3);
        Intent intent3 = new Intent("android.intent.action.VIEW", uriA044);
        C7Zk.A01(intent3, str);
        String strA003 = C7Zk.A00(intent3);
        C45651zZ c45651zZA002 = C45611zV.A00(c45611zV);
        Integer num3 = C0RG.A0j;
        C45651zZ.A02(c45651zZA002, num, num3, strA003, "from_deeplink_launcher", c45651zZA002.A02);
        long jA003 = C62162rm.A00(C45611zV.A01(c45611zV), c45611zV, num, AbstractC10760Rg.A0Z("Start launchSameKeyActivity. deepLinkLauncherSource: ", AbstractC34255GEz.A01(num)));
        String str11 = ((FbUserSessionImpl) fbUserSession).A00;
        C45611zV.A00(c45611zV).A09(num3);
        C08060Dl c08060DlA002 = GI2.A00(intent3, context.getApplicationInfo(), context.getPackageManager());
        boolean z7 = !c08060DlA002.isEmpty();
        boolean zA1P2 = AnonymousClass001.A1P(c08060DlA002.size(), 1);
        C45611zV.A07(context, intent3);
        C34226GDj c34226GDjA002 = ((C34162G9z) C273418w.A0D(c45611zV.A02)).A00(str11);
        String strA0k2 = C18O.A0k(C1CO.A08(), 36875803226866297L);
        if (c34226GDjA002.A00.asBoolean(false)) {
            C62162rm.A06(c45611zV, num, jA003);
        }
        C8VQ c8vq2 = C8VP.A00;
        C18Q.A0M(intent3, c45611zV, c8vq2, strA0k2);
        String strA004 = AbstractC34255GEz.A00(num);
        intent3.putExtra("deepLink_launcher_source", strA004);
        boolean z8 = c34226GDjA002.A05;
        String strA032 = C62162rm.A03(C62172rn.A00(c45611zV, jA003, z8, z7), c45611zV, num, z8, z7);
        C4A5 c4a5A032 = C1CO.A03();
        Intent intent4 = C18N.A1X(((C32652FTm) C1C7.A01(null, null, fbUserSession, 101209)).A00, 72342504988549966L) ? intent3 : null;
        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A032;
        if (mobileConfigUnsafeContext2.Ac4(72342947371492643L) && z && c45611zV.A0H()) {
            if (z8) {
                try {
                    Uri uriA046 = C0C4.A04(str9);
                    C24750yX.A0C(uriA046);
                    intentA08.setData(uriA046);
                    if (c8vq2.A00()) {
                        intentA08.putExtra("ap_plus_id", strA0k2);
                        C45611zV.A01(c45611zV).A00("DeepLinkLauncher", AbstractC10760Rg.A0Z("launchFB4aExplicitly isViewProfileEnabled: apPlusId: ", strA0k2));
                    }
                    intentA08.putExtra("deepLink_launcher_source", strA004);
                    intentA08.setComponent(new ComponentName(strA032, str8));
                    intentA08.setFlags(i);
                    G9P g9pA015 = C62162rm.A01(c45611zV, num);
                    StringBuilder sbA0k5 = AnonymousClass001.A0k();
                    sbA0k5.append("Launching explicit intent, launchSameKeyActivity: openApp: ");
                    sbA0k5.append(strA032);
                    sbA0k5.append(", deepLinkIntent:");
                    sbA0k5.append(intentA08);
                    sbA0k5.append(", intentUri: ");
                    g9pA015.A00("DeepLinkLauncher", AnonymousClass001.A0e(intentA08.getDataString(), sbA0k5));
                    C45651zZ.A01(context, intentA08, c45611zV, num);
                } catch (Exception e2) {
                    G9P g9pA016 = C45611zV.A01(c45611zV);
                    StringBuilder sbA0k6 = AnonymousClass001.A0k();
                    sbA0k6.append("Launching explicit intent failed, launchSameKeyActivity: intentUri: ");
                    sbA0k6.append(intentA08);
                    g9pA016.A00("DeepLinkLauncher", AnonymousClass001.A0Z(e2, " exception : ", sbA0k6));
                }
                listenableFutureA00 = C45651zZ.A00(c45611zV, jA003);
            }
            listenableFutureA00 = C45611zV.A04(fbUserSession, new C35179Glt(context, intent3, uriA044, uriA045, fbUserSession, c45611zV, num, str11, jA003, zA1P2), c45611zV);
        } else {
            if (z8) {
                if (z7 && mobileConfigUnsafeContext2.Ac4(72340434814309379L)) {
                    if (!mobileConfigUnsafeContext2.Ac4(72340434814374916L)) {
                        g9pA01 = C62162rm.A01(c45611zV, num);
                        sbA0k = AnonymousClass001.A0k();
                        str4 = "launchSameKeyActivity. deepLinkIntent:";
                    } else if (c45611zV.A0H()) {
                        C45611zV.A00(c45611zV).A09(num3);
                        intent3.setPackage(strA032);
                        g9pA01 = C62162rm.A01(c45611zV, num);
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("launchSameKeyActivity: openApp: ");
                        sbA0k.append(strA032);
                        str4 = ", deepLinkIntent:";
                    }
                    sbA0k.append(str4);
                    sbA0k.append(intent4);
                    sbA0k.append(", intentUri: ");
                    g9pA01.A00("DeepLinkLauncher", AnonymousClass001.A0e(intent4 != null ? intent4.getDataString() : null, sbA0k));
                    C45651zZ.A01(context, intent3, c45611zV, num);
                    listenableFutureA00 = C45651zZ.A00(c45611zV, jA003);
                }
            }
            listenableFutureA00 = C45611zV.A04(fbUserSession, new C35179Glt(context, intent3, uriA044, uriA045, fbUserSession, c45611zV, num, str11, jA003, zA1P2), c45611zV);
        }
        C1E6.A0D(new C3VF(1, jA003, fbUserSession, c45611zV, num), listenableFutureA00);
    }
}
