package com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.model.ReplyReminderDigestNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC33225Fm1;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C05A;
import p000X.C1073052h;
import p000X.C112695Px;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2XC;
import p000X.C35944H8i;
import p000X.C5JT;
import p000X.C70103Jh;
import p000X.ECH;
import p000X.EnumC83273tb;
import p000X.GFQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReplyReminderDigestPushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;

    public static final ArrayList A00(String str) throws JSONException {
        if (str.length() == 0) {
            return AnonymousClass001.A0t();
        }
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            C24750yX.A0C(string);
            arrayListA0u.add(string);
        }
        return arrayListA0u;
    }

    public static final void A01(ThreadKey threadKey, ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, PushProperty pushProperty, String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            ArrayList arrayListA00 = A00(str4);
            ArrayList arrayListA002 = A00(str3);
            if (arrayListA00.isEmpty()) {
                ((C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08)).A01(arrayListA002);
                A02(threadKey, replyReminderDigestPushDataHandlerImpl, pushProperty, str, str2, str5, str6, arrayListA002);
                return;
            }
            C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A09);
            Context context = replyReminderDigestPushDataHandlerImpl.A00;
            FbUserSession fbUserSession = replyReminderDigestPushDataHandlerImpl.A01;
            boolean zA0V = C24750yX.A0V(context, fbUserSession);
            C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA00);
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(c112695Px.A04(fbUserSession, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), AnonymousClass001.A0h(it)), zA0V));
            }
            C2XC c2xcA00 = C1E6.A00(arrayListA1R);
            C273418w.A0J(replyReminderDigestPushDataHandlerImpl.A05, new C35944H8i(threadKey, replyReminderDigestPushDataHandlerImpl, pushProperty, str, str2, str5, str6, arrayListA002), c2xcA00);
        } catch (JSONException | Exception e) {
            e.getMessage();
        }
    }

    public static final void A02(ThreadKey threadKey, ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, PushProperty pushProperty, String str, String str2, String str3, String str4, List list) {
        C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A09);
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objA0a = AbstractC12100Xa.A0a(C18O.A0w(AnonymousClass001.A0h(it), ":", 0), 1);
            if (objA0a != null) {
                arrayListA0v.add(objA0a);
            }
        }
        String strA03 = C24750yX.A03(new JSONArray((Collection) arrayListA0v));
        C18P.A1I(str, str2);
        ReplyReminderDigestNotification replyReminderDigestNotification = new ReplyReminderDigestNotification(EnumC83273tb.A3H, pushProperty);
        replyReminderDigestNotification.A04 = str;
        replyReminderDigestNotification.A02 = str2;
        replyReminderDigestNotification.A00 = threadKey;
        replyReminderDigestNotification.A05 = strA03;
        replyReminderDigestNotification.A01 = pushProperty;
        replyReminderDigestNotification.A07 = false;
        replyReminderDigestNotification.A03 = "digest";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17(AbstractC93724aA.A00(1669), strA03), C18N.A17("reply_reminder_type", "digest"), C18N.A17("extra_rr_sender_id", str3));
        if (str4 != null) {
            linkedHashMapA07.put("extra_data", str4);
        }
        Map mapA10 = replyReminderDigestNotification.A06;
        if (mapA10 == null) {
            mapA10 = C18N.A10();
            replyReminderDigestNotification.A06 = mapA10;
        }
        ArrayList arrayListA11 = ECH.A11(linkedHashMapA07);
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA07);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            arrayListA11.add(mapA10.put(entryA13.getKey(), entryA13.getValue()));
        }
        ECH.A1A(replyReminderDigestPushDataHandlerImpl.A00, replyReminderDigestNotification);
    }

    public static final void A03(ThreadKey threadKey, ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, Integer num, String str, String str2, String str3) {
        String strA00 = AbstractC33225Fm1.A00(num);
        if (strA00 != null) {
            ((C5JT) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A04)).A06(threadKey, strA00, str, "digest", str2, str3);
        }
    }

    public static final boolean A04(ThreadKey threadKey, ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, Boolean bool, Number number, Number number2, String str, String str2, List list) {
        Integer numA0r;
        String string;
        Integer numValueOf;
        String strA00;
        if (bool == null || !bool.booleanValue()) {
            C273418w.A0G(replyReminderDigestPushDataHandlerImpl.A02);
            numA0r = null;
            if (list != null) {
                string = list.toString();
                numValueOf = Integer.valueOf(list.size());
            } else {
                string = null;
                numValueOf = null;
            }
            strA00 = GFQ.A00(numValueOf, number != null ? ECH.A0r(number) : null, number2 != null ? ECH.A0r(number2) : null, string, null);
            if (number != null) {
                numA0r = ECH.A0r(number);
            }
        } else {
            if (C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A03)), 36323367351242933L)) {
                return false;
            }
            numA0r = 15;
            strA00 = null;
        }
        A03(threadKey, replyReminderDigestPushDataHandlerImpl, numA0r, str, str2, strA00);
        return true;
    }
}
