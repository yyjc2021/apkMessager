package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.GQf */
/* loaded from: classes7.dex */
public final class C34414GQf {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A02 = C273518x.A00(66068);
    public final C273418w A04 = C273518x.A00(68228);
    public final C273418w A01 = C273318u.A00(101387);
    public final C273418w A03 = C273318u.A00(101380);
    public final C273418w A05 = C273318u.A00(83105);

    public static final C51332Ox A00(FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo) {
        String str = messengerAccountInfo.A0A;
        if (str == null) {
            throw AnonymousClass001.A0P("User id can not be null");
        }
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        String str2 = messengerAccountInfo.A06;
        if (str2 != null) {
            try {
                Uri uriA04 = C0C4.A04(str2);
                if (uriA04 != null) {
                    return c36571hz.A0E(uriA04, EnumC51172Oe.A0T);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return c36571hz.A0K(C18N.A0a(str));
    }

    private final String A01(Context context, FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo, Map map) {
        int iA03 = C18P.A03(C18N.A0m(messengerAccountInfo.A0A, map));
        String string = (C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, messengerAccountInfo.A0A) || iA03 == 0) ? context.getString(2132029811) : AbstractC22360AkL.A0r(context.getResources(), iA03, R.plurals._name_removed__res_0x7f1200d9);
        C24750yX.A0C(string);
        return string;
    }

    public final InterfaceC165347no A02(Context context, FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo, MigColorScheme migColorScheme, Map map) {
        int iA03 = C18P.A03(C18N.A0m(messengerAccountInfo.A0A, map));
        if (C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, messengerAccountInfo.A0A)) {
            return AbstractC22601AoK.A00(EnumC34131dQ.A1o, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorScheme, "");
        }
        if (iA03 > 0) {
            return AbstractC157487a7.A01(migColorScheme, AbstractC22360AkL.A0r(context.getResources(), iA03, R.plurals._name_removed__res_0x7f120107), iA03);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A03(Context context, FbUserSession fbUserSession, MessengerAccountInfo messengerAccountInfo, Map map) {
        String str;
        String str2;
        int i;
        int i2;
        C24750yX.A0G(fbUserSession, 3);
        C273418w.A0G(this.A02);
        if (C18P.A1O()) {
            if (messengerAccountInfo.A0D) {
                return A01(context, fbUserSession, messengerAccountInfo, map);
            }
            i2 = 2132029817;
        } else {
            if (!messengerAccountInfo.A0C) {
                if (messengerAccountInfo.A0E || !((str = messengerAccountInfo.A07) == null || str.length() == 0 || messengerAccountInfo.A03 == MessengerAccountType.A03)) {
                    String str3 = messengerAccountInfo.A07;
                    return str3 == null ? "" : AbstractC22999AvA.A00(str3);
                }
                boolean zA03 = ((C469524r) C273418w.A0D(this.A04)).A03(fbUserSession);
                String strA01 = "";
                boolean zAreEqual = C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, messengerAccountInfo.A0A);
                if (!zA03) {
                    if (!zAreEqual) {
                        if (messengerAccountInfo.A0D) {
                            strA01 = A01(context, fbUserSession, messengerAccountInfo, map);
                        } else {
                            String strA00 = ((GA0) C273418w.A0D(this.A01)).A00(messengerAccountInfo.A01);
                            if (strA00 != null) {
                                strA01 = strA00;
                            }
                        }
                        C24750yX.A0F(strA01);
                        str2 = messengerAccountInfo.A07;
                        if (str2 != null) {
                        }
                        return strA01;
                    }
                } else if (!zAreEqual) {
                    i = messengerAccountInfo.A0D ? 2132029811 : 2132029810;
                    C24750yX.A0F(strA01);
                    str2 = messengerAccountInfo.A07;
                    if (str2 != null || str2.length() == 0 || messengerAccountInfo.A03 != MessengerAccountType.A03 || !AbstractC22998Av9.A01()) {
                        return strA01;
                    }
                    String strA002 = AbstractC22999AvA.A00(str2);
                    if (strA01 == null || strA01.length() == 0) {
                        return strA002;
                    }
                    String string = context.getString(2132029827, strA01, strA002);
                    C24750yX.A0C(string);
                    return string;
                }
                strA01 = context.getString(i);
                C24750yX.A0F(strA01);
                str2 = messengerAccountInfo.A07;
                if (str2 != null) {
                }
                return strA01;
            }
            i2 = 2132029808;
        }
        return C18N.A0t(context, i2);
    }

    public final HashMap A04(List list) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((MessengerAccountInfo) it.next()).A0A;
            if (str != null) {
                C28051Cd c28051Cd = C30721Ph.A02;
                AnonymousClass001.A1E(str, mapA0w, C18N.A05(C273418w.A0B(this.A00), AbstractC1083156q.A00(str, !r1.A0D)));
            }
        }
        return mapA0w;
    }
}
