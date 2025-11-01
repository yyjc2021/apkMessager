package p000X;

import android.view.View;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GuR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35564GuR implements InterfaceC22172Ah0 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ MessagingInThreadToggleTranslationMenuItemImpl A01;

    public C35564GuR(View view, MessagingInThreadToggleTranslationMenuItemImpl messagingInThreadToggleTranslationMenuItemImpl) {
        this.A01 = messagingInThreadToggleTranslationMenuItemImpl;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbc(Integer num) {
        MessagingInThreadToggleTranslationMenuItemImpl messagingInThreadToggleTranslationMenuItemImpl = this.A01;
        View view = this.A00;
        C93834aM c93834aM = (C93834aM) C273318u.A05(messagingInThreadToggleTranslationMenuItemImpl.A00, 67082);
        try {
            MigColorScheme migColorSchemeB0P = messagingInThreadToggleTranslationMenuItemImpl.A02.B0P();
            C24750yX.A0C(migColorSchemeB0P);
            AbstractC22359AkK.A17(view.getContext(), view, migColorSchemeB0P, c93834aM, 2132023194);
        } catch (IllegalArgumentException e) {
            C18960nH.A0H("MessagingInThreadToggleTranslationMenuItemImpl", "failed to show translation error snackbar", e);
        }
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbd() {
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbe() {
    }
}
