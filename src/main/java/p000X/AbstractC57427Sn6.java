package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Sn6 */
/* loaded from: classes11.dex */
public abstract class AbstractC57427Sn6 {
    public static final C58755Tc7 A00(Context context) {
        float f = AbstractC165617oR.A0A(context).fontScale;
        float fA05 = AbstractC36438HSt.A05(context);
        U9I u9iA00 = QYD.A00.A00(f);
        U9I u9i = u9iA00;
        if (u9iA00 == null) {
            C58759TcC c58759TcC = new C58759TcC();
            c58759TcC.A00 = f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u9i = c58759TcC;
        }
        C58755Tc7 c58755Tc7 = new C58755Tc7();
        c58755Tc7.A00 = fA05;
        c58755Tc7.A01 = f;
        c58755Tc7.A02 = u9i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58755Tc7;
    }
}
