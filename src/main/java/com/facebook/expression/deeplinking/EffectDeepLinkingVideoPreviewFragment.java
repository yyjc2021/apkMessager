package com.facebook.expression.deeplinking;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC48312Ay;
import p000X.AbstractC76793hO;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C196609Of;
import p000X.C199789cO;
import p000X.C201129gS;
import p000X.C205329og;
import p000X.C24750yX;
import p000X.C9RY;

/* loaded from: classes5.dex */
public final class EffectDeepLinkingVideoPreviewFragment extends AbstractC48312Ay {
    public C201129gS A00;
    public C199789cO A01;

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1687514129);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A01 = (C199789cO) AbstractC29061Hl.A06(C18P.A0L(this), 69534);
        this.A00 = (C201129gS) AbstractC165617oR.A0l(this, 69536);
        C199789cO c199789cO = this.A01;
        if (c199789cO != null) {
            c199789cO.A00 = new C205329og(this);
            Bundle bundle2 = this.mArguments;
            EffectItem effectItem = bundle2 != null ? (EffectItem) bundle2.getParcelable(AbstractC76793hO.A00(282)) : null;
            Bundle bundle3 = this.mArguments;
            String string = bundle3 != null ? bundle3.getString("CRYPTO_HASH") : null;
            if (effectItem != null) {
                C199789cO c199789cO2 = this.A01;
                if (c199789cO2 != null) {
                    c199789cO2.A01 = effectItem;
                    if (string != null) {
                    }
                    Context contextRequireContext = requireContext();
                    C196609Of c196609Of = new C196609Of(contextRequireContext, null);
                    c196609Of.A00 = (C9RY) AbstractC272018e.A07(contextRequireContext, 69535);
                    c196609Of.A01 = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, 66204);
                    C0DX.A08(-777746765, iA02);
                    return c196609Of;
                }
            } else if (string != null || this.A01 != null) {
                Context contextRequireContext2 = requireContext();
                C196609Of c196609Of2 = new C196609Of(contextRequireContext2, null);
                c196609Of2.A00 = (C9RY) AbstractC272018e.A07(contextRequireContext2, 69535);
                c196609Of2.A01 = (MigColorScheme) AbstractC272018e.A07(contextRequireContext2, 66204);
                C0DX.A08(-777746765, iA02);
                return c196609Of2;
            }
        }
        C24750yX.A0O("viewModel");
        throw C0RU.createAndThrow();
    }
}
