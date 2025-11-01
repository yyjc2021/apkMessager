package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.messagedecoration.CommunityMessagingInThreadTranslationMessageDecoration;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.writewithai.plugins.composerlifecycle.WriteWithAiComposerLifecycleImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Optional;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8su */
/* loaded from: classes5.dex */
public final class C187988su extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f547$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C187988su(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f547$t = i;
        switch (i) {
            case 0:
                cls = CommunityMessagingInThreadTranslationMessageDecoration.class;
                str = "doOnVisible()V";
                i2 = 0;
                str2 = "doOnVisible";
                break;
            case 1:
                cls = WriteWithAiComposerLifecycleImplementation.class;
                str = "onHandled()V";
                i2 = 0;
                str2 = "onHandled";
                break;
            case 2:
                cls = C7rY.class;
                str = "showSomethingWentWrongSnackbar()V";
                i2 = 0;
                str2 = "showSomethingWentWrongSnackbar";
                break;
            case 3:
                cls = C145526qq.class;
                str = "enableAvatarGreetingQuickReply()Z";
                i2 = 0;
                str2 = "enableAvatarGreetingQuickReply";
                break;
            case 4:
                cls = C176128Kb.class;
                str = "getParticipantLabel()Ljava/lang/String;";
                i2 = 0;
                str2 = "getParticipantLabel";
                break;
            case 5:
                cls = C185518nv.class;
                str = "enableCallStyle()Z";
                i2 = 0;
                str2 = "enableCallStyle";
                break;
            default:
                cls = InterfaceC22233AiB.class;
                str = "onFullImpression()V";
                i2 = 0;
                str2 = "onFullImpression";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA01;
        InterfaceC22199AhX interfaceC22199AhX;
        View view;
        ThreadKey threadKey;
        switch (this.f547$t) {
            case 0:
                CommunityMessagingInThreadTranslationMessageDecoration communityMessagingInThreadTranslationMessageDecoration = (CommunityMessagingInThreadTranslationMessageDecoration) this.receiver;
                AbstractC272018e.A05(67845);
                FbUserSession fbUserSession = communityMessagingInThreadTranslationMessageDecoration.A01;
                Context context = communityMessagingInThreadTranslationMessageDecoration.A00;
                C28051Cd c28051Cd = AbstractC178738ak.A00;
                C271818c c271818cA0F = AbstractC93744aC.A0F();
                C181488gO c181488gO = communityMessagingInThreadTranslationMessageDecoration.A03;
                if (c181488gO.Auf() != -1) {
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c271818cA0F.get();
                    String str = ((FbUserSessionImpl) fbUserSession).A00;
                    C28051Cd c28051Cd2 = AbstractC178738ak.A00;
                    int iAtr = fbSharedPreferences.Atr(C18O.A0K(c28051Cd2, AbstractC10760Rg.A0N(str, '/')), 0) + 1;
                    C48c c48cEdit = ((FbSharedPreferences) c271818cA0F.get()).edit();
                    c48cEdit.Ck8(C18O.A0K(c28051Cd2, AbstractC10760Rg.A0N(str, '/')), iAtr);
                    c48cEdit.commit();
                    C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A07(context, 83048);
                    ThreadSummary threadSummary = c181488gO.A05;
                    c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, null, null, (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : AbstractC165617oR.A0r(threadKey.A04), null, "message", "translation_mustache", "contextual_upsell_mustache", "thread_view", null, null));
                }
                return C0Es.A00;
            case 1:
                ((OneLineComposerView) ((C136686aw) ((WriteWithAiComposerLifecycleImplementation) this.receiver).A00).A00).A1B = true;
                return C0Es.A00;
            case 2:
                C7rY c7rY = (C7rY) this.receiver;
                Fragment fragment = c7rY.A01;
                if (fragment != null && (view = fragment.mView) != null) {
                    ((C93834aM) C273418w.A0D(c7rY.A0H)).A03(view, c7rY.A0R, C18N.A0t(c7rY.A00, 2132023215));
                }
                return C0Es.A00;
            case 3:
                C145526qq c145526qq = (C145526qq) this.receiver;
                AbstractC272018e.A05(67879);
                zA01 = C18N.A1X(C1CO.A0A(c145526qq.A02), 36323586394313041L);
                break;
            case 4:
                C176128Kb c176128Kb = (C176128Kb) this.receiver;
                InterfaceC22321Aji interfaceC22321Aji = (InterfaceC22321Aji) Optional.fromNullable(((C8r3) c176128Kb).A00).orNull();
                if (interfaceC22321Aji == null || (interfaceC22199AhX = c176128Kb.A03) == null) {
                    return null;
                }
                return interfaceC22199AhX.AX2(interfaceC22321Aji.getContext());
            case 5:
                zA01 = C185518nv.A01((C185518nv) this.receiver);
                break;
            default:
                ((InterfaceC22233AiB) this.receiver).C7B();
                return C0Es.A00;
        }
        return Boolean.valueOf(zA01);
    }
}
