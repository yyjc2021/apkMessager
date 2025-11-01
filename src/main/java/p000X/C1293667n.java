package p000X;

import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONObject;

/* renamed from: X.67n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293667n implements InterfaceC163167k0 {
    public static final C1293667n A00 = new C1293667n();

    @NeverInline
    public static final String A00(C9DL c9dl, String str) {
        int i;
        if (c9dl == null) {
            return null;
        }
        JSONObject jSONObject = c9dl.A00;
        int iOptInt = jSONObject.optInt("offset");
        int iOptInt2 = jSONObject.optInt("length");
        if (iOptInt < 0 || iOptInt2 < 0 || (i = iOptInt + iOptInt2) > str.length()) {
            return null;
        }
        return AbstractC93744aC.A0r(C24750yX.A05(str, iOptInt, i));
    }

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        String strBA4;
        C190878yk c190878ykB2Q;
        C9DK c9dkA0E;
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBAA = interfaceC165077nI.BAA(i);
        if (numBAA != null && numBAA.intValue() == 28 && (strBA4 = interfaceC165077nI.BA4(i)) != null && strBA4.length() != 0) {
            C24750yX.A0C(FbInjector.A00());
            InterfaceC113135Si interfaceC113135SiB8u = interfaceC165077nI.B8u(i);
            if (interfaceC113135SiB8u != null && (c190878ykB2Q = interfaceC113135SiB8u.B2Q()) != null && (c9dkA0E = c190878ykB2Q.A0E()) != null) {
                AbstractC187648sH abstractC187648sHA02 = c9dkA0E.A02(C9DJ.class, "prompt_text_range");
                String strA00 = A00(abstractC187648sHA02 != null ? new C9DL(abstractC187648sHA02.A00) : null, strBA4);
                AbstractC187648sH abstractC187648sHA022 = c9dkA0E.A02(C9DH.class, "prompt_owner_name_range");
                String strA002 = A00(abstractC187648sHA022 != null ? new C9DL(abstractC187648sHA022.A00) : null, strBA4);
                AbstractC187648sH abstractC187648sHA023 = c9dkA0E.A02(C9DI.class, "prompt_response_text_range");
                String strA003 = A00(abstractC187648sHA023 != null ? new C9DL(abstractC187648sHA023.A00) : null, strBA4);
                if (strA00 != null && strA00.length() != 0 && strA002 != null && strA002.length() != 0 && strA003 != null && strA003.length() != 0) {
                    C198029Wv c198029Wv = new C198029Wv();
                    c198029Wv.A00 = C5W3.A0G;
                    c198029Wv.A01 = strA00;
                    c198029Wv.A02 = strA002;
                    c198029Wv.A03 = strA003;
                    return c198029Wv;
                }
            }
        }
        return null;
    }
}
