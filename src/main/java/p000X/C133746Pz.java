package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Pz */
/* loaded from: classes4.dex */
public final class C133746Pz {
    public final Context A00;
    public final C0M4 A01 = new C271818c(67584);

    @NeverInline
    public C133746Pz(Context context) {
        this.A00 = context;
    }

    private C155767Pb A00(C152387Av c152387Av, boolean z) {
        Context applicationContext = this.A00;
        Activity activity = (Activity) AnonymousClass039.A00(applicationContext, Activity.class);
        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
            return null;
        }
        CharSequence string = c152387Av.A02;
        if (string == null) {
            Object[] objArr = c152387Av.A04;
            int i = c152387Av.A01;
            string = objArr != null ? applicationContext.getString(i, objArr) : applicationContext.getString(i);
        }
        int i2 = string.length() > 60 ? 1 : 0;
        if (Build.VERSION.SDK_INT < 30) {
            applicationContext = applicationContext.getApplicationContext();
        }
        Toast toastMakeText = Toast.makeText(applicationContext, string, i2);
        int i3 = c152387Av.A00;
        if (i3 != 0) {
            toastMakeText.setGravity(i3, 0, 0);
        }
        toastMakeText.show();
        if (z) {
            C206379qd c206379qd = (C206379qd) this.A01.get();
            String className = c152387Av.A03;
            if (className == null) {
                className = new Throwable().getStackTrace()[2].getClassName();
            }
            C2R7 c2r7 = new C2R7("error");
            c2r7.A0E("message", string.toString());
            c2r7.A0E(C18M.A00(15), C18O.A0e());
            if (className != null) {
                c2r7.A0E("pigeon_reserved_keyword_module", className);
            }
            C35291fi c35291fi = (C35291fi) c206379qd.A00.get();
            if (C152647Ca.A00 == null) {
                synchronized (C152647Ca.class) {
                    if (C152647Ca.A00 == null) {
                        C152647Ca.A00 = new C152647Ca(c35291fi);
                    }
                }
            }
            C152647Ca.A00.A03(c2r7);
        }
        C155767Pb c155767Pb = new C155767Pb();
        c155767Pb.A00 = toastMakeText;
        return c155767Pb;
    }

    @NeverInline
    public C155767Pb A01(C152387Av c152387Av) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(this.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return A00(c152387Av, false);
    }

    @NeverInline
    public void A02(C152387Av c152387Av) {
        AbstractC93744aC.A17(this.A00);
        A00(c152387Av, true);
    }
}
