package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fbui.widget.text.GlyphWithTextView;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.navigation.tabbar.glyph.BadgableDraweeView;
import com.facebook.navigation.tabbar.glyph.BadgableGlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.widget.titlebar.TitleBarButtonSpec;

/* loaded from: classes8.dex */
public final class JXM {
    public View A00;
    public View A01;
    public GlyphWithTextView A02;
    public InterfaceC44341Kv2 A03;
    public AbstractC40249J6m A04;
    public TitleBarButtonSpec A05;
    public final int A06;
    public final FbUserSession A07;
    public final int A08;
    public final int A09;
    public final View.OnClickListener A0A;
    public final /* synthetic */ LegacyNavigationBar A0B;

    public JXM(FbUserSession fbUserSession, LegacyNavigationBar legacyNavigationBar, int i, int i2, int i3) {
        C24750yX.A0G(fbUserSession, 2);
        this.A0B = legacyNavigationBar;
        this.A07 = fbUserSession;
        this.A06 = i;
        this.A09 = i2;
        this.A08 = i3;
        this.A0A = new K07(this, 61);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0102  */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(TitleBarButtonSpec titleBarButtonSpec, boolean z) {
        LinearLayout linearLayout;
        int iA02;
        GlyphWithTextView glyphWithTextView;
        GlyphWithTextView glyphWithTextView2;
        View view;
        GlyphWithTextView glyphWithTextView3;
        KeyEvent.Callback callback;
        String str;
        CharSequence text;
        GlyphWithTextView glyphWithTextView4;
        View view2;
        GlyphWithTextView glyphWithTextView5;
        String str2;
        View view3;
        InterfaceC44633Kzs interfaceC44633Kzs;
        String str3;
        LegacyNavigationBar legacyNavigationBar = this.A0B;
        legacyNavigationBar.A0G.requestLayout();
        if (titleBarButtonSpec == null || titleBarButtonSpec == TitleBarButtonSpec.A0Q) {
            this.A05 = null;
            int iA0D = AbstractC36437HSs.A0D(this.A01);
            GlyphWithTextView glyphWithTextView6 = this.A02;
            if (glyphWithTextView6 != null) {
                glyphWithTextView6.setVisibility(iA0D);
            }
            View view4 = this.A00;
            if (view4 != null) {
                view4.setVisibility(iA0D);
                return;
            }
            return;
        }
        if (z) {
            linearLayout = legacyNavigationBar.A0F;
            linearLayout.setVisibility(0);
            GlyphView glyphView = legacyNavigationBar.A02;
            if (glyphView != null) {
                glyphView.setVisibility(8);
                AbstractC49542Gf.A04(glyphView, 2);
                glyphView.setOnClickListener(null);
                glyphView.setOnTouchListener(null);
            }
        } else {
            linearLayout = legacyNavigationBar.A0E;
        }
        View view5 = this.A01;
        if (view5 != null) {
            linearLayout.removeView(view5);
            this.A01 = null;
        }
        GlyphWithTextView glyphWithTextView7 = this.A02;
        if (glyphWithTextView7 != null) {
            linearLayout.removeView(glyphWithTextView7);
            this.A02 = null;
        }
        View view6 = this.A00;
        if (view6 != null) {
            linearLayout.removeView(view6);
            this.A00 = null;
        }
        this.A05 = titleBarButtonSpec;
        if (titleBarButtonSpec.A0M) {
            iA02 = titleBarButtonSpec.A02;
        } else {
            Context contextA0B = AbstractC93734aB.A0B(legacyNavigationBar);
            iA02 = legacyNavigationBar.A0J() ? C41601rw.A02.A02(contextA0B) : C0DE.A01(contextA0B, R.attr._name_removed__res_0x7f040da6, 0);
        }
        String str4 = titleBarButtonSpec.A0E;
        String str5 = titleBarButtonSpec.A0D;
        View view7 = titleBarButtonSpec.A09;
        if (view7 != null) {
            this.A00 = view7;
        } else {
            if (titleBarButtonSpec.A0O) {
                View viewInflate = ECH.A06(legacyNavigationBar).inflate(this.A09, (ViewGroup) linearLayout, false);
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.fbui.widget.text.GlyphWithTextView");
                GlyphWithTextView glyphWithTextView8 = (GlyphWithTextView) viewInflate;
                this.A02 = glyphWithTextView8;
                int i = titleBarButtonSpec.A05;
                if (i != -1) {
                    if (glyphWithTextView8 != null) {
                        if (i != 0) {
                            glyphWithTextView8.A08 = true;
                            ImageWithTextView.A02(glyphWithTextView8.getContext().getDrawable(i), glyphWithTextView8);
                        } else {
                            glyphWithTextView8.A08 = false;
                        }
                        glyphWithTextView8.requestLayout();
                        glyphWithTextView8.invalidate();
                    }
                    GlyphWithTextView glyphWithTextView9 = this.A02;
                    if (glyphWithTextView9 != null) {
                        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA02);
                        if (!C24750yX.areEqual(glyphWithTextView9.A00, colorStateListValueOf)) {
                            glyphWithTextView9.A00 = colorStateListValueOf;
                            glyphWithTextView9.refreshDrawableState();
                            glyphWithTextView9.invalidate();
                        }
                    }
                    GlyphWithTextView glyphWithTextView10 = this.A02;
                    if (glyphWithTextView10 != null) {
                        glyphWithTextView10.setVisibility(0);
                    }
                }
                if (str4 != null && str4.length() != 0) {
                    GlyphWithTextView glyphWithTextView11 = this.A02;
                    if (glyphWithTextView11 != null) {
                        String transformation = str4;
                        if (titleBarButtonSpec.A0H) {
                            transformation = legacyNavigationBar.A0L.getTransformation(str4, legacyNavigationBar);
                        }
                        glyphWithTextView11.setText(transformation);
                    }
                    if (legacyNavigationBar.A0J() && (glyphWithTextView2 = this.A02) != null) {
                        glyphWithTextView2.setTextColor(iA02);
                    }
                    GlyphWithTextView glyphWithTextView12 = this.A02;
                    if (glyphWithTextView12 != null) {
                        glyphWithTextView12.setVisibility(0);
                    }
                }
            } else {
                int i2 = titleBarButtonSpec.A05;
                if (i2 != -1) {
                    LayoutInflater layoutInflaterA06 = ECH.A06(legacyNavigationBar);
                    int i3 = titleBarButtonSpec.A07;
                    if (i3 == -1) {
                        i3 = this.A06;
                    }
                    View viewInflate2 = layoutInflaterA06.inflate(i3, (ViewGroup) linearLayout, false);
                    this.A01 = viewInflate2;
                    if (viewInflate2 instanceof BadgableGlyphView) {
                        Drawable drawableA01 = ((C45801zo) C273418w.A0D(legacyNavigationBar.A0I)).A01(i2, iA02);
                        if (drawableA01 != null) {
                            View view8 = this.A01;
                            C24750yX.A0K(view8, "null cannot be cast to non-null type com.facebook.navigation.tabbar.glyph.BadgableGlyphView");
                            ((BadgableGlyphView) view8).A00(drawableA01);
                        }
                    } else {
                        if (!(viewInflate2 instanceof ImageButton)) {
                            throw AnonymousClass002.A05(viewInflate2, "Illegal view type for an icon ", AnonymousClass001.A0k());
                        }
                        C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type android.widget.ImageButton");
                        ((ImageView) viewInflate2).setImageResource(i2);
                    }
                } else {
                    if (str4 == null) {
                        if (str5 != null) {
                            View viewInflate3 = ECH.A06(legacyNavigationBar).inflate(this.A08, (ViewGroup) linearLayout, false);
                            this.A01 = viewInflate3;
                            if (viewInflate3 instanceof BadgableDraweeView) {
                                C24750yX.A0K(viewInflate3, "null cannot be cast to non-null type com.facebook.navigation.tabbar.glyph.BadgableDraweeView");
                                ((FbDraweeView) viewInflate3).A08(C0C4.A04(str5), LegacyNavigationBar.A0N);
                            }
                        }
                        view = this.A01;
                        if (view != null) {
                            view.setSelected(titleBarButtonSpec.A0K);
                        }
                        glyphWithTextView3 = this.A02;
                        if (glyphWithTextView3 != null) {
                            glyphWithTextView3.setEnabled(titleBarButtonSpec.A0I);
                        }
                        int i4 = titleBarButtonSpec.A00;
                        callback = this.A01;
                        if (callback instanceof InterfaceC44633Kzs) {
                            C24750yX.A0K(callback, "null cannot be cast to non-null type com.facebook.navigation.tabbar.glyph.interfaces.BadgableView");
                            ((InterfaceC44633Kzs) callback).D5r(i4);
                        }
                        str = titleBarButtonSpec.A0B;
                        if (str != null) {
                            KeyEvent.Callback callback2 = this.A01;
                            if (callback2 instanceof InterfaceC44633Kzs) {
                                if (str.equals("DOT")) {
                                    C24750yX.A0K(callback2, "null cannot be cast to non-null type com.facebook.navigation.tabbar.glyph.interfaces.BadgableView");
                                    interfaceC44633Kzs = (InterfaceC44633Kzs) callback2;
                                    str3 = "dot";
                                } else if (str.equals("COUNT")) {
                                    C24750yX.A0K(callback2, "null cannot be cast to non-null type com.facebook.navigation.tabbar.glyph.interfaces.BadgableView");
                                    interfaceC44633Kzs = (InterfaceC44633Kzs) callback2;
                                    str3 = "num";
                                }
                                interfaceC44633Kzs.Cwe(str3);
                            }
                        }
                        text = titleBarButtonSpec.A0C;
                        if (text == null) {
                            View view9 = this.A01;
                            if (view9 != null) {
                                view9.setContentDescription(text);
                                AbstractC36435HSq.A1S(view9);
                            }
                            glyphWithTextView4 = this.A02;
                            if (glyphWithTextView4 != null) {
                                glyphWithTextView4.setContentDescription(text);
                                AbstractC36435HSq.A1S(glyphWithTextView4);
                            }
                        } else {
                            glyphWithTextView4 = this.A02;
                            if (glyphWithTextView4 != null) {
                                text = glyphWithTextView4.getText();
                                glyphWithTextView4.setContentDescription(text);
                                AbstractC36435HSq.A1S(glyphWithTextView4);
                            }
                        }
                        view2 = this.A01;
                        if (view2 != null) {
                            view2.setOnClickListener(this.A0A);
                            if (view2.getForeground() != null) {
                                view2.setOnTouchListener(legacyNavigationBar.A0D);
                                view2.getForeground().setAlpha(0);
                            }
                            if (titleBarButtonSpec.A0J) {
                                AbstractC49542Gf.A04(view2, 1);
                            }
                        }
                        glyphWithTextView5 = this.A02;
                        if (glyphWithTextView5 != null) {
                            glyphWithTextView5.setOnClickListener(this.A0A);
                            if (glyphWithTextView5.getForeground() != null) {
                                glyphWithTextView5.setOnTouchListener(legacyNavigationBar.A0D);
                                glyphWithTextView5.getForeground().setAlpha(0);
                            }
                            if (titleBarButtonSpec.A0J) {
                                AbstractC49542Gf.A04(glyphWithTextView5, 1);
                            }
                        }
                        str2 = titleBarButtonSpec.A0F;
                        if (str2 != null || (view3 = this.A01) == null) {
                        }
                        view3.setTag(str2);
                        return;
                    }
                    Context context = legacyNavigationBar.getContext();
                    View viewInflate4 = LayoutInflater.from(context).inflate(this.A09, (ViewGroup) linearLayout, false);
                    C24750yX.A0K(viewInflate4, "null cannot be cast to non-null type com.facebook.fbui.widget.text.GlyphWithTextView");
                    GlyphWithTextView glyphWithTextView13 = (GlyphWithTextView) viewInflate4;
                    this.A02 = glyphWithTextView13;
                    if (glyphWithTextView13 != null) {
                        String transformation2 = str4;
                        if (titleBarButtonSpec.A0H) {
                            transformation2 = legacyNavigationBar.A0L.getTransformation(str4, legacyNavigationBar);
                        }
                        glyphWithTextView13.setText(transformation2);
                    }
                    GlyphWithTextView glyphWithTextView14 = this.A02;
                    if (glyphWithTextView14 != null) {
                        glyphWithTextView14.setVisibility(0);
                    }
                    int i5 = titleBarButtonSpec.A02;
                    if (i5 != 0) {
                        GlyphWithTextView glyphWithTextView15 = this.A02;
                        if (glyphWithTextView15 != null) {
                            glyphWithTextView15.setTextColor(i5);
                        }
                    } else if (legacyNavigationBar.A0J() && (glyphWithTextView = this.A02) != null) {
                        glyphWithTextView.setTextColor(AbstractC08530Ft.A02(context, C01872._name_removed__res_0x7f1803dc));
                    }
                }
                View view10 = this.A01;
                if (view10 != null) {
                    view10.setVisibility(0);
                }
                view7 = this.A01;
            }
            view7 = this.A02;
        }
        linearLayout.addView(view7);
        view = this.A01;
        if (view != null) {
        }
        glyphWithTextView3 = this.A02;
        if (glyphWithTextView3 != null) {
        }
        int i42 = titleBarButtonSpec.A00;
        callback = this.A01;
        if (callback instanceof InterfaceC44633Kzs) {
        }
        str = titleBarButtonSpec.A0B;
        if (str != null) {
        }
        text = titleBarButtonSpec.A0C;
        if (text == null) {
        }
        view2 = this.A01;
        if (view2 != null) {
        }
        glyphWithTextView5 = this.A02;
        if (glyphWithTextView5 != null) {
        }
        str2 = titleBarButtonSpec.A0F;
        if (str2 != null) {
        }
    }
}
