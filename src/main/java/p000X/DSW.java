package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DSW implements EAM {
    public CYN A00;

    @Override // p000X.EAM
    public boolean Bas(EAM eam) {
        if (C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSW.class)) {
            return C24750yX.areEqual(this.A00.A02, ((DSW) eam).A00.A02);
        }
        return false;
    }

    @Override // p000X.EAM
    public boolean Bau(EAM eam) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSW.class) && this.A00.A00 == ((DSW) eam).A00.A00;
    }

    @Override // p000X.EAM
    public AnonymousClass271 Cq5(FbUserSession fbUserSession, C120755me c120755me, boolean z) {
        boolean zA0V = C24750yX.A0V(fbUserSession, c120755me);
        CYN cyn = this.A00;
        C24750yX.A0G(cyn, zA0V ? 1 : 0);
        Drawable drawable = cyn.A01;
        CharSequence charSequence = cyn.A02;
        C24148Bb7 c24148Bb7 = new C24148Bb7();
        c24148Bb7.A00 = drawable;
        c24148Bb7.A01 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6 = c120755me.A00;
        C24750yX.A0C(charSequence);
        return C120755me.A01(null, c24148Bb7, c41681s6, c120755me, charSequence, z);
    }
}
