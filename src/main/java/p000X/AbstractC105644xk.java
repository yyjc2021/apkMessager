package p000X;

import android.net.Uri;
import android.util.LruCache;

/* renamed from: X.4xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC105644xk {
    public static final Uri A00;
    public static final Uri A01;
    public static final Uri A02;
    public static final Uri A03;

    static {
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse("content://com.facebook.katana.ClientMessagePushDedupInfoProvider/mutestatus");
        C24750yX.A0C(uri);
        A02 = uri;
        Uri uri2 = Uri.parse("content://com.facebook.wakizashi.ClientMessagePushDedupInfoProvider/mutestatus");
        C24750yX.A0C(uri2);
        A01 = uri2;
        Uri uri3 = Uri.parse("content://com.facebook.orca.ClientMessagePushDedupInfoProvider/mutestatus");
        C24750yX.A0C(uri3);
        A03 = uri3;
        Uri uri4 = Uri.parse("content://com.facebook.lite.ClientMessagePushDedupInfoProvider/mutestatus");
        C24750yX.A0C(uri4);
        A00 = uri4;
    }
}
