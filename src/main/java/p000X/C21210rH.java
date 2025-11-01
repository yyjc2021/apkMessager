package p000X;

import android.content.Context;
import com.facebook.secure.securewebview.SecureWebView;
import java.util.List;

/* renamed from: X.0rH */
/* loaded from: classes.dex */
public final class C21210rH {
    public final List A01 = AnonymousClass001.A0t();
    public final List A00 = AnonymousClass001.A0t();

    public static Context A00(Context context, SecureWebView secureWebView) {
        C21210rH c21210rH = new C21210rH();
        List list = c21210rH.A00;
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("https");
        AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        C24750yX.A0C(abstractC18500mLA00);
        list.add(abstractC18500mLA00);
        secureWebView.A01 = c21210rH.A01();
        secureWebView.A02 = "SecureWebView";
        return context.getApplicationContext();
    }

    public final C21180rE A01() {
        return new C21180rE(new AnonymousClass154(), new C21230rJ(), this.A01, this.A00);
    }

    public final void A02() {
        List list = this.A00;
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("http", "https");
        AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        C24750yX.A0C(abstractC18500mLA00);
        list.add(abstractC18500mLA00);
    }
}
