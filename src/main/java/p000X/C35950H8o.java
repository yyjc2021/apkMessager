package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.H8o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35950H8o implements C4LW {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ View A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ FbUserSession A05;
    public final /* synthetic */ GIY A06;
    public final /* synthetic */ C35465Gsm A07;
    public final /* synthetic */ MigColorScheme A08;
    public final /* synthetic */ MigColorScheme A09;

    public C35950H8o(Context context, Context context2, View view, View view2, FbUserSession fbUserSession, FbUserSession fbUserSession2, GIY giy, C35465Gsm c35465Gsm, MigColorScheme migColorScheme, MigColorScheme migColorScheme2) {
        this.A06 = giy;
        this.A07 = c35465Gsm;
        this.A04 = fbUserSession;
        this.A00 = context;
        this.A08 = migColorScheme;
        this.A02 = view;
        this.A05 = fbUserSession2;
        this.A01 = context2;
        this.A09 = migColorScheme2;
        this.A03 = view2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        GIY giy = this.A06;
        DialogC37896Hzm dialogC37896Hzm = giy.A00;
        if (dialogC37896Hzm != null && dialogC37896Hzm.isShowing()) {
            try {
                dialogC37896Hzm.dismiss();
            } catch (IllegalArgumentException unused) {
            }
            giy.A00 = null;
        }
        GIY.A00(this.A01, this.A03, this.A09);
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        GIY giy = this.A06;
        DialogC37896Hzm dialogC37896Hzm = giy.A00;
        if (dialogC37896Hzm != null && dialogC37896Hzm.isShowing()) {
            try {
                dialogC37896Hzm.dismiss();
            } catch (IllegalArgumentException unused) {
            }
            giy.A00 = null;
        }
        if (AbstractC22359AkK.A1Y(obj)) {
            this.A07.A01();
            return;
        }
        GIY.A00(this.A00, this.A02, this.A08);
    }
}
