package p000X;

import android.util.LruCache;
import redex.C$StoreFenceHelper;

/* renamed from: X.QCx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53341QCx {
    public static final LruCache A00 = new LruCache(100);
    public static final C51207Omh A01;

    static {
        C51207Omh c51207Omh = new C51207Omh();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c51207Omh;
    }
}
