package p000X;

import android.view.View;
import com.facebook.messaging.translation.plugins.contextmenu.TranslationContextMenuItemImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GuS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35565GuS implements InterfaceC22172Ah0 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ TranslationContextMenuItemImpl A02;
    public final /* synthetic */ String A03;

    public C35565GuS(View view, C273418w c273418w, TranslationContextMenuItemImpl translationContextMenuItemImpl, String str) {
        this.A03 = str;
        this.A01 = c273418w;
        this.A02 = translationContextMenuItemImpl;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbc(Integer num) {
        if (num != null && num.intValue() == 4443001) {
            TranslationContextMenuItemImpl translationContextMenuItemImpl = this.A02;
            View view = this.A00;
            C93834aM c93834aM = (C93834aM) C273318u.A05(translationContextMenuItemImpl.A00, 67082);
            try {
                MigColorScheme migColorSchemeB0P = translationContextMenuItemImpl.A03.B0P();
                C24750yX.A0C(migColorSchemeB0P);
                AbstractC22359AkK.A17(view.getContext(), view, migColorSchemeB0P, c93834aM, 2132025692);
            } catch (IllegalArgumentException e) {
                C18960nH.A0H("TranslationContextMenuItem", "failed to show translation error snackbar", e);
            }
        }
        ((C1926696p) C273418w.A0D(this.A01)).A08((num == null || num.intValue() != 4443001) ? C9YH.A02 : C9YH.A03, this.A03);
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbd() {
        ((C1926696p) C273418w.A0D(this.A01)).A08(C9YH.A04, this.A03);
    }

    @Override // p000X.InterfaceC22172Ah0
    public void Cbe() {
        ((C1926696p) C273418w.A0D(this.A01)).A08(C9YH.A05, this.A03);
    }
}
