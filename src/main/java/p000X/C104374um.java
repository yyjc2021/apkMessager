package p000X;

import android.net.Uri;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.4um */
/* loaded from: classes4.dex */
public final class C104374um {
    public final Uri A00;
    public final String A01;
    public final Set A02 = new HashSet();
    public final C104384un A03;

    public C104374um(Uri uri) {
        this.A00 = uri;
        C104384un c104384un = new C104384un();
        this.A03 = c104384un;
        c104384un.A03(AbstractC10760Rg.A0Z("peer://msg_notification_chathead/active_threads", "/{thread_id}"), "THREAD");
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04("peer://msg_notification_chathead/active_threads");
            if (uriA04 != null) {
                String path = uriA04.getPath();
                if (path != null) {
                    this.A01 = path;
                    return;
                } else {
                    Preconditions.checkNotNull(path);
                    throw C0RU.createAndThrow();
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        Preconditions.checkNotNull(uriA04);
        throw C0RU.createAndThrow();
    }

    public static Optional A00(Uri uri, C104374um c104374um) {
        try {
            AnonymousClass536 anonymousClass536A02 = c104374um.A03.A02(uri.toString());
            if (anonymousClass536A02 != null && "THREAD".equals(anonymousClass536A02.A01)) {
                String string = anonymousClass536A02.A00.getString("thread_id");
                Preconditions.checkNotNull(string);
                return Optional.m407of(string);
            }
        } catch (FQD unused) {
        }
        return Absent.INSTANCE;
    }
}
