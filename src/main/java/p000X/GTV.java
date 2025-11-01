package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;

/* loaded from: classes7.dex */
public final class GTV implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ BlockUserFragment A02;
    public final /* synthetic */ boolean A03;

    public GTV(C273418w c273418w, BlockUserFragment blockUserFragment, long j, boolean z) {
        this.A02 = blockUserFragment;
        this.A03 = z;
        this.A00 = j;
        this.A01 = c273418w;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        GDP gdp = (GDP) C273418w.A0D(this.A01);
        BlockUserFragment blockUserFragment = this.A02;
        if (blockUserFragment.A00 == null) {
            str = "fbUserSession";
        } else {
            if (C18P.A1Q(98344)) {
                long j = gdp.A00;
                if (j != 0) {
                    gdp.A01.flowMarkPoint(j, "block_confirm_click");
                }
            }
            GTD gtd = blockUserFragment.A0A;
            if (gtd != null) {
                gtd.A0F(this.A03, this.A00);
                InterfaceC36351HPc interfaceC36351HPc = blockUserFragment.A08;
                if (interfaceC36351HPc != null) {
                    interfaceC36351HPc.CFM();
                    return;
                }
                return;
            }
            str = "blockUserPresenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
