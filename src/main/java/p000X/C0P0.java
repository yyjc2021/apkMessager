package p000X;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: X.0P0 */
/* loaded from: classes.dex */
public abstract class C0P0 {
    public static final boolean A00(Context context, AbstractC253710x abstractC253710x) {
        C061604x c061604x;
        C061504w c061504wA00;
        C24750yX.A0G(abstractC253710x, 1);
        if (abstractC253710x instanceof C0QR) {
            c061604x = new C061604x();
            c061604x.A05(((C0QR) abstractC253710x).A00);
        } else {
            if (abstractC253710x.equals(C0OV.A00)) {
                c061604x = new C061604x();
                HashSet hashSet = new HashSet();
                hashSet.add(C0DR.A02(context, context.getPackageName()));
                c061504wA00 = AbstractC061404v.A02(Collections.unmodifiableSet(hashSet));
            } else {
                if (!abstractC253710x.equals(C252710k.A00)) {
                    if (abstractC253710x.equals(C10N.A00)) {
                        return true;
                    }
                    throw new C0zg();
                }
                c061604x = new C061604x();
                c061504wA00 = AbstractC061404v.A00();
            }
            c061604x.A01 = c061504wA00;
        }
        return c061604x.A00().A04(context, null, null);
    }
}
