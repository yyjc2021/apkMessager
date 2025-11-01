package p000X;

import android.os.Looper;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8wO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189568wO {
    public final Map A00 = AnonymousClass001.A0w();
    public final Set A01 = new CopyOnWriteArraySet();

    public static final void A00() {
        if (!C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw AnonymousClass001.A0P("Must be ran on the UI thread!");
        }
    }
}
