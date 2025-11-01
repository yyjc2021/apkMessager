package p000X;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class HT8 {
    public final C40243J6g A00;
    public final int A01;

    public HT8(Context context, int i) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, DialogInterfaceC37358Hog.A02(context, i));
        C40243J6g c40243J6g = new C40243J6g();
        c40243J6g.A0P = false;
        c40243J6g.A00 = -1;
        c40243J6g.A03 = contextThemeWrapper;
        c40243J6g.A0M = true;
        c40243J6g.A0D = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c40243J6g;
        this.A01 = i;
    }

    public DialogInterfaceC37358Hog A03() {
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = A0L();
        dialogInterfaceC37358HogA0L.show();
        return dialogInterfaceC37358HogA0L;
    }

    public final void A04() {
        A0K(true);
    }

    public void A05(int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0H = c40243J6g.A03.getText(i);
    }

    public void A06(DialogInterface.OnCancelListener onCancelListener) {
        this.A00.A04 = onCancelListener;
    }

    public final void A07(DialogInterface.OnClickListener onClickListener) {
        A0B(onClickListener, 2132021593);
    }

    public final void A08(DialogInterface.OnClickListener onClickListener) {
        A0B(onClickListener, R.string.cancel);
    }

    public final void A09(DialogInterface.OnClickListener onClickListener) {
        A0D(onClickListener, R.string.ok);
    }

    public final void A0A(DialogInterface.OnClickListener onClickListener) {
        A0D(onClickListener, 2132021612);
    }

    public void A0B(DialogInterface.OnClickListener onClickListener, int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0I = c40243J6g.A03.getText(i);
        c40243J6g.A05 = onClickListener;
    }

    public void A0C(DialogInterface.OnClickListener onClickListener, int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0J = c40243J6g.A03.getText(i);
        c40243J6g.A06 = onClickListener;
    }

    public void A0D(DialogInterface.OnClickListener onClickListener, int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0K = c40243J6g.A03.getText(i);
        c40243J6g.A08 = onClickListener;
    }

    public void A0E(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0I = charSequence;
        c40243J6g.A05 = onClickListener;
    }

    public void A0F(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0J = charSequence;
        c40243J6g.A06 = onClickListener;
    }

    public void A0G(DialogInterface.OnClickListener onClickListener, CharSequence charSequence) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0K = charSequence;
        c40243J6g.A08 = onClickListener;
    }

    public void A0H(DialogInterface.OnDismissListener onDismissListener) {
        this.A00.A09 = onDismissListener;
    }

    public void A0I(View view) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0F = view;
        c40243J6g.A0P = false;
    }

    public void A0J(CharSequence charSequence) {
        this.A00.A0H = charSequence;
    }

    public void A0K(boolean z) {
        this.A00.A0M = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x011b A[PHI: r8
      0x011b: PHI (r8v4 int) = (r8v3 int), (r8v5 int) binds: [B:207:0x0114, B:210:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogInterfaceC37358Hog A0L() {
        ListAdapter c37269HmA;
        AdapterView.OnItemClickListener k1i;
        C40243J6g c40243J6g = this.A00;
        Context context = c40243J6g.A03;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = new DialogInterfaceC37358Hog(context, DialogInterfaceC37358Hog.A02(context, this.A01));
        Context context2 = dialogInterfaceC37358Hog.getContext();
        Window window = dialogInterfaceC37358Hog.getWindow();
        C41643Jkz c41643Jkz = new C41643Jkz();
        c41643Jkz.A0Y = false;
        c41643Jkz.A01 = -1;
        c41643Jkz.A0E = K09.A00(c41643Jkz, 0);
        c41643Jkz.A08 = context2;
        c41643Jkz.A0Q = dialogInterfaceC37358Hog;
        c41643Jkz.A0H = window;
        HandlerC37145HjP handlerC37145HjP = new HandlerC37145HjP();
        handlerC37145HjP.A00 = AbstractC93734aB.A1C(dialogInterfaceC37358Hog);
        c41643Jkz.A0A = handlerC37145HjP;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, AbstractC1072351x.A04, com.facebook.orca.R.attr._name_removed__res_0x7f040063, 0);
        c41643Jkz.A00 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        c41643Jkz.A03 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        c41643Jkz.A04 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        c41643Jkz.A05 = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        c41643Jkz.A02 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        c41643Jkz.A0X = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        HZ0 hz0 = (HZ0) AbstractDialogC36569HYz.A01(dialogInterfaceC37358Hog);
        if (hz0.A0X) {
            hz0.A0X = false;
        }
        HZ0.A0B(hz0);
        hz0.A0e = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dialogInterfaceC37358Hog.A00 = c41643Jkz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        View view = c40243J6g.A0E;
        if (view != null) {
            c41643Jkz.A0F = view;
        } else {
            CharSequence charSequence = c40243J6g.A0L;
            if (charSequence != null) {
                c41643Jkz.A0W = charSequence;
                TextView textView = c41643Jkz.A0P;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c40243J6g.A0C;
            if (drawable != null) {
                c41643Jkz.A09 = drawable;
                ImageView imageView = c41643Jkz.A0L;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c41643Jkz.A0L.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = c40243J6g.A0H;
        if (charSequence2 != null) {
            c41643Jkz.A0V = charSequence2;
            TextView textView2 = c41643Jkz.A0O;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = c40243J6g.A0K;
        if (charSequence3 != null) {
            DialogInterface.OnClickListener onClickListener = c40243J6g.A08;
            Message messageObtainMessage = null;
            if (onClickListener != null) {
                messageObtainMessage = c41643Jkz.A0A.obtainMessage(-1, onClickListener);
            }
            c41643Jkz.A0U = charSequence3;
            c41643Jkz.A0D = messageObtainMessage;
        }
        CharSequence charSequence4 = c40243J6g.A0I;
        if (charSequence4 != null) {
            DialogInterface.OnClickListener onClickListener2 = c40243J6g.A05;
            Message messageObtainMessage2 = null;
            if (onClickListener2 != null) {
                messageObtainMessage2 = c41643Jkz.A0A.obtainMessage(-2, onClickListener2);
            }
            c41643Jkz.A0S = charSequence4;
            c41643Jkz.A0B = messageObtainMessage2;
        }
        CharSequence charSequence5 = c40243J6g.A0J;
        if (charSequence5 != null) {
            DialogInterface.OnClickListener onClickListener3 = c40243J6g.A06;
            Message messageObtainMessage3 = null;
            if (onClickListener3 != null) {
                messageObtainMessage3 = c41643Jkz.A0A.obtainMessage(-3, onClickListener3);
            }
            c41643Jkz.A0T = charSequence5;
            c41643Jkz.A0C = messageObtainMessage3;
        }
        if (c40243J6g.A0Q != null || c40243J6g.A0G != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c40243J6g.A0D.inflate(c41643Jkz.A03, (ViewGroup) null);
            int i = 1;
            if (c40243J6g.A0N) {
                c37269HmA = new C37272HmD(c40243J6g.A03, c40243J6g, alertController$RecycleListView, c40243J6g.A0Q, c41643Jkz.A04);
            } else {
                int i2 = c40243J6g.A0O ? c41643Jkz.A05 : c41643Jkz.A02;
                c37269HmA = c40243J6g.A0G;
                if (c37269HmA == null) {
                    c37269HmA = new C37269HmA(c40243J6g.A03, i2, R.id.text1, c40243J6g.A0Q);
                }
            }
            c41643Jkz.A0M = c37269HmA;
            c41643Jkz.A01 = c40243J6g.A00;
            if (c40243J6g.A07 != null) {
                k1i = new K1J(c40243J6g, c41643Jkz, 0);
            } else {
                if (c40243J6g.A0B != null) {
                    k1i = new K1I(c40243J6g, alertController$RecycleListView, c41643Jkz);
                }
                if (c40243J6g.A0O) {
                    alertController$RecycleListView.setChoiceMode(i);
                    c41643Jkz.A0N = alertController$RecycleListView;
                } else {
                    if (c40243J6g.A0N) {
                        i = 2;
                        alertController$RecycleListView.setChoiceMode(i);
                    }
                    c41643Jkz.A0N = alertController$RecycleListView;
                }
            }
            alertController$RecycleListView.setOnItemClickListener(k1i);
            if (c40243J6g.A0O) {
            }
        }
        View view2 = c40243J6g.A0F;
        if (view2 != null) {
            if (c40243J6g.A0P) {
                int i3 = c40243J6g.A01;
                int i4 = c40243J6g.A02;
                c41643Jkz.A0G = view2;
                c41643Jkz.A0Y = true;
                c41643Jkz.A06 = i3;
                c41643Jkz.A07 = i4;
            } else {
                c41643Jkz.A0G = view2;
                c41643Jkz.A0Y = false;
            }
        }
        dialogInterfaceC37358Hog.setCancelable(c40243J6g.A0M);
        if (c40243J6g.A0M) {
            dialogInterfaceC37358Hog.setCanceledOnTouchOutside(true);
        }
        dialogInterfaceC37358Hog.setOnCancelListener(c40243J6g.A04);
        dialogInterfaceC37358Hog.setOnDismissListener(c40243J6g.A09);
        DialogInterface.OnKeyListener onKeyListener = c40243J6g.A0A;
        if (onKeyListener != null) {
            dialogInterfaceC37358Hog.setOnKeyListener(onKeyListener);
        }
        return dialogInterfaceC37358Hog;
    }

    public void A0M(int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0L = c40243J6g.A03.getText(i);
    }

    public void A0N(DialogInterface.OnClickListener onClickListener, CharSequence[] charSequenceArr) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0Q = charSequenceArr;
        c40243J6g.A07 = onClickListener;
    }

    public void A0O(DialogInterface.OnClickListener onClickListener, CharSequence[] charSequenceArr, int i) {
        C40243J6g c40243J6g = this.A00;
        c40243J6g.A0Q = charSequenceArr;
        c40243J6g.A07 = onClickListener;
        c40243J6g.A00 = i;
        c40243J6g.A0O = true;
    }

    public void A0P(CharSequence charSequence) {
        this.A00.A0L = charSequence;
    }

    public HT8(Context context) {
        this(context, DialogInterfaceC37358Hog.A02(context, 0));
    }
}
