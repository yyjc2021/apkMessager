package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class G8B {
    public final PrivacyContext A00;

    public G8B() {
        PrivacyContextCoding privacyContextCoding = PrivacyContextCoding.$redex_init_class;
        PrivacyContext privacyContext = C3FN.A00;
        C24750yX.A0C(privacyContext);
        this.A00 = privacyContext;
    }

    @NeverInline
    public final void A00(Integer num) {
        C24750yX.A0G(num, 0);
        GHA.A00(this.A00, Long.valueOf(num.intValue() != 0 ? 3L : 1L), "start_conversation");
    }
}
