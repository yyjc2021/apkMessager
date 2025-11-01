package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AOe, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21476AOe implements InterfaceC44492KxZ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ AI7 A02;

    @NeverInline
    public C21476AOe(Context context, C0X0 c0x0, AI7 ai7) {
        this.A02 = ai7;
        this.A00 = context;
        this.A01 = c0x0;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C200109dD c200109dD = (C200109dD) obj;
        C24750yX.A0G(c200109dD, 0);
        AI7 ai7 = this.A02;
        View view = ai7.A00;
        if (view != null) {
            Context context = this.A00;
            C0X0 c0x0 = this.A01;
            FbUserSession fbUserSession = ai7.A01;
            MigColorScheme migColorScheme = ai7.A03;
            boolean z = c200109dD.A01;
            AbstractC204149mZ.A00(context, view, c0x0, fbUserSession, ai7.A02, migColorScheme, c200109dD.A00, z);
        }
    }
}
