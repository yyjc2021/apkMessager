package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.fbui.dialog.DialogButtonBar;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.HhJ */
/* loaded from: classes8.dex */
public class DialogC37024HhJ extends Dialog implements DialogInterface, InterfaceC44087Kqs {
    public C41642Jky A00;

    public DialogC37024HhJ(Context context, int i) {
        super(context, A00(context, i));
        Context context2 = getContext();
        Window window = getWindow();
        C41642Jky c41642Jky = new C41642Jky();
        c41642Jky.A0V = false;
        c41642Jky.A01 = -1;
        c41642Jky.A0U = true;
        c41642Jky.A0B = K09.A00(c41642Jky, 22);
        c41642Jky.A05 = context2;
        c41642Jky.A06 = this;
        c41642Jky.A0G = window;
        HandlerC37146HjQ handlerC37146HjQ = new HandlerC37146HjQ();
        handlerC37146HjQ.A00 = AbstractC93734aB.A1C(this);
        c41642Jky.A07 = handlerC37146HjQ;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, AbstractC43441vY.A0t, R.attr._name_removed__res_0x7f040063, 0);
        c41642Jky.A00 = typedArrayObtainStyledAttributes.getResourceId(0, C01932._name_removed__res_0x7f1e01fc);
        c41642Jky.A03 = typedArrayObtainStyledAttributes.getResourceId(2, C01932._name_removed__res_0x7f1e0201);
        typedArrayObtainStyledAttributes.getResourceId(3, C01932._name_removed__res_0x7f1e0203);
        c41642Jky.A04 = typedArrayObtainStyledAttributes.getResourceId(4, C01932._name_removed__res_0x7f1e0204);
        c41642Jky.A02 = typedArrayObtainStyledAttributes.getResourceId(1, C01932._name_removed__res_0x7f1e0202);
        window.getDecorView().setImportantForAccessibility(2);
        window.peekDecorView().setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c41642Jky;
    }

    public static int A00(Context context, int i) {
        if (i == 1) {
            return C01942._name_removed__res_0x7f1f04c5;
        }
        if (i == 2) {
            return C01942._name_removed__res_0x7f1f04b6;
        }
        if (i == 3) {
            return C01942._name_removed__res_0x7f1f04c5;
        }
        if (i == 4) {
            return C01942._name_removed__res_0x7f1f04b6;
        }
        if (i == 5) {
            return C01942._name_removed__res_0x7f1f04c5;
        }
        if (i >= 16777216) {
            return i;
        }
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040064, typedValueA0g, true);
        return typedValueA0g.resourceId;
    }

    public void A03(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        C41642Jky c41642Jky = this.A00;
        Message messageObtainMessage = c41642Jky.A07.obtainMessage(i, onClickListener);
        if (i != -2) {
            c41642Jky.A0R = charSequence;
            c41642Jky.A0A = messageObtainMessage;
        } else {
            c41642Jky.A0P = charSequence;
            c41642Jky.A08 = messageObtainMessage;
        }
    }

    public void A04(CharSequence charSequence) {
        C41642Jky c41642Jky = this.A00;
        c41642Jky.A0S = charSequence;
        TextView textView = c41642Jky.A0N;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x01a5 A[PHI: r13
      0x01a5: PHI (r13v1 boolean) = (r13v0 boolean), (r13v2 boolean) binds: [B:295:0x019c, B:297:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x028f  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int i;
        ListAdapter listAdapter;
        Button button;
        Button button2;
        View view;
        Runnable runnableC43050KVy;
        super.onCreate(bundle);
        C41642Jky c41642Jky = this.A00;
        Window window = c41642Jky.A0G;
        window.requestFeature(1);
        View view2 = c41642Jky.A0F;
        if (view2 == null || !C41642Jky.A01(view2)) {
            window.setFlags(131072, 131072);
        }
        window.setContentView(c41642Jky.A00);
        Window window2 = c41642Jky.A0G;
        ViewGroup viewGroup = (ViewGroup) window2.findViewById(R.id._name_removed__res_0x7f0b1093);
        ViewGroup viewGroup2 = (ViewGroup) window2.findViewById(R.id._name_removed__res_0x7f0b058a);
        View viewFindViewById = window2.findViewById(R.id._name_removed__res_0x7f0b0619);
        Window window3 = c41642Jky.A0G;
        ScrollView scrollView = (ScrollView) window3.findViewById(R.id._name_removed__res_0x7f0b13b2);
        c41642Jky.A0M = scrollView;
        scrollView.setFocusable(false);
        TextView textView = (TextView) window3.findViewById(R.id._name_removed__res_0x7f0b0de4);
        c41642Jky.A0N = textView;
        if (textView != null) {
            CharSequence charSequence = c41642Jky.A0S;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                c41642Jky.A0M.removeView(c41642Jky.A0N);
                if (c41642Jky.A0L != null) {
                    ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(c41642Jky.A0M);
                    viewGroupA0j.removeView(c41642Jky.A0M);
                    viewGroupA0j.addView(c41642Jky.A0L, new LinearLayout.LayoutParams(-1, -1));
                } else {
                    viewGroup2.setVisibility(8);
                }
            }
            ViewGroup viewGroup3 = (ViewGroup) window3.findViewById(R.id._name_removed__res_0x7f0b13b3);
            if (c41642Jky.A0E != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                Context context = c41642Jky.A05;
                int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190009);
                c41642Jky.A0E.setPadding(dimensionPixelOffset, context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190009), dimensionPixelOffset, 0);
                viewGroup3.addView(c41642Jky.A0E, viewGroup3.getChildCount() - 2, layoutParams);
            }
            View viewFindViewById2 = window3.findViewById(R.id._name_removed__res_0x7f0b13b1);
            View viewFindViewById3 = window3.findViewById(R.id._name_removed__res_0x7f0b13af);
            if (viewFindViewById2 != null || viewFindViewById3 != null) {
                if (c41642Jky.A0S == null) {
                    ListView listView = c41642Jky.A0L;
                    if (listView != null) {
                        listView.setOnScrollListener(new K1G(viewFindViewById2, viewFindViewById3, c41642Jky));
                        view = c41642Jky.A0L;
                        runnableC43050KVy = new RunnableC43051KVz(viewFindViewById2, viewFindViewById3, c41642Jky);
                    } else {
                        if (viewFindViewById2 != null) {
                            viewGroup2.removeView(viewFindViewById2);
                        }
                        if (viewFindViewById3 != null) {
                            viewGroup2.removeView(viewFindViewById3);
                        }
                    }
                } else {
                    ViewTreeObserver viewTreeObserver = c41642Jky.A0M.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.addOnScrollChangedListener(new K15(viewFindViewById2, viewFindViewById3, c41642Jky));
                    }
                    view = c41642Jky.A0M;
                    runnableC43050KVy = new RunnableC43050KVy(viewFindViewById2, viewFindViewById3, c41642Jky);
                }
                view.post(runnableC43050KVy);
            }
        }
        Window window4 = c41642Jky.A0G;
        Button button3 = (Button) window4.findViewById(R.id._name_removed__res_0x7f0b0346);
        c41642Jky.A0J = button3;
        View.OnClickListener onClickListener = c41642Jky.A0B;
        button3.setOnClickListener(onClickListener);
        boolean zIsEmpty = TextUtils.isEmpty(c41642Jky.A0R);
        boolean z = true;
        Button button4 = c41642Jky.A0J;
        if (zIsEmpty) {
            button4.setVisibility(8);
            i = 0;
        } else {
            button4.setText(c41642Jky.A0R);
            c41642Jky.A0J.setVisibility(0);
            i = 1;
        }
        Button button5 = (Button) window4.findViewById(R.id._name_removed__res_0x7f0b0347);
        c41642Jky.A0H = button5;
        button5.setOnClickListener(onClickListener);
        boolean zIsEmpty2 = TextUtils.isEmpty(c41642Jky.A0P);
        Button button6 = c41642Jky.A0H;
        if (zIsEmpty2) {
            button6.setVisibility(8);
        } else {
            button6.setText(c41642Jky.A0P);
            c41642Jky.A0H.setVisibility(0);
            i |= 2;
        }
        Button button7 = (Button) window4.findViewById(R.id._name_removed__res_0x7f0b0348);
        c41642Jky.A0I = button7;
        button7.setOnClickListener(onClickListener);
        if (TextUtils.isEmpty(c41642Jky.A0Q)) {
            c41642Jky.A0I.setVisibility(8);
        } else {
            c41642Jky.A0I.setText(c41642Jky.A0Q);
            c41642Jky.A0I.setVisibility(0);
            i |= 4;
        }
        Context context2 = c41642Jky.A05;
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context2.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040057, typedValueA0g, true);
        if (typedValueA0g.data != 0) {
            if (i == 1) {
                button2 = c41642Jky.A0J;
            } else if (i == 2) {
                button2 = c41642Jky.A0H;
            } else {
                if (i == 4) {
                    button2 = c41642Jky.A0I;
                }
                if (i == 0) {
                }
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button2.getLayoutParams();
            layoutParams2.gravity = 1;
            layoutParams2.weight = 0.5f;
            button2.setLayoutParams(layoutParams2);
        } else if (i == 0) {
            z = false;
        }
        ViewGroup viewGroup4 = (ViewGroup) window2.findViewById(R.id._name_removed__res_0x7f0b1745);
        boolean z2 = false;
        TypedArray typedArrayObtainStyledAttributes = c41642Jky.A05.obtainStyledAttributes(null, AbstractC43441vY.A0t, R.attr._name_removed__res_0x7f040063, 0);
        if (c41642Jky.A0C != null) {
            viewGroup4.addView(c41642Jky.A0C, 0, AbstractC36438HSt.A0X());
            c41642Jky.A0G.findViewById(R.id._name_removed__res_0x7f0b00ec).setVisibility(8);
        } else {
            boolean zIsEmpty3 = TextUtils.isEmpty(c41642Jky.A0T);
            View viewFindViewById4 = c41642Jky.A0G.findViewById(R.id._name_removed__res_0x7f0b00ec);
            if (zIsEmpty3) {
                viewFindViewById4.setVisibility(8);
                viewGroup4.setVisibility(8);
            } else {
                TextView textView2 = (TextView) viewFindViewById4;
                c41642Jky.A0O = textView2;
                textView2.setAccessibilityHeading(true);
                c41642Jky.A0O.setText(c41642Jky.A0T);
            }
        }
        View viewFindViewById5 = window2.findViewById(R.id._name_removed__res_0x7f0b034a);
        if (!z) {
            viewFindViewById5.setVisibility(8);
            View viewFindViewById6 = window2.findViewById(R.id._name_removed__res_0x7f0b1683);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
        }
        View view3 = c41642Jky.A0F;
        DialogButtonBar dialogButtonBar = (DialogButtonBar) window2.findViewById(R.id._name_removed__res_0x7f0b0349);
        if (dialogButtonBar != null) {
            dialogButtonBar.A00 = true;
        }
        if (view3 != null) {
            z2 = true;
            if (!C41642Jky.A01(view3)) {
                window2.setFlags(131072, 131072);
                if (z2) {
                    ViewGroup viewGroup5 = (ViewGroup) window2.findViewById(R.id._name_removed__res_0x7f0b0618);
                    viewGroup5.addView(c41642Jky.A0F, new ViewGroup.LayoutParams(-1, -1));
                    if (c41642Jky.A0V) {
                        viewGroup5.setPadding(0, 0, 0, 0);
                    }
                    if (c41642Jky.A0L != null) {
                        ((LinearLayout.LayoutParams) viewFindViewById.getLayoutParams()).weight = 0.0f;
                    }
                } else {
                    viewFindViewById.setVisibility(8);
                }
            }
        }
        if (!viewGroup.isInTouchMode()) {
            if (viewFindViewById != 0 && viewFindViewById.getVisibility() != 8) {
                viewGroup2 = viewFindViewById;
            } else if (viewGroup2 == null) {
                ListView listView2 = c41642Jky.A0L;
                if (listView2 != null) {
                    listView2.setSelection(0);
                } else {
                    if (c41642Jky.A0J.getVisibility() == 0) {
                        button = c41642Jky.A0J;
                    } else if (c41642Jky.A0H.getVisibility() == 0) {
                        button = c41642Jky.A0H;
                    } else if (c41642Jky.A0I.getVisibility() == 0) {
                        button = c41642Jky.A0I;
                    }
                    button.requestFocus();
                }
            }
            if (!viewGroup2.requestFocus()) {
            }
        }
        if (c41642Jky.A0D != null) {
            viewGroup.addView(c41642Jky.A0D, 0, AbstractC36438HSt.A0X());
            c41642Jky.A0G.findViewById(R.id._name_removed__res_0x7f0b1744).setVisibility(8);
        }
        ListView listView3 = c41642Jky.A0L;
        if (listView3 != null && (listAdapter = c41642Jky.A0K) != null) {
            listView3.setAdapter(listAdapter);
            int i2 = c41642Jky.A01;
            if (i2 > -1) {
                c41642Jky.A0L.setItemChecked(i2, true);
                c41642Jky.A0L.setSelection(c41642Jky.A01);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.A00.A0M;
        if (scrollView == null || !scrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        ScrollView scrollView = this.A00.A0M;
        if (scrollView == null || !scrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C41642Jky c41642Jky = this.A00;
        c41642Jky.A0T = charSequence;
        TextView textView = c41642Jky.A0O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
