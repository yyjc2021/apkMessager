package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.4uk */
/* loaded from: classes4.dex */
public abstract class AbstractC104354uk {
    public static final Uri A00;
    public static final Uri A01;
    public static final Uri A02;
    public static final Uri A03;
    public static final Uri A04;
    public static final Uri A05;
    public static final Uri A06;
    public static final Uri A07;
    public static final Uri A08;
    public static final Uri A09;

    static {
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse("peer://msg_notification_chathead");
        A03 = uri;
        A02 = Uri.withAppendedPath(uri, "clear");
        A01 = Uri.withAppendedPath(uri, "clear_active_threads");
        A00 = Uri.withAppendedPath(uri, "hidden");
        Uri uri2 = Uri.parse("peer://msg_notification_user_interaction");
        A09 = uri2;
        A08 = Uri.withAppendedPath(uri2, "is_user_in_app");
        Uri uri3 = Uri.parse("peer://msg_extension_status");
        A04 = uri3;
        A05 = Uri.withAppendedPath(uri3, "expanded");
        Uri uri4 = Uri.parse("peer://msg_notification_unread_count");
        A07 = uri4;
        A06 = Uri.withAppendedPath(uri4, "clear_all");
    }

    public static final Uri A00(ThreadKey threadKey) {
        return AbstractC93734aB.A0H(AbstractC10760Rg.A0Z("peer://msg_notification_chathead/active_threads/", Uri.encode(threadKey.toString())));
    }

    public static final Uri A01(ThreadKey threadKey) {
        String strA0Z = AbstractC10760Rg.A0Z("peer://msg_notification_unread_count/thread/", Uri.encode(threadKey.toString()));
        LruCache lruCache = C0C4.A00;
        return Uri.parse(strA0Z);
    }
}
