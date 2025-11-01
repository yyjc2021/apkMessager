package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* renamed from: X.525 */
/* loaded from: classes4.dex */
public final class AnonymousClass525 {
    public static AnonymousClass525 A01;
    public static final PorterDuff.Mode A02 = PorterDuff.Mode.SRC_IN;
    public C1072551z A00;

    public static synchronized PorterDuffColorFilter A00(PorterDuff.Mode mode, int i) {
        return C1072551z.A00(mode, i);
    }

    public static synchronized AnonymousClass525 A01() {
        if (A01 == null) {
            A02();
        }
        return A01;
    }

    public static synchronized void A02() {
        if (A01 == null) {
            AnonymousClass525 anonymousClass525 = new AnonymousClass525();
            A01 = anonymousClass525;
            anonymousClass525.A00 = C1072551z.A01();
            C1072551z c1072551z = A01.A00;
            AnonymousClass526 anonymousClass526 = new AnonymousClass526();
            synchronized (c1072551z) {
                c1072551z.A01 = anonymousClass526;
            }
        }
    }

    public synchronized ColorStateList A03(Context context, int i) {
        return this.A00.A04(context, i);
    }
}
