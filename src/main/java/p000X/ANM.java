package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class ANM implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final AbstractC90674Kz A01;
    public final boolean A02;

    @NeverInline
    public ANM(AbstractC90674Kz abstractC90674Kz, boolean z) {
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A01 = abstractC90674Kz;
        this.A02 = z;
        this.A00 = EnumC149266xR.A0p;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
        if (c131036Em != null && c131016Ek.A01.A00.A00(59)) {
            Set set = EnumC113145Sj.A02;
            EnumC113145Sj enumC113145Sj = c131036Em.A01;
            if (!set.contains(enumC113145Sj) || this.A02) {
                AbstractC90674Kz abstractC90674Kz = this.A01;
                Context contextA00 = C41681s6.A00(c44101wk);
                C145126pz c145126pz = (C145126pz) abstractC90674Kz.A00(67286);
                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA00);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                String str = abstractC187088rA.A0A;
                if (str == null) {
                    str = abstractC187088rA.A08;
                }
                BTS bts = c131036Em.A00;
                InterfaceC22206Ahh interfaceC22206AhhA00 = c145126pz.A00(bts != null ? (Uri) bts.A01 : null, fbUserSessionA08, enumC113145Sj, str);
                if (interfaceC22206AhhA00 != null) {
                    return interfaceC22206AhhA00.AKh(fbUserSessionA08, c1gb, c44101wk);
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
