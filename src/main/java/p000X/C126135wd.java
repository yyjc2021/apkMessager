package p000X;

import com.facebook.common.util.StringLocaleUtil;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: X.5wd */
/* loaded from: classes4.dex */
public final class C126135wd {
    public static final C28051Cd A0A;
    public final C273418w A03 = C273318u.A00(131824);
    public final C273418w A09 = C273518x.A00(68785);
    public final C273418w A07 = C273518x.A00(68786);
    public final C273418w A06 = C273518x.A00(98421);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A05 = C273518x.A00(65750);
    public final C273418w A04 = C273518x.A00(65663);
    public final C273418w A08 = C273318u.A00(66266);
    public final C273418w A02 = C273518x.A00(66160);
    public final C273418w A01 = C273518x.A00(68641);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("e2ee/").A06("keys/");
        C24750yX.A0C(c4jcA06);
        A0A = (C28051Cd) c4jcA06;
    }

    public static final C186418px A00(C126135wd c126135wd, String str) throws NumberFormatException {
        long j = Long.parseLong(str);
        long jA00 = C273418w.A00(c126135wd.A00);
        try {
            AbstractC38141kx abstractC38141kxA0F = ((C47P) C273418w.A0D(c126135wd.A06)).A0F(AbstractC93744aC.A0v("{\"unread_count\":0,\"target_uid\":%d,\"time\":%d,\"title\":\"\",\"message\":\"%s\",\"is_logged_out_push\":false,\"type\":\"DECRYPTION_FAIL_FALLBACK\",\"params\":{}}", Arrays.copyOf(new Object[]{Long.valueOf(j), Long.valueOf(jA00), StringLocaleUtil.A00("You have a new notification", C18N.A1Z())}, 3)));
            if (abstractC38141kxA0F != null) {
                return new C186418px(abstractC38141kxA0F);
            }
        } catch (IOException unused) {
        }
        return null;
    }

    public static final C126165wg A01(C126135wd c126135wd) {
        return (C126165wg) c126135wd.A09.A00.get();
    }
}
