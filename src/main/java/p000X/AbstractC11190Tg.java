package p000X;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.0Tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11190Tg {
    public static final Map A00 = Collections.synchronizedMap(AnonymousClass001.A0w());

    public static final void A00(HandlerThread handlerThread) {
        try {
            Map map = A00;
            C24750yX.A0D(map);
            map.put(handlerThread.getName(), new WeakReference(handlerThread));
        } catch (Exception unused) {
        }
    }
}
