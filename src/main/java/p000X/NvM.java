package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;

/* loaded from: classes9.dex */
public final class NvM implements InterfaceC50514OWg {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ LxZ A02;

    public NvM(Uri uri, LxZ lxZ, int i) {
        this.A00 = i;
        this.A01 = uri;
        this.A02 = lxZ;
    }

    @Override // p000X.InterfaceC50514OWg
    public DialogInterface.OnClickListener AwM(Context context) {
        C24750yX.A0G(context, 0);
        return new DialogInterfaceOnClickListenerC48741NQe(3, this.A01, this.A02, context);
    }

    @Override // p000X.InterfaceC50514OWg
    public String BIW(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, this.A00);
    }
}
