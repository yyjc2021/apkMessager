package p000X;

import android.widget.TextView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dix, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28922Dix implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f1402$t;
    public final Object A00;

    @NeverInline
    public C28922Dix(Object obj, int i) {
        this.f1402$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int selectionEnd;
        switch (this.f1402$t) {
            case 0:
                return AbstractC22356AkH.A0p(((C865541d) this.A00).A0Q);
            case 1:
                selectionEnd = ((TextView) this.A00).getSelectionStart();
                break;
            case 2:
                selectionEnd = ((TextView) this.A00).getSelectionEnd();
                break;
            case 3:
                return ((TextView) this.A00).getEditableText();
            case 4:
                ((OneLineComposerView) this.A00).CxV(C0RG.A0Y);
                return C0Es.A00;
            case 5:
                OneLineComposerView.A0C((OneLineComposerView) this.A00);
                return C0Es.A00;
            case 6:
                D9q d9q = ((MessengerMetaAiRealTimeSessionController) ((InterfaceC30131E9r) this.A00)).A09;
                if (d9q != null) {
                    d9q.A04();
                }
                return C0Es.A00;
            default:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                ClientInstruction clientInstruction = new ClientInstruction(null, null, 1);
                MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) ((InterfaceC30131E9r) AbstractC29061Hl.A06(anonymousClass473, 83199));
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = messengerMetaAiRealTimeSessionController.Ahw();
                if (metaAiRsysSdkRealTimeSessionAhw != null) {
                    D45.A00.A00(messengerMetaAiRealTimeSessionController.A00, metaAiRsysSdkRealTimeSessionAhw, clientInstruction);
                }
                return C0Es.A00;
        }
        return Integer.valueOf(selectionEnd);
    }
}
