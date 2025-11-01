package p000X;

import com.facebook.user.model.UserKey;

/* renamed from: X.7wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170057wy implements InterfaceC22280Aj0 {
    public static final C170057wy A00 = new C170057wy();

    @Override // p000X.InterfaceC22280Aj0
    public EnumC51172Oe Ab0(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        UserKey userKey = ((AbstractC187088rA) interfaceC164647mX).A05.A03;
        if (userKey != null) {
            if (((C46M) C272118f.A01(65608)).BcN(userKey)) {
                return EnumC51172Oe.A01;
            }
        }
        return EnumC51172Oe.A0T;
    }
}
