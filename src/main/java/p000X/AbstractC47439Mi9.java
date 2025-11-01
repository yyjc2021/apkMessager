package p000X;

import android.content.Context;
import android.location.LocationManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mi9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47439Mi9 {
    public static C49947O5h A00(Context context) {
        if (context == null) {
            throw AnonymousClass001.A0R("context == null");
        }
        Context applicationContext = context.getApplicationContext();
        C46775MPh c46775MPh = new C46775MPh();
        c46775MPh.A00 = (LocationManager) applicationContext.getSystemService("location");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49947O5h c49947O5h = new C49947O5h();
        c49947O5h.A00 = c46775MPh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49947O5h;
    }
}
