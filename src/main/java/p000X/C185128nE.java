package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.8nE */
/* loaded from: classes5.dex */
public final class C185128nE {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public C185128nE(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(65725);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 67153);
    }

    public static final C1GO A00(C185128nE c185128nE) {
        return (C1GO) C273418w.A0D(c185128nE.A01);
    }

    public static final C200929g5 A01(C185128nE c185128nE) {
        return (C200929g5) C273418w.A0D(c185128nE.A02);
    }

    public static String A02(AbstractC09640Lv abstractC09640Lv, C185128nE c185128nE, String str) {
        abstractC09640Lv.A07("room_settings_session_id", str);
        String str2 = A00(c185128nE).A01;
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C209619xx c209619xx) {
        C9ZO c9zo;
        String str;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "room_button_tap");
        if (c62112rgA0A.isSampled()) {
            C9BV c9bv = new C9BV();
            String strA00 = A01(this).A00();
            if (strA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c9bv.A07("tray_session_id", A02(c9bv, this, strA00));
            c62112rgA0A.A5q(c209619xx.A00, "button_type");
            c62112rgA0A.A7h(c9bv, "session_ids");
            c62112rgA0A.A5q(c209619xx.A02, "sheet_type");
            c62112rgA0A.A5q(c209619xx.A00(), "creation_version");
            FOP fop = c209619xx.A03;
            c62112rgA0A.A5q(fop, Property.SYMBOL_Z_ORDER_SOURCE);
            c62112rgA0A.A5q(fop == FOP.A04 ? null : EnumC32506FNa.MESSENGER, "surface");
            c62112rgA0A.A5q(null, AbstractC44809L6o.A00(115));
            c62112rgA0A.A5q(null, "screen_share");
            c62112rgA0A.A5q(null, "schedule_type");
            c62112rgA0A.A7f("room_name_emoji", null);
            c62112rgA0A.A7f("room_name_text", null);
            String str2 = c209619xx.A04;
            if (str2 != null) {
                c62112rgA0A.A6X("video_call_link_id", Long.valueOf(AbstractC93754aD.A0A(AbstractC33272Fmm.A00(str2))));
            }
            if (!"whatsapp".equalsIgnoreCase(null)) {
                if ("whatsappsmb".equalsIgnoreCase(null)) {
                    c9zo = C9ZO.SMB;
                }
                str = c209619xx.A05;
                if (str != null) {
                    c62112rgA0A.A7f("room_url", str);
                }
                c62112rgA0A.Beo();
            }
            c9zo = C9ZO.CONSUMER;
            c62112rgA0A.A5q(c9zo, "source_app");
            str = c209619xx.A05;
            if (str != null) {
            }
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(C209629xy c209629xy) {
        FOS fos;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "room_share_tap");
        if (c62112rgA0A.isSampled()) {
            C9BV c9bv = new C9BV();
            String strA00 = A01(this).A00();
            if (strA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c9bv.A07("room_settings_session_id", strA00);
            if (A00(this).A01 != null) {
                String str = A00(this).A01;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c9bv.A07("tray_session_id", str);
            }
            String str2 = c209629xy.A06;
            switch (str2.hashCode()) {
                case -2143256302:
                    if (!str2.equals("fb_friends")) {
                        fos = null;
                        break;
                    } else {
                        fos = FOS.A0D;
                        break;
                    }
                case -1820761141:
                    if (str2.equals("external")) {
                        fos = FOS.A0C;
                        break;
                    }
                    break;
                case 3594468:
                    if (str2.equals("undo")) {
                        fos = FOS.A0F;
                        break;
                    }
                    break;
                case 682451473:
                    if (str2.equals(AbstractC93724aA.A00(1574))) {
                        fos = FOS.A0E;
                        break;
                    }
                    break;
                case 1505434244:
                    if (str2.equals("copy_link")) {
                        fos = FOS.A03;
                        break;
                    }
                    break;
            }
            String str3 = c209629xy.A03;
            String str4 = c209629xy.A05;
            Long lA00 = AbstractC33272Fmm.A00(str3);
            c62112rgA0A.A7h(c9bv, "session_ids");
            c62112rgA0A.A5q(fos, "button_type");
            c62112rgA0A.A6X("num_room_participants", C18N.A0l(c209629xy.A00));
            c62112rgA0A.A5q(c209629xy.A02, Property.SYMBOL_Z_ORDER_SOURCE);
            c62112rgA0A.A5q(EnumC32506FNa.MESSENGER, "surface");
            c62112rgA0A.A5q(c209629xy.A00(), "creation_version");
            c62112rgA0A.A5q(c209629xy.A01, "sheet_type");
            c62112rgA0A.A6X("video_call_link_id", Long.valueOf((str3 == null || lA00 == null) ? 0L : lA00.longValue()));
            if (str4 != null) {
                c62112rgA0A.A7f("destination", str4);
            }
            String str5 = c209629xy.A04;
            if (str5 != null) {
                c62112rgA0A.A7f("room_url", str5);
            }
            c62112rgA0A.Beo();
        }
    }
}
