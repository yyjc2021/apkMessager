package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.GQp */
/* loaded from: classes7.dex */
public final class C34423GQp {
    public static final String A0D = C24750yX.A03(Uri.EMPTY);
    public C34164GAe A00;
    public String A01;
    public final int A02;
    public final Context A03;
    public final C0NH A04;
    public final ThreadKey A05;
    public final C114775aW A06;
    public final FbSharedPreferences A07;
    public final C28051Cd A08;
    public final String A09;
    public final String A0A;
    public final GFL A0B;
    public final String A0C;

    public C34423GQp(Context context, C0NH c0nh, ThreadKey threadKey, GFL gfl, C114775aW c114775aW, FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, int i) {
        AbstractC22363AkO.A1U(context, fbSharedPreferences, c0nh, gfl);
        C18O.A1P(c114775aW, 5, c28051Cd);
        this.A03 = context;
        this.A07 = fbSharedPreferences;
        this.A04 = c0nh;
        this.A0B = gfl;
        this.A06 = c114775aW;
        this.A02 = i;
        this.A08 = c28051Cd;
        this.A05 = threadKey;
        this.A0A = AbstractC93744aC.A0k(context.getResources(), 2132030822);
        this.A0C = AbstractC93744aC.A0k(context.getResources(), 2132030854);
        this.A09 = AbstractC93744aC.A0k(context.getResources(), 2132030819);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(Uri uri, C34423GQp c34423GQp) {
        String string;
        Context context;
        Uri uriA01;
        if (uri == null || (string = uri.toString()) == null || string.length() == 0 || C24750yX.areEqual(A0D, uri.toString())) {
            return c34423GQp.A0C;
        }
        if (!C24750yX.areEqual(uri.toString(), c34423GQp.A01)) {
            if (c34423GQp.A02 == 2) {
                String strA03 = C24750yX.A03(uri);
                ImmutableList immutableList = AbstractC114765aV.A00;
                C24750yX.A0C(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C78833lS c78833lSA0B = c34423GQp.A06.A0B(AnonymousClass001.A0h(it));
                    if (c78833lSA0B != null && (uriA01 = c78833lSA0B.A01((context = c34423GQp.A03))) != null && strA03.equals(uriA01.toString())) {
                        int i = c78833lSA0B.A00;
                        if (i == 0 || (strA00 = ECG.A0v(context, i)) == null) {
                            break;
                        }
                    }
                }
                context = c34423GQp.A03;
                String strA00 = AbstractC105314x2.A00(context, uri);
                if (AbstractC78843lT.A00(context, uri) != null) {
                    return strA00 == null ? "" : strA00;
                }
            } else {
                context = c34423GQp.A03;
                String strA002 = AbstractC105314x2.A00(context, uri);
                if (AbstractC78843lT.A00(context, uri) != null) {
                }
            }
        }
        return c34423GQp.A09;
    }

    public final RingtoneInfo A01() {
        FbSharedPreferences fbSharedPreferences = this.A07;
        C28051Cd c28051Cd = this.A08;
        if (c28051Cd.A03(AbstractC103204s7.A04)) {
            c28051Cd = AbstractC103204s7.A0F;
        } else if (c28051Cd.A03(C1DM.A3S)) {
            c28051Cd = C1DM.A3Z;
        }
        String strBGH = fbSharedPreferences.BGH(c28051Cd);
        if (strBGH == null) {
            strBGH = this.A01;
        }
        C34164GAe c34164GAe = this.A00;
        if (c34164GAe == null) {
            return null;
        }
        return (RingtoneInfo) c34164GAe.A02.get(strBGH);
    }

    public final String A02() {
        FbSharedPreferences fbSharedPreferences = this.A07;
        C28051Cd c28051Cd = this.A08;
        String strBGH = fbSharedPreferences.BGH(c28051Cd);
        if (strBGH != null) {
            return strBGH;
        }
        if (A06()) {
            if (c28051Cd.A03(AbstractC103204s7.A04)) {
                c28051Cd = AbstractC103204s7.A0F;
            } else if (c28051Cd.A03(C1DM.A3S)) {
                c28051Cd = C1DM.A3Z;
            }
            String strBGH2 = fbSharedPreferences.BGH(c28051Cd);
            if (strBGH2 != null) {
                return strBGH2;
            }
        }
        return this.A01;
    }

    public final String A03(FbUserSession fbUserSession) {
        return (A06() && this.A07.BGH(this.A08) == null) ? "default_sound" : A04(fbUserSession);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A04(FbUserSession fbUserSession) {
        C28051Cd c28051Cd;
        C24750yX.A0G(fbUserSession, 0);
        FbSharedPreferences fbSharedPreferences = this.A07;
        C28051Cd c28051Cd2 = this.A08;
        String strBGH = fbSharedPreferences.BGH(c28051Cd2);
        if (strBGH == null) {
            if (c28051Cd2.A03(C1DM.A3S)) {
                c28051Cd = C1DM.A3Z;
            } else {
                if (c28051Cd2.A03(AbstractC103204s7.A04)) {
                    c28051Cd = AbstractC103204s7.A0F;
                }
                strBGH = this.A01;
                if (strBGH == null) {
                    throw AnonymousClass001.A0O();
                }
            }
            strBGH = fbSharedPreferences.BGH(c28051Cd);
            if (strBGH == null) {
                strBGH = this.A01;
                if (strBGH == null) {
                }
            }
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strBGH);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        return A00(uriA04, this);
    }

    public final void A05(FbUserSession fbUserSession, String str) {
        String strA03 = A03(fbUserSession);
        C48c c48cEdit = this.A07.edit();
        c48cEdit.CkF(this.A08, str);
        c48cEdit.commit();
        String strA032 = A03(fbUserSession);
        RingtoneInfo ringtoneInfoA01 = A01();
        GFL.A00(this.A05, strA03, strA032, ringtoneInfoA01 != null ? ringtoneInfoA01.A00 : null, this.A02);
    }

    public final boolean A06() {
        C28051Cd c28051Cd = this.A08;
        return c28051Cd.A03(AbstractC103204s7.A04) || c28051Cd.A03(C1DM.A3S);
    }
}
