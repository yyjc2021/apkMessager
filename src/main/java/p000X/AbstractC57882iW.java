package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.2iW */
/* loaded from: classes2.dex */
public abstract class AbstractC57882iW extends AnonymousClass486 implements InterfaceC76573fZ {
    public static final String __redex_internal_original_name = "KeyframesNetworkDrawableBase";
    public InterfaceC76573fZ A00;
    public final C55I A01;
    public final List A02;

    public AbstractC57882iW(C55H c55h) {
        super(c55h);
        this.A02 = new ArrayList();
        this.A01 = new C55I();
    }

    public static InterfaceC76573fZ A00(AbstractC57882iW abstractC57882iW) {
        InterfaceC76573fZ interfaceC76573fZ = abstractC57882iW.A00;
        return interfaceC76573fZ == null ? abstractC57882iW.A01 : interfaceC76573fZ;
    }

    private void A01() {
        InterfaceC76573fZ interfaceC76573fZ = this.A00;
        int i = 0;
        boolean z = false;
        if (interfaceC76573fZ == null) {
            z = true;
            C55H c55h = (C55H) super.A00;
            C55P c55pA00 = c55h.A00();
            interfaceC76573fZ = null;
            if (c55pA00 != null) {
                try {
                    C6QO c6qo = new C6QO(c55pA00);
                    c6qo.A03 = false;
                    c6qo.A04 = false;
                    c6qo.A02 = false;
                    c6qo.A00 = 1;
                    ((C56266RzI) c6qo).A04.A04.A08 = true;
                    C55J c55j = ((C55G) c55h.A02).A04;
                    if (c55j != null) {
                        c6qo.A01 = c55j;
                    }
                    interfaceC76573fZ = c6qo;
                } catch (C79373mT e) {
                    AbstractC19000nL.A04(C55F.__redex_internal_original_name, "Failed to create FbKeyframesDrawable", e);
                }
            }
            this.A00 = interfaceC76573fZ;
            if (interfaceC76573fZ == null) {
                return;
            }
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            ((Drawable) interfaceC76573fZ).setBounds(bounds);
        }
        ((Drawable) interfaceC76573fZ).setCallback(this);
        if (z) {
            C55I c55i = this.A01;
            Set set = c55i.A08;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    interfaceC76573fZ.A6E((Animator.AnimatorListener) it.next());
                }
            }
            Set set2 = c55i.A09;
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    interfaceC76573fZ.A7s((ValueAnimator.AnimatorUpdateListener) it2.next());
                }
            }
            float f = c55i.A03;
            if (f != Float.MIN_VALUE) {
                interfaceC76573fZ.DLu(f, c55i.A00);
            }
            float f2 = c55i.A02;
            if (f2 != 0.0f) {
                interfaceC76573fZ.Cue(f2);
            }
            float f3 = c55i.A01;
            if (f3 != Float.MIN_VALUE) {
                interfaceC76573fZ.A8I(f3);
            }
            String str = c55i.A07;
            if (str != null) {
                try {
                    interfaceC76573fZ.AVJ(str);
                } catch (C79373mT unused) {
                }
            }
            TimeInterpolator timeInterpolator = c55i.A06;
            if (timeInterpolator != null) {
                interfaceC76573fZ.D0E(timeInterpolator);
            }
            boolean z2 = c55i.A0A;
            if (z2) {
                interfaceC76573fZ.A8E(z2);
            }
            if (c55i.A0B) {
                interfaceC76573fZ.AOU();
            }
            int i2 = c55i.A05;
            if (i2 != Integer.MIN_VALUE) {
                interfaceC76573fZ.CqB(i2);
            }
        }
        while (true) {
            List list = this.A02;
            if (i >= list.size()) {
                break;
            }
            InterfaceC878547h interfaceC878547h = (InterfaceC878547h) list.get(i);
            if (interfaceC878547h != null) {
                interfaceC878547h.Bp1(this);
            }
            i++;
        }
        if (z) {
            int i3 = this.A01.A04;
            if (i3 == 1) {
                interfaceC76573fZ.stop();
            } else if (i3 == 2) {
                interfaceC76573fZ.pause();
            } else if (i3 == 3) {
                interfaceC76573fZ.ChI();
            }
        }
    }

    @Override // p000X.AnonymousClass486
    public final void A06(Canvas canvas, Paint paint, Rect rect) {
        Object obj = this.A00;
        if (obj != null) {
            try {
                ((Drawable) obj).draw(canvas);
            } catch (Exception unused) {
            }
        }
    }

    @Override // p000X.AnonymousClass486
    public final void A08(boolean z) {
        C55P c55pA00 = ((C55H) super.A00).A00();
        if (c55pA00 != null) {
            int i = 0;
            while (true) {
                List list = this.A02;
                if (i >= list.size()) {
                    break;
                }
                InterfaceC878547h interfaceC878547h = (InterfaceC878547h) list.get(i);
                if (interfaceC878547h != null) {
                    interfaceC878547h.CFZ(c55pA00);
                }
                i++;
            }
            if (z) {
                return;
            }
            A01();
        }
    }

    @Override // p000X.AnonymousClass486
    public final boolean A0A() {
        if (this.A00 == null && super.A00.A02.A08 != null) {
            A01();
        }
        return this.A00 != null;
    }

    public final void A0B(InterfaceC878547h interfaceC878547h) {
        if (this.A00 == null) {
            this.A02.add(interfaceC878547h);
            A09();
        } else {
            if (((C55H) super.A00).A00() != null) {
                interfaceC878547h.CFZ(((C55H) super.A00).A00());
            }
            interfaceC878547h.Bp1(this);
        }
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ A6E(Animator.AnimatorListener animatorListener) {
        return A00(this).A6E(animatorListener);
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ A7s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        return A00(this).A7s(animatorUpdateListener);
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ A8E(boolean z) {
        return A00(this).A8E(z);
    }

    @Override // p000X.InterfaceC76573fZ
    public final void A8I(float f) {
        A00(this).A8I(f);
    }

    @Override // p000X.InterfaceC76573fZ
    public final void AOU() {
        A00(this).AOU();
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ AVJ(String str) {
        return A00(this).AVJ(str);
    }

    @Override // p000X.InterfaceC76573fZ
    public final float B7m() {
        return A00(this).B7m();
    }

    @Override // p000X.InterfaceC76573fZ
    public final int B9t() {
        return A00(this).B9t();
    }

    @Override // p000X.InterfaceC76573fZ
    public final boolean BXc() {
        return A00(this).BXc();
    }

    @Override // p000X.InterfaceC76573fZ
    public final void ChI() {
        A00(this).ChI();
    }

    @Override // p000X.InterfaceC76573fZ
    public final void CoG() {
        A00(this).CoG();
    }

    @Override // p000X.InterfaceC76573fZ
    public final void Coq(Animator.AnimatorListener animatorListener) {
        A00(this).Coq(animatorListener);
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ CqB(int i) {
        return A00(this).CqB(i);
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ CqC() {
        InterfaceC76573fZ interfaceC76573fZ = this.A00;
        if (interfaceC76573fZ == null) {
            interfaceC76573fZ = this.A01;
        }
        return interfaceC76573fZ.CqC();
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ Cue(float f) {
        return A00(this).Cue(f);
    }

    @Override // p000X.InterfaceC76573fZ
    public final InterfaceC76573fZ D0E(TimeInterpolator timeInterpolator) {
        return A00(this).D0E(timeInterpolator);
    }

    @Override // p000X.InterfaceC76573fZ
    @Deprecated
    public final InterfaceC76573fZ DLu(float f, float f2) {
        return A00(this).DLu(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable.ConstantState getConstantState() {
        return super.A00;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C55H c55h = (C55H) super.A00;
        C55P c55pA00 = c55h.A00();
        return c55pA00 == null ? ((C55G) c55h.A02).A00 : (int) c55pA00.A05[c55pA00.A00].A03.A00;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C55H c55h = (C55H) super.A00;
        C55P c55pA00 = c55h.A00();
        return c55pA00 == null ? ((C55G) c55h.A02).A01 : (int) c55pA00.A05[c55pA00.A00].A03.A01;
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC43441vY.A1g);
        String string = typedArrayObtainAttributes.getString(4);
        String string2 = typedArrayObtainAttributes.getString(3);
        String string3 = typedArrayObtainAttributes.getString(0);
        float f = typedArrayObtainAttributes.getFloat(2, 0.0f);
        float f2 = typedArrayObtainAttributes.getFloat(1, 0.0f);
        typedArrayObtainAttributes.recycle();
        CallerContext callerContextA06 = CallerContext.A06(getClass());
        if (string2 == null || string3 == null) {
            return;
        }
        C55G c55g = (C55G) super.A00.A02;
        synchronized (c55g) {
            c55g.A01 = (int) (f + 0.5f);
            c55g.A00 = (int) (f2 + 0.5f);
            ((C49E) c55g).A02 = string;
            ((C49E) c55g).A01 = callerContextA06;
            AbstractC272018e.A0F(c55g.A08);
            try {
                C55J c55j = new C55J(null, null, string2, string3, string, false);
                AbstractC272018e.A0D();
                c55g.A04 = c55j;
                c55g.A03 = c55j.A06(c55g.A07);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC76573fZ
    public final boolean isPlaying() {
        return A00(this).isPlaying();
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Object obj = this.A00;
        if (obj != null) {
            ((Drawable) obj).setBounds(rect);
        }
    }

    @Override // p000X.InterfaceC76573fZ
    public final void pause() {
        InterfaceC76573fZ interfaceC76573fZ = this.A00;
        if (interfaceC76573fZ == null) {
            interfaceC76573fZ = this.A01;
        }
        interfaceC76573fZ.pause();
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // p000X.AnonymousClass486, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Object obj = this.A00;
        if (obj != null) {
            ((Drawable) obj).setVisible(z, z2);
        }
        return visible;
    }

    @Override // p000X.InterfaceC76573fZ
    public final void stop() {
        A00(this).stop();
    }
}
