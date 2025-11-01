package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.L7b */
/* loaded from: classes9.dex */
public final class C44820L7b implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2639$t;
    public final String A00;

    @NeverInline
    public C44820L7b(String str, int i) {
        this.f2639$t = i;
        this.A00 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.L7o, int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v44, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v67, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v73, types: [X.LqY] */
    /* JADX WARN: Type inference failed for: r1v78, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v85, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v88, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r1v96, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zAreEqual;
        InterfaceC44831L7o interfaceC44831L7oCiQ;
        Object objValueOf;
        ?? r0 = this.f2639$t;
        try {
            switch (r0) {
                case 0:
                    InterfaceC60094U7o interfaceC60094U7o = (InterfaceC60094U7o) obj;
                    THm.A01(interfaceC60094U7o, this.A00);
                    THm.A00(interfaceC60094U7o, 5);
                    return C0Es.A00;
                case 1:
                    String str = this.A00;
                    C03R c03r = (C03R) obj;
                    C24750yX.A0G(c03r, 1);
                    zAreEqual = C24750yX.areEqual(c03r.first, str);
                    return Boolean.valueOf(zAreEqual);
                case 2:
                    zAreEqual = C24750yX.areEqual(obj, this.A00);
                    return Boolean.valueOf(zAreEqual);
                case 3:
                    String str2 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    interfaceC44831L7oCiQ.ABy(1, str2);
                    boolean z = false;
                    if (interfaceC44831L7oCiQ.DD4()) {
                        z = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 0) != 0;
                    }
                    objValueOf = Boolean.valueOf(z);
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 4:
                    String str3 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT name FROM workname WHERE work_spec_id=?");
                    interfaceC44831L7oCiQ.ABy(1, str3);
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 5:
                    String str4 = this.A00;
                    InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                    interfaceC44831L7oCiQ.ABy(1, str4);
                    interfaceC44831L7oCiQ.DD4();
                    objValueOf = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT));
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 6:
                    String str5 = this.A00;
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = ((InterfaceC50857OfT) obj).CiQ("UPDATE workspec SET period_count=period_count+1 WHERE id=?");
                    interfaceC44831L7oCiQ2.ABy(1, str5);
                    interfaceC44831L7oCiQ2.DD4();
                    interfaceC44831L7oCiQ2.close();
                    return null;
                case 7:
                    String str6 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
                    interfaceC44831L7oCiQ.ABy(1, str6);
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 8:
                    String str7 = this.A00;
                    InterfaceC50857OfT interfaceC50857OfT2 = (InterfaceC50857OfT) obj;
                    interfaceC44831L7oCiQ = interfaceC50857OfT2.CiQ("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?");
                    interfaceC44831L7oCiQ.ABy(1, str7);
                    interfaceC44831L7oCiQ.DD4();
                    objValueOf = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT2));
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 9:
                    String str8 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
                    interfaceC44831L7oCiQ.ABy(1, str8);
                    objValueOf = new ArrayList();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(interfaceC44831L7oCiQ.BIV(0));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 10:
                    String str9 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("\n    SELECT \n      *\n    FROM contacts\n    LEFT JOIN ranking_scores ON contacts.uid = ranking_scores.contact_id\n    WHERE contacts.username LIKE ?\n  ");
                    interfaceC44831L7oCiQ.ABy(1, str9);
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
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j = interfaceC44831L7oCiQ.getLong(iA00);
                        AbstractC44812L6r.A1U(InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0018, iA0019, iA0020, iA0021), new C31756Es3(interfaceC44831L7oCiQ.BIV(iA002), interfaceC44831L7oCiQ.BIV(iA003), interfaceC44831L7oCiQ.BIV(iA004), interfaceC44831L7oCiQ.BIV(iA005), interfaceC44831L7oCiQ.BIV(iA006), interfaceC44831L7oCiQ.BIV(iA007), interfaceC44831L7oCiQ.BIV(iA008), interfaceC44831L7oCiQ.BIV(iA009), interfaceC44831L7oCiQ.isNull(iA0011) ? null : interfaceC44831L7oCiQ.BIV(iA0011), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0012), j, interfaceC44831L7oCiQ.getLong(iA0010), interfaceC44831L7oCiQ.getLong(iA0017), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0013)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0014)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0015)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0016))), objValueOf, 32);
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 11:
                    String str10 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("\n    SELECT \n      *\n    FROM contacts\n    JOIN contacts_fts ON contacts.uid = contacts_fts.rowid\n    LEFT JOIN ranking_scores ON contacts.uid = ranking_scores.contact_id\n    WHERE contacts_fts MATCH ?\n  ");
                    interfaceC44831L7oCiQ.ABy(1, str10);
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
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        long j2 = interfaceC44831L7oCiQ.getLong(iA0022);
                        AbstractC44812L6r.A1U(InterfaceC44831L7o.A01(interfaceC44831L7oCiQ, iA0039, iA0040, iA0041, iA0042), new C31756Es3(interfaceC44831L7oCiQ.BIV(iA0023), interfaceC44831L7oCiQ.BIV(iA0024), interfaceC44831L7oCiQ.BIV(iA0025), interfaceC44831L7oCiQ.BIV(iA0026), interfaceC44831L7oCiQ.BIV(iA0027), interfaceC44831L7oCiQ.BIV(iA0028), interfaceC44831L7oCiQ.BIV(iA0029), interfaceC44831L7oCiQ.BIV(iA0030), interfaceC44831L7oCiQ.isNull(iA0032) ? null : interfaceC44831L7oCiQ.BIV(iA0032), InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0033), j2, interfaceC44831L7oCiQ.getLong(iA0031), interfaceC44831L7oCiQ.getLong(iA0038), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0034)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0035)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0036)), AnonymousClass001.A1N(InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, iA0037))), objValueOf, 32);
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 12:
                    String str11 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM chat_thread_metadata WHERE threadId = ?");
                    interfaceC44831L7oCiQ.ABy(1, str11);
                    objValueOf = interfaceC44831L7oCiQ.DD4() ? new C46109LqY(interfaceC44831L7oCiQ.BIV(AbstractC103214s8.A00(interfaceC44831L7oCiQ, "threadId")), interfaceC44831L7oCiQ.getLong(AbstractC103214s8.A00(interfaceC44831L7oCiQ, "lastMessageTimeStamp"))) : 0;
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 13:
                    String str12 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM chat_thread_suppressed_notifs WHERE threadId = ?");
                    interfaceC44831L7oCiQ.ABy(1, str12);
                    int iA0043 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "threadId");
                    int iA0044 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "messageId");
                    int iA0045 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "messageTimeStamp");
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(new BSl(interfaceC44831L7oCiQ.getLong(iA0045), interfaceC44831L7oCiQ.BIV(iA0043), 2, interfaceC44831L7oCiQ.BIV(iA0044)));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 14:
                    String str13 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM mdcore_threads WHERE thread_id = ?");
                    interfaceC44831L7oCiQ.ABy(1, str13);
                    int iA0046 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "thread_id");
                    int iA0047 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "last_activity_timestamp_ms");
                    int iA0048 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "folder");
                    int iA0049 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, QplEventsProvider.TAG_IDENTIFIER);
                    int iA0050 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "data");
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(new C46115Lqi(interfaceC44831L7oCiQ.getLong(iA0047), interfaceC44831L7oCiQ.BIV(iA0046), interfaceC44831L7oCiQ.BIV(iA0048), interfaceC44831L7oCiQ.getBlob(iA0050), interfaceC44831L7oCiQ.BIV(iA0049)));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                case 15:
                    String str14 = this.A00;
                    InterfaceC50857OfT interfaceC50857OfT3 = (InterfaceC50857OfT) obj;
                    interfaceC44831L7oCiQ = interfaceC50857OfT3.CiQ("DELETE FROM mdcore_threads WHERE thread_id = ?");
                    interfaceC44831L7oCiQ.ABy(1, str14);
                    interfaceC44831L7oCiQ.DD4();
                    objValueOf = Integer.valueOf(AbstractC103584ss.A00(interfaceC50857OfT3));
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
                default:
                    String str15 = this.A00;
                    interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("SELECT * FROM mdcore_messages WHERE thread_id = ? Order by timestamp DESC LIMIT ?");
                    interfaceC44831L7oCiQ.ABy(1, str15);
                    interfaceC44831L7oCiQ.ABr(2, -1L);
                    int iA0051 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "message_id");
                    int iA0052 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "thread_id");
                    int iA0053 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "timestamp");
                    int iA0054 = AbstractC103214s8.A00(interfaceC44831L7oCiQ, "data");
                    objValueOf = AnonymousClass001.A0t();
                    while (interfaceC44831L7oCiQ.DD4()) {
                        objValueOf.add(new C46095Lq4(interfaceC44831L7oCiQ.BIV(iA0051), interfaceC44831L7oCiQ.getLong(iA0053), interfaceC44831L7oCiQ.BIV(iA0052), interfaceC44831L7oCiQ.getBlob(iA0054)));
                    }
                    interfaceC44831L7oCiQ.close();
                    return objValueOf;
            }
        } catch (Throwable th) {
            r0.close();
            throw th;
        }
    }
}
