package p000X;

import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.confirmation.ConfirmationMessageRowView;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.IdY */
/* loaded from: classes8.dex */
public final class C38976IdY extends LMA {
    public FbUserSession A00;

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae A[Catch: J08 -> 0x00be, TryCatch #0 {J08 -> 0x00be, blocks: (B:48:0x004b, B:50:0x006a, B:51:0x006e, B:53:0x0074, B:55:0x0090, B:57:0x009a, B:58:0x00aa, B:59:0x00ae, B:60:0x00b5), top: B:66:0x004b }] */
    @Override // p000X.LMA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0A(FbUserSession fbUserSession, InterfaceC44120KrQ interfaceC44120KrQ) {
        int i;
        int i2;
        BetterTextView betterTextView;
        C49698Nui c49698Nui = (C49698Nui) interfaceC44120KrQ;
        ConfirmationMessageRowView confirmationMessageRowView = (ConfirmationMessageRowView) this.A0I;
        confirmationMessageRowView.A01.setVisibility(8);
        confirmationMessageRowView.A00.setVisibility(8);
        confirmationMessageRowView.A03.setVisibility(8);
        confirmationMessageRowView.A02.setVisibility(8);
        String str = c49698Nui.A02;
        if (str != null) {
            confirmationMessageRowView.A01.setText(2132020704);
            confirmationMessageRowView.A01.setVisibility(0);
            confirmationMessageRowView.A00.setText(str);
            betterTextView = confirmationMessageRowView.A00;
        } else {
            CharSequence charSequence = c49698Nui.A01;
            if (charSequence != null) {
                confirmationMessageRowView.A01.setText(charSequence);
                confirmationMessageRowView.A01.setVisibility(0);
            }
            Lf3 lf3 = c49698Nui.A00;
            if (lf3 != null) {
                try {
                    TextWithEntitiesView textWithEntitiesView = confirmationMessageRowView.A03;
                    String strA0k = lf3.A0k();
                    Preconditions.checkNotNull(strA0k);
                    SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0k);
                    ImmutableList immutableListA0c = lf3.A0c(-938283306, C58462jc.class, -378253412);
                    if (!immutableListA0c.isEmpty()) {
                        C4GG it = immutableListA0c.iterator();
                        while (it.hasNext()) {
                            C58462jc c58462jcA0S = ECF.A0S(it);
                            C40924JYd c40924JYdA01 = AbstractC41008Jaf.A01(strA0k, ECG.A02(c58462jcA0S), ECG.A01(c58462jcA0S));
                            C58462jc c58462jcA0K = C18N.A0K(c58462jcA0S, -1298275357, 2012351341);
                            if (c58462jcA0K != null) {
                                String strA0o = c58462jcA0K.A0o();
                                if (Platform.stringIsNullOrEmpty(strA0o)) {
                                    i = c40924JYdA01.A01;
                                    i2 = i + c40924JYdA01.A00;
                                } else {
                                    i = c40924JYdA01.A01;
                                    i2 = i + c40924JYdA01.A00;
                                    spannableStringBuilderA0A.setSpan(new C39266Ikv(textWithEntitiesView, strA0o), i, i2, 18);
                                }
                            }
                            TextWithEntitiesView.A00(spannableStringBuilderA0A, textWithEntitiesView, i, i2);
                        }
                    }
                    textWithEntitiesView.setText(spannableStringBuilderA0A);
                    confirmationMessageRowView.A03.setVisibility(0);
                } catch (J08 e) {
                    C18960nH.A0J("ConfirmationMessageRowView", e.getMessage(), e);
                }
            }
            String str2 = c49698Nui.A03;
            if (str2 == null) {
                return;
            }
            confirmationMessageRowView.A02.setText(str2);
            betterTextView = confirmationMessageRowView.A02;
        }
        betterTextView.setVisibility(0);
    }

    @Override // p000X.LMA
    public void A0B(AbstractC48678NGv abstractC48678NGv) {
    }
}
