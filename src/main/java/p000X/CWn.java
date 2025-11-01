package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class CWn {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    /* JADX WARN: Removed duplicated region for block: B:47:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C51332Ox A00(EnumC25977CLx enumC25977CLx, UserKey userKey, Integer num, Long l, String str, boolean z) {
        EnumC51172Oe enumC51172Oe;
        boolean zA0V = C24750yX.A0V(userKey, num);
        if (!z || enumC25977CLx == null) {
            enumC51172Oe = EnumC51172Oe.A0T;
        } else {
            int iOrdinal = enumC25977CLx.ordinal();
            if (iOrdinal == zA0V) {
                enumC51172Oe = EnumC51172Oe.A01;
            } else if (iOrdinal == 4) {
                enumC51172Oe = EnumC51172Oe.A0a;
            }
        }
        String strAvL = enumC51172Oe == EnumC51172Oe.A0a ? ((C46M) C273418w.A0D(this.A01)).AvL(l) : null;
        if (str == null || l == null) {
            return ((C36571hz) C273418w.A0D(this.A02)).A0M(userKey, enumC51172Oe, num);
        }
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                C51162Od c51162OdA03 = C36571hz.A03((C36571hz) C273418w.A0D(this.A02));
                c51162OdA03.A01 = uriA04;
                c51162OdA03.A04 = enumC51172Oe;
                c51162OdA03.A09 = strAvL;
                c51162OdA03.A08 = num;
                c51162OdA03.A07 = ImmutableList.m411of((Object) userKey);
                return c51162OdA03.A00();
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        return null;
    }
}
