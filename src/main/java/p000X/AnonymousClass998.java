package p000X;

import android.view.View;
import java.util.WeakHashMap;

/* renamed from: X.998, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class AnonymousClass998 {
    public static final C191108z8 A00(View view) {
        WeakHashMap weakHashMap = C191108z8.A01;
        Object c191108z8 = weakHashMap.get(view);
        if (c191108z8 == null) {
            c191108z8 = new C191108z8(view);
            weakHashMap.put(view, c191108z8);
        }
        return (C191108z8) c191108z8;
    }
}
