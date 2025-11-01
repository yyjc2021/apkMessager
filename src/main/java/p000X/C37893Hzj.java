package p000X;

import android.content.Context;
import android.content.DialogInterface;

/* renamed from: X.Hzj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37893Hzj extends C41804Jnv {
    public DialogInterface.OnClickListener A00;
    public DialogInterface.OnClickListener A01;
    public DialogInterface.OnClickListener A02;

    public C37893Hzj(Context context) {
        super(new C5ER(context));
    }

    @Override // p000X.C41804Jnv
    public DialogC37024HhJ A00() {
        DialogC37024HhJ dialogC37024HhJA00 = super.A00();
        C5ET.A00(dialogC37024HhJA00);
        return dialogC37024HhJA00;
    }

    @Override // p000X.C41804Jnv
    public void A04(DialogInterface.OnClickListener onClickListener, int i) {
        this.A00 = onClickListener;
        super.A04(onClickListener, i);
    }

    @Override // p000X.C41804Jnv
    public void A05(DialogInterface.OnClickListener onClickListener, int i) {
        this.A02 = onClickListener;
        super.A05(onClickListener, i);
    }

    @Override // p000X.C41804Jnv
    public void A06(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A00 = onClickListener;
        super.A06(onClickListener, charSequence);
    }

    @Override // p000X.C41804Jnv
    public void A07(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A01 = onClickListener;
        super.A07(onClickListener, charSequence);
    }

    @Override // p000X.C41804Jnv
    public void A08(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        this.A02 = onClickListener;
        super.A08(onClickListener, charSequence);
    }

    public void A0D(DialogInterface.OnClickListener onClickListener, int i) {
        this.A01 = onClickListener;
        JXT jxt = super.A01;
        jxt.A0E = jxt.A0M.getText(i);
        jxt.A03 = onClickListener;
    }
}
