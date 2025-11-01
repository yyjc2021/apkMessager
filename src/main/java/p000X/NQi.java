package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* loaded from: classes9.dex */
public final class NQi implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2802$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public NQi(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2802$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2802$t) {
            case 0:
                ((Activity) this.A01).runOnUiThread(new O7L(this));
                break;
            case 1:
                C48203Mvs c48203Mvs = (C48203Mvs) this.A00;
                ((NFx) c48203Mvs.A00.get()).A02((FbUserSession) this.A02, "opt_in_dialog", ((User) this.A03).A17, false);
                ((DialogInterface.OnClickListener) this.A01).onClick(null, 0);
                break;
            case 2:
                C48203Mvs c48203Mvs2 = (C48203Mvs) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                ((NFx) c48203Mvs2.A00.get()).A02(fbUserSession, "opt_in_dialog", ((User) this.A03).A17, true);
                C48203Mvs.A00(fbUserSession, c48203Mvs2);
                ((DialogInterface.OnClickListener) this.A01).onClick(null, 0);
                break;
            case 3:
                String strA0p = AbstractC22356AkH.A0p((EditText) this.A02);
                C27382Cty c27382Cty = (C27382Cty) this.A03;
                C5LH c5lh = (C5LH) C273418w.A0D(c27382Cty.A0D);
                EnumC118325hV enumC118325hV = (EnumC118325hV) this.A00;
                c5lh.A01(enumC118325hV, strA0p, AbstractC44813L6s.A0d(c27382Cty.A0I)).A04(new C27986DHi(this.A01, enumC118325hV, c27382Cty, strA0p, 2));
                break;
            default:
                C49827O0f c49827O0f = (C49827O0f) this.A00;
                AbstractC22354AkF.A1X(c49827O0f.A00.edit(), AbstractC29191Ia.A1N, true);
                c49827O0f.DDs((Context) this.A02, (C48265MyI) this.A01);
                break;
        }
    }
}
