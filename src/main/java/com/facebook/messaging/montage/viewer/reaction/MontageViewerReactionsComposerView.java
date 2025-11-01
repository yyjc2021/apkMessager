package com.facebook.messaging.montage.viewer.reaction;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomFrameLayout;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC18140lj;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.ECK;
import p000X.EIB;
import p000X.EIE;
import p000X.EnumC34131dQ;
import p000X.HTL;

/* loaded from: classes7.dex */
public final class MontageViewerReactionsComposerView extends CustomFrameLayout {
    public final LinearLayout A00;
    public final C273418w A01;
    public final MontageViewerReactionsComposerScrollView A02;
    public final EIE A03;
    public final HTL A04;
    public final EIB A05;
    public final UserTileView A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        HTL htlA0H = AbstractC22355AkG.A0H(243);
        this.A04 = htlA0H;
        this.A01 = C273518x.A00(98439);
        A0T(C01932._name_removed__res_0x7f1e04de);
        setClipChildren(false);
        this.A06 = (UserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1807);
        this.A00 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee0);
        this.A05 = new EIB();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        AbstractC165617oR.A19(this.A01, fbUserSessionA08, 0);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72340842839087085L);
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dea);
        try {
            if (zA1X) {
                FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169c);
                AbstractC272018e.A0F(htlA0H);
                EIE eie = new EIE(fbUserSessionA08, glyphView, fbTextView);
                AbstractC272018e.A0D();
                this.A03 = eie;
                AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169c).setVisibility(0);
                AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169b).setVisibility(8);
            } else {
                FbTextView fbTextView2 = (FbTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169b);
                AbstractC272018e.A0F(htlA0H);
                EIE eie2 = new EIE(fbUserSessionA08, glyphView, fbTextView2);
                AbstractC272018e.A0D();
                this.A03 = eie2;
                AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169c).setVisibility(8);
                AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b169b).setVisibility(0);
            }
            EIE eie3 = this.A03;
            GlyphView glyphView2 = eie3.A02;
            glyphView2.setImageResource(AbstractC165617oR.A0D(eie3.A03).A04(EnumC34131dQ.A0R));
            glyphView2.setVisibility(AbstractC165627oS.A01(C18N.A1X(AbstractC165617oR.A0Q(eie3.A04), 72343673219917953L) ? 1 : 0));
            eie3.A05.setText(2132027386);
            this.A02 = (MontageViewerReactionsComposerScrollView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13b4);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final void A0U() {
        UserTileView userTileView = this.A06;
        userTileView.setVisibility(8);
        userTileView.A03(null);
        userTileView.setOnClickListener(null);
    }

    public final void A0V(String str) {
        C24750yX.A0G(str, 0);
        EIE eie = this.A03;
        if (str.length() == 0) {
            eie.A05.setText(2132027386);
        } else {
            eie.A05.setText(str);
        }
    }

    public final void A0W(List list, Set set) {
        MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView = this.A02;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(montageViewerReactionsComposerScrollView.getContext());
        montageViewerReactionsComposerScrollView.setPadding(montageViewerReactionsComposerScrollView.getPaddingLeft(), montageViewerReactionsComposerScrollView.getPaddingTop(), montageViewerReactionsComposerScrollView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004), montageViewerReactionsComposerScrollView.getPaddingBottom());
        if (!C18N.A1X(C1CO.A05(fbUserSessionA0G), 72340842837120977L) || (!C24750yX.areEqual(montageViewerReactionsComposerScrollView.A0A.A00, list))) {
            EIB eib = montageViewerReactionsComposerScrollView.A0A;
            List list2 = eib.A00;
            list2.clear();
            list2.addAll(list);
            Set set2 = eib.A01;
            set2.clear();
            set2.addAll(set);
            MontageViewerReactionsComposerScrollView.A03(fbUserSessionA0G, montageViewerReactionsComposerScrollView);
        }
        EIB eib2 = this.A05;
        List list3 = eib2.A00;
        list3.clear();
        list3.addAll(list);
        Set set3 = eib2.A01;
        set3.clear();
        set3.addAll(set);
    }

    public final boolean A0X() {
        EIE eie = this.A03;
        FbTextView fbTextView = eie.A05;
        return fbTextView.getText().toString().length() == 0 || !AbstractC18140lj.A0c(fbTextView.getText().toString(), eie.A00.getResources().getString(2132027386), true);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        this.A02.scrollTo(i, i2);
        super.scrollTo(i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerReactionsComposerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
