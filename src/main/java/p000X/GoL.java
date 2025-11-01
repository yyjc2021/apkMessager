package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class GoL implements InterfaceC44449Kwr {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MessagingNotification A02;
    public final /* synthetic */ MissedCallNotification A03;
    public final /* synthetic */ GBZ A04;
    public final /* synthetic */ Long A05;

    public GoL(FbUserSession fbUserSession, MessagingNotification messagingNotification, MissedCallNotification missedCallNotification, GBZ gbz, Long l, int i) {
        this.A04 = gbz;
        this.A01 = fbUserSession;
        this.A03 = missedCallNotification;
        this.A05 = l;
        this.A00 = i;
        this.A02 = messagingNotification;
    }

    private final void A00(Bitmap bitmap) throws IOException, NumberFormatException {
        PendingIntent pendingIntentA0B;
        int i;
        int i2;
        String str;
        GBZ gbz = this.A04;
        C876846i c876846i = (C876846i) C273418w.A0D(gbz.A06);
        FbUserSession fbUserSession = this.A01;
        MissedCallNotification missedCallNotification = this.A03;
        ThreadKey threadKey = missedCallNotification.A02;
        ThreadSummary threadSummaryA06 = c876846i.A06(fbUserSession, threadKey);
        if (threadKey != null) {
            String strA0g = missedCallNotification.A07;
            if (strA0g == null || missedCallNotification.A04 != C0RG.A00) {
                strA0g = C18O.A0g(threadKey);
            }
            PendingIntent pendingIntentA0C = null;
            if (threadSummaryA06 == null && !threadKey.A15() && ((str = missedCallNotification.A0B) == null || C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, str) || !C18N.A1X(C273418w.A09(gbz.A0B), 2342159564746927330L))) {
                pendingIntentA0B = null;
            } else {
                C34092G4k c34092G4k = (C34092G4k) C273418w.A0D(gbz.A08);
                long jLongValue = this.A05.longValue();
                Intent intentA01 = C122035or.A01(c34092G4k.A03, threadKey);
                intentA01.setFlags(67108864);
                intentA01.putExtra("from_notification", true);
                intentA01.putExtra("CONTACT_ID", jLongValue);
                intentA01.putExtra("trigger", "voip_notification");
                if (AnonymousClass001.A1U(C273318u.A05(c34092G4k.A00, 69053)) && !((GEC) C273418w.A0D(c34092G4k.A02)).A05(fbUserSession, threadKey)) {
                    intentA01.putExtra("prefer_chat_if_possible", true);
                }
                pendingIntentA0B = ((C126775xz) C273418w.A0D(c34092G4k.A04)).A0B(intentA01, missedCallNotification, strA0g, 10010);
            }
            PendingIntent pendingIntent = pendingIntentA0B;
            String str2 = missedCallNotification.A0D;
            String str3 = missedCallNotification.A0C;
            Integer num = missedCallNotification.A04;
            Integer num2 = C0RG.A01;
            if (num == num2) {
                C34092G4k c34092G4k2 = (C34092G4k) C273418w.A0D(gbz.A08);
                ArrayList arrayList = missedCallNotification.A0E;
                String strA00 = missedCallNotification.A05;
                if (strA00 == null) {
                    strA00 = AbstractC22351AkC.A00(651);
                }
                Intent intentA00 = ((C4UQ) C273418w.A0D(c34092G4k2.A01)).A00(threadKey, ((C876846i) C273418w.A0D(c34092G4k2.A05)).A06(fbUserSession, threadKey), strA00, null, arrayList, false);
                intentA00.setPackage(c34092G4k2.A00.getPackageName());
                intentA00.addCategory("android.intent.category.DEFAULT");
                pendingIntentA0C = ((C126775xz) C273418w.A0D(c34092G4k2.A04)).A0C(intentA00, missedCallNotification, strA0g, "MESSENGER_AUDIO_CALL", null, 10010);
            }
            if (num == num2) {
                pendingIntentA0B = pendingIntentA0C;
            }
            C100474md c100474md = (C100474md) C273418w.A0D(gbz.A04);
            Context context = gbz.A00;
            C5V0 c5v0A02 = c100474md.A02(context, fbUserSession, missedCallNotification, 10010);
            c5v0A02.A0K(str2);
            c5v0A02.A0J(str3);
            c5v0A02.A08(C01892.voip_titlebar_button_icon_missed_white);
            ((C1518078k) c5v0A02).A02 = this.A00;
            c5v0A02.A0A(pendingIntentA0B);
            ((C1518078k) c5v0A02).A03 = 2;
            c5v0A02.A09(missedCallNotification.A00);
            c5v0A02.A0g = true;
            ((C1518078k) c5v0A02).A01 = context.getColor(C01872._name_removed__res_0x7f180302);
            c5v0A02.A0M(true);
            if (bitmap != null) {
                c5v0A02.A0D(bitmap);
            }
            if (missedCallNotification.A0F && ((C02S) C273418w.A0D(gbz.A01)).A02 == C02P.A0Q && pendingIntent != null) {
                c5v0A02.A0C(pendingIntent, context.getString(2132032127), C01892.fb_ic_app_messenger_outline_24);
                if (num != num2 || pendingIntentA0C == null) {
                    Integer num3 = missedCallNotification.A04;
                    if (num3 != num2 && num3 != C0RG.A0C) {
                        Long l = this.A05;
                        long jLongValue2 = l.longValue();
                        if (jLongValue2 > 0) {
                            C34092G4k c34092G4k3 = (C34092G4k) C273418w.A0D(gbz.A08);
                            String str4 = missedCallNotification.A05;
                            if (str4 == null) {
                                str4 = "missed_call";
                            }
                            C273418w.A0G(c34092G4k3.A01);
                            Intent intentA0C = AbstractC93734aB.A0C();
                            intentA0C.setData(AbstractC93734aB.A0F(StringFormatUtil.formatStrLocaleSafe("fb-messenger-secure://rtccall/audio/%s", String.valueOf(jLongValue2))));
                            intentA0C.putExtra("THREAD_KEY", threadKey);
                            intentA0C.putExtra("rtc_call_trigger", str4);
                            intentA0C.putExtra(AbstractC76793hO.A00(346), true);
                            intentA0C.setPackage(c34092G4k3.A00.getPackageName());
                            intentA0C.addCategory("android.intent.category.DEFAULT");
                            intentA0C.putExtra("NOTIFICATION_MODEL", missedCallNotification);
                            pendingIntentA0C = ((C126775xz) C273418w.A0D(c34092G4k3.A04)).A0C(intentA0C, missedCallNotification, strA0g, "MESSENGER_AUDIO_CALL", null, 10010);
                            i = C01892.voip_titlebar_button_icon;
                            i2 = 2132035436;
                        } else {
                            C78353kW c78353kW = C78343kV.A03;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Invalid caller ID: ");
                            sbA0k.append(l);
                            c78353kW.A05("MissedCallNotificationHandler", AnonymousClass001.A0e(", not adding call back action", sbA0k), C18N.A1Z());
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("invalid_peer_id", l.toString());
                            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, "MissedCallNotificationHandler");
                            AbstractC78323kT.A00(EnumC78313kS.A1R, null, null, null, mapA0w);
                        }
                    }
                } else {
                    i = C01892.voip_titlebar_button_icon;
                    i2 = 2132035431;
                }
                c5v0A02.A0C(pendingIntentA0C, context.getString(i2), i);
            }
            C126535xZ c126535xZ = (C126535xZ) C273418w.A0D(gbz.A05);
            C4MI c4mi = missedCallNotification.A03;
            C06D.A02(c4mi);
            c126535xZ.A00(c5v0A02, fbUserSession, threadKey, c4mi, null);
            C28051Cd c28051Cd = C1DM.A08;
            C28051Cd c28051CdA09 = C5S3.A09(strA0g);
            C48c c48cA0A = C273418w.A0A(gbz.A03);
            c48cA0A.CkF(c28051CdA09, strA0g);
            c48cA0A.commit();
            ECH.A0P(gbz.A09).A08(ECG.A04(c5v0A02), this.A02, strA0g, 10010);
            ((MessagingNotification) missedCallNotification).A00 = true;
            C209379xT c209379xT = (C209379xT) C273418w.A0D(gbz.A0A);
            String str5 = num == C0RG.A00 ? "P2P" : "GROUP";
            long j = Long.parseLong(strA0g);
            String str6 = missedCallNotification.A06;
            String str7 = missedCallNotification.A0A;
            Long lValueOf = Long.valueOf(j);
            FbUserSession fbUserSession2 = C19p.A07;
            AbstractC93754aD.A1E(c209379xT.A03);
            C70343Kp.A00((C70343Kp) C273418w.A0D(c209379xT.A00), 10010, lValueOf, str5, str6, str7);
            C5JQ.A00(fbUserSession, gbz.A07, missedCallNotification);
        }
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() throws IOException, NumberFormatException {
        A00(null);
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        try {
            A00(c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null);
        } finally {
            c2d2.close();
        }
    }
}
