package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.orca.R;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NFY {
    public Activity A00;
    public Context A01;
    public Resources A02;
    public EnumC46642MIy A03;
    public FbUserSession A04;
    public GlyphView A05;
    public C41892JrD A06;
    public EnumC46568MFv A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public N0K A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(View view, EnumC46568MFv enumC46568MFv, NFY nfy, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        TextView textViewA0D;
        String strA0k;
        int i;
        K4Z k4z;
        ContextThemeWrapper contextThemeWrapperA01;
        SY2 sy2;
        Drawable drawableA05;
        boolean zA1X = AbstractC93744aC.A1X(nfy.A07, enumC46568MFv);
        boolean z = enumC46568MFv == EnumC46568MFv.A02 && !(str2 == null && str3 == null);
        if (zA1X || z) {
            TextView textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b1479);
            ThreadTileView threadTileView = (ThreadTileView) view.findViewById(R.id._name_removed__res_0x7f0b11c9);
            if (textViewA0D2 != null && threadTileView != null) {
                if (str2 != null) {
                    nfy.A0I = str2;
                }
                if (str3 != null) {
                    nfy.A0J = str3;
                }
                if (enumC46568MFv == EnumC46568MFv.A04) {
                    str4 = nfy.A0N;
                    str5 = nfy.A0O;
                } else if (enumC46568MFv == EnumC46568MFv.A03) {
                    str4 = nfy.A0K;
                    str5 = nfy.A0L;
                } else {
                    str4 = nfy.A0I;
                    str5 = nfy.A0J;
                }
                String[] strArr = {str4, str5};
                String str7 = strArr[0];
                String str8 = strArr[1];
                textViewA0D2.setText(str7);
                C34143G8v c34143G8v = (C34143G8v) AbstractC93744aC.A0c(AbstractC41929Jru.A01(nfy.A01), 1, 100068);
                if (str8 == null) {
                    str8 = "";
                }
                threadTileView.A01(c34143G8v.A00(C0C4.A04(str8), C1C4.A01(ImmutableList.builder())));
                str6 = nfy.A0P;
                if (str6 != null || !str6.equals(str)) {
                    textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1478);
                    if (textViewA0D != null) {
                        Resources resources = nfy.A02;
                        C24750yX.A0B(resources);
                        C0DK c0dk = new C0DK(resources);
                        c0dk.A03(resources.getString(2132031328));
                        if (nfy.A03 == EnumC46642MIy.HORIZON_AVATAR_REWARDS) {
                            C273418w.A0G(nfy.A0B);
                            C18P.A0v();
                            boolean z2 = C18N.A1X(C1CO.A03(), 72341723304959536L);
                            int iHashCode = str.hashCode();
                            switch (iHashCode) {
                                case -595646709:
                                    if (!str.equals("ONLY_ME")) {
                                        strA0k = "";
                                        break;
                                    } else {
                                        strA0k = AbstractC93744aC.A0k(nfy.A02, 2132031329);
                                        break;
                                    }
                                case -291702466:
                                    if (str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                                        i = 2132031327;
                                        if (z2) {
                                            i = 2132023588;
                                        }
                                        strA0k = AbstractC93744aC.A0k(nfy.A02, i);
                                        break;
                                    }
                                    strA0k = "";
                                    break;
                                case 117888373:
                                    if (str.equals("FRIENDS")) {
                                        i = 2132031326;
                                        if (z2) {
                                            i = 2132023587;
                                        }
                                        strA0k = AbstractC93744aC.A0k(nfy.A02, i);
                                        break;
                                    }
                                    strA0k = "";
                                    break;
                                case 1064604011:
                                    if (str.equals("EVERYONE")) {
                                        i = 2132031330;
                                        strA0k = AbstractC93744aC.A0k(nfy.A02, i);
                                        break;
                                    }
                                    strA0k = "";
                                    break;
                            }
                            c0dk.A04(strA0k, "[privacy_setting]", new Object[0], 33);
                            AbstractC44813L6s.A0t(textViewA0D, c0dk);
                            GlyphView glyphView = nfy.A05;
                            if (glyphView != null) {
                                switch (iHashCode) {
                                    case -595646709:
                                        if (str.equals("ONLY_ME")) {
                                            k4z = (K4Z) C273418w.A0D(nfy.A0A);
                                            contextThemeWrapperA01 = AbstractC41929Jru.A01(nfy.A01);
                                            sy2 = SY2.AFv;
                                            drawableA05 = k4z.A05(contextThemeWrapperA01, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                            break;
                                        }
                                        drawableA05 = null;
                                        break;
                                    case -291702466:
                                        if (str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                                            k4z = (K4Z) C273418w.A0D(nfy.A0A);
                                            contextThemeWrapperA01 = AbstractC41929Jru.A01(nfy.A01);
                                            sy2 = SY2.A9L;
                                            drawableA05 = k4z.A05(contextThemeWrapperA01, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                            break;
                                        }
                                        drawableA05 = null;
                                        break;
                                    case 117888373:
                                        if (str.equals("FRIENDS")) {
                                            k4z = (K4Z) C273418w.A0D(nfy.A0A);
                                            contextThemeWrapperA01 = AbstractC41929Jru.A01(nfy.A01);
                                            sy2 = SY2.A9H;
                                            drawableA05 = k4z.A05(contextThemeWrapperA01, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                            break;
                                        }
                                        drawableA05 = null;
                                        break;
                                    case 1064604011:
                                        if (str.equals("EVERYONE")) {
                                            k4z = (K4Z) C273418w.A0D(nfy.A0A);
                                            contextThemeWrapperA01 = AbstractC41929Jru.A01(nfy.A01);
                                            sy2 = SY2.AAH;
                                            drawableA05 = k4z.A05(contextThemeWrapperA01, sy2, EnumC40079Izt.SIZE_12, EnumC40081Izv.FILLED);
                                            break;
                                        }
                                        drawableA05 = null;
                                        break;
                                    default:
                                        drawableA05 = null;
                                        break;
                                }
                                glyphView.setImageDrawable(drawableA05);
                            }
                        }
                    }
                }
                nfy.A07 = enumC46568MFv;
                nfy.A0P = str;
                return;
            }
        } else {
            str6 = nfy.A0P;
            if (str6 != null) {
            }
            textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b1478);
            if (textViewA0D != null) {
            }
        }
        nfy.A02(false);
    }

    public static final void A01(EnumC46648MKa enumC46648MKa, NFY nfy, String str) {
        if (nfy.A07 == null || nfy.A0P == null) {
            nfy.A02(false);
            return;
        }
        nfy.A0Q = true;
        nfy.A0E.A00(enumC46648MKa, str);
        ((C48645NEf) C273418w.A0D(nfy.A0D)).A00(String.valueOf(nfy.A07));
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, nfy.A0F, "app_id");
        C06T.A00(c06tA0Q, String.valueOf(nfy.A07), "login_profile_type");
        C06T.A00(c06tA0Q, nfy.A0P, "app_visibility_option");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(LgZ.class, "InstantGameSandboxEnrollmentWithUserPreferenceMutation", null, "data", "fbandroid", 2117115513, 384, 4105779363L, 4105779363L, false, true));
        FbUserSession fbUserSession = nfy.A04;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC41929Jru.A01(nfy.A01);
        ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(c99824lLA02);
        C273418w.A0J(nfy.A09, LFk.A00(nfy, 47), listenableFutureA04);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(boolean z) {
        boolean z2;
        if (!this.A0Q) {
            z2 = z;
        }
        this.A0Q = z2;
        C41892JrD c41892JrD = this.A06;
        if (c41892JrD != null) {
            c41892JrD.A02();
        }
    }
}
