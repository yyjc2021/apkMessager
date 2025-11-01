package p000X;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.2Hd */
/* loaded from: classes2.dex */
public final class C49762Hd {
    @NeverInline
    public final void A00(View view) {
        ViewOnFocusChangeListenerC112605Po viewOnFocusChangeListenerC112605Po;
        C24750yX.A0G(view, 0);
        if (view instanceof ComponentHost) {
            viewOnFocusChangeListenerC112605Po = ((ComponentHost) view).A07;
        } else {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b0523);
            if (!(tag instanceof ViewOnFocusChangeListenerC112605Po)) {
                return;
            } else {
                viewOnFocusChangeListenerC112605Po = (ViewOnFocusChangeListenerC112605Po) tag;
            }
        }
        if (viewOnFocusChangeListenerC112605Po != null) {
            viewOnFocusChangeListenerC112605Po.A00 = null;
        }
    }

    public final void A01(View view) {
        ViewOnLongClickListenerC50402Jw viewOnLongClickListenerC50402Jw;
        C24750yX.A0G(view, 0);
        if (view instanceof ComponentHost) {
            viewOnLongClickListenerC50402Jw = ((ComponentHost) view).A08;
        } else {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b0525);
            if (!(tag instanceof ViewOnLongClickListenerC50402Jw)) {
                return;
            } else {
                viewOnLongClickListenerC50402Jw = (ViewOnLongClickListenerC50402Jw) tag;
            }
        }
        if (viewOnLongClickListenerC50402Jw != null) {
            viewOnLongClickListenerC50402Jw.A00 = null;
        }
    }

    public final void A02(View view) {
        ViewOnTouchListenerC86243zv viewOnTouchListenerC86243zv;
        C24750yX.A0G(view, 0);
        if (view instanceof ComponentHost) {
            viewOnTouchListenerC86243zv = ((ComponentHost) view).A09;
        } else {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b0527);
            if (!(tag instanceof ViewOnTouchListenerC86243zv)) {
                return;
            } else {
                viewOnTouchListenerC86243zv = (ViewOnTouchListenerC86243zv) tag;
            }
        }
        if (viewOnTouchListenerC86243zv != null) {
            viewOnTouchListenerC86243zv.A00 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:253:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x02c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C2Hc c2Hc, AbstractC89014Dc abstractC89014Dc, Object obj, boolean z) throws Resources.NotFoundException {
        int i;
        C42051so c42051so;
        ViewOnTouchListenerC86243zv viewOnTouchListenerC86243zv;
        ComponentHost componentHost;
        boolean z2;
        ViewOnFocusChangeListenerC112605Po viewOnFocusChangeListenerC112605Po;
        ComponentHost componentHost2;
        boolean z3;
        ViewOnLongClickListenerC50402Jw viewOnLongClickListenerC50402Jw;
        if (obj instanceof View) {
            boolean z4 = obj instanceof ComponentHost;
            if (z4) {
                ((ComponentHost) obj).A0I = true;
            }
            C70173Jq c70173Jq = c2Hc.A0Q;
            if (c70173Jq != null) {
                int i2 = c70173Jq.A00;
                View view = (View) obj;
                int i3 = 0;
                if (i2 != 0) {
                    i3 = 4;
                    if (i2 != 4) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unknown visibility value: ");
                        sbA0k.append((Object) AbstractC10760Rg.A0R("Visibility(value=", ')', i2));
                        throw C18O.A0R(sbA0k);
                    }
                }
                view.setVisibility(i3);
            }
            C89744Gn c89744Gn = c2Hc.A0K;
            View view2 = (View) obj;
            if (c89744Gn != null) {
                view2.setOnClickListener(new View.OnClickListener(c89744Gn) { // from class: X.2K9
                    public final C89744Gn A00;

                    public C2K9(C89744Gn c89744Gn2) {
                        this.A00 = c89744Gn2;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        String name;
                        Class<?> cls;
                        int iA05 = C0DX.A05(1773592086);
                        C24750yX.A0G(view3, 0);
                        boolean zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            C4AQ c4aq = this.A00.A00.A01;
                            if (c4aq == null || (cls = c4aq.getClass()) == null || (name = cls.getName()) == null) {
                                name = "";
                            }
                            ComponentsSystrace.A01(AbstractC10760Rg.A0k("onClick_<cls>", C0CQ.A02(name, 100), "</cls>"));
                        }
                        C89744Gn c89744Gn2 = this.A00;
                        try {
                            AbstractC42311tU.A00();
                            C4b5 c4b5 = new C4b5();
                            c4b5.A00 = view3;
                            c89744Gn2.A00(c4b5);
                            if (zBc3) {
                                ComponentsSystrace.A00();
                            }
                            C0DX.A0B(-522185162, iA05);
                        } catch (Throwable th) {
                            if (zBc3) {
                                ComponentsSystrace.A00();
                            }
                            C0DX.A0B(495625439, iA05);
                            throw th;
                        }
                    }
                });
                view2.setClickable(true);
            }
            C89744Gn c89744Gn2 = c2Hc.A0N;
            if (c89744Gn2 != null) {
                C24750yX.A0G(view2, 0);
                boolean z5 = view2 instanceof ComponentHost;
                if (z5) {
                    viewOnLongClickListenerC50402Jw = ((ComponentHost) view2).A08;
                } else {
                    Object tag = view2.getTag(R.id._name_removed__res_0x7f0b0525);
                    if (tag instanceof ViewOnLongClickListenerC50402Jw) {
                        viewOnLongClickListenerC50402Jw = (ViewOnLongClickListenerC50402Jw) tag;
                    }
                    viewOnLongClickListenerC50402Jw = new ViewOnLongClickListenerC50402Jw();
                    if (z5) {
                        view2.setOnLongClickListener(viewOnLongClickListenerC50402Jw);
                        view2.setTag(R.id._name_removed__res_0x7f0b0525, viewOnLongClickListenerC50402Jw);
                    } else {
                        componentHost = (ComponentHost) view2;
                        componentHost.A08 = viewOnLongClickListenerC50402Jw;
                        z2 = componentHost.A0I;
                        try {
                            componentHost.A0I = true;
                            componentHost.setOnLongClickListener(viewOnLongClickListenerC50402Jw);
                        } catch (Throwable th) {
                            componentHost2.A0I = z3;
                            throw th;
                        }
                    }
                    viewOnLongClickListenerC50402Jw.A00 = c89744Gn2;
                    view2.setLongClickable(true);
                }
                if (viewOnLongClickListenerC50402Jw == null) {
                    viewOnLongClickListenerC50402Jw = new ViewOnLongClickListenerC50402Jw();
                    if (z5) {
                    }
                }
                viewOnLongClickListenerC50402Jw.A00 = c89744Gn2;
                view2.setLongClickable(true);
            }
            C89744Gn c89744Gn3 = c2Hc.A0L;
            if (c89744Gn3 != null) {
                C24750yX.A0G(view2, 0);
                boolean z6 = view2 instanceof ComponentHost;
                if (z6) {
                    viewOnFocusChangeListenerC112605Po = ((ComponentHost) view2).A07;
                } else {
                    Object tag2 = view2.getTag(R.id._name_removed__res_0x7f0b0523);
                    if (tag2 instanceof ViewOnFocusChangeListenerC112605Po) {
                        viewOnFocusChangeListenerC112605Po = (ViewOnFocusChangeListenerC112605Po) tag2;
                    }
                    viewOnFocusChangeListenerC112605Po = new ViewOnFocusChangeListenerC112605Po();
                    if (z6) {
                        view2.setOnFocusChangeListener(viewOnFocusChangeListenerC112605Po);
                        view2.setTag(R.id._name_removed__res_0x7f0b0523, viewOnFocusChangeListenerC112605Po);
                    } else {
                        componentHost = (ComponentHost) view2;
                        componentHost.A07 = viewOnFocusChangeListenerC112605Po;
                        z2 = componentHost.A0I;
                        componentHost.A0I = true;
                        componentHost.setOnFocusChangeListener(viewOnFocusChangeListenerC112605Po);
                    }
                    viewOnFocusChangeListenerC112605Po.A00 = c89744Gn3;
                }
                if (viewOnFocusChangeListenerC112605Po == null) {
                    viewOnFocusChangeListenerC112605Po = new ViewOnFocusChangeListenerC112605Po();
                    if (z6) {
                    }
                }
                viewOnFocusChangeListenerC112605Po.A00 = c89744Gn3;
            }
            C89744Gn c89744Gn4 = c2Hc.A0O;
            if (c89744Gn4 != null) {
                C24750yX.A0G(view2, 0);
                boolean z7 = view2 instanceof ComponentHost;
                if (z7) {
                    viewOnTouchListenerC86243zv = ((ComponentHost) view2).A09;
                } else {
                    Object tag3 = view2.getTag(R.id._name_removed__res_0x7f0b0527);
                    if (tag3 instanceof ViewOnTouchListenerC86243zv) {
                        viewOnTouchListenerC86243zv = (ViewOnTouchListenerC86243zv) tag3;
                    }
                    viewOnTouchListenerC86243zv = new ViewOnTouchListenerC86243zv();
                    if (z7) {
                        view2.setOnTouchListener(viewOnTouchListenerC86243zv);
                        view2.setTag(R.id._name_removed__res_0x7f0b0527, viewOnTouchListenerC86243zv);
                    } else {
                        componentHost = (ComponentHost) view2;
                        componentHost.A09 = viewOnTouchListenerC86243zv;
                        z2 = componentHost.A0I;
                        try {
                            componentHost.A0I = true;
                            componentHost.setOnTouchListener(viewOnTouchListenerC86243zv);
                        } finally {
                            componentHost.A0I = z2;
                        }
                    }
                    viewOnTouchListenerC86243zv.A00 = c89744Gn4;
                }
                if (viewOnTouchListenerC86243zv == null) {
                    viewOnTouchListenerC86243zv = new ViewOnTouchListenerC86243zv();
                    if (z7) {
                    }
                }
                viewOnTouchListenerC86243zv.A00 = c89744Gn4;
            }
            C89744Gn c89744Gn5 = c2Hc.A0M;
            if (c89744Gn5 != null && (view2 instanceof ComponentHost)) {
                ((ComponentHost) view2).A0A = c89744Gn5;
            }
            if ((abstractC89014Dc instanceof AbstractC63602uL) && (c42051so = ((AbstractC63602uL) abstractC89014Dc).A05) != null && ((view2 instanceof ComponentHost) || c42051so.A03())) {
                view2.setTag(R.id._name_removed__res_0x7f0b0526, c42051so);
            }
            int i4 = c2Hc.A0D;
            if (i4 != -1) {
                view2.setId(i4);
            }
            if ((c2Hc.A07 & Constants.LOAD_RESULT_PGO) != 0) {
                view2.setTag(c2Hc.A0U);
            }
            SparseArray sparseArrayA00 = c2Hc.A0I;
            if (sparseArrayA00 != null) {
                if (view2 instanceof ComponentHost) {
                    ComponentHost componentHost3 = (ComponentHost) view2;
                    SparseArray sparseArray = componentHost3.A02;
                    if (sparseArray != null) {
                        sparseArrayA00 = AbstractC65222xO.A00(sparseArray, sparseArrayA00);
                    }
                    componentHost3.A02 = sparseArrayA00;
                } else {
                    int size = sparseArrayA00.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        view2.setTag(sparseArrayA00.keyAt(i5), sparseArrayA00.valueAt(i5));
                    }
                }
            }
            float f = c2Hc.A05;
            if (f != 0.0f) {
                view2.setElevation(f);
            }
            int i6 = c2Hc.A06;
            C24750yX.A0G(view2, 0);
            view2.setOutlineAmbientShadowColor(i6);
            view2.setOutlineSpotShadowColor(c2Hc.A0B);
            ViewOutlineProvider viewOutlineProvider = c2Hc.A0J;
            if (viewOutlineProvider != null) {
                view2.setOutlineProvider(viewOutlineProvider);
            }
            C3CO c3co = c2Hc.A0P;
            if (Build.VERSION.SDK_INT >= 31 && c3co != null) {
                view2.setRenderEffect(c3co.A00());
            }
            boolean z8 = c2Hc.A0a;
            if (z8) {
                view2.setClipToOutline(z8);
            }
            if ((c2Hc.A07 & 64) != 0 && (view2 instanceof ViewGroup)) {
                ((ViewGroup) view2).setClipChildren(c2Hc.A0Z);
            }
            CharSequence charSequence = c2Hc.A0S;
            if (charSequence != null && charSequence.length() != 0) {
                view2.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = c2Hc.A0R;
            if (charSequence2 != null && charSequence2.length() != 0) {
                C0AH.A0F(view2, charSequence2);
            }
            Integer num = c2Hc.A0T;
            if (num != null) {
                view2.setAccessibilityLiveRegion(num.intValue());
            }
            if ((c2Hc.A07 & 256) != 0) {
                view2.setFocusable(c2Hc.A0e);
            }
            if ((c2Hc.A07 & 512) != 0) {
                view2.setClickable(c2Hc.A0c);
            }
            if ((c2Hc.A07 & 1024) != 0) {
                view2.setEnabled(c2Hc.A0d);
            }
            if ((c2Hc.A07 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                view2.setSelected(c2Hc.A0h);
            }
            if ((c2Hc.A07 & 131072) != 0) {
                view2.setKeyboardNavigationCluster(c2Hc.A0g);
            }
            view2.setTooltipText(c2Hc.A0W);
            if ((c2Hc.A07 & 2) != 0) {
                float f2 = c2Hc.A04;
                view2.setScaleX(f2);
                view2.setScaleY(f2);
            }
            if ((c2Hc.A07 & 4) != 0) {
                view2.setAlpha(c2Hc.A00);
            }
            if ((c2Hc.A07 & 8) != 0) {
                view2.setRotation(c2Hc.A01);
            }
            if ((c2Hc.A07 & 16) != 0) {
                view2.setRotationX(c2Hc.A02);
            }
            if ((c2Hc.A07 & 32) != 0) {
                view2.setRotationY(c2Hc.A03);
            }
            String str = c2Hc.A0X;
            if (str != null) {
                view2.setTransitionName(str);
            }
            int i7 = c2Hc.A08;
            if (i7 != 0) {
                view2.setImportantForAccessibility(i7);
            }
            boolean z9 = c2Hc.A0f;
            int i8 = c2Hc.A09;
            if (i8 != -1) {
                view2.setLayerType(i8, c2Hc.A0F);
            }
            StateListAnimator stateListAnimatorClone = c2Hc.A0E;
            int i9 = c2Hc.A0C;
            if (stateListAnimatorClone != null) {
                if (z) {
                    if (stateListAnimatorClone != null) {
                        try {
                            stateListAnimatorClone = stateListAnimatorClone.clone();
                        } catch (CloneNotSupportedException unused) {
                        }
                    } else {
                        stateListAnimatorClone = null;
                    }
                }
                view2.setStateListAnimator(stateListAnimatorClone);
            } else if (i9 != 0) {
                stateListAnimatorClone = AnimatorInflater.loadStateListAnimator(view2.getContext(), i9);
                if (z) {
                }
                view2.setStateListAnimator(stateListAnimatorClone);
            }
            if (c2Hc.A0b) {
                Drawable drawable = c2Hc.A0G;
                if (drawable != null) {
                    view2.setBackground(drawable);
                }
                Drawable drawable2 = c2Hc.A0H;
                if (drawable2 != null) {
                    view2.setForeground(drawable2);
                }
                if (z9) {
                    view2.setPadding(0, 0, 0, 0);
                } else {
                    Drawable drawable3 = c2Hc.A0G;
                    if (drawable3 != null) {
                        view2.setBackground(drawable3);
                    }
                    Drawable drawable4 = c2Hc.A0H;
                    if (drawable4 != null) {
                        view2.setForeground(drawable4);
                    }
                    int i10 = c2Hc.A0A;
                    if (i10 == 0) {
                        i = 0;
                    } else if (i10 == 1) {
                        i = 1;
                    } else {
                        i = 2;
                        if (i10 != 2) {
                            i = 3;
                            if (i10 != 3) {
                                throw AbstractC10760Rg.A03("Unknown layout direction ", i10);
                            }
                        }
                    }
                    view2.setLayoutDirection(i);
                }
            } else if (!z9) {
            }
            if (z4) {
                ((ComponentHost) obj).A0I = false;
            }
        }
    }

    public final void A04(C2Hc c2Hc, Object obj, int i) {
        int i2;
        int i3;
        boolean z = c2Hc.A0f;
        if (obj instanceof View) {
            boolean z2 = obj instanceof ComponentHost;
            if (z2) {
                ((ComponentHost) obj).A0I = true;
            }
            if (c2Hc.A0Q != null) {
                View view = (View) obj;
                if ((i & 3072) == 0) {
                    i3 = 0;
                } else {
                    i3 = 8;
                    if ((i & 1024) == 1024) {
                        i3 = 4;
                    }
                }
                view.setVisibility(i3);
            }
            if (c2Hc.A0K != null) {
                View view2 = (View) obj;
                C24750yX.A0G(view2, 0);
                view2.setOnClickListener(null);
                view2.setClickable(false);
            }
            if (c2Hc.A0N != null) {
                A01((View) obj);
            }
            if (c2Hc.A0L != null) {
                A00((View) obj);
            }
            if (c2Hc.A0O != null) {
                A02((View) obj);
            }
            if (c2Hc.A0M != null) {
                View view3 = (View) obj;
                C24750yX.A0G(view3, 0);
                if (view3 instanceof ComponentHost) {
                    ((ComponentHost) view3).A0A = null;
                }
            }
            if ((c2Hc.A07 & 65536) != 0) {
                View view4 = (View) obj;
                C24750yX.A0G(view4, 0);
                view4.setId(-1);
            }
            if ((c2Hc.A07 & Constants.LOAD_RESULT_PGO) != 0) {
                View view5 = (View) obj;
                C24750yX.A0G(view5, 0);
                view5.setTag(null);
            }
            View view6 = (View) obj;
            SparseArray sparseArray = c2Hc.A0I;
            C24750yX.A0G(view6, 0);
            boolean z3 = view6 instanceof ComponentHost;
            if (z3) {
                ((ComponentHost) view6).A02 = null;
            } else if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    view6.setTag(sparseArray.keyAt(i4), null);
                }
            }
            if ((c2Hc.A0E != null || c2Hc.A0C != 0) && view6.getStateListAnimator() != null) {
                view6.getStateListAnimator().jumpToCurrentState();
                view6.setStateListAnimator(null);
            }
            if (c2Hc.A05 != 0.0f) {
                view6.setElevation(0.0f);
            }
            if (c2Hc.A06 != -16777216) {
                view6.setOutlineAmbientShadowColor(-16777216);
            }
            if (c2Hc.A0B != -16777216) {
                view6.setOutlineSpotShadowColor(-16777216);
            }
            if (c2Hc.A0J != null) {
                view6.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            }
            C3CO c3co = c2Hc.A0P;
            if (Build.VERSION.SDK_INT >= 31 && c3co != null) {
                view6.setRenderEffect(null);
            }
            if (c2Hc.A0a) {
                view6.setClipToOutline(false);
            }
            if (!c2Hc.A0Z && (view6 instanceof ViewGroup)) {
                ((ViewGroup) view6).setClipChildren(true);
            }
            CharSequence charSequence = c2Hc.A0S;
            if (charSequence != null && charSequence.length() != 0) {
                view6.setContentDescription(null);
            }
            CharSequence charSequence2 = c2Hc.A0R;
            if (charSequence2 != null && charSequence2.length() != 0) {
                C0AH.A0F(view6, null);
            }
            if (c2Hc.A0T != null) {
                view6.setAccessibilityLiveRegion(0);
            }
            String str = c2Hc.A0W;
            if (str != null && str.length() != 0) {
                view6.setTooltipText(null);
            }
            if ((c2Hc.A07 & 2) != 0) {
                if (view6.getScaleX() != 1.0f) {
                    view6.setScaleX(1.0f);
                }
                if (view6.getScaleY() != 1.0f) {
                    view6.setScaleY(1.0f);
                }
            }
            if ((c2Hc.A07 & 4) != 0 && view6.getAlpha() != 1.0f) {
                view6.setAlpha(1.0f);
            }
            if ((c2Hc.A07 & 8) != 0 && view6.getRotation() != 0.0f) {
                view6.setRotation(0.0f);
            }
            if ((c2Hc.A07 & 16) != 0 && view6.getRotationX() != 0.0f) {
                view6.setRotationX(0.0f);
            }
            if ((c2Hc.A07 & 32) != 0 && view6.getRotationY() != 0.0f) {
                view6.setRotationY(0.0f);
            }
            view6.setClickable((i & 1) == 1);
            view6.setLongClickable((i & 2) == 2);
            if ((c2Hc.A07 & 256) != 0) {
                if ((i & 4) == 4) {
                    i2 = 1;
                } else {
                    i2 = 16;
                    if ((i & 8) == 8) {
                        i2 = 0;
                    }
                }
                view6.setFocusable(i2);
            }
            view6.setEnabled((i & 32) == 32);
            view6.setSelected((i & 64) == 64);
            view6.setKeyboardNavigationCluster((i & 512) == 512);
            if (c2Hc.A08 != 0) {
                view6.setImportantForAccessibility(0);
            }
            if (z3 || view6.getTag(R.id._name_removed__res_0x7f0b0526) != null) {
                view6.setTag(R.id._name_removed__res_0x7f0b0526, null);
                if (!z3) {
                    C0AH.A0B(view6, null);
                }
            }
            if (c2Hc.A0b) {
                if (c2Hc.A0G != null) {
                    view6.setBackground(null);
                }
                if (c2Hc.A0H != null) {
                    view6.setForeground(null);
                }
            }
            if (!z) {
                if (c2Hc.A0G != null) {
                    view6.setBackground(null);
                }
                if (c2Hc.A0H != null) {
                    view6.setForeground(null);
                }
                view6.setLayoutDirection(2);
            }
            if ((i & 128) != 0) {
                view6.setLayerType((i & 256) == 256 ? 2 : 1, null);
            }
            if (z2) {
                ((ComponentHost) obj).A0I = false;
            }
            List list = c2Hc.A0Y;
            if (list == null || list.isEmpty()) {
                return;
            }
            C0AH.A0H(view6, C17700kr.A00);
        }
    }
}
