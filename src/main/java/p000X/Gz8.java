package p000X;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class Gz8 implements InterfaceC44461Kx3 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C41681s6 A02;

    public Gz8(FbUserSession fbUserSession, C273418w c273418w, C41681s6 c41681s6) {
        this.A00 = fbUserSession;
        this.A02 = c41681s6;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC44461Kx3
    public boolean Bup(ClickableSpan clickableSpan, View view) {
        String url;
        String str;
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = this.A02;
        C140926iV c140926iVA0K = ECH.A0K(this.A01);
        if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
            String strA01 = new C03L("[^a-zA-Z0-9_]").A01(url, "");
            int iHashCode = strA01.hashCode();
            if (iHashCode != 841121026) {
                if (iHashCode != 1376469481) {
                    if (iHashCode == 1699425543 && strA01.equals("ACCEPTABLE_USE_POLICY")) {
                        str = "https://www.workplace.com/legal/FB_Work_AUP";
                        try {
                            c140926iVA0K.A0M(C41681s6.A00(c41681s6), AbstractC93734aB.A0G(str), fbUserSession, "WorkLobbyGuestDisclaimerComponentSpec.processClickableSpan");
                            return true;
                        } catch (Exception e) {
                            AbstractC19000nL.A04("WorkLobbyGuestDisclaimerComponentSpec", "Failed to process clickable span for work lobby disclaimer", e);
                            return false;
                        }
                    }
                } else if (strA01.equals("PRIVACY_POLICY")) {
                    str = "https://www.workplace.com/legal/Workplace_Standard_Privacy";
                    c140926iVA0K.A0M(C41681s6.A00(c41681s6), AbstractC93734aB.A0G(str), fbUserSession, "WorkLobbyGuestDisclaimerComponentSpec.processClickableSpan");
                    return true;
                }
            } else if (strA01.equals("COOKIES_POLICY")) {
                str = "https://www.workplace.com/legal/WP_Work_Cookies";
                c140926iVA0K.A0M(C41681s6.A00(c41681s6), AbstractC93734aB.A0G(str), fbUserSession, "WorkLobbyGuestDisclaimerComponentSpec.processClickableSpan");
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC44461Kx3
    public boolean CDS(C66H c66h) {
        return false;
    }
}
