package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175398Gp {
    public View A00;
    public final Context A01;

    public C175398Gp(Context context) {
        this.A01 = context;
    }

    public View A00() {
        View view = this.A00;
        if (view != null) {
            return view;
        }
        C197599Tm c197599Tm = new C197599Tm(this.A01);
        c197599Tm.A07 = C273318u.A00(164034);
        FbUserSession fbUserSessionA01 = AbstractC175878It.A01(c197599Tm, C197599Tm.__redex_internal_original_name);
        c197599Tm.A05 = fbUserSessionA01;
        c197599Tm.A06 = AbstractC29061Hl.A02(fbUserSessionA01, 67894);
        AbstractC272018e.A05(147955);
        FbUserSession fbUserSessionA012 = AbstractC175878It.A01(c197599Tm, C197599Tm.__redex_internal_original_name);
        Context context = c197599Tm.getContext();
        String strA01 = C8J1.A01(c197599Tm);
        C24750yX.A0H(fbUserSessionA012, 1, context);
        C197379Rk c197379Rk = new C197379Rk(strA01);
        c197379Rk.A02 = fbUserSessionA012;
        c197379Rk.A00 = context;
        c197379Rk.A0D = AbstractC165607oQ.A0N();
        c197379Rk.A0F = AbstractC165607oQ.A0R(context, fbUserSessionA012);
        c197379Rk.A03 = AbstractC29061Hl.A00(context, fbUserSessionA012, 66071);
        c197379Rk.A05 = AbstractC29061Hl.A02(fbUserSessionA012, 67894);
        c197379Rk.A04 = AbstractC29061Hl.A00(context, fbUserSessionA012, 68165);
        c197379Rk.A06 = AbstractC29061Hl.A00(context, fbUserSessionA012, 67469);
        c197379Rk.A07 = AbstractC29061Hl.A00(context, fbUserSessionA012, 66075);
        c197379Rk.A09 = AbstractC29061Hl.A00(context, fbUserSessionA012, 68146);
        c197379Rk.A0A = AbstractC29061Hl.A00(context, fbUserSessionA012, 66476);
        c197379Rk.A0B = AbstractC29061Hl.A00(context, fbUserSessionA012, 66477);
        c197379Rk.A0C = AbstractC29061Hl.A00(context, fbUserSessionA012, 68132);
        c197379Rk.A0E = AbstractC29061Hl.A00(context, fbUserSessionA012, 66483);
        c197379Rk.A08 = C273318u.A01(context, 66848);
        new C271918d(context, 147922).get();
        c197379Rk.A0H = new C41637Jkt(fbUserSessionA012, context);
        c197379Rk.A0I = new C188478uY(c197379Rk, 10);
        c197379Rk.A0J = new C187138rF(c197379Rk, 40);
        c197379Rk.A0G = new AnonymousClass921(c197379Rk, 1);
        c197379Rk.A01 = AnonymousClass001.A09();
        c197379Rk.A0L = new C187138rF(c197379Rk, 42);
        c197379Rk.A0K = new C187138rF(c197379Rk, 41);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197599Tm.A08 = c197379Rk;
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e06e3, c197599Tm);
        c197599Tm.setClipChildren(false);
        c197599Tm.A03 = AbstractC07540Bh.A02(c197599Tm, R.id._name_removed__res_0x7f0b136b);
        c197599Tm.A0A = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(c197599Tm, R.id._name_removed__res_0x7f0b05e5));
        c197599Tm.A04 = AbstractC07540Bh.A02(c197599Tm, R.id._name_removed__res_0x7f0b14eb);
        c197599Tm.A02 = AbstractC07540Bh.A02(c197599Tm, R.id._name_removed__res_0x7f0b0d98);
        c197599Tm.A01 = AbstractC07540Bh.A02(c197599Tm, R.id._name_removed__res_0x7f0b05bc);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c197599Tm;
        return c197599Tm;
    }
}
