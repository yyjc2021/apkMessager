package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class NQh implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C58462jc A02;
    public final /* synthetic */ InterfaceC162387ie A03;
    public final /* synthetic */ C6W6 A04;

    public NQh(Context context, FbUserSession fbUserSession, C58462jc c58462jc, InterfaceC162387ie interfaceC162387ie, C6W6 c6w6) {
        this.A04 = c6w6;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = c58462jc;
        this.A03 = interfaceC162387ie;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C6W6 c6w6 = this.A04;
        C6W6.A00(this.A00, this.A01, this.A02, this.A03, c6w6);
    }
}
