package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;

/* renamed from: X.2Os */
/* loaded from: classes2.dex */
public final class C51282Os {
    public final FbUserSession A02;
    public final C0M4 A04;
    public final C0M4 A07;
    public final C0M4 A00 = new C271818c(65608);
    public final C0M4 A01 = new C271818c(68311);
    public final C0M4 A08 = new C271918d(68518);
    public final C0M4 A09 = new C271918d(66147);
    public final C0M4 A05 = new C271818c(131142);
    public final C0M4 A03 = new C271918d(67698);
    public final C0M4 A06 = new C271818c(68032);

    public C51282Os(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
        Integer num = C1C7.A00;
        this.A04 = new C29931Lm(fbUserSession, 66639);
        this.A07 = new C29931Lm(fbUserSession, 65744);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53512a1 A00(ThreadKey threadKey, C51282Os c51282Os, UserKey userKey, String str, String str2) {
        C182598ib c182598ib;
        EnumC51172Oe enumC51172Oe;
        Uri uriA04;
        String str3;
        if (str != null) {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            str3 = "parsed personaProfilePictureUrl should not be null";
        } else {
            if (str2 == null || !ThreadKey.A0a(threadKey) || !C18N.A1X(C1OH.A00((C1OH) c51282Os.A06.get()), 36317667929371399L)) {
                User userA00 = ((C48332Ba) c51282Os.A07.get()).A00(userKey);
                if (!((Boolean) c51282Os.A05.get()).booleanValue() || userA00 == null) {
                    C182588ia c182588ia = (C182588ia) c51282Os.A04.get();
                    if (ThreadKey.A0q(threadKey)) {
                        c182598ib = C182588ia.A03;
                    } else if (ThreadKey.A0n(threadKey)) {
                        c182598ib = C182588ia.A02;
                    }
                    if (((C182588ia.A00(c182588ia) & c182598ib.A00) >> c182598ib.A01) != 1) {
                        return C53512a1.A03(userKey);
                    }
                } else {
                    C0M4 c0m4 = c51282Os.A08;
                    if (!((C2Pq) c0m4.get()).A00(userA00) && !((C2Pq) c0m4.get()).A01(userA00)) {
                    }
                }
                if (!ThreadKey.A0Y(threadKey)) {
                    if (ThreadKey.A0u(threadKey)) {
                        enumC51172Oe = EnumC51172Oe.A0c;
                        return C53512a1.A04(userKey, enumC51172Oe);
                    }
                    return c51282Os.A01(userKey);
                }
                C0M4 c0m42 = c51282Os.A00;
                if (!((C46M) c0m42.get()).BcN(userKey)) {
                    if (((C46M) c0m42.get()).DLV(userKey, 60)) {
                        enumC51172Oe = EnumC51172Oe.A0a;
                    }
                    return c51282Os.A01(userKey);
                }
                enumC51172Oe = EnumC51172Oe.A01;
                return C53512a1.A04(userKey, enumC51172Oe);
            }
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(str2);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            str3 = "parsed participantInfoProfilePicUrl should not be null";
        }
        Preconditions.checkNotNull(uriA04, str3);
        return C53512a1.A00(uriA04);
    }

    public C53512a1 A01(UserKey userKey) {
        EnumC51172Oe enumC51172OeA05;
        User user;
        User userA00 = ((C48332Ba) this.A07.get()).A00(userKey);
        if (userA00 == null || (user = userA00.A0i) == null) {
            enumC51172OeA05 = A05(userKey, 0, false, true);
        } else {
            userKey = user.A0n;
            enumC51172OeA05 = EnumC51172Oe.A0c;
        }
        return C53512a1.A04(userKey, enumC51172OeA05);
    }

    public EnumC51172Oe A02(User user) {
        return A04(user, 0, false, true);
    }

    public EnumC51172Oe A03(User user, int i, boolean z) {
        return A04(user, i, z, true);
    }

    public EnumC51172Oe A04(User user, int i, boolean z, boolean z2) {
        if (!user.A1i && !user.A0E()) {
            C0M4 c0m4 = this.A08;
            if (((C2Pq) c0m4.get()).A00(user)) {
                return EnumC51172Oe.A0n;
            }
            if (((C2Pq) c0m4.get()).A01(user)) {
                return EnumC51172Oe.A0o;
            }
            this.A09.get();
            String str = user.A17;
            if (user.A0h == EnumC27841Bf.WHATSAPP) {
                return EnumC51172Oe.A0l;
            }
            if (z2 && ((C46M) this.A00.get()).BcN(user.A0n)) {
                this.A01.get();
                return EnumC51172Oe.A01;
            }
            if (((C46M) this.A00.get()).DLV(user.A0n, i) && z) {
                return EnumC51172Oe.A0a;
            }
            if (user.A0D() && user.A1w) {
                this.A03.get();
                C8VF.A00(this.A02, C0RG.A0C, str);
                return EnumC51172Oe.A01;
            }
        }
        return EnumC51172Oe.A0T;
    }

    public EnumC51172Oe A05(UserKey userKey, int i, boolean z, boolean z2) {
        User userA00 = ((C48332Ba) this.A07.get()).A00(userKey);
        if (userA00 != null) {
            return A04(userA00, i, z, z2);
        }
        C0M4 c0m4 = this.A00;
        if (!((C46M) c0m4.get()).BcN(userKey)) {
            return (((C46M) c0m4.get()).DLV(userKey, i) && z) ? EnumC51172Oe.A0a : EnumC51172Oe.A0T;
        }
        this.A01.get();
        return EnumC51172Oe.A01;
    }
}
