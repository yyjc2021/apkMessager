package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;

/* renamed from: X.Jky, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41642Jky {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public DialogInterface A06;
    public Handler A07;
    public Message A08;
    public Message A09;
    public Message A0A;
    public View.OnClickListener A0B;
    public View A0C;
    public View A0D;
    public View A0E;
    public View A0F;
    public Window A0G;
    public Button A0H;
    public Button A0I;
    public Button A0J;
    public ListAdapter A0K;
    public ListView A0L;
    public ScrollView A0M;
    public TextView A0N;
    public TextView A0O;
    public CharSequence A0P;
    public CharSequence A0Q;
    public CharSequence A0R;
    public CharSequence A0S;
    public CharSequence A0T;
    public boolean A0U;
    public boolean A0V;

    public static void A00(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(AbstractC36437HSs.A05(AbstractC22354AkF.A1Z(view) ? 1 : 0));
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static boolean A01(View view) {
        if (!view.onCheckIsTextEditor()) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                while (childCount > 0) {
                    childCount--;
                    if (A01(viewGroup.getChildAt(childCount))) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
