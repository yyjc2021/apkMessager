package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JWG {
    public DialogC37024HhJ A00;
    public final C27831D8n A01 = (C27831D8n) AbstractC272018e.A05(83224);

    public final void A00(C48177MvN c48177MvN) {
        DialogC37024HhJ dialogC37024HhJ;
        Context context = c48177MvN.A00;
        if (context == null || c48177MvN.A06 == null || c48177MvN.A05 == null || c48177MvN.A01 == null) {
            return;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        LithoView lithoView = new LithoView(c41681s6A0L);
        DialogC37024HhJ dialogC37024HhJ2 = this.A00;
        if (dialogC37024HhJ2 != null) {
            dialogC37024HhJ2.dismiss();
        }
        C41804Jnv c41804Jnv = new C41804Jnv(c48177MvN.A00);
        c41804Jnv.A09(lithoView);
        DialogC37024HhJ dialogC37024HhJA00 = c41804Jnv.A00();
        this.A00 = dialogC37024HhJA00;
        dialogC37024HhJA00.setCanceledOnTouchOutside(false);
        DialogC37024HhJ dialogC37024HhJ3 = this.A00;
        if (dialogC37024HhJ3 != null) {
            dialogC37024HhJ3.setOnCancelListener(new Jv5(c48177MvN, 3));
        }
        InterfaceC78183kB interfaceC78183kB = c48177MvN.A02;
        String str = c48177MvN.A06;
        String str2 = c48177MvN.A03;
        String str3 = c48177MvN.A05;
        String str4 = c48177MvN.A04;
        InterfaceC44459Kx1 interfaceC44459Kx1 = c48177MvN.A01;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(c41681s6A0L.A0C);
        IUC iuc = new IUC();
        IIY iiy = new IIY(iuc, c41681s6A0L, 0, 0);
        String[] strArr = {"callback", "fbUserSession", "positiveButtonText", "titleText"};
        iiy.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        iiy.A02 = bitSetA1D;
        iiy.A01 = iuc;
        iiy.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iuc.A00 = fbUserSessionA0N;
        bitSetA1D.set(1);
        iuc.A02 = interfaceC78183kB;
        iuc.A06 = str;
        bitSetA1D.set(3);
        iuc.A03 = str2;
        iuc.A05 = str3;
        bitSetA1D.set(2);
        iuc.A04 = str4;
        iuc.A01 = interfaceC44459Kx1;
        AbstractC93744aC.A1G(iiy, bitSetA1D, strArr, 0, 4);
        ECI.A1N(iiy.A01, c41681s6A0L, lithoView);
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || (dialogC37024HhJ = this.A00) == null) {
            return;
        }
        dialogC37024HhJ.show();
    }
}
