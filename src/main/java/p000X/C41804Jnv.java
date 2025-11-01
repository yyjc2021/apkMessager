package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.View;

/* renamed from: X.Jnv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C41804Jnv {
    public int A00;
    public final JXT A01;

    public C41804Jnv(Context context, int i) {
        this.A01 = new JXT(new ContextThemeWrapper(context, DialogC37024HhJ.A00(context, i)));
        this.A00 = i;
    }

    public DialogC37024HhJ A00() {
        JXT jxt = this.A01;
        DialogC37024HhJ dialogC37024HhJ = new DialogC37024HhJ(jxt.A0M, this.A00);
        jxt.A00(dialogC37024HhJ.A00);
        dialogC37024HhJ.setCancelable(jxt.A0H);
        if (jxt.A0H) {
            dialogC37024HhJ.setCanceledOnTouchOutside(true);
        }
        dialogC37024HhJ.setOnCancelListener(jxt.A01);
        dialogC37024HhJ.setOnDismissListener(jxt.A06);
        return dialogC37024HhJ;
    }

    public DialogC37024HhJ A01() {
        DialogC37024HhJ dialogC37024HhJA00 = A00();
        try {
            dialogC37024HhJA00.show();
        } catch (Throwable unused) {
        }
        return dialogC37024HhJA00;
    }

    public void A02(int i) {
        JXT jxt = this.A01;
        jxt.A0C = jxt.A0M.getText(i);
    }

    public void A03(int i) {
        JXT jxt = this.A01;
        jxt.A0G = jxt.A0M.getText(i);
    }

    public void A04(DialogInterface.OnClickListener onClickListener, int i) {
        JXT jxt = this.A01;
        jxt.A0D = jxt.A0M.getText(i);
        jxt.A02 = onClickListener;
    }

    public void A05(DialogInterface.OnClickListener onClickListener, int i) {
        JXT jxt = this.A01;
        jxt.A0F = jxt.A0M.getText(i);
        jxt.A05 = onClickListener;
    }

    public void A06(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        JXT jxt = this.A01;
        jxt.A0D = charSequence;
        jxt.A02 = onClickListener;
    }

    public void A07(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        JXT jxt = this.A01;
        jxt.A0E = charSequence;
        jxt.A03 = onClickListener;
    }

    public void A08(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        JXT jxt = this.A01;
        jxt.A0F = charSequence;
        jxt.A05 = onClickListener;
    }

    public void A09(View view) {
        JXT jxt = this.A01;
        jxt.A0A = view;
        jxt.A0K = false;
    }

    public void A0A(CharSequence charSequence) {
        this.A01.A0C = charSequence;
    }

    public void A0B(CharSequence charSequence) {
        this.A01.A0G = charSequence;
    }

    public void A0C(boolean z) {
        this.A01.A0H = z;
    }

    public C41804Jnv(Context context) {
        this(context, DialogC37024HhJ.A00(context, 0));
    }
}
