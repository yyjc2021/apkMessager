package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;

/* renamed from: X.4nb */
/* loaded from: classes4.dex */
public final class C100984nb {
    public Cursor A00(FbUserSession fbUserSession, String str, boolean z) {
        C7Y9[] c7y9Arr = C35095GkV.A0M;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        while (true) {
            C7Y9 c7y9 = c7y9Arr[i];
            sbA0k.append(c7y9.A01);
            sbA0k.append(" as ");
            sbA0k.append(c7y9.A00);
            i++;
            if (i >= 8) {
                break;
            }
            if (i != 0) {
                sbA0k.append(',');
            }
        }
        String strReplace = "select distinct {projection} from threads join thread_participants on thread_participants.thread_key = threads.thread_key join thread_users on thread_users.user_key = thread_participants.user_key where threads.folder = 'inbox' {thread-type-filter} and (thread_users.first_name like ?1 or thread_users.last_name like ?1 or thread_users.name like ?1) {timestamp-filter} {viewer-filter}union select distinct {projection} from threads where threads.folder = 'inbox' {thread-type-filter} and (threads.name like ?1 or threads.name like ?2) {timestamp-filter} order by threads_timestamp_ms desc".replace("{projection}", sbA0k.toString()).replace("{thread-type-filter}", z ? "and (threads.thread_key like 'GROUP%' or threads.thread_key like 'ONE_TO_ONE%')" : "and threads.thread_key like 'GROUP%'").replace("{timestamp-filter}", "").replace("{viewer-filter}", "and not thread_users.user_key = ?4");
        Preconditions.checkNotNull(((UserKey) AbstractC272018e.A05(66272)).A04());
        return AbstractC93764aE.A06(fbUserSession).rawQuery(strReplace, new String[]{AbstractC10760Rg.A0Z(str, "%"), AbstractC10760Rg.A0k("% ", str, "%")});
    }
}
