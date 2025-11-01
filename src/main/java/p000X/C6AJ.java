package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.DexStore;
import com.facebook.graphql.enums.EnumHelper;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.6AJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AJ implements InterfaceC163187k2 {
    public static final C6AJ A00 = new C6AJ();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095 A[PHI: r11
      0x0095: PHI (r11v4 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:15:0x002d, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C139186fT A00(C7A3 c7a3) throws NoSuchMethodException, SecurityException {
        String strA0A;
        int iOptInt;
        int iOptInt2;
        Uri uriA04;
        EnumC112775Qf enumC112775Qf;
        ?? arrayList;
        Enum enumA00;
        String strA0A2;
        C186418px c186418pxA01;
        String strA0A3;
        AbstractC187648sH abstractC187648sHA02 = c7a3.A02(C7A5.class, "body");
        C7A4 c7a4 = abstractC187648sHA02 != null ? new C7A4(abstractC187648sHA02.A00) : null;
        C186328po c186328po = null;
        String strA0A4 = c7a4 != null ? c7a4.A0A("title") : null;
        if (strA0A4 == null) {
            strA0A4 = "";
        }
        if (c7a4 == null || (strA0A = c7a4.A0A("subtitle")) == null) {
            strA0A = "";
            if (c7a4 == null) {
                iOptInt = 1;
                iOptInt2 = 3;
            } else {
                JSONObject jSONObject = c7a4.A00;
                iOptInt = jSONObject.optInt("max_title_num_lines");
                iOptInt2 = jSONObject.optInt("max_subtitle_num_lines");
                C7A7 c7a7A0D = c7a4.A0D();
                if (c7a7A0D != null && c7a7A0D.A0A("url") != null) {
                    C7A7 c7a7A0D2 = c7a4.A0D();
                    if (c7a7A0D2 == null || (strA0A3 = c7a7A0D2.A0A("url")) == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0A3);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
            }
            uriA04 = null;
            enumC112775Qf = c7a4 == null ? null : (EnumC112775Qf) c7a4.A09("source_decoration_type", EnumC112775Qf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        }
        Integer numA05 = C6S9.A05(enumC112775Qf);
        InterfaceC22064Af0 interfaceC22064Af0A03 = C7A6.A00.A03((C7A8) c7a3.A02(C7A8.class, "preview"));
        AbstractC187648sH abstractC187648sHA022 = c7a3.A02(C7AA.class, "header");
        C139816gW c139816gWA04 = C6S9.A04(abstractC187648sHA022 != null ? new C7AB(abstractC187648sHA022.A00) : null);
        ImmutableList immutableListA06 = c7a3.A06("ctas", C153657Ge.class);
        if (immutableListA06 != null) {
            arrayList = new ArrayList();
            Iterator it = immutableListA06.iterator();
            while (it.hasNext()) {
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) it.next();
                if (abstractC187648sH != null && (c186418pxA01 = C6S9.A01(new C188558ug(abstractC187648sH.A00))) != null) {
                    arrayList.add(c186418pxA01);
                }
            }
        } else {
            arrayList = 0;
        }
        AbstractC187648sH abstractC187648sHA023 = c7a3.A02(C7AG.class, DexStore.CONFIG_FILENAME);
        if (abstractC187648sHA023 != null) {
            JSONObject jSONObject2 = abstractC187648sHA023.A00;
            enumA00 = jSONObject2.isNull("body_layout_type") ? null : EnumHelper.A00(jSONObject2.optString("body_layout_type"), EnumC188688ut.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        } else {
            enumA00 = null;
        }
        boolean z = enumA00 == EnumC188688ut.OVERLAY;
        if (strA0A4.length() == 0 && strA0A.length() == 0 && c139816gWA04 == null && interfaceC22064Af0A03 == null) {
            return null;
        }
        if (c7a4 != null && (strA0A2 = c7a4.A0A("source_text")) != null) {
            c186328po = new C186328po(strA0A2, numA05, 2);
        }
        if (arrayList == 0) {
            arrayList = C17700kr.A00;
        }
        return new C139186fT(uriA04, c186328po, c139816gWA04, interfaceC22064Af0A03, strA0A4, strA0A, arrayList, iOptInt, iOptInt2, z);
    }

    @Override // p000X.InterfaceC163187k2
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
        C24750yX.A0G(interfaceC165277nf, 0);
        C7A3 c7a3AAK = interfaceC165277nf.AAK();
        if (c7a3AAK == null) {
            return null;
        }
        return A00(c7a3AAK);
    }
}
