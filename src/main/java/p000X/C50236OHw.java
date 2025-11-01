package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OHw */
/* loaded from: classes9.dex */
public final class C50236OHw implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3031$t;

    public C50236OHw(int i) {
        this.f3031$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.L7o, int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Es] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v63, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v65, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        Object c22775ArS;
        InterfaceC50857OfT interfaceC50857OfT;
        String str;
        ?? r0 = this.f3031$t;
        try {
            switch (r0) {
                case 0:
                case 1:
                    return C0Es.A00;
                case 2:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)");
                    c22775ArS = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        c22775ArS.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 3:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ(" \n      SELECT * FROM contacts\n      LEFT JOIN ranking_scores ON contacts.uid = ranking_scores.contact_id\n      WHERE ranking_scores.odml_score IS NOT NULL AND ranking_scores.odml_score > 0\n      ");
                    int iA00 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "uid");
                    int iA002 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "first_name");
                    int iA003 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_name");
                    int iA004 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "display_name");
                    int iA005 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "secondary_name");
                    int iA006 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "username");
                    int iA007 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "normalized_search_terms");
                    int iA008 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_url");
                    int iA009 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_fallback_url");
                    int iA0010 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_url_expiration_timestamp_ms");
                    int iA0011 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_type");
                    int iA0012 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "thread_type");
                    int iA0013 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_bot");
                    int iA0014 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_cutover");
                    int iA0015 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_default_e2ee");
                    int iA0016 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_verified");
                    int iA0017 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "relationship_score");
                    int iA0018 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_id");
                    int iA0019 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "score");
                    int iA0020 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "odml_score");
                    int iA0021 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_type");
                    c22775ArS = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j = interfaceC44831L7oCiQ.getLong(iA00);
                        AbstractC44812L6r.A1U(InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0018, iA0019, iA0020, iA0021), new C31756Es3(interfaceC44831L7oCiQ.BIV(iA002), interfaceC44831L7oCiQ.BIV(iA003), interfaceC44831L7oCiQ.BIV(iA004), interfaceC44831L7oCiQ.BIV(iA005), interfaceC44831L7oCiQ.BIV(iA006), interfaceC44831L7oCiQ.BIV(iA007), interfaceC44831L7oCiQ.BIV(iA008), interfaceC44831L7oCiQ.BIV(iA009), interfaceC44831L7oCiQ.isNull(iA0011) ? null : interfaceC44831L7oCiQ.BIV(iA0011), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0012), j, interfaceC44831L7oCiQ.getLong(iA0010), interfaceC44831L7oCiQ.getLong(iA0017), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0013)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0014)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0015)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0016))), c22775ArS, 32);
                    }
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 4:
                    interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    str = "DELETE FROM contacts";
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ2.DD4();
                    interfaceC44831L7oCiQ2.close();
                    return null;
                case 5:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ(" \n      SELECT * FROM contacts\n      LEFT JOIN ranking_scores ON contacts.uid = ranking_scores.contact_id\n      WHERE ranking_scores.score IS NOT NULL AND ranking_scores.score > 0\n      ");
                    int iA0022 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "uid");
                    int iA0023 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "first_name");
                    int iA0024 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_name");
                    int iA0025 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "display_name");
                    int iA0026 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "secondary_name");
                    int iA0027 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "username");
                    int iA0028 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "normalized_search_terms");
                    int iA0029 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_url");
                    int iA0030 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_fallback_url");
                    int iA0031 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_picture_url_expiration_timestamp_ms");
                    int iA0032 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "profile_type");
                    int iA0033 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "thread_type");
                    int iA0034 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_bot");
                    int iA0035 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_cutover");
                    int iA0036 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_default_e2ee");
                    int iA0037 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "is_verified");
                    int iA0038 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "relationship_score");
                    int iA0039 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_id");
                    int iA0040 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "score");
                    int iA0041 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "odml_score");
                    int iA0042 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "contact_type");
                    c22775ArS = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j2 = interfaceC44831L7oCiQ.getLong(iA0022);
                        AbstractC44812L6r.A1U(InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0039, iA0040, iA0041, iA0042), new C31756Es3(interfaceC44831L7oCiQ.BIV(iA0023), interfaceC44831L7oCiQ.BIV(iA0024), interfaceC44831L7oCiQ.BIV(iA0025), interfaceC44831L7oCiQ.BIV(iA0026), interfaceC44831L7oCiQ.BIV(iA0027), interfaceC44831L7oCiQ.BIV(iA0028), interfaceC44831L7oCiQ.BIV(iA0029), interfaceC44831L7oCiQ.BIV(iA0030), interfaceC44831L7oCiQ.isNull(iA0032) ? null : interfaceC44831L7oCiQ.BIV(iA0032), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0033), j2, interfaceC44831L7oCiQ.getLong(iA0031), interfaceC44831L7oCiQ.getLong(iA0038), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0034)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0035)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0036)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0037))), c22775ArS, 32);
                    }
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 6:
                    interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    str = "DELETE FROM ranking_scores";
                    InterfaceC44831L7o interfaceC44831L7oCiQ22 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ22.DD4();
                    interfaceC44831L7oCiQ22.close();
                    return null;
                case 7:
                    interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    str = "DELETE FROM threads";
                    InterfaceC44831L7o interfaceC44831L7oCiQ222 = interfaceC50857OfT.CiQ(str);
                    interfaceC44831L7oCiQ222.DD4();
                    interfaceC44831L7oCiQ222.close();
                    return null;
                case 8:
                    C82663sU c82663sU = (C82663sU) obj;
                    C06D.A02(c82663sU);
                    Object obj2 = c82663sU.A00;
                    C06D.A02(obj2);
                    return C49872O1y.A00((C0TY) c82663sU.A01, C1E6.A09(N6Z.A00(obj2)));
                case 9:
                    return obj;
                case 10:
                    if (obj == null) {
                        return new NullPointerException();
                    }
                    return null;
                case 11:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM mdcore_threads");
                    int iA0043 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "thread_id");
                    int iA0044 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_activity_timestamp_ms");
                    int iA0045 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "folder");
                    int iA0046 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, QplEventsProvider.TAG_IDENTIFIER);
                    int iA0047 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "data");
                    c22775ArS = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        c22775ArS.add(new C46115Lqi(interfaceC44831L7oCiQ.getLong(iA0044), interfaceC44831L7oCiQ.BIV(iA0043), interfaceC44831L7oCiQ.BIV(iA0045), interfaceC44831L7oCiQ.getBlob(iA0047), interfaceC44831L7oCiQ.BIV(iA0046)));
                    }
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 12:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM mdcore_message_list_pagination_cursors");
                    interfaceC44831L7oCiQ.DD4();
                    c22775ArS = C0Es.A00;
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 13:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM mdcore_messages");
                    interfaceC44831L7oCiQ.DD4();
                    c22775ArS = C0Es.A00;
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 14:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM mdcore_authoritative_store_info");
                    interfaceC44831L7oCiQ.DD4();
                    c22775ArS = C0Es.A00;
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 15:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM mdcore_authoritative_store_info LIMIT 1");
                    int iA0048 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "user_id");
                    int iA0049 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "sequence_id");
                    int iA0050 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "data");
                    c22775ArS = 0;
                    if (interfaceC44831L7oCiQ.DD4()) {
                        c22775ArS = new C22775ArS(interfaceC44831L7oCiQ.BIV(iA0048), interfaceC44831L7oCiQ.isNull(iA0050) ? null : interfaceC44831L7oCiQ.getBlob(iA0050), interfaceC44831L7oCiQ.getLong(iA0049));
                    }
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 16:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM mdcore_authoritative_store_pagination_cursors");
                    interfaceC44831L7oCiQ.DD4();
                    c22775ArS = C0Es.A00;
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                case 17:
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("DELETE FROM mdcore_threads");
                    interfaceC44831L7oCiQ.DD4();
                    c22775ArS = C0Es.A00;
                    interfaceC44831L7oCiQ.close();
                    return c22775ArS;
                default:
                    return null;
            }
        } catch (Throwable th) {
            r0.close();
            throw th;
        }
    }
}
