package p000X;

import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;

/* renamed from: X.2Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53492Zz {
    public static C53512a1 A00(UserKey userKey, PicSquare picSquare, InterfaceC76023eN interfaceC76023eN, String str, int i) {
        int i2 = i;
        String str2 = str;
        boolean z = userKey.type == EnumC27841Bf.WHATSAPP;
        EnumC53502a0 enumC53502a0 = picSquare != null ? EnumC53502a0.USER_KEY_WITH_FALLBACK_PIC_SQUARE : EnumC53502a0.USER_KEY;
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        if (!z) {
            str2 = null;
            i2 = 0;
        }
        return new C53512a1(null, userKey, picSquare, enumC53502a0, interfaceC76023eN, enumC51172Oe, str2, i2);
    }
}
