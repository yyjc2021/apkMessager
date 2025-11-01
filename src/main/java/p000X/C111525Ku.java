package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.5Ku */
/* loaded from: classes4.dex */
public final class C111525Ku {
    public static final C111535Kv A01 = new C111535Kv();
    public final C273418w A00 = C273518x.A00(16518);

    public final void A00(EnumC56258RzA enumC56258RzA, EnumC111545Kw enumC111545Kw, EnumC111555Kx enumC111555Kx, FbUserSession fbUserSession, Long l, Long l2, String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0G(enumC111555Kx, 3);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A00.A00.get()), C1OD.A02, "messenger_open_notif_engagement_event");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(enumC111545Kw, "event_type");
            c62112rgA00.A5q(enumC56258RzA, "notif_payload_type_int");
            c62112rgA00.A5q(enumC111555Kx, "channel");
            c62112rgA00.A6X("recipient_id", Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A00)));
            c62112rgA00.A7f("notif_id", str);
            c62112rgA00.A7f("message_id", str2);
            c62112rgA00.A7f("push_infra_notif_id", str3);
            c62112rgA00.A7f("notif_payload_subtype", str4);
            c62112rgA00.A6X("target_user_id", l);
            c62112rgA00.A6X("consistent_thread_fbid", l2);
            c62112rgA00.A7f("notif_type_concat", str5);
            c62112rgA00.Beo();
        }
    }

    public final void A01(EnumC111545Kw enumC111545Kw, EnumC111555Kx enumC111555Kx, AnonymousClass640 anonymousClass640, Long l, Long l2, String str, String str2, String str3, String str4) {
        C24750yX.A0G(anonymousClass640, 1);
        C24750yX.A0G(enumC111555Kx, 2);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A00.A00.get()), C1OD.A02, "messenger_encrypted_notif_engagement_event");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(enumC111545Kw, "event_type");
            c62112rgA00.A5q(anonymousClass640, "render_type_int");
            c62112rgA00.A5q(enumC111555Kx, "channel");
            c62112rgA00.A7f("notif_id", str);
            c62112rgA00.A7f("message_id", str2);
            c62112rgA00.A7f("push_infra_notif_id", str3);
            c62112rgA00.A6X("target_user_id", l);
            c62112rgA00.A6X("consistent_thread_fbid", l2);
            c62112rgA00.A7f("notif_type_concat", str4);
            c62112rgA00.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A02(EnumC111545Kw enumC111545Kw, FbUserSession fbUserSession, MessagingNotification messagingNotification, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C24750yX.A0I(fbUserSession, messagingNotification);
        C111535Kv c111535Kv = A01;
        PushProperty pushProperty = messagingNotification.A03;
        if (C18O.A1W(pushProperty != null ? pushProperty.A04 : null, EnumC110885Ia.A03)) {
            AnonymousClass640 anonymousClass640A00 = messagingNotification instanceof InterfaceC163677kq ? C63z.A00(((InterfaceC163677kq) messagingNotification).B9d()) : AnonymousClass640.A0N;
            EnumC111555Kx enumC111555KxA00 = c111535Kv.A00(messagingNotification, z);
            if (pushProperty != null) {
                str6 = pushProperty.A0C;
                str7 = pushProperty.A0A;
                str8 = pushProperty.A0F;
                String str9 = pushProperty.A0H;
                lA0c = str9 != null ? C18O.A0c(str9) : null;
                A01(enumC111545Kw, enumC111555KxA00, anonymousClass640A00, lA0c, l, str6, str7, str8, C111565Ky.A00.A01(messagingNotification));
                return;
            }
            str6 = null;
            str7 = null;
            str8 = null;
            Long l = pushProperty == null ? null : pushProperty.A07;
            A01(enumC111545Kw, enumC111555KxA00, anonymousClass640A00, lA0c, l, str6, str7, str8, C111565Ky.A00.A01(messagingNotification));
            return;
        }
        EnumC56258RzA enumC56258RzAA00 = AbstractC56259RzB.A00((pushProperty == null || (str5 = pushProperty.A09) == null) ? null : Integer.valueOf(Integer.parseInt(str5)));
        EnumC111555Kx enumC111555KxA002 = c111535Kv.A00(messagingNotification, z);
        if (pushProperty != null) {
            str = pushProperty.A0C;
            str2 = pushProperty.A0A;
            str3 = pushProperty.A0F;
            str4 = pushProperty.A0I;
            String str10 = pushProperty.A0H;
            lA0c = str10 != null ? C18O.A0c(str10) : null;
            A00(enumC56258RzAA00, enumC111545Kw, enumC111555KxA002, fbUserSession, lA0c, l, str, str2, str3, str4, C111565Ky.A00.A01(messagingNotification));
        }
        str = null;
        str2 = null;
        str3 = null;
        str4 = null;
        Long l2 = pushProperty == null ? null : pushProperty.A07;
        A00(enumC56258RzAA00, enumC111545Kw, enumC111555KxA002, fbUserSession, lA0c, l2, str, str2, str3, str4, C111565Ky.A00.A01(messagingNotification));
    }
}
