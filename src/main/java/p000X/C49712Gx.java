package p000X;

import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: X.2Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C49712Gx implements C4JP {
    public boolean A02;
    public final C49R A03;
    public float A01 = Float.NaN;
    public float A00 = Float.NaN;

    public C49712Gx(C49R c49r) {
        this.A03 = c49r;
    }

    public void A00(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A01(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A02(float f) {
        this.A00 = f;
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A03(float f) {
        this.A01 = f;
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A04(int i) {
        float f = i;
        this.A00 = f;
        YogaNative.jni_YGNodeStyleSetHeightJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A05(int i) {
        float f = i;
        this.A01 = f;
        YogaNative.jni_YGNodeStyleSetWidthJNI(((YogaNodeJNIBase) this.A03).mNativePointer, f);
    }

    public void A06(C28u c28u) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(((YogaNodeJNIBase) this.A03).mNativePointer, c28u.mIntValue);
    }

    public void A07(AnonymousClass277 anonymousClass277, float f) {
        if (this instanceof C53712aL) {
            return;
        }
        if (!(this instanceof C53702aK)) {
            this.A02 = true;
            YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(((YogaNodeJNIBase) this.A03).mNativePointer, anonymousClass277.mIntValue, f);
            return;
        }
        C53702aK c53702aK = (C53702aK) this;
        C27O c27o = c53702aK.A00;
        if (c27o == null) {
            c27o = new C27O();
            c53702aK.A00 = c27o;
        }
        c27o.A02(anonymousClass277, f);
        boolean[] zArr = c53702aK.A02;
        if (zArr == null) {
            zArr = new boolean[AnonymousClass277.ALL.mIntValue + 1];
            c53702aK.A02 = zArr;
        }
        zArr[anonymousClass277.mIntValue] = true;
    }

    public void A08(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        YogaNative.jni_YGNodeStyleSetMarginJNI(((YogaNodeJNIBase) this.A03).mNativePointer, anonymousClass277.mIntValue, i);
    }

    public void A09(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        YogaNative.jni_YGNodeStyleSetPositionJNI(((YogaNodeJNIBase) this.A03).mNativePointer, anonymousClass277.mIntValue, i);
    }

    public void A0A(C2GD c2gd) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(((YogaNodeJNIBase) this.A03).mNativePointer, c2gd.mIntValue);
    }

    @Override // p000X.C4JP
    public void CgP(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        this.A02 = true;
        YogaNative.jni_YGNodeStyleSetPaddingJNI(((YogaNodeJNIBase) this.A03).mNativePointer, anonymousClass277.mIntValue, i);
    }
}
