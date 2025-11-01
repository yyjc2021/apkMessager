package com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AGS;
import p000X.AbstractC066207a;
import p000X.AbstractC09700Me;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC49542Gf;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTS;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C125605vf;
import p000X.C176178Kg;
import p000X.C186548qD;
import p000X.C187308rY;
import p000X.C18N;
import p000X.C18P;
import p000X.C190238xc;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C209419xX;
import p000X.C21318AHa;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C36499HVs;
import p000X.C4Np;
import p000X.C56309S0b;
import p000X.C78343kV;
import p000X.C8KR;
import p000X.C8KS;
import p000X.C8r3;
import p000X.C8r4;
import p000X.C91194Nm;
import p000X.C91204No;
import p000X.C92Y;
import p000X.C92Z;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC22288Aj8;
import p000X.InterfaceC22322Ajj;
import p000X.InterfaceC90234Iy;
import p000X.S1N;
import p000X.ViewOnClickListenerC21093A7z;
import p000X.ViewOnLayoutChangeListenerC36489HVh;

/* loaded from: classes5.dex */
public final class MsgrCallControlsView extends ConstraintLayout implements InterfaceC22322Ajj {
    public C8KR A00;
    public Function1 A01;
    public boolean A02;
    public int[] A03;
    public final float A04;
    public final C36499HVs A05;
    public final C0K4 A06;
    public final C0K4 A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrCallControlsView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = AbstractC165627oS.A03(getContext()) * 1.0f;
        setLayoutTransition(new LayoutTransition());
        setClipChildren(false);
        this.A00 = C8KR.A04;
        this.A06 = AnonymousClass016.A01(C8KS.A00);
        this.A07 = C186548qD.A00(C0RG.A0C, this, 10);
        this.A05 = new C36499HVs(this, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final View A00(FbUserSession fbUserSession, AGS ags) {
        ImageButton checkedImageButton;
        C125605vf c125605vf;
        View.OnClickListener c8r4;
        Context context = getContext();
        C24750yX.A0C(context);
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(ags, 2);
        boolean z = ags instanceof C56309S0b;
        if (z) {
            C56309S0b c56309S0b = (C56309S0b) ags;
            checkedImageButton = new FbImageButton(context);
            checkedImageButton.setId(View.generateViewId());
            Drawable drawable = c56309S0b.A01;
            Drawable drawable2 = c56309S0b.A00;
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{-16842910}, drawable2);
            stateListDrawable.addState(new int[]{R.attr.state_enabled}, drawable);
            checkedImageButton.setImageDrawable(stateListDrawable);
            checkedImageButton.setBackground(null);
            ImageView.ScaleType scaleType = c56309S0b.A02;
            if (scaleType != null) {
                checkedImageButton.setScaleType(scaleType);
            }
            c125605vf = new C125605vf(0, 0);
            c125605vf.setMargins(0, 0, 0, 0);
        } else {
            if (!(ags instanceof S1N)) {
                throw C18N.A16();
            }
            S1N s1n = (S1N) ags;
            checkedImageButton = new CheckedImageButton(context);
            checkedImageButton.setId(View.generateViewId());
            checkedImageButton.setBackground(null);
            Drawable drawable3 = s1n.A02;
            Drawable drawable4 = s1n.A00;
            Drawable drawable5 = s1n.A01;
            StateListDrawable stateListDrawable2 = new StateListDrawable();
            stateListDrawable2.addState(new int[]{-16842910}, drawable4);
            if (drawable5 != null) {
                stateListDrawable2.addState(new int[]{R.attr.state_checked}, drawable5);
            }
            stateListDrawable2.addState(new int[]{R.attr.state_enabled}, drawable3);
            checkedImageButton.setImageDrawable(stateListDrawable2);
            ImageView.ScaleType scaleType2 = s1n.A03;
            if (scaleType2 != null) {
                checkedImageButton.setScaleType(scaleType2);
            }
            c125605vf = new C125605vf(0, 0);
        }
        checkedImageButton.setLayoutParams(c125605vf);
        checkedImageButton.setId(ags.A00());
        checkedImageButton.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36489HVh(ags, 5));
        boolean z2 = ags instanceof S1N;
        if (z2) {
            ((CheckedImageButton) checkedImageButton).A04 = ((S1N) ags).A05;
        }
        if (z) {
            c8r4 = new C8r4(this, 40);
        } else {
            if (!z2) {
                throw C18N.A16();
            }
            S1N s1n2 = (S1N) ags;
            if (!(checkedImageButton instanceof ViewGroup)) {
                if (s1n2.A05) {
                    checkedImageButton.setOnClickListener(new C8r4(this, 41));
                }
                ((CheckedImageButton) checkedImageButton).A00 = new C92Z(this);
                View.OnLongClickListener onLongClickListener = null;
                if (ags.Alr()) {
                    final C187308rY c187308rY = new C187308rY(this, 5);
                    onLongClickListener = new View.OnLongClickListener() { // from class: X.92a
                        @Override // android.view.View.OnLongClickListener
                        public final /* synthetic */ boolean onLongClick(View view) {
                            return AbstractC165627oS.A1Z(view, c187308rY);
                        }
                    };
                }
                checkedImageButton.setOnLongClickListener(onLongClickListener);
                return checkedImageButton;
            }
            c8r4 = new ViewOnClickListenerC21093A7z(3, ags, s1n2, this, checkedImageButton, fbUserSession);
        }
        checkedImageButton.setOnClickListener(c8r4);
        View.OnLongClickListener onLongClickListener2 = null;
        if (ags.Alr()) {
        }
        checkedImageButton.setOnLongClickListener(onLongClickListener2);
        return checkedImageButton;
    }

    public static final void A01(View view, MsgrCallControlsView msgrCallControlsView) {
        int iIndexOfChild = msgrCallControlsView.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            AGS ags = (AGS) ((BTS) msgrCallControlsView.A00.A02.get(iIndexOfChild)).A00;
            C24750yX.A0G(ags, 0);
            ((C176178Kg) msgrCallControlsView.A07.getValue()).A0d(ags);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(BTS bts, int i) throws Resources.NotFoundException {
        Integer numAlw;
        View childAt = getChildAt(i);
        if (childAt == null) {
            C24750yX.A0F(childAt);
            return;
        }
        int iIntValue = ((Number) bts.A01).intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                childAt.setEnabled(true);
                AGS ags = (AGS) bts.A00;
                if (ags instanceof S1N) {
                    CheckedImageButton checkedImageButton = (CheckedImageButton) childAt;
                    S1N s1n = (S1N) ags;
                    checkedImageButton.A00 = null;
                    checkedImageButton.setChecked(true);
                    checkedImageButton.A00 = new C21318AHa(this, s1n);
                    numAlw = s1n.A04;
                }
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                childAt.setEnabled(false);
                numAlw = ((AGS) bts.A00).Ak4();
            }
            if (numAlw == null) {
                String string = getResources().getString(numAlw.intValue());
                C24750yX.A0C(string);
                childAt.setContentDescription(string);
                return;
            }
            return;
        }
        childAt.setEnabled(true);
        if (childAt instanceof CheckedImageButton) {
            AGS ags2 = (AGS) bts.A00;
            if (ags2 instanceof S1N) {
                CheckedImageButton checkedImageButton2 = (CheckedImageButton) childAt;
                checkedImageButton2.A00 = null;
                checkedImageButton2.setChecked(false);
                checkedImageButton2.A00 = new C21318AHa(this, (S1N) ags2);
            }
        }
        numAlw = ((AGS) bts.A00).Alw();
        if (numAlw == null) {
        }
    }

    private final void A03(C8KR c8kr, int i) {
        if (c8kr.A03) {
            View childAt = getChildAt(i);
            childAt.setAlpha(0.0f);
            childAt.setTranslationY((getHeight() * 1.0f) + c8kr.A00);
            float f = this.A04;
            childAt.setTranslationX((f * (-1.0f)) + ((f / (getChildCount() / 2)) * i));
        }
    }

    public void A05(S1N s1n, boolean z) {
        C24750yX.A0G(s1n, 0);
        C176178Kg c176178Kg = (C176178Kg) this.A07.getValue();
        C0K4 c0k4 = c176178Kg.A0a;
        if (AbstractC165617oR.A1a(s1n, AbstractC165607oQ.A0j(c0k4).A0A) || AbstractC165617oR.A1a(s1n, AbstractC165607oQ.A0j(c0k4).A0D)) {
            C176178Kg.A00(c176178Kg);
            return;
        }
        if (s1n.equals(AbstractC165607oQ.A0j(c0k4).B1S())) {
            int i = z ? 2132028978 : 2132034892;
            if (C8r3.A0S(c176178Kg)) {
                ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg)).A8i(AbstractC165607oQ.A0j(c0k4).B1S(), i);
                return;
            }
            return;
        }
        if (s1n.equals(AbstractC165607oQ.A0j(c0k4).BNf())) {
            return;
        }
        if (!AbstractC165617oR.A1a(s1n, AbstractC165607oQ.A0j(c0k4).A0F)) {
            if (!AbstractC165617oR.A1a(s1n, AbstractC165607oQ.A0j(c0k4).A0G)) {
                throw C18P.A0d(s1n, "Button check not handled: ", AnonymousClass001.A0k());
            }
            ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg)).BPb();
            AbstractC165627oS.A0v(c176178Kg.A07).A0Z();
            AbstractC165627oS.A0m(c176178Kg.A0L).BfP("SWITCH_CAMERA");
            return;
        }
        ((C209419xX) C273418w.A0D(c176178Kg.A0I)).A02(z, C0RG.A0C);
        ((C190238xc) C273418w.A0D(c176178Kg.A0J)).A03(z);
        C0M4 c0m4 = c176178Kg.A0L.A00;
        ((InterfaceC22288Aj8) c0m4.get()).Bgi(z);
        ((InterfaceC22288Aj8) c0m4.get()).BfP("TOGGLE_RAISE_HAND");
        int i2 = z ? 2132023447 : 2132023446;
        if (C8r3.A0S(c176178Kg)) {
            ((InterfaceC22322Ajj) C8r3.A0N(c176178Kg)).A8i(AbstractC165607oQ.A0j(c0k4).B1S(), i2);
        }
        C176178Kg.A01(c176178Kg);
    }

    @Override // p000X.InterfaceC22322Ajj
    public final void A8i(S1N s1n, int i) {
        C24750yX.A0G(s1n, 0);
        int i2 = -1;
        int i3 = 0;
        for (Object obj : this.A00.A02) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (C24750yX.areEqual(((BTS) obj).A00, s1n)) {
                i2 = i3;
            }
            i3 = i4;
        }
        View childAt = getChildAt(i2);
        if (childAt != null) {
            AbstractC49542Gf.A07(childAt, getResources().getString(i));
        }
    }

    @Override // p000X.InterfaceC22322Ajj
    public void BPb() {
        AbstractC272018e.A05(68186);
        if (C18N.A1X(C1CO.A0B(AbstractC165637oT.A0G(getContext()), 0), 2342155299845837523L)) {
            try {
                performHapticFeedback(3);
            } catch (IllegalArgumentException e) {
                C78343kV.A03.A02("MsgrCallControls", "Unable to perform haptic feedback", e, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x02f1, code lost:
    
        p000X.C24750yX.A0O("buttonViewIdArray");
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02f8, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        float height;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        float childCount;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        View childAt;
        C92Y c92y = (C92Y) interfaceC21880Abz;
        C24750yX.A0G(c92y, 0);
        getLayoutParams().height = c92y.A01;
        C8KR c8kr = c92y.A02;
        C24750yX.A0G(c8kr, 0);
        Iterator it = this.A00.A02.iterator();
        List list = c8kr.A02;
        Iterator it2 = list.iterator();
        int[] iArr = this.A03;
        if (iArr == null || iArr.length != list.size()) {
            this.A03 = new int[list.size()];
        }
        Context context = getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        int i = 0;
        while (it.hasNext() && it2.hasNext() && i < getChildCount() && (childAt = getChildAt(i)) != null) {
            BTS bts = (BTS) it.next();
            BTS bts2 = (BTS) it2.next();
            Object obj = bts.A00;
            AGS ags = (AGS) bts2.A00;
            if (!C24750yX.areEqual(obj, ags)) {
                View viewA00 = A00(fbUserSessionA06, ags);
                int[] iArr2 = this.A03;
                if (iArr2 == null) {
                    break;
                }
                iArr2[i] = viewA00.getId();
                removeViewAt(i);
                addView(viewA00, i);
                A02(bts2, i);
                A03(c8kr, i);
                i++;
            } else {
                int[] iArr3 = this.A03;
                if (iArr3 == null) {
                    break;
                }
                iArr3[i] = childAt.getId();
                if (bts.A01 != bts2.A01) {
                    A02(bts2, i);
                }
                i++;
            }
        }
        while (it.hasNext()) {
            it.next();
            removeViewAt(i);
        }
        while (true) {
            if (it2.hasNext()) {
                BTS bts3 = (BTS) it2.next();
                View viewA002 = A00(fbUserSessionA06, (AGS) bts3.A00);
                int[] iArr4 = this.A03;
                if (iArr4 == null) {
                    break;
                }
                iArr4[i] = viewA002.getId();
                addView(viewA002, i);
                A02(bts3, i);
                if (c8kr.A03) {
                    A03(c8kr, i);
                }
                i++;
            } else {
                int[] iArr5 = this.A03;
                if (iArr5 != null) {
                    if (iArr5.length != 0) {
                        C0K4 c0k4 = this.A06;
                        ((C4Np) c0k4.getValue()).A0A(this);
                        int[] iArr6 = this.A03;
                        if (iArr6 != null) {
                            for (int i2 : iArr6) {
                                HashMap map = ((C4Np) c0k4.getValue()).A00;
                                Integer numValueOf = Integer.valueOf(i2);
                                if (!map.containsKey(numValueOf)) {
                                    map.put(numValueOf, new C91204No());
                                }
                                C91204No c91204No = (C91204No) map.get(numValueOf);
                                if (c91204No != null) {
                                    C91194Nm c91194Nm = c91204No.A03;
                                    c91194Nm.A0r = 0;
                                    c91194Nm.A0q = -1;
                                    c91194Nm.A09 = -1;
                                    c91194Nm.A0B = -1;
                                    c91194Nm.A0A = -1;
                                }
                                HashMap map2 = ((C4Np) c0k4.getValue()).A00;
                                if (!map2.containsKey(numValueOf)) {
                                    map2.put(numValueOf, new C91204No());
                                }
                                C91204No c91204No2 = (C91204No) map2.get(numValueOf);
                                if (c91204No2 != null) {
                                    C91194Nm c91194Nm2 = c91204No2.A03;
                                    c91194Nm2.A0D = 0;
                                    c91194Nm2.A0E = -1;
                                    c91194Nm2.A09 = -1;
                                    c91194Nm2.A0B = -1;
                                    c91194Nm2.A0A = -1;
                                }
                            }
                            C4Np c4Np = (C4Np) c0k4.getValue();
                            int[] iArr7 = this.A03;
                            if (iArr7 != null) {
                                int length = iArr7.length;
                                if (length < 2) {
                                    throw AnonymousClass001.A0L("must have 2 or more widgets in a chain");
                                }
                                C4Np.A04(c4Np, iArr7[0]).A03.A0Y = 0;
                                int i3 = iArr7[0];
                                HashMap map3 = c4Np.A00;
                                Integer numValueOf2 = Integer.valueOf(i3);
                                if (!map3.containsKey(numValueOf2)) {
                                    map3.put(numValueOf2, new C91204No());
                                }
                                C91204No c91204No3 = (C91204No) map3.get(numValueOf2);
                                if (c91204No3 != null) {
                                    C91194Nm c91194Nm3 = c91204No3.A03;
                                    c91194Nm3.A0a = 0;
                                    c91194Nm3.A0b = -1;
                                    c91194Nm3.A0Z = -1;
                                }
                                int i4 = 1;
                                do {
                                    int i5 = iArr7[i4];
                                    int i6 = i4 - 1;
                                    int i7 = iArr7[i6];
                                    Integer numValueOf3 = Integer.valueOf(i5);
                                    if (!map3.containsKey(numValueOf3)) {
                                        map3.put(numValueOf3, new C91204No());
                                    }
                                    C91204No c91204No4 = (C91204No) map3.get(numValueOf3);
                                    if (c91204No4 != null) {
                                        C91194Nm c91194Nm4 = c91204No4.A03;
                                        c91194Nm4.A0b = i7;
                                        c91194Nm4.A0a = -1;
                                        c91194Nm4.A0Z = -1;
                                    }
                                    int i8 = iArr7[i6];
                                    int i9 = iArr7[i4];
                                    Integer numValueOf4 = Integer.valueOf(i8);
                                    if (!map3.containsKey(numValueOf4)) {
                                        map3.put(numValueOf4, new C91204No());
                                    }
                                    C91204No c91204No5 = (C91204No) map3.get(numValueOf4);
                                    if (c91204No5 != null) {
                                        C91194Nm c91194Nm5 = c91204No5.A03;
                                        c91194Nm5.A0k = i9;
                                        c91194Nm5.A0l = -1;
                                        c91194Nm5.A0j = -1;
                                    }
                                    i4++;
                                } while (i4 < length);
                                Integer numValueOf5 = Integer.valueOf(iArr7[length - 1]);
                                if (!map3.containsKey(numValueOf5)) {
                                    map3.put(numValueOf5, new C91204No());
                                }
                                C91204No c91204No6 = (C91204No) map3.get(numValueOf5);
                                if (c91204No6 != null) {
                                    C91194Nm c91194Nm6 = c91204No6.A03;
                                    c91194Nm6.A0l = 0;
                                    c91194Nm6.A0k = -1;
                                    c91194Nm6.A0j = -1;
                                }
                                ((C4Np) c0k4.getValue()).A08(this);
                            }
                        }
                    }
                    boolean z = this.A00.A03;
                    boolean z2 = c8kr.A03;
                    if (z != z2) {
                        float f = 1.0f;
                        if (z2) {
                            height = getHeight() * 1.0f;
                            f = 0.0f;
                        } else {
                            height = 0.0f;
                        }
                        Iterator it3 = AbstractC066207a.A09(0, getChildCount()).iterator();
                        while (it3.hasNext()) {
                            int iA00 = ((AbstractC09700Me) it3).A00();
                            View childAt2 = getChildAt(iA00);
                            if (childAt2 != null && (viewPropertyAnimatorAnimate = childAt2.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(height)) != null) {
                                if (z2) {
                                    float f2 = this.A04;
                                    childCount = (f2 * (-1.0f)) + ((f2 / (getChildCount() / 2)) * iA00);
                                } else {
                                    childCount = 0.0f;
                                }
                                ViewPropertyAnimator viewPropertyAnimatorTranslationX = viewPropertyAnimatorTranslationY.translationX(childCount);
                                if (viewPropertyAnimatorTranslationX != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationX.alpha(f)) != null) {
                                    viewPropertyAnimatorAlpha.setInterpolator(new DecelerateInterpolator());
                                }
                            }
                        }
                    }
                    this.A00 = c8kr;
                    if (!c92y.A03) {
                        if (getTranslationY() != 0.0f) {
                            animate().cancel();
                            animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator());
                            return;
                        }
                        return;
                    }
                    if (this.A02) {
                        return;
                    }
                    animate().cancel();
                    float height2 = (getHeight() * 1.0f) + c8kr.A00;
                    if (getTranslationY() != height2) {
                        animate().translationY(height2).setInterpolator(new DecelerateInterpolator()).setListener(this.A05);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(1032448302);
        super.onAttachedToWindow();
        ((C8r3) this.A07.getValue()).A0Z(this);
        C0DX.A0C(-119783135, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1256338012);
        super.onDetachedFromWindow();
        C8r3.A0R(this.A07);
        C0DX.A0C(1620424819, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrCallControlsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        this.A04 = AbstractC165627oS.A03(getContext()) * 1.0f;
        setLayoutTransition(new LayoutTransition());
        setClipChildren(false);
        this.A00 = C8KR.A04;
        this.A06 = AnonymousClass016.A01(C8KS.A00);
        this.A07 = C186548qD.A00(C0RG.A0C, this, 10);
        this.A05 = new C36499HVs(this, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrCallControlsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(attributeSet, 2);
        this.A04 = getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009) * 1.0f;
        setLayoutTransition(new LayoutTransition());
        setClipChildren(false);
        this.A00 = C8KR.A04;
        this.A06 = AnonymousClass016.A01(C8KS.A00);
        this.A07 = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 10));
        this.A05 = new C36499HVs(this, 5);
    }
}
