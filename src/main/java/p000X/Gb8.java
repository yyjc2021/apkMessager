package p000X;

import android.view.MenuItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class Gb8 implements InterfaceC44202Ksk {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C2w4 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C34662GdG A05;
    public final /* synthetic */ C32632FSf A06;
    public final /* synthetic */ User A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ Function0 A0A;

    public Gb8(C2w4 c2w4, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, C34662GdG c34662GdG, C32632FSf c32632FSf, User user, String str, List list, Function0 function0, int i) {
        this.A09 = list;
        this.A06 = c32632FSf;
        this.A02 = fbUserSession;
        this.A07 = user;
        this.A01 = c2w4;
        this.A08 = str;
        this.A00 = i;
        this.A05 = c34662GdG;
        this.A0A = function0;
        this.A03 = c273418w;
        this.A04 = c273418w2;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        int i;
        String str;
        for (C34219GDc c34219GDc : this.A09) {
            if (menuItem != null && (i = c34219GDc.A00) == menuItem.getItemId()) {
                this.A06.A00.A00.Bxp(i);
                G7Y g7y = (G7Y) C273418w.A0D(this.A03);
                String strA1H = ECF.A1H(this.A07);
                C2w4 c2w4 = this.A01;
                String str2 = this.A08;
                int i2 = this.A00;
                Integer numValueOf = Integer.valueOf(i2);
                String str3 = g7y.A00;
                if (str3 != null) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msg_contact_long_press_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("long_press_session_id", str3);
                        c62112rgA0A.A6X("target_id", C18O.A0c(strA1H));
                        String strA00 = G7Y.A00(str2);
                        if (strA00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC93734aB.A1M(c62112rgA0A, strA00);
                        c62112rgA0A.A7f("action", "click");
                        c62112rgA0A.A5q(c2w4, "presence_type");
                        switch (i) {
                            case 1:
                                str = "view_profile";
                                break;
                            case 2:
                                str = "message";
                                break;
                            case 3:
                                str = "audio_call";
                                break;
                            case 4:
                                str = "video_call";
                                break;
                            case 5:
                                str = "block_contact";
                                break;
                            case 6:
                                str = "report_contact";
                                break;
                            case 7:
                                str = "share_contact";
                                break;
                            case 8:
                                str = "hide_contact";
                                break;
                            default:
                                str = null;
                                break;
                        }
                        c62112rgA0A.A7f("item", str);
                        c62112rgA0A.A6X("position", numValueOf != null ? C18N.A0l(i2) : null);
                        c62112rgA0A.Beo();
                    }
                }
                ((C34221GDe) C273418w.A0D(this.A04)).A03(strA1H, i);
                this.A05.A01();
                Function0 function0 = this.A0A;
                if (function0 == null) {
                    return true;
                }
                function0.invoke();
                return true;
            }
        }
        return false;
    }
}
