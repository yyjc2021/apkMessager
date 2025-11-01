package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.database.threads.switchaccountcacher.ThreadsDbCacherCryptoHelper;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.5Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110175Ei {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public String A06;

    public void A00(String str) {
        C24750yX.A0G(str, 0);
        C48711NMd.A00(str, "sequence_id");
        C48711NMd.A00(str, "sync_token");
        C48711NMd.A00(str, "last_get_threads_time_client_ms");
        C48711NMd.A00(str, "is_threads_table_out_of_date");
        C06F c06fAQD = C29101Hq.A00(AppContext.A01()).AQD();
        c06fAQD.A07(AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(271), str));
        c06fAQD.A05();
        ThreadsDbCacherCryptoHelper.A03.clearThreadsDbCacherKey(str);
        AnonymousClass001.A0G(AbstractC10760Rg.A0m(this.A06, str, ".enc", '-')).delete();
    }
}
