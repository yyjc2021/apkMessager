package p000X;

import android.net.Uri;

/* renamed from: X.Ap8 */
/* loaded from: classes6.dex */
public final class C22646Ap8 {
    public static final C22641Ap3 A00(C22645Ap7 c22645Ap7, JKm jKm) {
        String string;
        C24750yX.A0G(c22645Ap7, 0);
        Object obj = c22645Ap7.A04.A00;
        if (obj == null || (string = obj.toString()) == null) {
            return null;
        }
        String str = c22645Ap7.A0I;
        C46118Lqn c46118Lqn = new C46118Lqn(str, str, c22645Ap7.A0D, c22645Ap7.A0J);
        Uri uri = c22645Ap7.A03;
        return new C22641Ap3(uri, c22645Ap7.A02, uri, jKm, c46118Lqn, string, null, c22645Ap7.A00, false);
    }
}
