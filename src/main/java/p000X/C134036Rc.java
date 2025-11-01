package p000X;

import android.net.Uri;

/* renamed from: X.6Rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134036Rc implements InterfaceC163167k0 {
    public static final C134036Rc A00 = new C134036Rc();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Integer numB9x;
        String string;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (interfaceC165077nI.BA8(i) == null || (numB9x = interfaceC165077nI.B9x(i)) == null || numB9x.intValue() != 19 || interfaceC165077nI.B9w(i) == null) {
            return null;
        }
        String strBA3 = interfaceC165077nI.BA3(i);
        if (strBA3 == null) {
            strBA3 = "not available";
        }
        Uri uriA05 = AbstractC93754aD.A0f().A05(interfaceC165077nI, i);
        if (uriA05 == null || (string = uriA05.toString()) == null) {
            string = "";
        }
        return C6DL.A01(C0RG.A01, String.valueOf(interfaceC165077nI.B9w(i)), strBA3, string, string, c6dj != 0 ? AbstractC93744aC.A0o((ECS) c6dj, 0) : null);
    }
}
