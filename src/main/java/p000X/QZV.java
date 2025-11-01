package p000X;

import android.animation.ValueAnimator;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.wearable.mediastream.layouts.StatusIndicator;
import com.facebook.wearable.mediastream.layouts.SupToggle;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QZV {
    public C52699Prr A00;
    public QPJ A01;
    public SupToggle A02;

    public QZV(int i) {
    }

    public void A00() {
        C52699Prr c52699Prr = this.A00;
        if (c52699Prr != null) {
            C41892JrD c41892JrD = c52699Prr.A01;
            if (c41892JrD.A00.A05()) {
                c41892JrD.A02();
            }
        }
        this.A00 = null;
        SupToggle supToggle = this.A02;
        if (supToggle != null) {
            supToggle.A04.setOnClickListener(null);
            supToggle.A03.setOnClickListener(null);
        }
        this.A02 = null;
        this.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x046d A[PHI: r20
      0x046d: PHI (r20v3 java.lang.String) = 
      (r20v0 java.lang.String)
      (r20v0 java.lang.String)
      (r20v1 java.lang.String)
      (r20v2 java.lang.String)
      (r20v2 java.lang.String)
      (r20v4 java.lang.String)
      (r20v4 java.lang.String)
      (r20v5 java.lang.String)
      (r20v5 java.lang.String)
     binds: [B:195:0x03b6, B:203:0x03cb, B:231:0x046b, B:169:0x0333, B:164:0x0325, B:247:0x04b4, B:249:0x04c0, B:184:0x037a, B:186:0x0385] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x033b A[EDGE_INSN: B:259:0x033b->B:171:0x033b BREAK  A[LOOP:0: B:15:0x0067->B:263:0x0067], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(SUPToggleState sUPToggleState) {
        boolean z;
        C31771EsO c31771EsO;
        Integer numValueOf;
        P18 p18;
        Integer num;
        boolean z2;
        boolean z3;
        C31771EsO c31771EsO2;
        View view;
        C10280Oz c10280Oz;
        boolean zHasNext;
        String strA00;
        boolean z4;
        ImageView imageView;
        String str;
        ImageView imageView2;
        int i;
        int i2;
        Integer num2;
        int iIntValue;
        String str2;
        int i3;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        Drawable drawable;
        SupToggle supToggle = this.A02;
        if (supToggle != null) {
            if (!sUPToggleState.equals(C51242OoI.A00)) {
                if (sUPToggleState.equals(P7H.A00)) {
                    return;
                }
                if (sUPToggleState instanceof P7E) {
                    boolean z5 = false;
                    if (SUPToggleState.hingeOpen && SUPToggleState.viewVisible && !C18O.A1Y(SUPToggleState.deviceIsReadyToConnect, false)) {
                        z5 = true;
                    }
                    z2 = ((P7E) sUPToggleState).A00;
                    numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f1401ab);
                    z3 = false;
                    c31771EsO2 = new C31771EsO(15, false);
                    p18 = new P18();
                    p18.A09 = z5;
                    p18.A03 = false;
                    p18.A04 = false;
                    p18.A06 = true;
                    p18.A02 = false;
                } else {
                    if (!(sUPToggleState instanceof P7F)) {
                        if (!(sUPToggleState instanceof P7G)) {
                            throw C18N.A16();
                        }
                        boolean z6 = false;
                        if (SUPToggleState.hingeOpen && SUPToggleState.viewVisible && !C18O.A1Y(SUPToggleState.deviceIsReadyToConnect, false)) {
                            z6 = true;
                        }
                        P7G p7g = (P7G) sUPToggleState;
                        boolean z7 = p7g.A01;
                        if (z7) {
                            z = p7g.A00.A02;
                            BTG btg = p7g.A00;
                            boolean z8 = btg.A03;
                            AbstractC52479Po3 abstractC52479Po3 = (AbstractC52479Po3) btg.A00;
                            c31771EsO = new C31771EsO(abstractC52479Po3, 1, z8, (!btg.A01 || (num = abstractC52479Po3.A01) == C0RG.A0C || num == C0RG.A01) ? false : true, btg.A04);
                            numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f1401aa);
                            p18 = new P18();
                            p18.A09 = z6;
                            p18.A03 = z7;
                            p18.A04 = z7;
                            p18.A06 = true;
                            p18.A02 = false;
                            p18.A05 = true;
                            p18.A07 = true;
                        }
                        p18.A01 = numValueOf;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        boolean z9 = p18.A06;
                        int i4 = z9 ? 8388613 : 8388611;
                        view = supToggle.A0C;
                        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
                            ((FrameLayout.LayoutParams) layoutParams).gravity = i4;
                        } else if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                            C24750yX.A0K(layoutParams2, AbstractC165597oP.A00(9));
                            ((LinearLayout.LayoutParams) layoutParams2).gravity = i4;
                        }
                        RelativeLayout relativeLayout = supToggle.A0D;
                        c10280Oz = new C10280Oz(relativeLayout);
                        while (true) {
                            zHasNext = c10280Oz.hasNext();
                            strA00 = AbstractC36434HSp.A00(7);
                            if (!zHasNext) {
                                break;
                            }
                            View view2 = (View) c10280Oz.next();
                            if (view2.getId() != R.id._name_removed__res_0x7f0b15ea && view2.getId() != R.id._name_removed__res_0x7f0b1548 && view2.getId() != R.id._name_removed__res_0x7f0b1547) {
                                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                                C24750yX.A0K(layoutParams3, strA00);
                                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                                if (z9) {
                                    layoutParams4.removeRule(20);
                                    layoutParams4.addRule(21, -1);
                                } else {
                                    layoutParams4.removeRule(21);
                                    layoutParams4.addRule(20);
                                }
                                view2.setLayoutParams(layoutParams4);
                            }
                        }
                        View view3 = supToggle.A09;
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(view3, strA00);
                        marginLayoutParamsA0Z.setMarginStart(z9 ? 0 : supToggle.A08);
                        marginLayoutParamsA0Z.setMarginEnd(z9 ? supToggle.A08 : 0);
                        view3.setLayoutParams(marginLayoutParamsA0Z);
                        StatusIndicator statusIndicator = supToggle.A0F;
                        ViewGroup.LayoutParams layoutParams5 = statusIndicator.getLayoutParams();
                        C24750yX.A0K(layoutParams5, strA00);
                        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                        layoutParams6.removeRule(z9 ? 1 : 0);
                        layoutParams6.removeRule(z9 ? 17 : 16);
                        z4 = statusIndicator.A0E;
                        if (!z4) {
                            LinearLayout linearLayout = statusIndicator.A0C;
                            ViewGroup.LayoutParams layoutParams7 = linearLayout.getLayoutParams();
                            C24750yX.A0K(layoutParams7, strA00);
                            RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                            layoutParams8.removeRule(z9 ? 20 : 21);
                            layoutParams8.addRule(z9 ? 21 : 20);
                            linearLayout.setLayoutParams(layoutParams8);
                            imageView = statusIndicator.A09;
                            str = "statusIndicatorCollapsedOutline";
                            if (imageView != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0Z2 = AbstractC36437HSs.A0Z(imageView, strA00);
                                marginLayoutParamsA0Z2.setMarginStart(z9 ? 0 : statusIndicator.A0H);
                                marginLayoutParamsA0Z2.setMarginEnd(z9 ? statusIndicator.A0H : 0);
                                ImageView imageView6 = statusIndicator.A09;
                                if (imageView6 != null) {
                                    imageView6.setLayoutParams(marginLayoutParamsA0Z2);
                                    StatusIndicator.A02(statusIndicator);
                                    View view4 = supToggle.A0B;
                                    C24750yX.A0K(view4, AbstractC22351AkC.A00(27));
                                    ((LinearLayout) view4).setGravity(z9 ? 8388613 : 8388611);
                                    view.setVisibility(AbstractC165627oS.A01(p18.A09 ? 1 : 0));
                                    boolean z10 = p18.A02;
                                    boolean z11 = p18.A05;
                                    C31771EsO c31771EsO3 = p18.A00;
                                    boolean z12 = c31771EsO3.A03;
                                    ImageView imageView7 = supToggle.A04;
                                    if (z10) {
                                        imageView7.setEnabled(false);
                                        imageView2 = supToggle.A03;
                                        imageView2.setEnabled(false);
                                        StatusIndicator.A01(statusIndicator);
                                        if (!z12) {
                                            statusIndicator.A0K.setColorFilter(statusIndicator.A00, PorterDuff.Mode.SRC_IN);
                                        }
                                        (z12 ? statusIndicator.A0R.A09 : statusIndicator.A0K).setVisibility(0);
                                        if (z12) {
                                            C52799PtZ c52799PtZ = statusIndicator.A0R;
                                            c52799PtZ.A0A.setColorFilter(c52799PtZ.A00);
                                            C0ID.A00(c52799PtZ.A01);
                                        }
                                        StatusIndicator.A00(statusIndicator.A0Q, statusIndicator, Integer.valueOf(R.string._name_removed__res_0x7f1401a3), true, false);
                                        statusIndicator.A04(null, false, z9, z12);
                                        StatusIndicator.A02(statusIndicator);
                                    } else {
                                        imageView7.setEnabled(true);
                                        imageView2 = supToggle.A03;
                                        imageView2.setEnabled(true);
                                        if (z11) {
                                            StatusIndicator.A02(statusIndicator);
                                            if (z12) {
                                                C52799PtZ c52799PtZ2 = statusIndicator.A0R;
                                                c52799PtZ2.A01.pause();
                                                c52799PtZ2.A0C.clearColorFilter();
                                                ImageView imageView8 = c52799PtZ2.A0B;
                                                int i5 = c52799PtZ2.A00;
                                                imageView8.setColorFilter(i5);
                                                c52799PtZ2.A0A.setColorFilter(i5);
                                            }
                                        }
                                    }
                                    boolean z13 = p18.A03;
                                    AbstractC52479Po3 abstractC52479Po32 = (AbstractC52479Po3) c31771EsO3.A00;
                                    boolean zA1W = C18O.A1W(abstractC52479Po32 != null ? abstractC52479Po32.A01 : null, C0RG.A0C);
                                    boolean z14 = true;
                                    if (!supToggle.A05 ? !zA1W && z11 && z13 : !(zA1W || !z11)) {
                                        z14 = false;
                                        i = 8;
                                    } else {
                                        i = 0;
                                    }
                                    view3.setVisibility(i);
                                    boolean z15 = statusIndicator.A0F;
                                    if (z15) {
                                        GradientDrawable gradientDrawable = statusIndicator.A07;
                                        if (gradientDrawable == null) {
                                            str = "statusIndicatorCollapsedOutlineDrawable";
                                            C24750yX.A0O(str);
                                        } else {
                                            gradientDrawable.setStroke(statusIndicator.A03, z14 ? statusIndicator.A0I : statusIndicator.A02);
                                            if (zA1W) {
                                                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                                                imageView7.setColorFilter(i, mode);
                                                if (!z13) {
                                                }
                                                imageView2.setVisibility(i2);
                                                statusIndicator.setVisibility(AbstractC165627oS.A01(p18.A07 ? 1 : 0));
                                                boolean z16 = p18.A08;
                                                num2 = p18.A01;
                                                if (num2 != null) {
                                                }
                                                boolean z17 = c31771EsO3.A01;
                                                TextView textView = statusIndicator.A0P;
                                                StatusIndicator.A00(textView, statusIndicator, z17 ? Integer.valueOf(R.string._name_removed__res_0x7f1401a6) : null, z17, true);
                                                if (abstractC52479Po32 != null) {
                                                }
                                            }
                                        }
                                    } else {
                                        int i6 = (zA1W && z11) ? z13 ? supToggle.A06 : supToggle.A01 : supToggle.A00;
                                        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                                        imageView7.setColorFilter(i6, mode2);
                                        if (!z13) {
                                            if (imageView2.getVisibility() != 0) {
                                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(supToggle.A0A.getHeight(), supToggle.A07);
                                                valueAnimatorOfInt.setDuration(150L);
                                                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                                                valueAnimatorOfInt.addUpdateListener(new C42061Jum(valueAnimatorOfInt, supToggle, 3));
                                                C0ID.A00(valueAnimatorOfInt);
                                                supToggle.getLayoutTransition().showChild(relativeLayout, imageView2, 8);
                                                i2 = 0;
                                            }
                                            statusIndicator.setVisibility(AbstractC165627oS.A01(p18.A07 ? 1 : 0));
                                            boolean z162 = p18.A08;
                                            num2 = p18.A01;
                                            if (num2 != null) {
                                                supToggle.A0E.setText(num2.intValue());
                                                view4.setVisibility(AbstractC165627oS.A01(z162 ? 1 : 0));
                                            }
                                            boolean z172 = c31771EsO3.A01;
                                            TextView textView2 = statusIndicator.A0P;
                                            StatusIndicator.A00(textView2, statusIndicator, z172 ? Integer.valueOf(R.string._name_removed__res_0x7f1401a6) : null, z172, true);
                                            if (abstractC52479Po32 != null) {
                                                boolean z18 = c31771EsO3.A02;
                                                if (z18) {
                                                    statusIndicator.A04(abstractC52479Po32, z13, z9, z12);
                                                } else if (!z10) {
                                                    statusIndicator.setVisibility(8);
                                                    if (!z4) {
                                                        Integer num3 = abstractC52479Po32.A01;
                                                        iIntValue = num3 == null ? -1 : num3.intValue();
                                                        str2 = "statusIndicatorCollapsedOutline";
                                                        if (iIntValue == 1) {
                                                            i3 = statusIndicator.A0G;
                                                        } else if (iIntValue != 2) {
                                                            ImageView imageView9 = statusIndicator.A09;
                                                            if (imageView9 != null) {
                                                                imageView9.setVisibility(8);
                                                            }
                                                            C24750yX.A0O(str2);
                                                        } else {
                                                            i3 = statusIndicator.A01;
                                                        }
                                                        str = "statusIndicatorCollapsedOutlineDrawable";
                                                        GradientDrawable gradientDrawable2 = statusIndicator.A07;
                                                        if (z15) {
                                                            if (gradientDrawable2 != null) {
                                                                gradientDrawable2.setColor(i3);
                                                                imageView3 = statusIndicator.A09;
                                                                if (imageView3 != null) {
                                                                    imageView3.setVisibility(0);
                                                                }
                                                                C24750yX.A0O(str2);
                                                            }
                                                            C24750yX.A0O(str);
                                                        } else {
                                                            if (gradientDrawable2 != null) {
                                                                gradientDrawable2.setStroke(statusIndicator.A03, i3);
                                                                imageView3 = statusIndicator.A09;
                                                                if (imageView3 != null) {
                                                                }
                                                                C24750yX.A0O(str2);
                                                            }
                                                            C24750yX.A0O(str);
                                                        }
                                                    } else if (z9) {
                                                        imageView4 = statusIndicator.A0B;
                                                        if (imageView4 == null) {
                                                            str2 = "statusIndicatorRightArrow";
                                                            C24750yX.A0O(str2);
                                                        }
                                                        imageView4.setVisibility(8);
                                                        Integer num32 = abstractC52479Po32.A01;
                                                        if (num32 == null) {
                                                        }
                                                        str2 = "statusIndicatorCollapsedOutline";
                                                        if (iIntValue == 1) {
                                                        }
                                                        str = "statusIndicatorCollapsedOutlineDrawable";
                                                        GradientDrawable gradientDrawable22 = statusIndicator.A07;
                                                        if (z15) {
                                                        }
                                                    } else {
                                                        imageView4 = statusIndicator.A0A;
                                                        if (imageView4 == null) {
                                                            str2 = "statusIndicatorLeftArrow";
                                                            C24750yX.A0O(str2);
                                                        }
                                                        imageView4.setVisibility(8);
                                                        Integer num322 = abstractC52479Po32.A01;
                                                        if (num322 == null) {
                                                        }
                                                        str2 = "statusIndicatorCollapsedOutline";
                                                        if (iIntValue == 1) {
                                                        }
                                                        str = "statusIndicatorCollapsedOutlineDrawable";
                                                        GradientDrawable gradientDrawable222 = statusIndicator.A07;
                                                        if (z15) {
                                                        }
                                                    }
                                                }
                                                if (abstractC52479Po32 instanceof P7Y) {
                                                    if (z12) {
                                                        statusIndicator.A0R.A00();
                                                    } else {
                                                        statusIndicator.A0K.setColorFilter(statusIndicator.A0I, mode2);
                                                    }
                                                } else if (abstractC52479Po32 instanceof P7T) {
                                                    if (z12) {
                                                        C52799PtZ c52799PtZ3 = statusIndicator.A0R;
                                                        c52799PtZ3.A0C.clearColorFilter();
                                                        c52799PtZ3.A0B.clearColorFilter();
                                                        c52799PtZ3.A0A.setColorFilter(c52799PtZ3.A00);
                                                    }
                                                } else if (abstractC52479Po32 instanceof P7I) {
                                                    statusIndicator.A0L.setImageDrawable(statusIndicator.A05);
                                                    statusIndicator.A0O.setText(statusIndicator.A0J.getResources().getString(R.string._name_removed__res_0x7f140197, C18N.A1a(((P7I) abstractC52479Po32).A00)));
                                                } else {
                                                    if (abstractC52479Po32 instanceof P7W) {
                                                        imageView5 = statusIndicator.A0L;
                                                        drawable = statusIndicator.A06;
                                                    } else if (abstractC52479Po32 instanceof P7a) {
                                                        imageView5 = statusIndicator.A0L;
                                                        drawable = statusIndicator.A04;
                                                    }
                                                    imageView5.setImageDrawable(drawable);
                                                }
                                                ViewOnClickListenerC54167QxX viewOnClickListenerC54167QxX = new ViewOnClickListenerC54167QxX(this, abstractC52479Po32, 2);
                                                if ((abstractC52479Po32 instanceof P7T) || abstractC52479Po32.equals(P7J.A00) || abstractC52479Po32.equals(P7S.A00) || abstractC52479Po32.equals(P7Q.A00) || abstractC52479Po32.equals(P7R.A00)) {
                                                    linearLayout.post(new RunnableC54810ROc(statusIndicator));
                                                    textView2.setOnClickListener(viewOnClickListenerC54167QxX);
                                                    textView2.setTypeface(textView2.getTypeface(), 1);
                                                } else {
                                                    textView2.setClickable(false);
                                                    textView2.setTypeface(textView2.getTypeface(), 0);
                                                }
                                                if (z18) {
                                                    statusIndicator.A03(abstractC52479Po32, z12);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        int i7 = supToggle.A02;
                                        View view5 = supToggle.A0A;
                                        ViewGroup.LayoutParams layoutParams9 = view5.getLayoutParams();
                                        layoutParams9.height = i7;
                                        view5.setLayoutParams(layoutParams9);
                                        i2 = 8;
                                        supToggle.getLayoutTransition().hideChild(relativeLayout, imageView2, 8);
                                        imageView2.setVisibility(i2);
                                        statusIndicator.setVisibility(AbstractC165627oS.A01(p18.A07 ? 1 : 0));
                                        boolean z1622 = p18.A08;
                                        num2 = p18.A01;
                                        if (num2 != null) {
                                        }
                                        boolean z1722 = c31771EsO3.A01;
                                        TextView textView22 = statusIndicator.A0P;
                                        StatusIndicator.A00(textView22, statusIndicator, z1722 ? Integer.valueOf(R.string._name_removed__res_0x7f1401a6) : null, z1722, true);
                                        if (abstractC52479Po32 != null) {
                                        }
                                    }
                                } else {
                                    C24750yX.A0O(str);
                                }
                            }
                        } else if (z9) {
                            ImageView imageView10 = statusIndicator.A0B;
                            str = "statusIndicatorRightArrow";
                            if (imageView10 != null) {
                                layoutParams6.addRule(0, imageView10.getId());
                                ImageView imageView11 = statusIndicator.A0B;
                                if (imageView11 != null) {
                                    layoutParams6.addRule(16, imageView11.getId());
                                    LinearLayout linearLayout2 = statusIndicator.A0C;
                                    ViewGroup.LayoutParams layoutParams72 = linearLayout2.getLayoutParams();
                                    C24750yX.A0K(layoutParams72, strA00);
                                    RelativeLayout.LayoutParams layoutParams82 = (RelativeLayout.LayoutParams) layoutParams72;
                                    layoutParams82.removeRule(z9 ? 20 : 21);
                                    layoutParams82.addRule(z9 ? 21 : 20);
                                    linearLayout2.setLayoutParams(layoutParams82);
                                    imageView = statusIndicator.A09;
                                    str = "statusIndicatorCollapsedOutline";
                                    if (imageView != null) {
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        } else {
                            ImageView imageView12 = statusIndicator.A0A;
                            str = "statusIndicatorLeftArrow";
                            if (imageView12 != null) {
                                layoutParams6.addRule(1, imageView12.getId());
                                ImageView imageView13 = statusIndicator.A0A;
                                if (imageView13 != null) {
                                    layoutParams6.addRule(17, imageView13.getId());
                                    LinearLayout linearLayout22 = statusIndicator.A0C;
                                    ViewGroup.LayoutParams layoutParams722 = linearLayout22.getLayoutParams();
                                    C24750yX.A0K(layoutParams722, strA00);
                                    RelativeLayout.LayoutParams layoutParams822 = (RelativeLayout.LayoutParams) layoutParams722;
                                    layoutParams822.removeRule(z9 ? 20 : 21);
                                    layoutParams822.addRule(z9 ? 21 : 20);
                                    linearLayout22.setLayoutParams(layoutParams822);
                                    imageView = statusIndicator.A09;
                                    str = "statusIndicatorCollapsedOutline";
                                    if (imageView != null) {
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        }
                        throw C0RU.createAndThrow();
                    }
                    boolean z19 = false;
                    if (SUPToggleState.hingeOpen && SUPToggleState.viewVisible && !C18O.A1Y(SUPToggleState.deviceIsReadyToConnect, false)) {
                        z19 = true;
                    }
                    numValueOf = null;
                    z2 = false;
                    z3 = true;
                    c31771EsO2 = new C31771EsO(7, ((P7F) sUPToggleState).A00.A04);
                    p18 = new P18();
                    p18.A09 = z19;
                    p18.A03 = false;
                    p18.A04 = true;
                    p18.A06 = true;
                    p18.A02 = true;
                }
                p18.A05 = false;
                p18.A07 = z3;
                p18.A00 = c31771EsO2;
                p18.A08 = z2;
                p18.A01 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean z92 = p18.A06;
                if (z92) {
                }
                view = supToggle.A0C;
                if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                }
                RelativeLayout relativeLayout2 = supToggle.A0D;
                c10280Oz = new C10280Oz(relativeLayout2);
                while (true) {
                    zHasNext = c10280Oz.hasNext();
                    strA00 = AbstractC36434HSp.A00(7);
                    if (!zHasNext) {
                    }
                }
                View view32 = supToggle.A09;
                ViewGroup.MarginLayoutParams marginLayoutParamsA0Z3 = AbstractC36437HSs.A0Z(view32, strA00);
                marginLayoutParamsA0Z3.setMarginStart(z92 ? 0 : supToggle.A08);
                marginLayoutParamsA0Z3.setMarginEnd(z92 ? supToggle.A08 : 0);
                view32.setLayoutParams(marginLayoutParamsA0Z3);
                StatusIndicator statusIndicator2 = supToggle.A0F;
                ViewGroup.LayoutParams layoutParams52 = statusIndicator2.getLayoutParams();
                C24750yX.A0K(layoutParams52, strA00);
                RelativeLayout.LayoutParams layoutParams62 = (RelativeLayout.LayoutParams) layoutParams52;
                layoutParams62.removeRule(z92 ? 1 : 0);
                layoutParams62.removeRule(z92 ? 17 : 16);
                z4 = statusIndicator2.A0E;
                if (!z4) {
                }
                throw C0RU.createAndThrow();
            }
            numValueOf = null;
            z = false;
            c31771EsO = new C31771EsO(15, false);
            p18 = new P18();
            p18.A09 = false;
            p18.A03 = false;
            p18.A04 = false;
            p18.A06 = true;
            p18.A02 = false;
            p18.A05 = false;
            p18.A07 = false;
            p18.A00 = c31771EsO;
            p18.A08 = z;
            p18.A01 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean z922 = p18.A06;
            if (z922) {
            }
            view = supToggle.A0C;
            if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            }
            RelativeLayout relativeLayout22 = supToggle.A0D;
            c10280Oz = new C10280Oz(relativeLayout22);
            while (true) {
                zHasNext = c10280Oz.hasNext();
                strA00 = AbstractC36434HSp.A00(7);
                if (!zHasNext) {
                }
            }
            View view322 = supToggle.A09;
            ViewGroup.MarginLayoutParams marginLayoutParamsA0Z32 = AbstractC36437HSs.A0Z(view322, strA00);
            marginLayoutParamsA0Z32.setMarginStart(z922 ? 0 : supToggle.A08);
            marginLayoutParamsA0Z32.setMarginEnd(z922 ? supToggle.A08 : 0);
            view322.setLayoutParams(marginLayoutParamsA0Z32);
            StatusIndicator statusIndicator22 = supToggle.A0F;
            ViewGroup.LayoutParams layoutParams522 = statusIndicator22.getLayoutParams();
            C24750yX.A0K(layoutParams522, strA00);
            RelativeLayout.LayoutParams layoutParams622 = (RelativeLayout.LayoutParams) layoutParams522;
            layoutParams622.removeRule(z922 ? 1 : 0);
            layoutParams622.removeRule(z922 ? 17 : 16);
            z4 = statusIndicator22.A0E;
            if (!z4) {
            }
            throw C0RU.createAndThrow();
        }
    }

    public QZV() {
    }
}
