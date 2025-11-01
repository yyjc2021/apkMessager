package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.composer.aibot.event.AiFeedbackLaunchBottomSheetEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AbJ */
/* loaded from: classes5.dex */
public final class C21844AbJ extends C0RQ implements Function2 {
    public final /* synthetic */ String $botResponseId;

    /* renamed from: $c */
    public final /* synthetic */ C44101wk f850$c;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isAiBotThread;
    public final /* synthetic */ String $mediaSource;
    public final /* synthetic */ String $messageType;
    public final /* synthetic */ InterfaceC21908AcS $renderableMessage;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C1724383l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21844AbJ(FbUserSession fbUserSession, C44101wk c44101wk, C1724383l c1724383l, ThreadKey threadKey, InterfaceC21908AcS interfaceC21908AcS, String str, String str2, String str3, boolean z) {
        super(2);
        this.$fbUserSession = fbUserSession;
        this.f850$c = c44101wk;
        this.$threadKey = threadKey;
        this.$renderableMessage = interfaceC21908AcS;
        this.$botResponseId = str;
        this.$isAiBotThread = z;
        this.$messageType = str2;
        this.$mediaSource = str3;
        this.this$0 = c1724383l;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        long j;
        String str3;
        String str4;
        long j2;
        C41681s6 c41681s6 = (C41681s6) obj;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        C24750yX.A0G(c41681s6, 0);
        C147216tr c147216tr = new C147216tr(this.$fbUserSession, C41681s6.A00(c41681s6));
        ThreadKey threadKey = this.$threadKey;
        InterfaceC21908AcS interfaceC21908AcS = this.$renderableMessage;
        String str5 = this.$botResponseId;
        boolean z = this.$isAiBotThread;
        String str6 = this.$messageType;
        String str7 = this.$mediaSource;
        A0Z a0z = (A0Z) AbstractC272018e.A05(69311);
        String str8 = AbstractC165607oQ.A0w(interfaceC21908AcS).A05.A06;
        if (zA1U) {
            if (z) {
                C18O.A1M(threadKey, 1, str6);
                str3 = "ai_feedback_positive";
                str4 = "message_action_shortcuts";
                j2 = 2;
            } else {
                C18O.A1N(threadKey, 1, str6);
                str3 = "ai_feedback_positive";
                str4 = "message_action_shortcuts";
                j2 = 0;
            }
            A0Z.A00(threadKey, a0z, str3, str8, str5, str4, str6, str7, j2);
            c147216tr.A01(this.$threadKey, new AiBotFeedbackParams(this.$botResponseId, null, null), true);
        } else {
            if (z) {
                C18O.A1M(threadKey, 1, str6);
                str = "ai_feedback_negative";
                str2 = "message_action_shortcuts";
                j = 2;
            } else {
                C18O.A1N(threadKey, 1, str6);
                str = "ai_feedback_negative";
                str2 = "message_action_shortcuts";
                j = 0;
            }
            A0Z.A00(threadKey, a0z, str, str8, str5, str2, str6, str7, j);
            this.this$0.A02.ARf(RequestHideSoftInput.A03);
            C4H5 c4h5 = this.this$0.A02;
            AiBotFeedbackParams aiBotFeedbackParams = new AiBotFeedbackParams(this.$botResponseId, null, null);
            ThreadKey threadKey2 = this.$threadKey;
            C24750yX.A0G(threadKey2, 2);
            C155847Qw c155847Qw = new C155847Qw();
            c155847Qw.A01 = aiBotFeedbackParams;
            c155847Qw.A00 = threadKey2;
            c155847Qw.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AiFeedbackLaunchBottomSheetEvent aiFeedbackLaunchBottomSheetEvent = new AiFeedbackLaunchBottomSheetEvent();
            aiFeedbackLaunchBottomSheetEvent.A00 = c155847Qw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(aiFeedbackLaunchBottomSheetEvent);
        }
        return C0Es.A00;
    }
}
