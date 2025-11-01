package p000X;

import com.facebook.messaging.aibot.plugins.feedback.gutterfeedback.AIFeedbackGutterDecoration;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AbG */
/* loaded from: classes5.dex */
public final class C21841AbG extends C0RQ implements Function2 {
    public final /* synthetic */ String $botResponseId;

    /* renamed from: $c */
    public final /* synthetic */ C41681s6 f848$c;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ AIFeedbackGutterDecoration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21841AbG(C41681s6 c41681s6, AIFeedbackGutterDecoration aIFeedbackGutterDecoration, ThreadKey threadKey, String str) {
        super(2);
        this.this$0 = aIFeedbackGutterDecoration;
        this.$threadKey = threadKey;
        this.f848$c = c41681s6;
        this.$botResponseId = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C41681s6 c41681s6 = (C41681s6) obj;
        boolean zA1U = AnonymousClass001.A1U(obj2);
        C24750yX.A0G(c41681s6, 0);
        C147216tr c147216tr = new C147216tr(this.this$0.A00, C41681s6.A00(c41681s6));
        ThreadKey threadKey = this.$threadKey;
        if (threadKey != null) {
            C181488gO c181488gO = this.this$0.A02;
            String str = this.$botResponseId;
            if (zA1U) {
                AIFeedbackGutterDecoration.A00(threadKey, c181488gO, str, true);
                c147216tr.A01(this.$threadKey, new AiBotFeedbackParams(this.$botResponseId, null, null), true);
            } else {
                AIFeedbackGutterDecoration.A00(threadKey, c181488gO, str, false);
                c147216tr.A00(this.$threadKey, new AiBotFeedbackParams(this.$botResponseId, null, null), true);
            }
        }
        return C0Es.A00;
    }
}
