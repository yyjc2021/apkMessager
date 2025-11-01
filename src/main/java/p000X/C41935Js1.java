package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Js1 */
/* loaded from: classes8.dex */
public final class C41935Js1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static JU1 A00(C41623Jke c41623Jke, InterfaceC44641L0b interfaceC44641L0b, C118825ig c118825ig) {
        ImmutableList immutableListB1Z = interfaceC44641L0b.B1Z();
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(c118825ig).A01;
        HT4 ht4 = (HT4) interfaceC44641L0b;
        c41623Jke.A02 = AbstractC36436HSr.A0q(ht4);
        c41623Jke.A03 = ht4.A0t(-538310583);
        c41623Jke.A00 = interfaceC44641L0b.hashCode();
        return AbstractC41104JcD.A01(c41623Jke, c41676Jlb, immutableListB1Z, c118825ig);
    }

    public static L02 A01(C41623Jke c41623Jke, L0X l0x, C118825ig c118825ig) {
        c41623Jke.A01 = C0RG.A0C;
        JU1 ju1A01 = AbstractC41104JcD.A01(c41623Jke, new C41676Jlb(), ImmutableList.m411of((Object) l0x), c118825ig);
        if (ju1A01.A02.AeZ(32).isEmpty()) {
            return null;
        }
        return (L02) C18N.A0p(ju1A01.A02.AeZ(32));
    }

    public static void A02(C58462jc c58462jc, C118825ig c118825ig) {
        ImmutableList immutableListA0c = c58462jc.A0c(2091818132, I8R.class, -1384984663);
        C41676Jlb c41676Jlb = AbstractC42032JuC.A03(c118825ig).A01;
        C41623Jke c41623Jke = new C41623Jke();
        c41623Jke.A02 = AbstractC36436HSr.A0q(c58462jc);
        c41623Jke.A03 = c58462jc.A0t(-538310583);
        c41623Jke.A00 = c58462jc.hashCode();
        AbstractC42003Jtb.A05(AbstractC41104JcD.A01(c41623Jke, c41676Jlb, immutableListA0c, c118825ig), c118825ig);
    }
}
