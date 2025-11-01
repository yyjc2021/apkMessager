package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;
import com.facebook.messaging.rtc.links.join.p065ui.JoinVideoChatData;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class GTI implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f1749$t;
    public final Object A00;

    public GTI(Object obj, int i) {
        this.f1749$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        String str;
        switch (this.f1749$t) {
            case 0:
                ViewOnClickListenerC34483GaG viewOnClickListenerC34483GaG = (ViewOnClickListenerC34483GaG) this.A00;
                ((C58951Tfa) viewOnClickListenerC34483GaG.A01).A00(((C58948TfX) viewOnClickListenerC34483GaG.A00).A01.getString(2132034250));
                return;
            case 1:
                F4L f4l = (F4L) this.A00;
                A2P a2p = (A2P) f4l.A0G.get();
                Preconditions.checkNotNull(f4l.A00);
                String strA0y = ECI.A0y(f4l);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(a2p.A00), "page_rtc_setting_intervention_dialog_cancel");
                if (c62112rgA0A.isSampled()) {
                    AbstractC165617oR.A12(c62112rgA0A, strA0y);
                }
                f4l.A01 = C18N.A0g();
                return;
            case 2:
            case 3:
            default:
                ((DialogInterface.OnClickListener) this.A00).onClick(dialogInterface, -2);
                return;
            case 4:
                C32051EyB.A05((C41681s6) ((C35946H8k) this.A00).A00, C18N.A0g());
                return;
            case 5:
                EGJ egj = (EGJ) this.A00;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                EGJ.A0n(egj);
                return;
            case 6:
                F2j.A04((F2j) this.A00);
                return;
            case 7:
                JoinVideoChatActivity joinVideoChatActivity = (JoinVideoChatActivity) this.A00;
                C8JM c8jm = joinVideoChatActivity.A01;
                if (c8jm == null) {
                    str = "analyticsLogger";
                } else {
                    JoinVideoChatData joinVideoChatData = joinVideoChatActivity.A03;
                    if (joinVideoChatData == null) {
                        str = "joinVideoChatData";
                    } else {
                        String str2 = joinVideoChatData.A08;
                        GL7 gl7 = joinVideoChatActivity.A04;
                        if (gl7 != null) {
                            String strA02 = gl7.A02();
                            C56332fO c56332fOA00 = C8JM.A00(c8jm, "link_join_cancelled");
                            if (c56332fOA00 != null) {
                                c56332fOA00.A0C("links_link_url", str2);
                                c56332fOA00.A0C("reason", "user_aborted_in_progress_join");
                                c56332fOA00.A0C("links_surface", strA02);
                                c56332fOA00.Beo();
                            }
                            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(319), "link_join_cancelled", str2, "user_aborted_in_progress_join");
                            C273418w.A0G(joinVideoChatActivity.A0A);
                            joinVideoChatActivity.A06 = true;
                            joinVideoChatActivity.finish();
                            return;
                        }
                        str = "wakeupInfraDelegate";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                EW4 ew4 = (EW4) this.A00;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    EW4.A06(ew4);
                    return;
                }
                return;
            case 9:
                GLQ glq = ((C35508GtX) this.A00).A0C.A02;
                C24750yX.A0F(glq);
                glq.A02();
                return;
        }
    }
}
