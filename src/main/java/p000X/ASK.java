package p000X;

import android.content.Context;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes5.dex */
public final class ASK implements Runnable {
    public static final String __redex_internal_original_name = "ModeratorControlsImplementation$moderatorControlsStateListener$1$onParticipantMuted$1";
    public final /* synthetic */ ModeratorControlsImplementation A00;
    public final /* synthetic */ String A01;

    public ASK(ModeratorControlsImplementation moderatorControlsImplementation, String str) {
        this.A00 = moderatorControlsImplementation;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8MC c8mcA0p;
        ModeratorControlsImplementation moderatorControlsImplementation = this.A00;
        String str = this.A01;
        if (str == null || (c8mcA0p = AbstractC165637oT.A0p(moderatorControlsImplementation.A02, str)) == null) {
            return;
        }
        C8KB c8kb = ((AbstractC199529br) moderatorControlsImplementation).A00;
        if (c8kb != null) {
            C9Z8 c9z8 = C9Z8.A0l;
            Context context = moderatorControlsImplementation.A00;
            c8kb.A03(new C194939Hi(null, null, EnumC34131dQ.A57, EnumC45771zl.SIZE_28, new C209299xJ(A8B.A00(moderatorControlsImplementation, 60), C18N.A0t(context, 2132032248)), null, c9z8, AbstractC165627oS.A14(context, c8mcA0p.A07, 2132032250), context.getString(2132032249), C17700kr.A00, AbstractC165627oS.A0o(moderatorControlsImplementation.A04).Abf(), C01903.rooms_notification_icon_background, AbstractC204569nK.A00, false));
        }
        if (AbstractC165637oT.A0m(moderatorControlsImplementation.A03).A0Q) {
            C8JM.A08((C8JM) C273418w.A0D(moderatorControlsImplementation.A09), "mute_notification_executed", str);
        } else {
            AbstractC165637oT.A0n().A04(AbstractC165627oS.A0l(moderatorControlsImplementation.A07).A01, "PARTICIPANT_MUTE_NOTIFICATION_SHOWN", "CALL_UI");
        }
    }
}
