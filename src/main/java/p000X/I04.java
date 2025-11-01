package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class I04 extends C42019Jtv {
    public static final View.OnTouchListener A0D = ViewOnTouchListenerC42250K0h.A00;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Handler A04;
    public View A05;
    public ImageView A06;
    public ImageView A07;
    public ImageBlockLayout A08;
    public FbTextView A09;
    public FbTextView A0A;
    public boolean A0B;
    public final C0K4 A0C;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public I04(Context context, int i, int i2) {
        String str;
        if (i == 1) {
            i = C01942._name_removed__res_0x7f1f04c0;
        } else if (i == 2) {
            i = C01942._name_removed__res_0x7f1f04c1;
        } else if (i < 16777216) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040dd4, typedValueA0g, true);
            i = typedValueA0g.resourceId;
        }
        super(context, i);
        this.A0C = AnonymousClass016.A01(new C50366OOc(this, 18));
        this.A04 = AnonymousClass001.A09();
        this.A0B = false;
        this.A03 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
        Resources resources = this.A0F.getResources();
        this.A00 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190058);
        this.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
        this.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        this.A0I.setBackgroundDrawable(AbstractC22352AkD.A06(0));
        this.A0I.setPadding(0, 0, 0, 0);
        if (super.A00 != 0.0f) {
            super.A00 = 0.0f;
        }
        A0I(false);
        K09.A01(this.A0J, this, 23);
        View viewInflate = LayoutInflater.from(this.A0F).inflate(i2, (ViewGroup) null);
        C24750yX.A0G(viewInflate, 0);
        this.A05 = viewInflate;
        ImageBlockLayout imageBlockLayout = (ImageBlockLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b083d);
        C24750yX.A0G(imageBlockLayout, 0);
        this.A08 = imageBlockLayout;
        View view = this.A05;
        if (view != null) {
            this.A0A = AbstractC36435HSq.A0z(view, R.id._name_removed__res_0x7f0b0846);
            View view2 = this.A05;
            if (view2 != null) {
                this.A09 = (FbTextView) view2.requireViewById(R.id._name_removed__res_0x7f0b083f);
                View view3 = this.A05;
                if (view3 != null) {
                    this.A07 = AbstractC36435HSq.A0k(view3, R.id._name_removed__res_0x7f0b0842);
                    View view4 = this.A05;
                    if (view4 != null) {
                        this.A06 = AbstractC36435HSq.A0k(view4, R.id._name_removed__res_0x7f0b0841);
                        View view5 = this.A05;
                        if (view5 != null) {
                            A0B(view5);
                            FbTextView fbTextView = this.A0A;
                            if (fbTextView == null) {
                                str = "title";
                            } else {
                                View.OnTouchListener onTouchListener = A0D;
                                fbTextView.setOnTouchListener(onTouchListener);
                                FbTextView fbTextView2 = this.A09;
                                if (fbTextView2 != null) {
                                    fbTextView2.setOnTouchListener(onTouchListener);
                                    this.A0Q = false;
                                    return;
                                }
                                str = "description";
                            }
                        } else {
                            str = "layoutView";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public static final ImageBlockLayout A00(I04 i04) {
        ImageBlockLayout imageBlockLayout = i04.A08;
        if (imageBlockLayout != null) {
            return imageBlockLayout;
        }
        C24750yX.A0O("container");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C42019Jtv
    @NeverInline
    public void A07() {
        super.A07();
        if (this.A0B) {
            Handler handler = this.A04;
            if (handler == null) {
                C24750yX.A0O("handler");
                throw C0RU.createAndThrow();
            }
            handler.removeCallbacks((Runnable) this.A0C.getValue());
            this.A0B = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C42019Jtv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08() {
        if (this.A0W || !EndToEnd.isRunningEndToEndTest()) {
            super.A08();
            if (this.A0Y) {
                return;
            }
            if (this.A0B) {
                Handler handler = this.A04;
                if (handler != null) {
                    handler.removeCallbacks((Runnable) this.A0C.getValue());
                    if (this.A03 > 0) {
                    }
                }
            } else {
                if (this.A03 > 0) {
                    return;
                }
                Handler handler2 = this.A04;
                if (handler2 != null) {
                    handler2.postDelayed((Runnable) this.A0C.getValue(), this.A03);
                    this.A0B = true;
                    return;
                }
            }
            C24750yX.A0O("handler");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C42019Jtv
    public void A0F(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        FbTextView fbTextView = this.A0A;
        if (fbTextView == null) {
            C24750yX.A0O("title");
            throw C0RU.createAndThrow();
        }
        fbTextView.setText(charSequence);
        fbTextView.setVisibility(charSequence.length() == 0 ? 8 : 0);
    }

    @Override // p000X.C42019Jtv
    @NeverInline
    public void A0G(Integer num) {
        C24750yX.A0G(num, 0);
        if (num == C0RG.A0C) {
            throw AnonymousClass001.A0P("Tooltips should be anchored to a view.");
        }
        super.A0G(num);
    }

    public final View A0J(int i) {
        View view = this.A05;
        if (view != null) {
            return view.findViewById(i);
        }
        C24750yX.A0O("layoutView");
        throw C0RU.createAndThrow();
    }

    public final void A0K() {
        FbTextView fbTextView = this.A0A;
        String str = "title";
        if (fbTextView != null) {
            ViewGroup.LayoutParams layoutParams = fbTextView.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
            C37245Hlf c37245Hlf = (C37245Hlf) layoutParams;
            if (c37245Hlf.A00 != 1) {
                c37245Hlf.A00 = 1;
                fbTextView.setLayoutParams(c37245Hlf);
            }
            if (fbTextView.getGravity() != 1) {
                fbTextView.setGravity(1);
            }
            FbTextView fbTextView2 = this.A09;
            str = "description";
            if (fbTextView2 != null) {
                ViewGroup.LayoutParams layoutParams2 = fbTextView2.getLayoutParams();
                C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type com.facebook.fbui.widget.layout.ImageBlockLayout.LayoutParams");
                C37245Hlf c37245Hlf2 = (C37245Hlf) layoutParams2;
                if (c37245Hlf2.A00 != 1) {
                    c37245Hlf2.A00 = 1;
                    fbTextView2.setLayoutParams(c37245Hlf2);
                }
                if (fbTextView2.getGravity() != 1) {
                    fbTextView2.setGravity(1);
                    return;
                }
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A0L(int i) {
        FbTextView fbTextView = this.A09;
        if (fbTextView == null) {
            C24750yX.A0O("description");
            throw C0RU.createAndThrow();
        }
        fbTextView.setText(i);
        fbTextView.setVisibility(0);
    }

    @NeverInline
    public final void A0M(int i) {
        FbTextView fbTextView = this.A0A;
        if (fbTextView == null) {
            C24750yX.A0O("title");
            throw C0RU.createAndThrow();
        }
        fbTextView.setText(i);
        fbTextView.setVisibility(0);
    }

    public final void A0N(Drawable drawable) {
        int paddingLeft = A00(this).getPaddingLeft();
        int paddingTop = A00(this).getPaddingTop();
        int paddingRight = A00(this).getPaddingRight();
        int paddingBottom = A00(this).getPaddingBottom();
        A00(this).setBackgroundDrawable(drawable);
        A00(this).setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    @NeverInline
    public void A0O(HMQ hmq) {
        this.A0J.setOnClickListener(new ViewOnClickListenerC34508Gag(hmq, this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @NeverInline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0P(CharSequence charSequence) {
        int i;
        FbTextView fbTextView = this.A09;
        if (fbTextView == null) {
            C24750yX.A0O("description");
            throw C0RU.createAndThrow();
        }
        fbTextView.setText(charSequence);
        if (charSequence != null) {
            i = charSequence.length() == 0 ? 8 : 0;
        }
        fbTextView.setVisibility(i);
    }

    public final void A0Q(Integer num) {
        C24750yX.A0G(num, 0);
        FbTextView fbTextView = this.A0A;
        if (fbTextView == null) {
            C24750yX.A0O("title");
            throw C0RU.createAndThrow();
        }
        C2KC.A01(fbTextView, num);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public I04(Context context) {
        this(context, 1, C01932._name_removed__res_0x7f1e021c);
        C24750yX.A0G(context, 1);
    }
}
