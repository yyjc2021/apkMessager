package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133886Qn implements C67T {
    public static final C133886Qn A00 = new C133886Qn();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(capabilities, 6);
        C24750yX.A0G(c6d4, 7);
        if (!C6DK.A02(interfaceC165077nI, i) || c6dj == 0 || C18N.A04((ECS) c6dj) == 0 || c6dj.AZp(0) != 7) {
            return null;
        }
        boolean zA00 = capabilities.A00(45);
        String str = c6d4.A0F;
        if (str == null) {
            if (!zA00) {
                return null;
            }
        } else if (!EnumC28011By.A01(str).A03() && !zA00) {
            return null;
        }
        return AnonymousClass687.A00.A00(interfaceC165077nI, i);
    }
}
