package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8zW */
/* loaded from: classes5.dex */
public abstract class AbstractC191338zW extends C8r3 {
    public final C80113nm A00;
    public final String A01;
    public final List A02;

    public AbstractC191338zW(String str) {
        super("set in CallScopedBasePresenter constructor");
        this.A02 = AnonymousClass001.A0t();
        this.A00 = AbstractC79973nY.A02(str);
        this.A01 = str;
        super.A02 = A0b();
    }

    public String A0b() {
        return this instanceof C176118Ka ? "AudioParticipantRsysPresenter" : this instanceof C176138Kc ? "CallStatusPresenter" : this instanceof C176128Kb ? "ParticipantPresenter" : this instanceof C8KY ? "SelfVideoParticipantPresenter" : this instanceof C8KZ ? "RemoteVideoParticipantPresenter" : this instanceof C176158Ke ? "EffectBarPresenter" : this instanceof C176168Kf ? "ActiveDrawerContainerPresenter" : this instanceof C176178Kg ? "CallControlsPresenter" : this instanceof C8GI ? "ActiveCallControlsPresenter" : this instanceof C176188Kh ? "LeaveCallScreenButtonRsysPresenter" : this instanceof C8Ki ? "MultiParticipantRsysPresenter" : this instanceof C176148Kd ? "IncomingCallPresenter" : this instanceof C176198Kj ? "NotificationPresenter" : this instanceof C8GH ? "CallPresenter" : this instanceof C197329Rf ? "RedialRsysPresenter" : this instanceof AnonymousClass984 ? "ScreenSharingDrawerPluginRsysPresenter" : this instanceof C197359Ri ? "CoplayDrawerPluginPresenter" : this instanceof C197319Re ? "SafetyWarningInterstitialPresenter" : this instanceof C197369Rj ? "ScreenSharingParticipantRsysPresenter" : this instanceof C197309Rd ? "GradientCallBackgroundPresenter" : this instanceof C197379Rk ? "MediaGridRsysPresenter" : this instanceof C197389Rl ? "SidebarPresenter" : this instanceof C176268Kv ? "DominantSpeakerParticipantsPresenter" : this instanceof C176298Ky ? "DominantSpeakerModeParticipantContainerPresenter" : this instanceof C197349Rh ? "RosterSheetHeaderPresenter" : "RosterSheetPresenter";
    }

    public final C90W A0c(Function1 function1, boolean z) {
        Function0 function0A01 = this.A00.A01(function1, z);
        this.A02.add(function0A01);
        return new C90W(40, function0A01, this);
    }
}
