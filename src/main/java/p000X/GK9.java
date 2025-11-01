package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GK9 {
    public static final String A03 = String.format(Locale.US, "%s INNER JOIN %s ON %s = %s INNER JOIN %s ON %s = %s", "thread_users", "thread_participants", "thread_participants.user_key", "thread_users.user_key", "threads", "threads.thread_key", "thread_participants.thread_key");
    public static final String[] A04 = {"thread_users.user_key", "thread_users.name", "thread_users.first_name", "thread_users.last_name", "thread_users.profile_pic_square", "thread_users.work_info", "thread_users.restriction_type", "thread_users.messaging_actor_type", "thread_users.contact_capabilities", "thread_users.contact_capabilities2", "thread_users.is_interop_eligible", "thread_users.username"};
    public final C4n5 A00 = (C4n5) C272118f.A01(98422);
    public final C101004nd A02 = (C101004nd) AbstractC272018e.A05(49393);
    public final C0M4 A01 = C271918d.A00(147470);

    public EWX A00(FbUserSession fbUserSession, String str) {
        C101154nt c101154nt = new C101154nt();
        AbstractC93744aC.A1C(c101154nt, "threads.folder", EnumC28011By.A0M.dbName);
        c101154nt.A03(new EYO("threads.thread_key", AbstractC10760Rg.A0Z("GROUP", "%")));
        Integer num = C0RG.A00;
        AbstractC93744aC.A1C(c101154nt, "thread_participants.type", AbstractC33081Fjd.A00(num));
        String strA0Z = AbstractC10760Rg.A0Z(str, "%");
        c101154nt.A03(AbstractC105354x7.A01(new EYO("thread_users.name", strA0Z), new EYO("thread_users.first_name", strA0Z), new EYO("thread_users.last_name", strA0Z)));
        c101154nt.A03(new C6GI("thread_users.contact_relationship_status", Arrays.asList(AbstractC70523Lj.A02(C0RG.A0N), AbstractC70523Lj.A02(num))));
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(A03);
        Cursor cursorQuery = sQLiteQueryBuilder.query(AbstractC93764aE.A06(fbUserSession), A04, c101154nt.A01(), c101154nt.A02(), null, null, null);
        C4n5 c4n5 = this.A00;
        C101004nd c101004nd = this.A02;
        this.A01.get();
        EWX ewx = new EWX(cursorQuery);
        ewx.A00 = c4n5;
        ewx.A01 = c101004nd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ewx;
    }
}
