package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class K06 implements View.OnClickListener {
    public final Drawable A00;
    public final DialogC37892Hzi A01;
    public final C273418w A03;
    public final JXN A04;
    public final Context A05;
    public final InterfaceC44138Kri A08;
    public final boolean A09;
    public final HTL A06 = AbstractC22355AkG.A0H(424);
    public final C0M4 A07 = C273318u.A00(148472);
    public final C0M4 A02 = C273518x.A00(99111);

    public K06(Context context, Drawable drawable, InterfaceC44138Kri interfaceC44138Kri, JXN jxn, boolean z) {
        this.A05 = context;
        this.A03 = AbstractC36436HSr.A0f(context);
        this.A01 = new DialogC37891Hzh(context, jxn);
        this.A00 = drawable;
        this.A09 = z;
        this.A04 = jxn;
        this.A08 = interfaceC44138Kri;
    }

    private final void A00(FbUserSession fbUserSession, C37905Hzv c37905Hzv, String str, String str2) {
        InterfaceC44227Kt9 interfaceC44227Kt9;
        EnumC39804IvB enumC39804IvBA00;
        int i;
        int i2;
        JXN jxn = this.A04;
        MenuItemC42184Jz3 menuItemC42184Jz3Add = c37905Hzv.add(str);
        if (JFZ.A00(str) != null && (enumC39804IvBA00 = JFZ.A00(str)) != null) {
            int iOrdinal = enumC39804IvBA00.ordinal();
            if (iOrdinal == 2) {
                i = 2132035223;
                i2 = 2132035224;
            } else if (iOrdinal == 0) {
                i = 2132035232;
                i2 = 2132035233;
            } else if (iOrdinal == 1) {
                i = 2132035234;
                i2 = 2132035235;
            } else if (iOrdinal == 3) {
                i = 2132035230;
                i2 = 2132035229;
            }
            MenuItemC42184Jz3.A01(menuItemC42184Jz3Add, i, true);
            menuItemC42184Jz3Add.A06(ECG.A0v(MenuItemC42184Jz3.A00(menuItemC42184Jz3Add), i2));
        }
        if (!C18N.A1X(C1CO.A09(this.A07), 36310881883260550L)) {
            str2 = jxn.A0A;
        }
        if (C24750yX.areEqual(str, str2)) {
            if (!menuItemC42184Jz3Add.A0C) {
                menuItemC42184Jz3Add.A0C = true;
                Menu menu = menuItemC42184Jz3Add.A03;
                if ((menu instanceof InterfaceC44227Kt9) && (interfaceC44227Kt9 = (InterfaceC44227Kt9) menu) != null) {
                    interfaceC44227Kt9.CAH(menuItemC42184Jz3Add);
                }
            }
            menuItemC42184Jz3Add.A03(this.A00);
        }
        menuItemC42184Jz3Add.A04 = new MenuItemOnMenuItemClickListenerC42178Jyx(this, fbUserSession, 4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        C6I3 c6i3A04;
        int i;
        String str;
        int iA05 = C0DX.A05(-911716562);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        JXN jxn = this.A04;
        int i2 = 0;
        C24750yX.A0G(fbUserSessionA04, 0);
        L6Q l6q = jxn.A05;
        if (l6q != null) {
            c6i3A04 = l6q.B6N();
        } else {
            AnonymousClass899 anonymousClass899 = jxn.A06;
            c6i3A04 = anonymousClass899 != null ? anonymousClass899.A04() : null;
        }
        L6Q l6q2 = jxn.A05;
        PlayerOrigin playerOriginB6J = l6q2 != null ? l6q2.B6J() : jxn.A08.A00;
        C115545c3 c115545c3 = jxn.A03;
        J5M j5m = jxn.A08;
        String str2 = j5m.A02;
        C77173i9 c77173i9 = j5m.A01;
        PlayerOrigin playerOrigin = j5m.A00;
        L6Q l6q3 = jxn.A05;
        if (l6q3 != null) {
            l6q3.Ahp();
        } else {
            AnonymousClass899 anonymousClass8992 = jxn.A06;
            if (anonymousClass8992 != null) {
                anonymousClass8992.A00(playerOrigin, str2);
            }
        }
        c115545c3.A0k(fbUserSessionA04, c6i3A04, playerOrigin, c77173i9, str2, jxn.A0B, j5m.A03);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "video_player_control_gear_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", "gear_tap");
            c62112rgA0A.A7f("video_plugin_session_id", "");
            c62112rgA0A.A7f("surface", c6i3A04 != null ? c6i3A04.value : "");
            c62112rgA0A.A7f("ui_signature", jxn.A0C);
            c62112rgA0A.A7f(TraceFieldType.VideoId, str2);
            c62112rgA0A.A7f("player_origin", playerOriginB6J != null ? playerOriginB6J.A00 : "");
            if (playerOriginB6J == null || (str = playerOriginB6J.A01) == null) {
                str = "";
            }
            c62112rgA0A.A7f("player_suborigin", str);
            c62112rgA0A.Beo();
        }
        String str3 = "AUTO";
        if (this.A09) {
            if (JXN.A00(jxn).isEmpty()) {
                i = -1767007743;
            } else {
                String str4 = jxn.A0A;
                if ("AUTO".equals(str4)) {
                    str3 = (String) JXN.A00(jxn).get(i2);
                    if (str3 != null) {
                        jxn.A01(fbUserSessionA04, str3);
                    }
                } else {
                    int iIndexOf = JXN.A00(jxn).indexOf(str4);
                    if (iIndexOf == -1) {
                        C18960nH.A0G(K06.class.getName(), "The currentResolution is not present in the list of qualities");
                        i = -1736645825;
                    } else {
                        if (iIndexOf != AbstractC22353AkE.A05(JXN.A00(jxn), 1)) {
                            i2 = iIndexOf + 1;
                            str3 = (String) JXN.A00(jxn).get(i2);
                            if (str3 != null) {
                            }
                        }
                        jxn.A01(fbUserSessionA04, str3);
                    }
                }
            }
            C0DX.A0B(i, iA05);
        }
        C37905Hzv c37905HzvA0B = this.A06.A0B(this.A05);
        C40885JWo c40885JWo = (C40885JWo) this.A02.get();
        C0M4 c0m4 = c40885JWo.A03.A00;
        c0m4.get();
        String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(c40885JWo.A02);
        if (strBGH == null || strBGH.length() == 0 || !JXN.A00(jxn).contains(strBGH)) {
            strBGH = jxn.A0A;
        }
        C24750yX.A0F(c37905HzvA0B);
        A00(fbUserSessionA04, c37905HzvA0B, "AUTO", strBGH);
        Iterator it = JXN.A00(jxn).iterator();
        while (it.hasNext()) {
            A00(fbUserSessionA04, c37905HzvA0B, AnonymousClass001.A0h(it), strBGH);
        }
        ((AbstractMenuC37525HsK) c37905HzvA0B).A00 = false;
        DialogC37892Hzi dialogC37892Hzi = this.A01;
        Context context = dialogC37892Hzi.getContext();
        C24750yX.A0C(context);
        DialogC37892Hzi.A00(context, dialogC37892Hzi, c37905HzvA0B);
        Window window = dialogC37892Hzi.getWindow();
        if (window != null) {
            window.addFlags(1024);
        }
        dialogC37892Hzi.show();
        i = 1208413284;
        C0DX.A0B(i, iA05);
    }
}
