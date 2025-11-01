package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.quicklog.reliability.CancelReason;

/* loaded from: classes7.dex */
public final class GTY implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1757$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public GTY(int i, long j, Object obj, Object obj2) {
        this.f1757$t = i;
        this.A02 = obj;
        this.A00 = j;
        this.A01 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1757$t) {
            case 0:
                C24750yX.A0G(dialogInterface, 0);
                C27744D2f.A00((C27744D2f) AbstractC165617oR.A0o(this.A01)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(this.A00), null, null, null, "cancel", AbstractC22351AkC.A00(586), "cancel_leave_community", AbstractC22351AkC.A00(517), null, null));
                break;
            case 1:
                C24750yX.A0G(dialogInterface, 0);
                ((C34422GQo) this.A01).A06(new C35224Gnj(), this.A00);
                AbstractC22352AkD.A1R(this.A02);
                break;
            default:
                BlockUserFragment blockUserFragment = (BlockUserFragment) this.A02;
                AbstractC93744aC.A0O(blockUserFragment.A0G).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
                GDP gdp = (GDP) AbstractC165617oR.A0o(this.A01);
                if (blockUserFragment.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                gdp.A00();
                return;
        }
        dialogInterface.dismiss();
    }
}
