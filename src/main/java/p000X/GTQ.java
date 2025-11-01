package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;

/* loaded from: classes7.dex */
public final class GTQ implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1753$t;
    public final Object A00;
    public final boolean A01;

    public GTQ(int i, Object obj, boolean z) {
        this.f1753$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (this.f1753$t != 0) {
            GTD gtd = ((BlockUserFragment) this.A00).A0A;
            if (gtd == null) {
                C24750yX.A0O("blockUserPresenter");
                throw C0RU.createAndThrow();
            }
            GTD.A0C(gtd, this.A01, true);
            return;
        }
        dialogInterface.dismiss();
        EWI ewi = (EWI) this.A00;
        EWI.A08(ewi, C0RG.A00);
        if (this.A01) {
            EWI.A0B(ewi, false);
        }
    }
}
