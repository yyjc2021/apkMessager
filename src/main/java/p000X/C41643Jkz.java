package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.Jkz */
/* loaded from: classes8.dex */
public final class C41643Jkz {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public Context A08;
    public Drawable A09;
    public Handler A0A;
    public Message A0B;
    public Message A0C;
    public Message A0D;
    public View.OnClickListener A0E;
    public View A0F;
    public View A0G;
    public Window A0H;
    public Button A0I;
    public Button A0J;
    public Button A0K;
    public ImageView A0L;
    public ListAdapter A0M;
    public ListView A0N;
    public TextView A0O;
    public TextView A0P;
    public AbstractDialogC36569HYz A0Q;
    public NestedScrollView A0R;
    public CharSequence A0S;
    public CharSequence A0T;
    public CharSequence A0U;
    public CharSequence A0V;
    public CharSequence A0W;
    public boolean A0X;
    public boolean A0Y;

    public static ViewGroup A00(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            AbstractC36439HSu.A1B(view2);
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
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
