package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class NFN {
    public final Context A00;
    public final C0M4 A02;
    public final C0M4 A03;
    public final NH0 A04;
    public final InterfaceC12750aj A06;
    public final C0M4 A01 = C271918d.A00(115335);
    public final C0M4 A05 = C271818c.A00(132789);

    public NFN() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        C27801Bb c27801BbA0U = ECF.A0U(contextA00, 132801);
        this.A03 = ECF.A0U(contextA00, 132780);
        this.A02 = ECF.A0U(contextA00, 132782);
        this.A06 = new C44818L6z(this, 36);
        this.A04 = ((C47838Mp9) c27801BbA0U.get()).A00;
    }

    public static void A00(NFN nfn) {
        DialogC37024HhJ dialogC37024HhJ = ((JWG) nfn.A01.get()).A00;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.dismiss();
        }
        C0M4 c0m4 = nfn.A05;
        if (((C48412N3v) c0m4.get()).A0H) {
            ((C48412N3v) c0m4.get()).A03();
        }
    }

    public C48177MvN A01(Context context, FbUserSession fbUserSession, InterfaceC50565OYz interfaceC50565OYz, String str) {
        C49778Nyh c49778Nyh = new C49778Nyh(fbUserSession, this, (C46935MWz) C28231Dh.A01(this.A00, 132694), interfaceC50565OYz, str);
        C48215Mw4 c48215Mw4 = this.A04.A09;
        String str2 = c48215Mw4 == null ? null : c48215Mw4.A0i;
        C35876H5o c35876H5oA00 = Platform.stringIsNullOrEmpty(str2) ? null : ((C34143G8v) this.A06.get()).A00(C0C4.A04(str2), ImmutableList.builder().build());
        String str3 = c48215Mw4 == null ? "" : c48215Mw4.A0g;
        C48177MvN c48177MvN = new C48177MvN();
        c48177MvN.A00 = context;
        c48177MvN.A02 = c35876H5oA00;
        c48177MvN.A06 = C18O.A0f(context, str3, 2132031293);
        c48177MvN.A03 = C18O.A0f(context, str3, 2132031290);
        c48177MvN.A05 = context.getString(2132031292);
        c48177MvN.A04 = context.getString(2132031291);
        c48177MvN.A01 = c49778Nyh;
        return c48177MvN;
    }
}
