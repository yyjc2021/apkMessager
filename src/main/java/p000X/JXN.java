package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.List;

/* loaded from: classes8.dex */
public final class JXN {
    public Resources A00;
    public FbTextView A01;
    public JFW A02;
    public C115545c3 A03;
    public C6IC A04;
    public L6Q A05;
    public AnonymousClass899 A06;
    public C40874JWa A07;
    public J5M A08;
    public C40885JWo A09;
    public String A0A;
    public String A0B;
    public String A0C;

    public static final List A00(JXN jxn) {
        List listAah;
        L6Q l6q = jxn.A05;
        if (l6q != null && (listAah = l6q.Aah()) != null) {
            return listAah;
        }
        AnonymousClass899 anonymousClass899 = jxn.A06;
        if (anonymousClass899 != null) {
            J5M j5m = jxn.A08;
            List listA08 = anonymousClass899.A08(j5m.A00, j5m.A02);
            if (listA08 != null) {
                return listA08;
            }
        }
        return AnonymousClass001.A0t();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, String str) {
        C6I3 c6i3A04;
        int iA00;
        C6I3 c6i3A042;
        C24750yX.A0G(str, 1);
        String str2 = this.A0A;
        this.A0A = str;
        FbTextView fbTextView = this.A01;
        if (fbTextView != null) {
            fbTextView.setText(str);
        }
        this.A09.A00(str);
        C40874JWa c40874JWa = this.A07;
        if (c40874JWa != null) {
            c40874JWa.A01(str);
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "video_player_control_gear_quality_selection_tap");
        if (c62112rgA0A.isSampled()) {
            L6Q l6q = this.A05;
            PlayerOrigin playerOriginB6J = l6q != null ? l6q.B6J() : this.A08.A00;
            c62112rgA0A.A7f("event", "gear_quality_selection_tap");
            String str3 = "";
            c62112rgA0A.A7f("video_plugin_session_id", "");
            L6Q l6q2 = this.A05;
            if (l6q2 != null) {
                c6i3A042 = l6q2.B6N();
            } else {
                AnonymousClass899 anonymousClass899 = this.A06;
                if (anonymousClass899 != null) {
                    c6i3A042 = anonymousClass899.A04();
                }
                c62112rgA0A.A7f("surface", str3);
                c62112rgA0A.A7f("ui_signature", this.A0C);
                c62112rgA0A.A7f(TraceFieldType.VideoId, this.A08.A02);
                c62112rgA0A.A7f("selection", str);
                c62112rgA0A.A7f("player_origin", playerOriginB6J == null ? playerOriginB6J.A00 : "");
                if (playerOriginB6J != null || (str = playerOriginB6J.A01) == null) {
                    String str4 = "";
                }
                c62112rgA0A.A7f("player_suborigin", str4);
                c62112rgA0A.Beo();
            }
            if (c6i3A042 != null) {
                str3 = c6i3A042.value;
            }
            c62112rgA0A.A7f("surface", str3);
            c62112rgA0A.A7f("ui_signature", this.A0C);
            c62112rgA0A.A7f(TraceFieldType.VideoId, this.A08.A02);
            c62112rgA0A.A7f("selection", str);
            c62112rgA0A.A7f("player_origin", playerOriginB6J == null ? playerOriginB6J.A00 : "");
            if (playerOriginB6J != null) {
                String str42 = "";
                c62112rgA0A.A7f("player_suborigin", str42);
                c62112rgA0A.Beo();
            }
        }
        L6Q l6q3 = this.A05;
        if (l6q3 != null || this.A06 != null) {
            C115545c3 c115545c3 = this.A03;
            J5M j5m = this.A08;
            String str5 = j5m.A02;
            C77173i9 c77173i9 = j5m.A01;
            PlayerOrigin playerOriginB6J2 = l6q3 != null ? l6q3.B6J() : j5m.A00;
            L6Q l6q4 = this.A05;
            if (l6q4 != null) {
                c6i3A04 = l6q4.B6N();
            } else {
                AnonymousClass899 anonymousClass8992 = this.A06;
                c6i3A04 = anonymousClass8992 != null ? anonymousClass8992.A04() : null;
            }
            L6Q l6q5 = this.A05;
            if (l6q5 != null) {
                iA00 = l6q5.Ahp();
            } else {
                AnonymousClass899 anonymousClass8993 = this.A06;
                if (anonymousClass8993 != null) {
                    J5M j5m2 = this.A08;
                    iA00 = anonymousClass8993.A00(j5m2.A00, j5m2.A02);
                } else {
                    iA00 = 0;
                }
            }
            c115545c3.A0j(fbUserSession, c6i3A04, playerOriginB6J2, c77173i9, str5, str, str2, this.A0B, iA00, j5m.A03);
        }
        C6IC c6ic = this.A04;
        if (c6ic != null) {
            boolean zEquals = "AUTO".equals(str);
            EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
            Integer num = C0RG.A0C;
            c6ic.A0A(zEquals ? new C6JX(enumC105054wK, num, "AUTO") : new C6JX(enumC105054wK, num, str));
        }
    }
}
