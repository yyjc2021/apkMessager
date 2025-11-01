package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KLZ implements InterfaceC44491KxY {
    public int A00;
    public Context A01;
    public AnonymousClass473 A02;

    private final void A00(SpannableStringBuilder spannableStringBuilder, C7MZ c7mz, int i, int i2) {
        Context context = this.A01;
        AnonymousClass473 anonymousClass473 = this.A02;
        int i3 = this.A00;
        C18Q.A0W(context, c7mz, anonymousClass473);
        C39704ItW c39704ItW = new C39704ItW();
        c39704ItW.A01 = context;
        c39704ItW.A03 = c7mz;
        c39704ItW.A02 = anonymousClass473;
        c39704ItW.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        spannableStringBuilder.setSpan(c39704ItW, i, i2, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 17);
        spannableStringBuilder.setSpan(new StyleSpan(1), i, i2, 17);
    }

    @Override // p000X.InterfaceC44491KxY
    public /* bridge */ /* synthetic */ Object BPo(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        A00(spannableStringBuilder, (C7MZ) abstractC40254J6r, i, i2);
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44491KxY
    public /* bridge */ /* synthetic */ void BQK(SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, int i, int i2) {
        C7MZ c7mz = (C7MZ) abstractC40254J6r;
        C18P.A1I(spannableStringBuilder, c7mz);
        A00(spannableStringBuilder, c7mz, i, i2);
    }
}
