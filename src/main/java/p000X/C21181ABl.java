package p000X;

import android.content.Context;
import android.content.ReceiverCallNotAllowedException;
import android.view.WindowManager;
import com.facebook.user.model.User;

/* renamed from: X.ABl, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21181ABl implements U9U {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C209479xd A01;
    public final /* synthetic */ C8BT A02;
    public final /* synthetic */ boolean A03;

    public C21181ABl(Context context, C209479xd c209479xd, C8BT c8bt, boolean z) {
        this.A00 = context;
        this.A02 = c8bt;
        this.A01 = c209479xd;
        this.A03 = z;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        C78343kV.A03.A06("RtcCallerWarningHelperImpl", "Failed to fetch user for caller warning dialog", C18N.A1Z());
        this.A01.A01();
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        String string = user.A0a.firstName;
        if (string == null && "page".equals(user.A1Z)) {
            string = this.A00.getString(2132019664);
        }
        C8BT c8bt = this.A02;
        C93784aG c93784aG = (C93784aG) C273418w.A0D(c8bt.A02);
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        c23061AwOA04.A0P(C18O.A0f(context, string, 2132019666));
        c23061AwOA04.A0J(C18O.A0f(context, string, 2132019662));
        String string2 = context.getString(2132019663);
        C209479xd c209479xd = this.A01;
        c23061AwOA04.A0E(new A6b(c209479xd, 2), string2);
        c23061AwOA04.A0G(new A6b(c209479xd, 3), context.getString(2132019665));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
        dialogInterfaceC37358HogA0L.setOnCancelListener(new Jv5(c209479xd, 4));
        dialogInterfaceC37358HogA0L.setOnDismissListener(new DialogInterfaceOnDismissListenerC21090A6y(c8bt, this.A03));
        try {
            dialogInterfaceC37358HogA0L.show();
        } catch (ReceiverCallNotAllowedException | WindowManager.BadTokenException | SecurityException unused) {
            C78343kV.A03.A06("RtcCallerWarningHelperImpl", "Failed to show dialog", new Object[0]);
            c209479xd.A01();
        }
    }
}
