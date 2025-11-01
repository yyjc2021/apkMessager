package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2m.logging.McomThreadIds;

/* loaded from: classes5.dex */
public final class A6Z implements DialogInterface.OnCancelListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C6WP A01;
    public final /* synthetic */ McomThreadIds A02;

    public A6Z(FbUserSession fbUserSession, C6WP c6wp, McomThreadIds mcomThreadIds) {
        this.A01 = c6wp;
        this.A00 = fbUserSession;
        this.A02 = mcomThreadIds;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((C135256Vv) this.A01.A07.get()).A03(C0RG.A09, this.A02.A05);
    }
}
