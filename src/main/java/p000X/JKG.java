package p000X;

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKG {
    public Bitmap A00;

    public static JKG A00(Bitmap bitmap, Object obj, AbstractMap abstractMap) {
        JKG jkg = new JKG();
        jkg.A00 = bitmap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractMap.put(obj, new WeakReference(jkg));
        return jkg;
    }
}
