package p000X;

import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;

/* renamed from: X.6Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130136Am implements C68G {
    public static final C130136Am A00 = new C130136Am();
    public static final InterfaceC21907AcR A01 = C5WM.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        Integer numA0e;
        C24750yX.A0G(interfaceC163177k1, 5);
        Object objB8s = interfaceC163177k1.B8s();
        if (objB8s == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8s).A02(AnonymousClass631.class, "wearables_attribution_metadata")) == null) {
            return null;
        }
        C190838yg c190838yg = new C190838yg(abstractC187648sHA02.A00);
        String strA0A = c190838yg.A0A("device_type");
        int iIntValue = (strA0A == null || (numA0e = AbstractC18180ln.A0e(strA0A)) == null) ? 0 : numA0e.intValue();
        boolean zA0C = c190838yg.A0C("is_sent_from_glasses");
        String strA0A2 = c190838yg.A0A("device_serial_number_prefix");
        if (strA0A2 == null) {
            strA0A2 = "";
        }
        return new WearablesAttributionMessageMetadata(iIntValue, strA0A2, zA0C);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
