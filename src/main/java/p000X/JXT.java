package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class JXT {
    public DialogInterface.OnCancelListener A01;
    public DialogInterface.OnClickListener A02;
    public DialogInterface.OnClickListener A03;
    public DialogInterface.OnClickListener A04;
    public DialogInterface.OnClickListener A05;
    public DialogInterface.OnDismissListener A06;
    public View A07;
    public View A08;
    public View A09;
    public View A0A;
    public ListAdapter A0B;
    public CharSequence A0C;
    public CharSequence A0D;
    public CharSequence A0E;
    public CharSequence A0F;
    public CharSequence A0G;
    public boolean A0J;
    public CharSequence[] A0L;
    public final Context A0M;
    public final LayoutInflater A0N;
    public boolean A0K = false;
    public int A00 = -1;
    public boolean A0I = true;
    public boolean A0H = true;

    public JXT(Context context) {
        this.A0M = context;
        this.A0N = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public void A00(C41642Jky c41642Jky) {
        View view = this.A07;
        if (view != null) {
            c41642Jky.A0C = view;
        } else {
            CharSequence charSequence = this.A0G;
            if (charSequence != null) {
                c41642Jky.A0T = charSequence;
                TextView textView = c41642Jky.A0O;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
        }
        CharSequence charSequence2 = this.A0C;
        if (charSequence2 != null) {
            c41642Jky.A0S = charSequence2;
            TextView textView2 = c41642Jky.A0N;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        View view2 = this.A08;
        if (view2 != null) {
            c41642Jky.A0D = view2;
        }
        View view3 = this.A09;
        if (view3 != null) {
            c41642Jky.A0E = view3;
        }
        CharSequence charSequence3 = this.A0F;
        if (charSequence3 != null) {
            DialogInterface.OnClickListener onClickListener = this.A05;
            Message messageObtainMessage = null;
            if (onClickListener != null) {
                messageObtainMessage = c41642Jky.A07.obtainMessage(-1, onClickListener);
            }
            c41642Jky.A0R = charSequence3;
            c41642Jky.A0A = messageObtainMessage;
        }
        CharSequence charSequence4 = this.A0D;
        if (charSequence4 != null) {
            DialogInterface.OnClickListener onClickListener2 = this.A02;
            Message messageObtainMessage2 = null;
            if (onClickListener2 != null) {
                messageObtainMessage2 = c41642Jky.A07.obtainMessage(-2, onClickListener2);
            }
            c41642Jky.A0P = charSequence4;
            c41642Jky.A08 = messageObtainMessage2;
        }
        CharSequence charSequence5 = this.A0E;
        if (charSequence5 != null) {
            DialogInterface.OnClickListener onClickListener3 = this.A03;
            Message messageObtainMessage3 = null;
            if (onClickListener3 != null) {
                messageObtainMessage3 = c41642Jky.A07.obtainMessage(-3, onClickListener3);
            }
            c41642Jky.A0Q = charSequence5;
            c41642Jky.A09 = messageObtainMessage3;
        }
        if (this.A0L != null || this.A0B != null) {
            ListView listView = (ListView) this.A0N.inflate(c41642Jky.A03, (ViewGroup) null);
            int i = this.A0J ? c41642Jky.A04 : c41642Jky.A02;
            ListAdapter c37270HmB = this.A0B;
            if (c37270HmB == null) {
                c37270HmB = new C37270HmB(this.A0M, i, R.id._name_removed__res_0x7f0b0816, this.A0L);
            }
            c41642Jky.A0K = c37270HmB;
            c41642Jky.A01 = this.A00;
            if (this.A04 != null) {
                listView.setOnItemClickListener(new K1J(this, c41642Jky, 3));
            }
            if (this.A0J) {
                listView.setChoiceMode(1);
            }
            c41642Jky.A0L = listView;
        }
        View view4 = this.A0A;
        if (view4 != null) {
            boolean z = this.A0K;
            c41642Jky.A0F = view4;
            c41642Jky.A0V = AnonymousClass001.A1N(z ? 1 : 0);
        }
        c41642Jky.A0U = this.A0I;
    }
}
