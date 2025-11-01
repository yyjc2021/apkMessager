package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3N8 */
/* loaded from: classes2.dex */
public final class C3N8 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f300$t;
    public final Object A00;
    public final Object A01;

    public C3N8(Object obj, Object obj2, int i) {
        this.f300$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f300$t != 0) {
            iA05 = C0DX.A05(1105745662);
            C48562By c48562By = (C48562By) this.A01;
            C18Q.A0B(c48562By.A09).A05((FbUserSession) this.A00);
            i = 2049001434;
        } else {
            iA05 = C0DX.A05(374453920);
            C2C0 c2c0 = (C2C0) this.A01;
            C18Q.A0B(c2c0.A08).A05((FbUserSession) this.A00);
            i = 1315578846;
        }
        C0DX.A0B(i, iA05);
    }
}
