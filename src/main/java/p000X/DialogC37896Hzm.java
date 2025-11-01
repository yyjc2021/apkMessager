package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.text.NumberFormat;

/* renamed from: X.Hzm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37896Hzm extends DialogC37024HhJ {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ColorFilter A06;
    public Drawable A07;
    public Drawable A08;
    public ProgressBar A09;
    public TextView A0A;
    public TextView A0B;
    public TextView A0C;
    public String A0D;
    public NumberFormat A0E;
    public boolean A0F;
    public Handler A0G;
    public CharSequence A0H;
    public boolean A0I;

    public DialogC37896Hzm(Context context, int i) {
        super(context, i);
        this.A03 = 0;
    }

    public static DialogC37896Hzm A01(Context context, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context, JCU.A00(context, C41611rx.A00) ? 4 : 5);
        if (charSequence != null) {
            dialogC37896Hzm.setTitle(charSequence);
        }
        dialogC37896Hzm.A04(charSequence2);
        dialogC37896Hzm.A05(z);
        dialogC37896Hzm.setCancelable(z2);
        dialogC37896Hzm.setOnCancelListener(null);
        C5ET.A00(dialogC37896Hzm);
        dialogC37896Hzm.show();
        return dialogC37896Hzm;
    }

    public static void A02(DialogC37896Hzm dialogC37896Hzm) {
        Handler handler;
        if (dialogC37896Hzm.A03 != 1 || (handler = dialogC37896Hzm.A0G) == null || handler.hasMessages(0)) {
            return;
        }
        dialogC37896Hzm.A0G.sendEmptyMessage(0);
    }

    @Override // p000X.DialogC37024HhJ
    public void A04(CharSequence charSequence) {
        if (this.A09 == null) {
            this.A0H = charSequence;
        } else if (this.A03 == 1) {
            super.A04(charSequence);
        } else {
            this.A0A.setText(charSequence);
        }
    }

    public void A05(boolean z) {
        ProgressBar progressBar = this.A09;
        if (progressBar != null) {
            progressBar.setIndeterminate(z);
        } else {
            this.A0I = z;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
            AbstractC127575zk.A01(this);
            AbstractC127575zk.A02(this);
        }
    }

    @Override // p000X.DialogC37024HhJ, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        View viewInflate;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC43441vY.A0t, R.attr._name_removed__res_0x7f040063, 0);
        if (this.A03 == 1) {
            this.A0G = new HandlerC36827Hdw(this, 1);
            viewInflate = layoutInflaterFrom.inflate(typedArrayObtainStyledAttributes.getResourceId(5, C01932._name_removed__res_0x7f1e01fd), (ViewGroup) null);
            this.A09 = (ProgressBar) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1225);
            this.A0B = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b1237);
            this.A0C = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b1238);
        } else {
            viewInflate = layoutInflaterFrom.inflate(typedArrayObtainStyledAttributes.getResourceId(6, C01932._name_removed__res_0x7f1e0200), (ViewGroup) null);
            this.A09 = (ProgressBar) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1225);
            this.A0A = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0de4);
        }
        C41642Jky c41642Jky = super.A00;
        c41642Jky.A0F = viewInflate;
        c41642Jky.A0V = false;
        this.A0A.setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        int i = this.A02;
        if (i > 0) {
            ProgressBar progressBar = this.A09;
            if (progressBar != null) {
                progressBar.setMax(i);
                A02(this);
            } else {
                this.A02 = i;
            }
        }
        int i2 = this.A04;
        if (i2 > 0) {
            if (this.A0F) {
                this.A09.setProgress(i2);
                A02(this);
            } else {
                this.A04 = i2;
            }
        }
        int i3 = this.A05;
        if (i3 > 0) {
            ProgressBar progressBar2 = this.A09;
            if (progressBar2 != null) {
                progressBar2.setSecondaryProgress(i3);
                A02(this);
            } else {
                this.A05 = i3;
            }
        }
        int i4 = this.A00;
        if (i4 > 0) {
            ProgressBar progressBar3 = this.A09;
            if (progressBar3 != null) {
                progressBar3.incrementProgressBy(i4);
                A02(this);
            } else {
                this.A00 = i4 + i4;
            }
        }
        int i5 = this.A01;
        if (i5 > 0) {
            ProgressBar progressBar4 = this.A09;
            if (progressBar4 != null) {
                progressBar4.incrementSecondaryProgressBy(i5);
                A02(this);
            } else {
                this.A01 = i5 + i5;
            }
        }
        Drawable drawable = this.A08;
        if (drawable != null) {
            ProgressBar progressBar5 = this.A09;
            if (progressBar5 != null) {
                progressBar5.setProgressDrawable(drawable);
            } else {
                this.A08 = drawable;
            }
        }
        Drawable drawable2 = this.A07;
        if (drawable2 != null) {
            ProgressBar progressBar6 = this.A09;
            if (progressBar6 != null) {
                progressBar6.setIndeterminateDrawable(drawable2);
            } else {
                this.A07 = drawable2;
            }
        }
        CharSequence charSequence = this.A0H;
        if (charSequence != null) {
            A04(charSequence);
        }
        A05(this.A0I);
        ColorFilter colorFilter = this.A06;
        if (colorFilter != null) {
            ProgressBar progressBar7 = this.A09;
            if (progressBar7 != null && progressBar7.getIndeterminateDrawable() != null) {
                this.A09.getIndeterminateDrawable().mutate().setColorFilter(colorFilter);
            }
            this.A06 = colorFilter;
        }
        A02(this);
        super.onCreate(bundle);
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.A0F = true;
        setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(this, 1));
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        this.A0F = false;
    }

    @Override // android.app.Dialog
    public void setCancelMessage(Message message) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
        }
        super.setCancelMessage(message);
    }

    @Override // android.app.Dialog
    public void setDismissMessage(Message message) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A01(this);
        }
        super.setDismissMessage(message);
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A00(this);
        }
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A01(this);
        }
        super.setOnDismissListener(onDismissListener);
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        if (AbstractC127575zk.A00) {
            AbstractC127575zk.A02(this);
        }
        super.setOnShowListener(onShowListener);
    }

    public DialogC37896Hzm(Context context) {
        super(context, DialogC37024HhJ.A00(context, 0));
        this.A03 = 0;
        this.A0D = "%1d/%2d";
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        this.A0E = percentInstance;
        percentInstance.setMaximumFractionDigits(0);
    }
}
