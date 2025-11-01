package p000X;

import java.util.UUID;

/* renamed from: X.JdK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41170JdK {
    public static final UUID A00;

    static {
        UUID uuidFromString = UUID.fromString("00000000-0000-0000-0000-000000000000");
        C24750yX.A0C(uuidFromString);
        A00 = uuidFromString;
    }

    public static final UUID A00(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return null;
        }
        try {
            return UUID.fromString(str);
        } catch (Throwable th) {
            UUID uuidA00 = AbstractC066106z.A00();
            C24750yX.A0C(uuidA00);
            boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131145));
            String strA03 = C24750yX.A03(uuidA00);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("input: ");
            sbA0k.append(str);
            sbA0k.append(", isInternalBuild: ");
            sbA0k.append(zA1U);
            C3KW.A00(strA03, "ComposerSessionIdUtil", "invalid_input_session_id", sbA0k.toString(), th);
            InterfaceC09250Jq interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("composer_invalid_session_id", "ComposerSessionIdUtil");
            if (interfaceC09250JqA01 != null) {
                interfaceC09250JqA01.CxF(th);
                interfaceC09250JqA01.A8c("input", str);
                interfaceC09250JqA01.report();
            }
            C18960nH.A0H("ComposerSessionIdUtil", AbstractC10760Rg.A0Z("Invalid session ID: ", str), th);
            return zA1U ? A00 : uuidA00;
        }
    }
}
