package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.facebook.orca.R;

/* renamed from: X.Hog, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceC37358Hog extends AbstractDialogC36569HYz implements DialogInterface {
    public C41643Jkz A00;

    public static int A02(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040064, typedValueA0g, true);
        return typedValueA0g.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c4 A[PHI: r2
      0x02c4: PHI (r2v2 android.view.View) = (r2v19 android.view.View), (r2v0 android.view.View) binds: [B:7:0x004d, B:5:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e6  */
    @Override // p000X.AbstractDialogC36569HYz, p000X.C0RW, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroupA00;
        TextView textViewA0D;
        int i;
        TypedValue typedValueA0g;
        boolean zA1U;
        int i2;
        int visibility;
        View viewFindViewById;
        ListView listView;
        ListView listView2;
        ListAdapter listAdapter;
        View view;
        View viewFindViewById2;
        View viewFindViewById3;
        Button button;
        super.onCreate(bundle);
        C41643Jkz c41643Jkz = this.A00;
        c41643Jkz.A0Q.setContentView(c41643Jkz.A00);
        View viewFindViewById4 = c41643Jkz.A0H.findViewById(R.id._name_removed__res_0x7f0b1093);
        View viewFindViewById5 = viewFindViewById4.findViewById(R.id._name_removed__res_0x7f0b1745);
        View viewFindViewById6 = viewFindViewById4.findViewById(R.id._name_removed__res_0x7f0b058a);
        View viewFindViewById7 = viewFindViewById4.findViewById(R.id._name_removed__res_0x7f0b034a);
        View viewFindViewById8 = viewFindViewById4.findViewById(R.id._name_removed__res_0x7f0b0619);
        View view2 = c41643Jkz.A0G;
        boolean z = false;
        if (view2 != null) {
            z = true;
            if (C41643Jkz.A01(view2)) {
                ViewGroup viewGroup = (ViewGroup) c41643Jkz.A0H.findViewById(R.id._name_removed__res_0x7f0b0618);
                viewGroup.addView(view2, new ViewGroup.LayoutParams(-1, -1));
                if (c41643Jkz.A0Y) {
                    viewGroup.setPadding(c41643Jkz.A06, 0, c41643Jkz.A07, 0);
                }
                if (c41643Jkz.A0N != null) {
                    ((LinearLayout.LayoutParams) viewFindViewById8.getLayoutParams()).weight = 0.0f;
                }
            }
            View viewFindViewById9 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b1745);
            View viewFindViewById10 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b058a);
            View viewFindViewById11 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b034a);
            viewGroupA00 = C41643Jkz.A00(viewFindViewById9, viewFindViewById5);
            ViewGroup viewGroupA002 = C41643Jkz.A00(viewFindViewById10, viewFindViewById6);
            ViewGroup viewGroupA003 = C41643Jkz.A00(viewFindViewById11, viewFindViewById7);
            NestedScrollView nestedScrollView = (NestedScrollView) c41643Jkz.A0H.findViewById(R.id._name_removed__res_0x7f0b13b2);
            c41643Jkz.A0R = nestedScrollView;
            nestedScrollView.setFocusable(false);
            c41643Jkz.A0R.setNestedScrollingEnabled(false);
            textViewA0D = ECF.A0D(viewGroupA002, android.R.id.message);
            c41643Jkz.A0O = textViewA0D;
            if (textViewA0D != null) {
                CharSequence charSequence = c41643Jkz.A0V;
                if (charSequence != null) {
                    textViewA0D.setText(charSequence);
                } else {
                    textViewA0D.setVisibility(8);
                    c41643Jkz.A0R.removeView(c41643Jkz.A0O);
                    if (c41643Jkz.A0N != null) {
                        ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(c41643Jkz.A0R);
                        int iIndexOfChild = viewGroupA0j.indexOfChild(c41643Jkz.A0R);
                        viewGroupA0j.removeViewAt(iIndexOfChild);
                        viewGroupA0j.addView(c41643Jkz.A0N, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                    } else {
                        viewGroupA002.setVisibility(8);
                    }
                }
            }
            Button button2 = (Button) viewGroupA003.findViewById(android.R.id.button1);
            c41643Jkz.A0K = button2;
            View.OnClickListener onClickListener = c41643Jkz.A0E;
            button2.setOnClickListener(onClickListener);
            if (TextUtils.isEmpty(c41643Jkz.A0U)) {
                c41643Jkz.A0K.setText(c41643Jkz.A0U);
                c41643Jkz.A0K.setVisibility(0);
                i = 1;
            } else {
                c41643Jkz.A0K.setVisibility(8);
                i = 0;
            }
            Button button3 = (Button) viewGroupA003.findViewById(android.R.id.button2);
            c41643Jkz.A0I = button3;
            button3.setOnClickListener(onClickListener);
            if (TextUtils.isEmpty(c41643Jkz.A0S)) {
                c41643Jkz.A0I.setText(c41643Jkz.A0S);
                c41643Jkz.A0I.setVisibility(0);
                i |= 2;
            } else {
                c41643Jkz.A0I.setVisibility(8);
            }
            Button button4 = (Button) viewGroupA003.findViewById(android.R.id.button3);
            c41643Jkz.A0J = button4;
            button4.setOnClickListener(onClickListener);
            if (TextUtils.isEmpty(c41643Jkz.A0T)) {
                c41643Jkz.A0J.setText(c41643Jkz.A0T);
                c41643Jkz.A0J.setVisibility(0);
                i |= 4;
            } else {
                c41643Jkz.A0J.setVisibility(8);
            }
            Context context = c41643Jkz.A08;
            typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040057, typedValueA0g, true);
            if (typedValueA0g.data != 0) {
                if (i == 1) {
                    button = c41643Jkz.A0K;
                } else if (i == 2) {
                    button = c41643Jkz.A0I;
                } else {
                    if (i == 4) {
                        button = c41643Jkz.A0J;
                    }
                    if (i == 0) {
                    }
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button.setLayoutParams(layoutParams);
            } else if (i == 0) {
                viewGroupA003.setVisibility(8);
            }
            View viewFindViewById12 = viewGroupA00;
            if (c41643Jkz.A0F == null) {
                viewGroupA00.addView(c41643Jkz.A0F, 0, AbstractC36438HSt.A0T());
                viewFindViewById12 = c41643Jkz.A0H.findViewById(R.id._name_removed__res_0x7f0b1716);
            } else {
                Window window = c41643Jkz.A0H;
                c41643Jkz.A0L = (ImageView) window.findViewById(android.R.id.icon);
                if (!TextUtils.isEmpty(c41643Jkz.A0W) && c41643Jkz.A0X) {
                    TextView textView = (TextView) window.findViewById(R.id._name_removed__res_0x7f0b00ec);
                    c41643Jkz.A0P = textView;
                    textView.setText(c41643Jkz.A0W);
                    Drawable drawable = c41643Jkz.A09;
                    if (drawable != null) {
                        c41643Jkz.A0L.setImageDrawable(drawable);
                    } else {
                        c41643Jkz.A0P.setPadding(c41643Jkz.A0L.getPaddingLeft(), c41643Jkz.A0L.getPaddingTop(), c41643Jkz.A0L.getPaddingRight(), c41643Jkz.A0L.getPaddingBottom());
                        c41643Jkz.A0L.setVisibility(8);
                    }
                    zA1U = AbstractC93754aD.A1U(viewFindViewById8.getVisibility(), 8);
                    if (viewGroupA00 != null) {
                        i2 = viewGroupA00.getVisibility() == 8 ? 0 : 1;
                    }
                    visibility = viewGroupA003.getVisibility();
                    boolean z2 = true;
                    if (visibility == 8) {
                        z2 = false;
                        View viewFindViewById13 = viewGroupA002.findViewById(R.id._name_removed__res_0x7f0b1683);
                        if (viewFindViewById13 != null) {
                            viewFindViewById13.setVisibility(0);
                        }
                    }
                    if (i2 != 0) {
                        NestedScrollView nestedScrollView2 = c41643Jkz.A0R;
                        if (nestedScrollView2 != null) {
                            nestedScrollView2.setClipToPadding(true);
                        }
                        if (c41643Jkz.A0V != null || c41643Jkz.A0N != null) {
                            viewFindViewById = viewGroupA00.findViewById(R.id._name_removed__res_0x7f0b1708);
                        }
                        listView = c41643Jkz.A0N;
                        if (listView instanceof AlertController$RecycleListView) {
                            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) listView;
                            if (!z2 || i2 == 0) {
                                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.A01, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.A00);
                            }
                        }
                        if (!zA1U && ((view = c41643Jkz.A0N) != null || (view = c41643Jkz.A0R) != null)) {
                            int i3 = z2 ? 2 : 0;
                            Window window2 = c41643Jkz.A0H;
                            viewFindViewById2 = window2.findViewById(R.id._name_removed__res_0x7f0b13b1);
                            viewFindViewById3 = window2.findViewById(R.id._name_removed__res_0x7f0b13af);
                            view.setScrollIndicators(i2 | i3, 3);
                            if (viewFindViewById2 != null) {
                                viewGroupA002.removeView(viewFindViewById2);
                            }
                            if (viewFindViewById3 != null) {
                                viewGroupA002.removeView(viewFindViewById3);
                            }
                        }
                        listView2 = c41643Jkz.A0N;
                        if (listView2 != null || (listAdapter = c41643Jkz.A0M) == null) {
                            return;
                        }
                        listView2.setAdapter(listAdapter);
                        int i4 = c41643Jkz.A01;
                        if (i4 > -1) {
                            listView2.setItemChecked(i4, true);
                            listView2.setSelection(i4);
                            return;
                        }
                        return;
                    }
                    viewFindViewById = viewGroupA002.findViewById(R.id._name_removed__res_0x7f0b1684);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    listView = c41643Jkz.A0N;
                    if (listView instanceof AlertController$RecycleListView) {
                    }
                    if (!zA1U) {
                        if (z2) {
                        }
                        Window window22 = c41643Jkz.A0H;
                        viewFindViewById2 = window22.findViewById(R.id._name_removed__res_0x7f0b13b1);
                        viewFindViewById3 = window22.findViewById(R.id._name_removed__res_0x7f0b13af);
                        view.setScrollIndicators(i2 | i3, 3);
                        if (viewFindViewById2 != null) {
                        }
                        if (viewFindViewById3 != null) {
                        }
                    }
                    listView2 = c41643Jkz.A0N;
                    if (listView2 != null) {
                        return;
                    } else {
                        return;
                    }
                }
                window.findViewById(R.id._name_removed__res_0x7f0b1716).setVisibility(8);
                c41643Jkz.A0L.setVisibility(8);
            }
            viewFindViewById12.setVisibility(8);
            zA1U = AbstractC93754aD.A1U(viewFindViewById8.getVisibility(), 8);
            if (viewGroupA00 != null) {
            }
            visibility = viewGroupA003.getVisibility();
            boolean z22 = true;
            if (visibility == 8) {
            }
            if (i2 != 0) {
            }
            if (viewFindViewById != null) {
            }
            listView = c41643Jkz.A0N;
            if (listView instanceof AlertController$RecycleListView) {
            }
            if (!zA1U) {
            }
            listView2 = c41643Jkz.A0N;
            if (listView2 != null) {
            }
        } else {
            view2 = null;
        }
        c41643Jkz.A0H.setFlags(131072, 131072);
        if (!z) {
            viewFindViewById8.setVisibility(8);
        }
        View viewFindViewById92 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b1745);
        View viewFindViewById102 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b058a);
        View viewFindViewById112 = viewFindViewById8.findViewById(R.id._name_removed__res_0x7f0b034a);
        viewGroupA00 = C41643Jkz.A00(viewFindViewById92, viewFindViewById5);
        ViewGroup viewGroupA0022 = C41643Jkz.A00(viewFindViewById102, viewFindViewById6);
        ViewGroup viewGroupA0032 = C41643Jkz.A00(viewFindViewById112, viewFindViewById7);
        NestedScrollView nestedScrollView3 = (NestedScrollView) c41643Jkz.A0H.findViewById(R.id._name_removed__res_0x7f0b13b2);
        c41643Jkz.A0R = nestedScrollView3;
        nestedScrollView3.setFocusable(false);
        c41643Jkz.A0R.setNestedScrollingEnabled(false);
        textViewA0D = ECF.A0D(viewGroupA0022, android.R.id.message);
        c41643Jkz.A0O = textViewA0D;
        if (textViewA0D != null) {
        }
        Button button22 = (Button) viewGroupA0032.findViewById(android.R.id.button1);
        c41643Jkz.A0K = button22;
        View.OnClickListener onClickListener2 = c41643Jkz.A0E;
        button22.setOnClickListener(onClickListener2);
        if (TextUtils.isEmpty(c41643Jkz.A0U)) {
        }
        Button button32 = (Button) viewGroupA0032.findViewById(android.R.id.button2);
        c41643Jkz.A0I = button32;
        button32.setOnClickListener(onClickListener2);
        if (TextUtils.isEmpty(c41643Jkz.A0S)) {
        }
        Button button42 = (Button) viewGroupA0032.findViewById(android.R.id.button3);
        c41643Jkz.A0J = button42;
        button42.setOnClickListener(onClickListener2);
        if (TextUtils.isEmpty(c41643Jkz.A0T)) {
        }
        Context context2 = c41643Jkz.A08;
        typedValueA0g = AbstractC36435HSq.A0g();
        context2.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040057, typedValueA0g, true);
        if (typedValueA0g.data != 0) {
        }
        View viewFindViewById122 = viewGroupA00;
        if (c41643Jkz.A0F == null) {
        }
        viewFindViewById122.setVisibility(8);
        zA1U = AbstractC93754aD.A1U(viewFindViewById8.getVisibility(), 8);
        if (viewGroupA00 != null) {
        }
        visibility = viewGroupA0032.getVisibility();
        boolean z222 = true;
        if (visibility == 8) {
        }
        if (i2 != 0) {
        }
        if (viewFindViewById != null) {
        }
        listView = c41643Jkz.A0N;
        if (listView instanceof AlertController$RecycleListView) {
        }
        if (!zA1U) {
        }
        listView2 = c41643Jkz.A0N;
        if (listView2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A00.A0R;
        if (nestedScrollView == null || !nestedScrollView.A0O(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A00.A0R;
        if (nestedScrollView == null || !nestedScrollView.A0O(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // p000X.AbstractDialogC36569HYz, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C41643Jkz c41643Jkz = this.A00;
        c41643Jkz.A0W = charSequence;
        TextView textView = c41643Jkz.A0P;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
