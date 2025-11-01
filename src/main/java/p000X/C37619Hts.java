package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.SCImageView;
import java.util.List;

/* renamed from: X.Hts, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37619Hts extends C0X5 {
    public List A00;

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    @Override // p000X.C0X5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0F(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        String str;
        String str2;
        FrameLayout frameLayout;
        SCImageView sCImageView;
        ImageView.ScaleType scaleType;
        SCImageView sCImageView2;
        C24750yX.A0G(viewGroup, 0);
        List list = this.A00;
        list.get(i);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        C37325Hnc c37325Hnc = new C37325Hnc(contextA0B);
        c37325Hnc.setOrientation(1);
        View.inflate(contextA0B, C01932._name_removed__res_0x7f1e06ef, c37325Hnc);
        c37325Hnc.A05 = (SCImageView) c37325Hnc.requireViewById(R.id._name_removed__res_0x7f0b0c02);
        c37325Hnc.A03 = AbstractC165607oQ.A0B(c37325Hnc, R.id._name_removed__res_0x7f0b17be);
        c37325Hnc.A02 = AbstractC165607oQ.A0B(c37325Hnc, R.id._name_removed__res_0x7f0b17b8);
        c37325Hnc.A00 = (FrameLayout) c37325Hnc.requireViewById(R.id._name_removed__res_0x7f0b08a4);
        c37325Hnc.A04 = (SCImageView) c37325Hnc.requireViewById(R.id._name_removed__res_0x7f0b0bf5);
        c37325Hnc.A01 = AbstractC165607oQ.A0B(c37325Hnc, R.id._name_removed__res_0x7f0b17a3);
        TextView textView = c37325Hnc.A03;
        if (textView == null) {
            str2 = "titleView";
        } else {
            textView.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b98));
            TextView textView2 = c37325Hnc.A02;
            if (textView2 == null) {
                str2 = "subtitleView";
            } else {
                textView2.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040ba0));
                FrameLayout frameLayout2 = c37325Hnc.A00;
                if (frameLayout2 == null) {
                    str2 = "bubbleContainer";
                } else {
                    int iA01 = AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b7f);
                    float dimension = contextA0B.getResources().getDimension(2132344837);
                    frameLayout2.setBackground(JFH.A00(dimension, dimension, dimension, dimension, iA01));
                    SCImageView sCImageView3 = c37325Hnc.A04;
                    if (sCImageView3 == null) {
                        str2 = "bubbleIcon";
                    } else {
                        sCImageView3.setColorFilter(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b9f));
                        TextView textView3 = c37325Hnc.A01;
                        if (textView3 != null) {
                            textView3.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040ba0));
                            J64 j64 = (J64) list.get(i);
                            C24750yX.A0G(j64, 0);
                            int i2 = j64.A01;
                            int i3 = j64.A00;
                            Drawable drawable = j64.A03;
                            boolean z = j64.A06;
                            Drawable drawable2 = j64.A02;
                            Integer num = j64.A05;
                            View view = j64.A04;
                            if (i2 != 0) {
                                TextView textView4 = c37325Hnc.A03;
                                if (textView4 == null) {
                                    str = "titleView";
                                    C24750yX.A0O(str);
                                } else {
                                    textView4.setText(i2);
                                    if (i3 == 0) {
                                    }
                                }
                            } else if (i3 == 0) {
                                str = "imageView";
                                if (drawable == null) {
                                    SCImageView sCImageView4 = c37325Hnc.A05;
                                    if (z) {
                                        if (sCImageView4 != null) {
                                            sCImageView4.setLayerType(1, null);
                                            SCImageView sCImageView5 = c37325Hnc.A05;
                                            if (sCImageView5 != null) {
                                                sCImageView5.setImageAlpha(0);
                                                sCImageView = c37325Hnc.A05;
                                                if (sCImageView != null) {
                                                    scaleType = ImageView.ScaleType.CENTER_CROP;
                                                    sCImageView.setScaleType(scaleType);
                                                    sCImageView2 = c37325Hnc.A05;
                                                    if (sCImageView2 != null) {
                                                        sCImageView2.setImageDrawable(drawable);
                                                        str2 = "bubbleText";
                                                        str = "bubbleContainer";
                                                        if (drawable2 != null || num == null) {
                                                            frameLayout = c37325Hnc.A00;
                                                            if (frameLayout != null) {
                                                                frameLayout.setVisibility(8);
                                                                if (view != null) {
                                                                    FrameLayout frameLayout3 = c37325Hnc.A00;
                                                                    if (frameLayout3 != null) {
                                                                        frameLayout3.setVisibility(0);
                                                                        SCImageView sCImageView6 = c37325Hnc.A04;
                                                                        if (sCImageView6 != null) {
                                                                            sCImageView6.setVisibility(8);
                                                                            TextView textView5 = c37325Hnc.A01;
                                                                            if (textView5 != null) {
                                                                                textView5.setVisibility(8);
                                                                                FrameLayout frameLayout4 = c37325Hnc.A00;
                                                                                if (frameLayout4 != null) {
                                                                                    frameLayout4.addView(view);
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O("bubbleIcon");
                                                                    }
                                                                }
                                                                viewGroup.addView(c37325Hnc);
                                                                return c37325Hnc;
                                                            }
                                                        } else {
                                                            FrameLayout frameLayout5 = c37325Hnc.A00;
                                                            if (frameLayout5 != null) {
                                                                frameLayout5.setVisibility(0);
                                                                SCImageView sCImageView7 = c37325Hnc.A04;
                                                                if (sCImageView7 != null) {
                                                                    sCImageView7.setImageDrawable(drawable2);
                                                                    TextView textView6 = c37325Hnc.A01;
                                                                    if (textView6 != null) {
                                                                        textView6.setText(num.intValue());
                                                                        if (view != null) {
                                                                        }
                                                                        viewGroup.addView(c37325Hnc);
                                                                        return c37325Hnc;
                                                                    }
                                                                }
                                                                C24750yX.A0O("bubbleIcon");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str);
                                    } else {
                                        if (sCImageView4 != null) {
                                            sCImageView4.setLayerType(0, null);
                                            SCImageView sCImageView8 = c37325Hnc.A05;
                                            if (sCImageView8 != null) {
                                                sCImageView8.setImageAlpha(255);
                                                sCImageView = c37325Hnc.A05;
                                                if (sCImageView != null) {
                                                    scaleType = ImageView.ScaleType.FIT_XY;
                                                    sCImageView.setScaleType(scaleType);
                                                    sCImageView2 = c37325Hnc.A05;
                                                    if (sCImageView2 != null) {
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str);
                                    }
                                } else {
                                    str2 = "bubbleText";
                                    str = "bubbleContainer";
                                    if (drawable2 != null) {
                                        frameLayout = c37325Hnc.A00;
                                        if (frameLayout != null) {
                                        }
                                        C24750yX.A0O(str);
                                    }
                                }
                            } else {
                                TextView textView7 = c37325Hnc.A02;
                                if (textView7 == null) {
                                    str = "subtitleView";
                                    C24750yX.A0O(str);
                                } else {
                                    textView7.setText(i3);
                                    str = "imageView";
                                    if (drawable == null) {
                                    }
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                        str2 = "bubbleText";
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        viewGroup.removeView((View) obj);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        boolean zA0Q = C24750yX.A0Q(0, view, obj);
        if (view == obj) {
            return zA0Q;
        }
        return false;
    }
}
