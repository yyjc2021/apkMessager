package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6RX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RX implements InterfaceC163167k0 {
    public static final C6RX A00 = new C6RX();

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Integer numBAA;
        String strBA8;
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBA9 = interfaceC165077nI.BA9(i);
        if (((numBA9 != null && numBA9.intValue() == 2) || ((numBAA = interfaceC165077nI.BAA(i)) != null && numBAA.intValue() == 2)) && (strBA8 = interfaceC165077nI.BA8(i)) != null) {
            String strA04 = ((C0C9) C272118f.A01(284)).A04(interfaceC165077nI.B9y(i), interfaceC165077nI.BA1(i), interfaceC165077nI.BA2(i), false);
            if (strA04 != null) {
                String strBA3 = interfaceC165077nI.BA3(i);
                if (strBA3 == null) {
                    strBA3 = "image/*";
                }
                C7AN c7an = new C7AN();
                c7an.A08 = strBA8;
                String strBA4 = interfaceC165077nI.BA4(i);
                if (strBA4 == null) {
                    strBA4 = "";
                }
                c7an.A07 = strBA4;
                c7an.A00 = AbstractC93754aD.A0A(interfaceC165077nI.AzK(i));
                C130776Dg c130776Dg = new C130776Dg();
                c130776Dg.A0H = strA04;
                c130776Dg.A04 = C18P.A03(interfaceC165077nI.BA0(i));
                Integer numB9z = interfaceC165077nI.B9z(i);
                c130776Dg.A03 = numB9z != null ? numB9z.intValue() : 0;
                c130776Dg.A0F = strBA3;
                c130776Dg.A0K = strBA3.equals("image/gif");
                c7an.A01 = new Photo(c130776Dg);
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 0);
                c7an.A02 = num;
                return c7an;
            }
        }
        return null;
    }
}
