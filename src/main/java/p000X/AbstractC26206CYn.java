package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.wellbeing.ondevicenudity.forwarding.view.NudityProtectionForwardFrictionNux;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CYn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26206CYn {
    public FbUserSession A00;

    public void A00(Context context, ThreadKey threadKey, Function0 function0) {
        FragmentActivity fragmentActivity;
        C24750yX.A0G(context, 0);
        Activity activityA00 = C0A0.A00(context);
        if (!(activityA00 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityA00) == null) {
            function0.invoke();
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C0X0 c0x0BH4 = fragmentActivity.BH4();
        C24750yX.A0C(c0x0BH4);
        C27025Cnb c27025Cnb = new C27025Cnb(function0);
        NudityProtectionForwardFrictionNux nudityProtectionForwardFrictionNux = new NudityProtectionForwardFrictionNux();
        nudityProtectionForwardFrictionNux.A00 = c27025Cnb;
        nudityProtectionForwardFrictionNux.A0x(c0x0BH4, "NudityProtectionForwardFrictionNux");
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C18N.A1I(C18P.A0W().edit(), C18O.A0K(((C29071Hm) C1C7.A05(fbUserSession, 131496)).A00("odnc_has_seen_forward_friction"), threadKey.toString()), true);
    }

    public boolean A01(ThreadKey threadKey, MediaMessageItem mediaMessageItem) {
        ParticipantInfo participantInfo;
        UserKey userKey;
        Message messageAzZ = mediaMessageItem.AzZ();
        String str = (messageAzZ == null || (participantInfo = messageAzZ.A0L) == null || (userKey = participantInfo.A0G) == null) ? null : userKey.f3830id;
        FbUserSession fbUserSession = this.A00;
        return !AbstractC22355AkG.A1Z(fbUserSession, str) && mediaMessageItem.AuJ() == 2 && !D44.A00.A00(fbUserSession, threadKey) && C149516xq.A00(this.A00);
    }

    public boolean A02(ThreadKey threadKey, MediaMessageItem mediaMessageItem) {
        ParticipantInfo participantInfo;
        UserKey userKey;
        Message messageAzZ = mediaMessageItem.AzZ();
        String str = (messageAzZ == null || (participantInfo = messageAzZ.A0L) == null || (userKey = participantInfo.A0G) == null) ? null : userKey.f3830id;
        FbUserSession fbUserSession = this.A00;
        return !AbstractC22355AkG.A1Z(fbUserSession, str) && mediaMessageItem.AuJ() == 2 && D44.A00.A00(fbUserSession, threadKey) && C149516xq.A00(this.A00);
    }
}
