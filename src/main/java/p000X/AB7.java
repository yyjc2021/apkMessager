package p000X;

import android.os.Bundle;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.google.common.base.Preconditions;

/* loaded from: classes5.dex */
public final class AB7 implements L0J {
    public static final String __redex_internal_original_name = "ComposeFragment$18";
    public final /* synthetic */ C136646ar A00;
    public final /* synthetic */ String A01;

    public AB7(C136646ar c136646ar, String str) {
        this.A00 = c136646ar;
        this.A01 = str;
    }

    @Override // p000X.L0J
    public void Bt5() {
        this.A00.A0X = C0RG.A00;
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C136646ar c136646ar = this.A00;
        C0M4 c0m4 = c136646ar.A19;
        C40691qE c40691qE = (C40691qE) c0m4.get();
        Preconditions.checkNotNull(c136646ar.A00);
        String str = this.A01;
        c40691qE.A01(str);
        if (str.equals(C18M.A00(191))) {
            C40691qE c40691qE2 = (C40691qE) c0m4.get();
            Preconditions.checkNotNull(c136646ar.A00);
            c40691qE2.A01(C18M.A00(35));
        }
        c136646ar.A0X = C0RG.A00;
        Preconditions.checkNotNull(obj);
        Bundle bundle = (Bundle) obj;
        C136646ar.A0Q(c136646ar, (C6HV) bundle.get(AbstractC93724aA.A00(1472)), (MontageComposerFragmentParams.Builder) bundle.getParcelable(AbstractC93724aA.A00(1471)));
    }
}
