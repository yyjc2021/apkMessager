package p000X;

import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Mt6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48071Mt6 {
    public NM7 A00;
    public Function0 A01;
    public Function2 A02;

    public static final void A00(C48071Mt6 c48071Mt6, String str, Function1 function1) {
        NM7 nm7 = c48071Mt6.A00;
        List listA06 = nm7.A06(str);
        ArrayList<ExternalUser> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA06) {
            if (AbstractC165627oS.A1Z(obj, function1)) {
                arrayListA0t.add(obj);
            }
        }
        C48366N0i c48366N0i = (C48366N0i) c48071Mt6.A01.invoke();
        for (ExternalUser externalUser : arrayListA0t) {
            String str2 = externalUser.externalUserId;
            Charset charset = AnonymousClass062.A05;
            byte[] bArrA1Z = AbstractC93744aC.A1Z(str2, charset);
            String str3 = externalUser.externalUserOrigin;
            C43768Kkq c43768Kkq = new C43768Kkq(c48071Mt6, 1);
            int iA04 = AbstractC93754aD.A04(c48366N0i, str3, 0);
            MZ7 mz7A02 = nm7.A02(str3, new String(bArrA1Z, charset), C17700kr.A00, true);
            OP6 op6 = new OP6(nm7, bArrA1Z, c48366N0i, c43768Kkq, str3, -257, iA04);
            if (!(mz7A02 instanceof LZ2)) {
                op6.invoke(((LZ1) mz7A02).A00);
            }
        }
        c48366N0i.A00(C49372Nmw.A00, Nn6.A00);
    }
}
