package p000X;

import android.content.DialogInterface;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;
import com.facebook.messaging.threadmute.ThreadNotificationMuteDialogActivity;

/* loaded from: classes7.dex */
public final class GUU implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f1769$t;
    public final Object A00;

    public GUU(EGJ egj, int i) {
        this.f1769$t = i;
        if (3 - i != 0) {
            this.A00 = egj;
        } else {
            this.A00 = egj;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        EGJ egj;
        switch (this.f1769$t) {
            case 0:
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                ((AbstractC25831CFz) this.A00).A1b();
                return;
            case 1:
                C34107G5o c34107G5o = ((C35028GjL) this.A00).A0B;
                c34107G5o.A04 = false;
                C34107G5o.A00(c34107G5o);
                return;
            case 2:
                ((C40829JUg) this.A00).A0D = false;
                return;
            case 3:
            case 5:
                egj = (EGJ) this.A00;
                break;
            case 4:
                egj = (EGJ) this.A00;
                egj.A0z = false;
                break;
            case 6:
            case 8:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 7:
                EI1 ei1 = (EI1) this.A00;
                FwU fwU = ei1.A06;
                if (fwU != null) {
                    EGJ egj2 = fwU.A00;
                    ECG.A0V(egj2).A00("dismiss_seensheet");
                    EGJ.A0n(egj2);
                    ei1.A03 = null;
                    return;
                }
                return;
            case 9:
                if (((JoinVideoChatActivity) this.A00).A02 == null) {
                    C24750yX.A0O("roomsJoinActivityHelper");
                    throw C0RU.createAndThrow();
                }
                return;
            case 10:
                ((C35465Gsm) this.A00).AGJ();
                return;
            case 11:
                ThreadNotificationMuteDialogActivity.A1B((ThreadNotificationMuteDialogActivity) this.A00);
                return;
            case 12:
            case 13:
                ((FbFragmentActivity) this.A00).finish();
                return;
        }
        EGJ.A0n(egj);
    }

    public GUU(Object obj, int i) {
        this.f1769$t = i;
        this.A00 = obj;
    }
}
