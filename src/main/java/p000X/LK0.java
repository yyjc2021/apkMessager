package p000X;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class LK0 extends HT8 {
    public DialogInterface.OnClickListener A00;
    public DialogInterface.OnClickListener A01;
    public final C23961BSy A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LK0(Context context, int i) {
        super(new LHK(context), i);
        C24750yX.A0G(context, 1);
        this.A02 = new C23961BSy(null, 1, 0, false);
    }

    @Override // p000X.HT8
    public DialogInterfaceC37358Hog A03() {
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = A0L();
        AbstractC156037Tp.A00(dialogInterfaceC37358HogA0L);
        if (AbstractC165637oT.A1V()) {
            dialogInterfaceC37358HogA0L.show();
            return dialogInterfaceC37358HogA0L;
        }
        AnonymousClass001.A09().post(new RunnableC49999O7t(dialogInterfaceC37358HogA0L));
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.HT8
    public /* bridge */ /* synthetic */ void A06(DialogInterface.OnCancelListener onCancelListener) {
        super.A06(onCancelListener);
    }

    @Override // p000X.HT8
    public /* bridge */ /* synthetic */ void A0F(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        NQX nqx = new NQX(onClickListener, this, this.A02);
        this.A00 = nqx;
        super.A0F(nqx, charSequence);
    }

    @Override // p000X.HT8
    public /* bridge */ /* synthetic */ void A0G(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        NQX nqx = new NQX(onClickListener, this, this.A02);
        this.A01 = nqx;
        super.A0G(nqx, charSequence);
    }

    @Override // p000X.HT8
    public /* bridge */ /* synthetic */ void A0J(CharSequence charSequence) {
        super.A0J(charSequence);
    }

    @Override // p000X.HT8
    public DialogInterfaceC37358Hog A0L() {
        return super.A0L();
    }

    @Override // p000X.HT8
    public /* bridge */ /* synthetic */ void A0P(CharSequence charSequence) {
        super.A0P(charSequence);
    }
}
