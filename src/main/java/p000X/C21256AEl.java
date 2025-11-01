package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.AEl */
/* loaded from: classes5.dex */
public final class C21256AEl implements InterfaceC22008Ae5 {

    /* renamed from: $t */
    public final int f788$t;
    public final Object A00;

    public C21256AEl(Object obj, int i) {
        this.f788$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x004c  */
    @Override // p000X.InterfaceC22008Ae5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        boolean z;
        switch (this.f788$t) {
            case 0:
                C24750yX.A0G(c41681s6, 0);
                C9N4 c9n4 = (C9N4) this.A00;
                C32998Fgy c32998Fgy = c9n4.A03;
                String strA00 = AbstractC22351AkC.A00(64);
                Uri uriA0F = AbstractC93734aB.A0F(AbstractC10760Rg.A0Z(strA00, c32998Fgy.A01));
                if (AbstractC139826gX.A00(uriA0F) != null || AbstractC139826gX.A05(uriA0F) || AbstractC139826gX.A03(uriA0F) || AbstractC139826gX.A02(uriA0F) || AbstractC83543uH.A00(uriA0F)) {
                    z = true;
                } else {
                    z = false;
                    if (AbstractC83543uH.A02(uriA0F)) {
                    }
                }
                if (!z) {
                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("invalid_reel_uri", 817890933);
                    String str = c32998Fgy.A01;
                    if (str == null) {
                        str = StrictModeDI.empty;
                    }
                    interfaceC09250JqACl.A8c("reel_url", str);
                    interfaceC09250JqACl.report();
                    C18960nH.A0E("SuggestedReelListComponentSpec", AbstractC10760Rg.A0Z("Invalid Reel Uri=", c32998Fgy.A01));
                    break;
                } else {
                    GQO gqo = (GQO) C273418w.A0D(c9n4.A01);
                    Context contextA00 = C41681s6.A00(c41681s6);
                    FbUserSession fbUserSession = c9n4.A00;
                    boolean zA02 = gqo.A02(contextA00, AbstractC93734aB.A0F(AbstractC10760Rg.A0Z(strA00, c32998Fgy.A01)), fbUserSession, C0RG.A0O, null);
                    String str2 = c32998Fgy.A01;
                    if (!zA02) {
                        C18960nH.A0E("SuggestedReelListComponentSpec", AbstractC10760Rg.A0k("Did not open reel ", str2, " in fb4a, so opening in browser"));
                        ((C187228rQ) C273418w.A0D(c9n4.A02)).A04(contextA00, AbstractC93734aB.A0F(AbstractC10760Rg.A0Z(strA00, c32998Fgy.A01)), fbUserSession, EnumC93794aH.A0z);
                        break;
                    }
                }
                break;
            case 1:
                ((InterfaceC44561Kyh) this.A00).BsC();
                break;
            case 2:
                ((InterfaceC44561Kyh) this.A00).CMN();
                break;
            default:
                ((InterfaceC44561Kyh) this.A00).CSU();
                break;
        }
    }
}
