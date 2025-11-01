package p000X;

import android.net.Uri;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.2a1 */
/* loaded from: classes2.dex */
public final class C53512a1 {
    public final int A00;
    public final Uri A01;
    public final UserKey A02;
    public final PicSquare A03;
    public final EnumC53502a0 A04;
    public final InterfaceC76023eN A05;
    public final EnumC51172Oe A06;
    public final String A07;

    public C53512a1(Uri uri, UserKey userKey, PicSquare picSquare, EnumC53502a0 enumC53502a0, InterfaceC76023eN interfaceC76023eN, EnumC51172Oe enumC51172Oe, String str, int i) {
        this.A04 = enumC53502a0;
        this.A02 = userKey;
        this.A03 = picSquare;
        this.A06 = enumC51172Oe;
        this.A07 = str;
        this.A00 = i;
        this.A01 = uri;
        this.A05 = interfaceC76023eN;
    }

    public static C53512a1 A00(Uri uri) {
        return new C53512a1(uri, null, null, EnumC53502a0.USER_URI, null, null, null, 0);
    }

    public static C53512a1 A01(User user, EnumC51172Oe enumC51172Oe) {
        PicSquare picSquareA04 = user.A04();
        UserKey userKey = user.A0n;
        return picSquareA04 != null ? new C53512a1(null, userKey, picSquareA04, EnumC53502a0.USER_KEY_WITH_FALLBACK_PIC_SQUARE, null, enumC51172Oe, null, 0) : A04(userKey, enumC51172Oe);
    }

    @NeverInline
    public static C53512a1 A02(UserKey userKey) {
        return new C53512a1(null, userKey, null, EnumC53502a0.USER_KEY, null, null, null, 0);
    }

    public static C53512a1 A03(UserKey userKey) {
        return new C53512a1(null, userKey, null, EnumC53502a0.USER_KEY, null, EnumC51172Oe.A0T, null, 0);
    }

    public static C53512a1 A04(UserKey userKey, EnumC51172Oe enumC51172Oe) {
        return new C53512a1(null, userKey, null, EnumC53502a0.USER_KEY, null, enumC51172Oe, null, 0);
    }

    @NeverInline
    public static C53512a1 A05(PicSquare picSquare) {
        return new C53512a1(null, null, picSquare, EnumC53502a0.PIC_SQUARE, null, null, null, 0);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53512a1 c53512a1 = (C53512a1) obj;
                if (!this.A04.equals(c53512a1.A04) || !Objects.equal(this.A03, c53512a1.A03) || !Objects.equal(this.A02, c53512a1.A02) || !Objects.equal(this.A06, c53512a1.A06) || !Objects.equal(this.A07, c53512a1.A07) || !Objects.equal(this.A01, c53512a1.A01) || !Objects.equal(this.A05, c53512a1.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, this.A03, this.A02, this.A06, null, this.A07, this.A01, 0});
    }
}
