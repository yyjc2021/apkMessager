package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.DexStore;

/* renamed from: X.69R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C69R implements InterfaceC163187k2 {
    public static final C69R A00 = new C69R();

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d A[PHI: r11
      0x003d: PHI (r11v4 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:19:0x003b, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[PHI: r11
      0x0068: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String), (r11v4 java.lang.String) binds: [B:19:0x003b, B:21:0x0041, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC163187k2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) throws NoSuchMethodException, SecurityException {
        String strA0A;
        Uri uriA04;
        EnumC112775Qf enumC112775Qf;
        String strA0A2;
        String strA0A3;
        C24750yX.A0G(interfaceC165277nf, 0);
        C7A3 c7a3AAK = interfaceC165277nf.AAK();
        if (c7a3AAK == null) {
            return null;
        }
        AbstractC187648sH abstractC187648sHA02 = c7a3AAK.A02(C7A5.class, "body");
        C7A4 c7a4 = abstractC187648sHA02 != null ? new C7A4(abstractC187648sHA02.A00) : null;
        C186328po c186328po = null;
        String strA0A4 = c7a4 != null ? c7a4.A0A("title") : null;
        if (strA0A4 == null) {
            strA0A4 = "";
        }
        if (c7a4 == null || (strA0A = c7a4.A0A("subtitle")) == null) {
            strA0A = "";
            if (c7a4 != null) {
                C7A7 c7a7A0D = c7a4.A0D();
                if (c7a7A0D == null || c7a7A0D.A0A("url") == null) {
                    uriA04 = null;
                    if (c7a4 == null) {
                        enumC112775Qf = null;
                    }
                } else {
                    C7A7 c7a7A0D2 = c7a4.A0D();
                    if (c7a7A0D2 == null || (strA0A3 = c7a7A0D2.A0A("url")) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0A3);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                enumC112775Qf = (EnumC112775Qf) c7a4.A09("source_decoration_type", EnumC112775Qf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            }
        }
        Integer numA05 = C6S9.A05(enumC112775Qf);
        InterfaceC22064Af0 interfaceC22064Af0A03 = C7A6.A00.A03((C7A8) c7a3AAK.A02(C7A8.class, "preview"));
        AbstractC187648sH abstractC187648sHA022 = c7a3AAK.A02(C7AG.class, DexStore.CONFIG_FILENAME);
        boolean zA1W = C18O.A1W(abstractC187648sHA022 != null ? AbstractC93764aE.A0U(EnumC188688ut.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "body_layout_type", abstractC187648sHA022.A00) : null, EnumC188688ut.OVERLAY);
        if (strA0A4.length() == 0 && interfaceC22064Af0A03 == null) {
            return null;
        }
        if (c7a4 != null && (strA0A2 = c7a4.A0A("source_text")) != null) {
            c186328po = new C186328po(strA0A2, numA05, 2);
        }
        return new C139186fT(uriA04, c186328po, null, interfaceC22064Af0A03, strA0A4, strA0A, C17700kr.A00, 1, 1, zA1W);
    }
}
