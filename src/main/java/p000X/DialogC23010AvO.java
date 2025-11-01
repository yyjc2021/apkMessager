package p000X;

import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;

/* renamed from: X.AvO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogC23010AvO extends Dialog {
    public final TextView A00;
    public final TextView A01;
    public final TextView A02;
    public final TextView A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC23010AvO(Context context, C23930BRh c23930BRh) {
        super(context, c23930BRh.A04);
        boolean zA1Z = AbstractC22357AkI.A1Z(c23930BRh);
        setContentView(c23930BRh.A01);
        this.A03 = (TextView) findViewById(c23930BRh.A05);
        this.A00 = (TextView) findViewById(c23930BRh.A00);
        this.A01 = (TextView) findViewById(c23930BRh.A02);
        this.A02 = (TextView) findViewById(c23930BRh.A03);
        setCanceledOnTouchOutside(false);
        setCancelable(zA1Z);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        this.A01.requestFocus();
    }
}
