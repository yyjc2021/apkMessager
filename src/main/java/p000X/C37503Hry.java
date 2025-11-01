package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.p089ui.AttachReceiptCopyButtonView;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hry */
/* loaded from: classes8.dex */
public final class C37503Hry extends C4K7 {
    public FbUserSession A00;
    public C273418w A01;
    public C37608Hth A02;
    public C40986JaG A03;
    public List A04;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C37608Hth c37608Hth = (C37608Hth) c44c;
        C24750yX.A0G(c37608Hth, 0);
        FbUserSession fbUserSession = this.A00;
        BankAccountDetail bankAccountDetail = (BankAccountDetail) this.A04.get(i);
        C18O.A1K(fbUserSession, 0, bankAccountDetail);
        c37608Hth.A03 = bankAccountDetail;
        BetterTextView betterTextView = c37608Hth.A07;
        if (betterTextView != null) {
            betterTextView.setText(bankAccountDetail.A04);
        }
        BetterTextView betterTextView2 = c37608Hth.A06;
        if (betterTextView2 != null) {
            betterTextView2.setText(bankAccountDetail.A01);
        }
        BetterTextView betterTextView3 = c37608Hth.A05;
        if (betterTextView3 != null) {
            betterTextView3.setText(bankAccountDetail.A00);
        }
        ImageView imageView = c37608Hth.A01;
        if (imageView != null) {
            try {
                AbstractC1286864n.A01(AbstractC93734aB.A0F(bankAccountDetail.A03), imageView, C37608Hth.A0A, C37608Hth.A09);
            } catch (SecurityException e) {
                C18960nH.A0H(C37608Hth.__redex_internal_original_name, "Cannot parse image uri", e);
            }
        }
        AttachReceiptCopyButtonView attachReceiptCopyButtonView = c37608Hth.A04;
        attachReceiptCopyButtonView.A0U(AbstractC93734aB.A0B(attachReceiptCopyButtonView), fbUserSession, false);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0079, viewGroup, false);
        CallerContext callerContext = C37608Hth.A09;
        AbstractC22357AkI.A1P(viewInflate);
        C37608Hth c37608Hth = new C37608Hth(viewInflate);
        c37608Hth.A00 = AnonymousClass001.A09();
        MigColorScheme migColorSchemeA0W = AbstractC36439HSu.A0W(viewInflate);
        View viewRequireViewById = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b01f7);
        String strA00 = AbstractC44809L6o.A00(140);
        C24750yX.A0K(viewRequireViewById, strA00);
        BetterTextView betterTextView = (BetterTextView) viewRequireViewById;
        c37608Hth.A07 = betterTextView;
        View viewRequireViewById2 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b01f6);
        C24750yX.A0K(viewRequireViewById2, strA00);
        BetterTextView betterTextView2 = (BetterTextView) viewRequireViewById2;
        c37608Hth.A06 = betterTextView2;
        View viewRequireViewById3 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b01f5);
        C24750yX.A0K(viewRequireViewById3, strA00);
        BetterTextView betterTextView3 = (BetterTextView) viewRequireViewById3;
        c37608Hth.A05 = betterTextView3;
        View viewRequireViewById4 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b01f4);
        C24750yX.A0K(viewRequireViewById4, ECE.A00(0));
        c37608Hth.A01 = (ImageView) viewRequireViewById4;
        AttachReceiptCopyButtonView attachReceiptCopyButtonView = (AttachReceiptCopyButtonView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b05c7);
        c37608Hth.A04 = attachReceiptCopyButtonView;
        c37608Hth.A02 = this;
        AbstractC22355AkG.A16(betterTextView, migColorSchemeA0W);
        ECG.A1B(betterTextView2, migColorSchemeA0W);
        ECG.A1B(betterTextView3, migColorSchemeA0W);
        K07.A01(attachReceiptCopyButtonView, c37608Hth, 27);
        c37608Hth.A08 = new KSV(c37608Hth);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37608Hth;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }
}
