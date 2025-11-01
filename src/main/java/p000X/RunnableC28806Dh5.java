package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.Dh5 */
/* loaded from: classes6.dex */
public final class RunnableC28806Dh5 implements Runnable {
    public static final String __redex_internal_original_name = "MemoriesThreadOptOutFragment$setComponent$1";
    public final /* synthetic */ C25710C6h A00;
    public final /* synthetic */ C27357CtL A01;
    public final /* synthetic */ List A02;

    public RunnableC28806Dh5(C25710C6h c25710C6h, C27357CtL c27357CtL, List list) {
        this.A00 = c25710C6h;
        this.A01 = c27357CtL;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C25710C6h c25710C6h = this.A00;
        LithoView lithoView = c25710C6h.A02;
        if (lithoView != null) {
            Context context = c25710C6h.A00;
            if (context == null) {
                str = "context";
            } else {
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                C27357CtL c27357CtL = this.A01;
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25710C6h);
                FbUserSession fbUserSession = c25710C6h.A01;
                if (fbUserSession != null) {
                    List list = this.A02;
                    C29996E4l c29996E4l = new C29996E4l(c25710C6h, 27);
                    C24380Ber c24380Ber = new C24380Ber();
                    c24380Ber.A01 = migColorSchemeA0k;
                    c24380Ber.A00 = fbUserSession;
                    c24380Ber.A02 = list;
                    c24380Ber.A03 = c29996E4l;
                    AbstractC22358AkJ.A1F(c24380Ber, c41681s6A0L, lithoView, c25710C6h, c27357CtL);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
