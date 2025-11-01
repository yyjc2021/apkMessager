package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4Jb */
/* loaded from: classes3.dex */
public final class C90254Jb {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C90254Jb(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 100456);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 49184);
        this.A01 = C273518x.A00(65725);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 32934);
        this.A04 = C273518x.A00(68117);
        this.A05 = C273318u.A00(100470);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NewMessageNotification A00(MessengerAccountType messengerAccountType, Message message, ServerMessageAlertFlags serverMessageAlertFlags, PushProperty pushProperty, Long l, String str, Map map, boolean z, boolean z2, boolean z3, boolean z4) throws Resources.NotFoundException {
        C2M9 c2m9;
        String strName;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        HT4 ht4;
        String strA01;
        UserKey userKey;
        int intValue;
        ParticipantInfo participantInfo;
        C24750yX.A0G(serverMessageAlertFlags, 2);
        boolean zA00 = ((C89824Gw) this.A03.A00.get()).A00(message);
        C45A c45a = (C45A) this.A06.A00.get();
        Message message2 = message;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (i8vBHs = c118265hNBG0.BHs()) != null && (ht4 = (HT4) i8vBHs.A0W(C91664Pr.class, -1178749980, 1978605940, 1473067948)) != null) {
            C4U6 c4u6 = (C4U6) c45a.A03.get();
            ThreadKey threadKey = message.A0V;
            String strA08 = (threadKey == null || (participantInfo = message.A0L) == null) ? null : ((C36611i3) c45a.A01.get()).A08(participantInfo, threadKey);
            String str2 = message.A0E().A00;
            if ((strA08 != null && strA08.length() != 0) || (str2 != null && str2.length() != 0)) {
                String strA0l = ht4.A0l();
                String strA0t = ht4.A0t(96632902);
                String strA0k = (strA0t == null || strA0t.length() == 0 || strA0l == null || strA0l.length() == 0) ? null : AbstractC10760Rg.A0k(strA0t, " ", strA0l);
                String strA0U = null;
                if (ht4.hasFieldValue(-1497221756) && (intValue = ht4.getIntValue(-1497221756)) > ((int) TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(c4u6.A00)))) {
                    strA0U = ((C78543ks) C273418w.A0D(c4u6.A02)).A0U(C0RG.A0r, TimeUnit.SECONDS.toMillis(intValue));
                }
                if (strA08 == null || strA08.length() == 0) {
                    strA01 = str2 != null ? new C03L("\\.").A01(str2, "") : null;
                } else {
                    HT4 ht4A0J = C18N.A0J(ht4, C91654Pq.class, 1182376494, 1548932308);
                    String str3 = null;
                    String strA0m = ht4A0J != null ? ht4A0J.A0m() : null;
                    ParticipantInfo participantInfo2 = message.A0L;
                    if (participantInfo2 != null && (userKey = participantInfo2.A0G) != null) {
                        str3 = userKey.f3830id;
                    }
                    if (strA0m != null) {
                        boolean z5 = strA0m.equals(str3);
                        strA01 = ((Resources) C273418w.A0D(c4u6.A01)).getString(z5 ? 2132031433 : 2132031434, strA08);
                        C24750yX.A0F(strA01);
                    }
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                if (strA0U != null && strA0U.length() != 0) {
                    sbA0k.append(strA0U);
                    sbA0k.append(" | \n");
                }
                sbA0k.append(strA01);
                if (strA0k == null || strA0k.length() == 0) {
                    strA0k = ".";
                } else {
                    sbA0k.append(": ");
                }
                String strA0e = AnonymousClass001.A0e(strA0k, sbA0k);
                C24750yX.A0C(strA0e);
                C5QF c5qf = new C5QF(message);
                c5qf.A0A(new SecretString(strA0e));
                message2 = new Message(c5qf);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        ThreadKey threadKey2 = message.A0V;
        if (threadKey2 != null && (c2m9 = threadKey2.A06) != null && (strName = c2m9.name()) != null) {
            linkedHashMap.put("thread_key_type", strName);
        }
        EnumC89274Ei enumC89274EiA00 = ((C126395xB) this.A05.A00.get()).A00((C1GO) this.A01.A00.get(), (C40351pV) this.A04.A00.get(), pushProperty);
        String str4 = message.A1p;
        C24750yX.A0G(enumC89274EiA00, 1);
        return new NewMessageNotification(messengerAccountType, message2, null, null, enumC89274EiA00, serverMessageAlertFlags, pushProperty, l, str, null, null, str4, linkedHashMap, false, zA00, z2, z, false, z3, z4);
    }

    public final NewMessageNotification A01(Message message) {
        return A02(message, ThreadCustomization.A03, ServerMessageAlertFlags.A06, new PushProperty(EnumC110885Ia.A0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false));
    }

    public final NewMessageNotification A02(Message message, ThreadCustomization threadCustomization, ServerMessageAlertFlags serverMessageAlertFlags, PushProperty pushProperty) {
        C18P.A1J(threadCustomization, serverMessageAlertFlags);
        return A03(message, threadCustomization, serverMessageAlertFlags, pushProperty, null, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final NewMessageNotification A03(Message message, ThreadCustomization threadCustomization, ServerMessageAlertFlags serverMessageAlertFlags, PushProperty pushProperty, Long l, String str, boolean z) {
        String strA05;
        C24750yX.A0G(serverMessageAlertFlags, 3);
        C101044nh c101044nh = (C101044nh) C273418w.A0D(this.A02);
        if (C18N.A1X(C1CO.A08(), 2342157082255564863L)) {
            ImmutableList immutableList = C2A7.A06;
            ImmutableMap immutableMap = message.A1B;
            strA05 = (immutableMap == null || immutableMap.isEmpty() || !"".equals(immutableMap.get("no_preview"))) ? c101044nh.A05(message, threadCustomization) : c101044nh.A01.getResources().getString(2132032895);
        }
        C5QF c5qf = new C5QF(message);
        c5qf.A0A(new SecretString(strA05));
        return A00(null, new Message(c5qf), serverMessageAlertFlags, pushProperty, l, str, AnonymousClass001.A0w(), false, false, z, false);
    }

    public final NewMessageNotification A04(Message message, ServerMessageAlertFlags serverMessageAlertFlags, PushProperty pushProperty) {
        C24750yX.A0G(serverMessageAlertFlags, 2);
        return A00(null, message, serverMessageAlertFlags, pushProperty, null, null, AnonymousClass001.A0w(), false, false, false, false);
    }
}
