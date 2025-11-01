package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.5w9 */
/* loaded from: classes4.dex */
public final class C125865w9 {
    public final Context A00;
    public final C1SJ A01;
    public final C0NH A02;
    public final C125875wA A03;
    public final InterfaceC12750aj A04;

    public C125865w9(Context context) {
        C125875wA c125875wA = (C125875wA) AbstractC272018e.A07(context, 49310);
        C44825L7h c44825L7h = new C44825L7h(this, 13);
        C1SJ c1sj = (C1SJ) C272118f.A01(16618);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A00 = context;
        this.A03 = c125875wA;
        this.A04 = c44825L7h;
        this.A01 = c1sj;
        this.A02 = c0nh;
    }

    public static boolean A00(Context context) {
        Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
        return ((activity == null || activity.isFinishing() || activity.isDestroyed()) && AnonymousClass039.A00(context, InterfaceC161387h2.class) == null) ? false : true;
    }

    public DialogInterfaceC37358Hog A01(Context context, GRP grp) {
        String string;
        LK0 lk0;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        ServiceException serviceException = grp.A03;
        if ((serviceException == null || (string = this.A03.A00(serviceException, false, false)) == null) && (string = grp.A04) == null) {
            string = this.A00.getString(2132023194);
        }
        if (!A00(context)) {
            throw new OKE("ErrorDialogBuilder should only be used with an Activity context or a context that implements CustomDialogHostContext");
        }
        DialogInterface.OnClickListener a6d = grp.A02;
        if (a6d == null) {
            a6d = new A6d(grp, this, 6);
        }
        GTW gtw = new GTW(1, fbUserSessionA0N, grp, this);
        int i = grp.A00;
        if (i == -1) {
            C24750yX.A0G(context, 1);
            lk0 = new LK0(context, 0);
        } else {
            lk0 = new LK0(context, i);
        }
        lk0.A0P(grp.A05);
        lk0.A0J(string);
        lk0.A0G(a6d, context.getString(2132021612));
        lk0.A06(null);
        if (serviceException != null && this.A04.get() != C02Q.PUBLIC) {
            lk0.A0F(gtw, context.getString(2132031637));
        }
        this.A01.A0G("error_dialog", null, true);
        return lk0.A03();
    }

    @Deprecated
    public DialogInterfaceC37358Hog A02(GRP grp) {
        return A01(this.A00, grp);
    }

    public GRP A03(int i) {
        GD1 gd1A00 = GRP.A00(this.A00);
        gd1A00.A00(i);
        return new GRP(gd1A00);
    }

    public GRP A04(ServiceException serviceException) {
        GD1 gd1A00 = GRP.A00(this.A00);
        gd1A00.A03 = serviceException;
        return new GRP(gd1A00);
    }

    public C125865w9(Context context, C1SJ c1sj, C0NH c0nh, C125875wA c125875wA, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = context;
        this.A03 = c125875wA;
        this.A04 = interfaceC12750aj;
        this.A01 = c1sj;
        this.A02 = c0nh;
    }
}
