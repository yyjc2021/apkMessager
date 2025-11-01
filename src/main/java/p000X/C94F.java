package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.plugins.multireact.reactiondecoration.MultiReactPillDecoration;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.reactions.customreactions.views.CustomReactionEditorDialogFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.messaging.reactions.plugins.reactions.suggestion.CustomReactionSuggestionImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.94F */
/* loaded from: classes5.dex */
public final class C94F implements InterfaceC22059Aev {

    /* renamed from: $t */
    public final int f643$t;
    public final Object A00;

    public C94F(Object obj, int i) {
        this.f643$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22059Aev
    public void Bna(C41681s6 c41681s6, String str) {
        switch (this.f643$t) {
            case 0:
                MultiReactPillDecoration multiReactPillDecoration = (MultiReactPillDecoration) this.A00;
                C181488gO c181488gO = multiReactPillDecoration.A0A;
                InterfaceC187048r6 interfaceC187048r6 = multiReactPillDecoration.A09;
                MessageReactionsOverlayFragment messageReactionsOverlayFragmentA08 = MessageReactionsOverlayFragment.A08(null, interfaceC187048r6, null, c181488gO.A05, c181488gO, multiReactPillDecoration.A0B, C0RG.A0N, null, new int[]{0, 0}, false);
                messageReactionsOverlayFragmentA08.A0C = c181488gO;
                messageReactionsOverlayFragmentA08.A02 = interfaceC187048r6;
                messageReactionsOverlayFragmentA08.A07 = new C21213ACu();
                C0X0 c0x0 = multiReactPillDecoration.A01;
                String strA00 = AbstractC93724aA.A00(1532);
                if (c0x0.A0a(strA00) == null) {
                    messageReactionsOverlayFragmentA08.A1G(new C0A7(c0x0), strA00, true);
                }
                C95T c95t = (C95T) C273418w.A0D(multiReactPillDecoration.A08);
                C48c c48cA0A = C273418w.A0A(c95t.A02);
                c48cA0A.CkF(C18O.A0K(C95T.A00(c95t.A00), C95T.A01(c95t, c181488gO)), "pill_reacted");
                c48cA0A.commit();
                break;
            case 1:
                ((C2JG) this.A00).A05(C21781AaI.A00);
                break;
            case 2:
                C24750yX.A0I(c41681s6, str);
                CustomReactionSuggestionImplementation customReactionSuggestionImplementation = (CustomReactionSuggestionImplementation) this.A00;
                MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(customReactionSuggestionImplementation.A02);
                C181488gO c181488gO2 = customReactionSuggestionImplementation.A03;
                Message message = c181488gO2.A03;
                C24750yX.A0B(message);
                CJ3 cj3 = CJ3.A03;
                C18170lm c18170lm = C18170lm.A00;
                CustomReactionEditorDialogFragment customReactionEditorDialogFragmentA00 = AbstractC26486CeL.A00(message, c181488gO2.A05, cj3, new ReactionsSet(c18170lm, c18170lm), migColorSchemeA0m, customReactionSuggestionImplementation.A04, null);
                customReactionEditorDialogFragmentA00.A0x(customReactionSuggestionImplementation.A00, "CustomReactionSuggestionImplementation");
                Context contextA00 = C41681s6.A00(c41681s6);
                customReactionEditorDialogFragmentA00.A01 = new C21216ACx(contextA00, C273318u.A01(contextA00, 131404), customReactionSuggestionImplementation, str);
                CustomReactionSuggestionImplementation.A00(customReactionSuggestionImplementation.A01, c181488gO2, "quick_reaction_pill_tap", null, null);
                break;
            default:
                C24750yX.A0G(str, 1);
                C169697wO c169697wO = (C169697wO) this.A00;
                C169547w8 c169547w8 = c169697wO.A02;
                if (c169547w8 != null) {
                    c169547w8.A01(new ALG(c169697wO, str), new ALJ(1), C18170lm.A00);
                    c169547w8.A01.Bg8("quick_reaction_pill", "quick_reaction_pill_tap", null, null, null, null);
                    break;
                }
                break;
        }
    }
}
