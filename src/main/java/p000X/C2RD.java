package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;

/* renamed from: X.2RD */
/* loaded from: classes2.dex */
public final class C2RD {
    public static final Map A02 = C05A.A0D(new C03R("All", -1L), new C03R("Friends", -1L), new C03R("Channels", -1L));
    public final C273418w A01 = C273518x.A00(163937);
    public final C273418w A00 = C273518x.A00(65725);

    public static final long A00(EnumC28201Db enumC28201Db) {
        switch (enumC28201Db.ordinal()) {
            case 0:
                return 0L;
            case 8:
            case 11:
            case 18:
            case 21:
                return 1L;
            case 12:
            case 17:
            case 19:
            case 20:
                return 2L;
            default:
                return -1L;
        }
    }

    public static final C2KO A01(EnumC28201Db enumC28201Db) {
        int iOrdinal = enumC28201Db.ordinal();
        if (iOrdinal == 0) {
            return C2KO.A0Q;
        }
        switch (iOrdinal) {
            case 8:
                return C2KO.A0W;
            case 17:
                return C2KO.A0R;
            case 18:
                return C2KO.A0U;
            case 19:
                return C2KO.A0T;
            case 20:
                return C2KO.A0V;
            case 21:
                return C2KO.A0S;
            default:
                return C2KO.A0i;
        }
    }

    public static final EnumC28201Db A02(C2RD c2rd, EnumC28201Db enumC28201Db, boolean z) {
        C0M4 c0m4 = c2rd.A01.A00;
        c0m4.get();
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L)) {
            c0m4.get();
            z = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343230837958401L);
        }
        return !z ? EnumC28201Db.A0O : enumC28201Db;
    }

    public static final void A03(C2RE c2re, EnumC81693qi enumC81693qi, C2KS c2ks, EnumC28201Db enumC28201Db, Long l, Long l2, Long l3) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_thread_list_click_event");
        C2KO c2koA01 = A01(enumC28201Db);
        C2KN c2kn = (enumC28201Db == EnumC28201Db.A0G || enumC28201Db == EnumC28201Db.A0F || enumC28201Db == EnumC28201Db.A0E || enumC28201Db == EnumC28201Db.A0H) ? C2KN.A0H : C2KN.A0C;
        C1722882u c1722882u = new C1722882u();
        c1722882u.A01(c2kn, "major_surface");
        c1722882u.A01(c2koA01, "minor_surface");
        C1722982v c1722982v = new C1722982v();
        c1722982v.A01(enumC81693qi, "type");
        C1723082w c1723082w = new C1723082w();
        c1723082w.A01(c2ks, "type");
        c1723082w.A02(c1722982v, "button");
        C1723182x c1723182x = new C1723182x();
        c1723182x.A07("consistent_thread_fbid", String.valueOf(l));
        c1723082w.A02(c1723182x, "message_thread");
        C1723282y c1723282y = new C1723282y();
        c1723282y.A06("relative_position", l2);
        c1723082w.A02(c1723282y, "ranking");
        C1723382z c1723382z = new C1723382z();
        c1723382z.A01(c2re, "type");
        c1723382z.A06("count", l3);
        c1723082w.A02(c1723382z, "badging");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(C2KL.SINGLE_CLICK, "event_type");
            c62112rgA00.A7h(c1722882u, "surface");
            c62112rgA00.A7h(c1723082w, "target");
            c62112rgA00.Beo();
        }
    }

    public static final void A04(C2RE c2re, C2KS c2ks, EnumC28201Db enumC28201Db, Boolean bool, Long l, Long l2, String str) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_thread_list_impression_event");
        C2KO c2koA01 = A01(enumC28201Db);
        C2KN c2kn = (enumC28201Db == EnumC28201Db.A0G || enumC28201Db == EnumC28201Db.A0F || enumC28201Db == EnumC28201Db.A0E || enumC28201Db == EnumC28201Db.A0H) ? C2KN.A0H : C2KN.A0C;
        C2RF c2rf = new C2RF();
        c2rf.A01(c2kn, "major_surface");
        c2rf.A01(c2koA01, "minor_surface");
        C2RG c2rg = new C2RG();
        c2rg.A01(c2ks, "type");
        C2RH c2rh = new C2RH();
        c2rh.A07("consistent_thread_fbid", str);
        c2rg.A02(c2rh, "message_thread");
        C2RI c2ri = new C2RI();
        c2ri.A06("relative_position", l);
        c2rg.A02(c2ri, "ranking");
        C2RJ c2rj = new C2RJ();
        c2rj.A01(c2re, "type");
        c2rj.A06("count", l2);
        c2rg.A02(c2rj, "badging");
        C2RK c2rk = new C2RK();
        c2rk.A07("has_unread_thread", bool != null ? bool.toString() : null);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A5q(C2KL.ONE_PX_IMPRESSION, "event_type");
            c62112rgA00.A7h(c2rf, "surface");
            c62112rgA00.A7h(c2rg, "target");
            c62112rgA00.A7h(c2rk, "extra");
            c62112rgA00.Beo();
        }
    }

    public static final void A05(FbUserSession fbUserSession, C2RD c2rd, EnumC28201Db enumC28201Db, Map map, int i) {
        int i2;
        String str;
        if (((C35701gQ) c2rd.A01.A00.get()).A02(fbUserSession)) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "messenger_inbox_folder_event2");
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A69("action", Integer.valueOf(i));
                String str2 = ((C1GO) c2rd.A00.A00.get()).A01;
                if (str2 == null) {
                    str2 = "";
                }
                c62112rgA00.A7f("msgr_inbox_folder_session_id", str2);
                int iOrdinal = enumC28201Db.ordinal();
                switch (iOrdinal) {
                    case 0:
                        i2 = 0;
                        break;
                    case 11:
                        i2 = 1;
                        break;
                    case 12:
                        i2 = 2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        i2 = 3;
                        break;
                    default:
                        i2 = -1;
                        break;
                }
                c62112rgA00.A69("folder_type", Integer.valueOf(i2));
                switch (iOrdinal) {
                    case 0:
                        str = "All";
                        break;
                    case 11:
                        str = "Friends";
                        break;
                    case 12:
                        str = "Channels";
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        str = "Marketplace";
                        break;
                    default:
                        str = "Unknown";
                        break;
                }
                c62112rgA00.A7f("folder_name", str);
                c62112rgA00.A6X("folder_position", Long.valueOf(A00(enumC28201Db)));
                c62112rgA00.A6Z("badge_counts", A02);
                c62112rgA00.A6Z("additional_data", map);
                c62112rgA00.Beo();
            }
        }
    }

    public final void A06(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, Boolean bool, boolean z) {
        C24750yX.A0G(enumC28201Db, 1);
        this.A01.A00.get();
        if (!C35701gQ.A00(fbUserSession, enumC28201Db)) {
            A05(fbUserSession, this, enumC28201Db, null, 0);
        } else {
            A04(null, C2KS.A0x, A02(this, enumC28201Db, z), bool, null, null, null);
        }
    }

    public final void A07(FbUserSession fbUserSession, EnumC28201Db enumC28201Db, String str, long j, long j2, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        EnumC28201Db enumC28201DbA02 = A02(this, enumC28201Db, z);
        A04(C24750yX.areEqual(Boolean.valueOf(z2), true) ? C2RE.UNREAD_THREAD : null, C2KS.A0S, enumC28201DbA02, null, Long.valueOf(j), Long.valueOf(j2), str);
    }
}
