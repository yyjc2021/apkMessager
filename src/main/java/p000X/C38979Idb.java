package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.payments.confirmation.SecondaryActionPostPurchaseRowView;

/* renamed from: X.Idb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38979Idb extends LMA {
    public AbstractC48678NGv A00;

    @Override // p000X.LMA
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        int i;
        L6L l6l = (L6L) interfaceC44120KrQ;
        SecondaryActionPostPurchaseRowView secondaryActionPostPurchaseRowView = (SecondaryActionPostPurchaseRowView) this.A0I;
        secondaryActionPostPurchaseRowView.A0F(this.A00);
        secondaryActionPostPurchaseRowView.A02 = l6l;
        secondaryActionPostPurchaseRowView.A03.setText(l6l.AXI());
        int iAke = secondaryActionPostPurchaseRowView.A02.Ake();
        GlyphView glyphView = secondaryActionPostPurchaseRowView.A00;
        if (iAke <= 0) {
            i = 8;
        } else {
            glyphView.setImageResource(iAke);
            glyphView = secondaryActionPostPurchaseRowView.A00;
            i = 0;
        }
        glyphView.setVisibility(i);
        secondaryActionPostPurchaseRowView.setOnClickListener(secondaryActionPostPurchaseRowView);
        secondaryActionPostPurchaseRowView.setEnabled(!secondaryActionPostPurchaseRowView.A02.BV0());
        secondaryActionPostPurchaseRowView.A01.setVisibility(AbstractC165627oS.A01(secondaryActionPostPurchaseRowView.A02.BV0() ? 1 : 0));
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
        this.A00 = abstractC48678NGv;
    }
}
