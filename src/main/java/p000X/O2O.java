package p000X;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;

/* loaded from: classes9.dex */
public final class O2O implements OVH {
    public final /* synthetic */ L7H A00;
    public final /* synthetic */ M8O A01;
    public final /* synthetic */ M8F A02;
    public final /* synthetic */ boolean A03;

    public O2O(L7H l7h, M8O m8o, M8F m8f, boolean z) {
        this.A02 = m8f;
        this.A01 = m8o;
        this.A03 = z;
        this.A00 = l7h;
    }

    @Override // p000X.OVH
    public final /* bridge */ /* synthetic */ void CQO(C4JL c4jl) {
        Status status = (Status) c4jl;
        M8F m8f = this.A02;
        NOG nogA00 = NOG.A00(m8f.A02);
        String strA01 = NOG.A01(nogA00, "defaultGoogleSignInAccount");
        NOG.A02(nogA00, "defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strA01)) {
            NOG.A02(nogA00, AbstractC10760Rg.A0k("googleSignInAccount", ":", strA01));
            NOG.A02(nogA00, AbstractC10760Rg.A0k("googleSignInOptions", ":", strA01));
        }
        if (status.A00 <= 0 && m8f.A0D()) {
            m8f.A08();
            m8f.A07();
        }
        this.A01.A09(status);
        if (this.A03) {
            this.A00.A08();
        }
    }
}
