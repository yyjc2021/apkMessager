package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G9Y {
    public final GIB A01 = (GIB) AbstractC272018e.A05(101146);
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(FbUserSession fbUserSession, String str, String str2) {
        GmR gmR = new GmR(this);
        String strA00 = C18M.A00(2142);
        FXF fxf = new FXF();
        fxf.A01 = strA00;
        fxf.A02 = "snacks_actions";
        fxf.A00 = gmR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        G91 g91 = new G91();
        g91.A00("thread_id", str2);
        g91.A00("item_type", str);
        g91.A00("action_detail", "click");
        GIB.A00(g91, fbUserSession, fxf, this.A01);
    }
}
