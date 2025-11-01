package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class A6Y implements DialogInterface.OnCancelListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C6WO A01;
    public final /* synthetic */ String A02;

    public A6Y(FbUserSession fbUserSession, C6WO c6wo, String str) {
        this.A01 = c6wo;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((C135256Vv) this.A01.A03.get()).A03(C0RG.A02, this.A02);
    }
}
