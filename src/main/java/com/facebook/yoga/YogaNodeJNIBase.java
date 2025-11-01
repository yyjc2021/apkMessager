package com.facebook.yoga;

import android.util.Pair;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass277;
import p000X.C0RG;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C27L;
import p000X.C2H0;
import p000X.C2H3;
import p000X.C2HX;
import p000X.C3KZ;
import p000X.C49632Go;
import p000X.C49642Gp;
import p000X.C49652Gq;
import p000X.C49R;
import p000X.C4FT;
import p000X.InterfaceC90834Lu;

/* loaded from: classes3.dex */
public abstract class YogaNodeJNIBase extends C49R implements Cloneable {
    public float[] arr;
    public C3KZ mBaselineFunction;
    public List mChildren;
    public C4FT mConfig;
    public Object mData;
    public boolean mHasNewLayout;
    public int mLayoutDirection;
    public InterfaceC90834Lu mMeasureFunction;
    public long mNativePointer;
    public YogaNodeJNIBase mOwner;

    public YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.mHasNewLayout = true;
        if (j == 0) {
            throw AnonymousClass001.A0P(C18M.A00(728));
        }
        this.mNativePointer = j;
    }

    public static final int A00(Integer num, float f) {
        int iA00;
        int i;
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            iA00 = C27L.A00(f);
            i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            if (iIntValue == 0) {
                return View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            if (iIntValue != 2) {
                throw AbstractC10760Rg.A04("Unexpected YogaMeasureMode: ", "EXACTLY");
            }
            iA00 = C27L.A00(f);
            i = Integer.MIN_VALUE;
        }
        return View.MeasureSpec.makeMeasureSpec(iA00, i);
    }

    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List list = this.mChildren;
        if (list == null) {
            throw AnonymousClass001.A0P("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.mChildren.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.mOwner = this;
        return yogaNodeJNIBase.mNativePointer;
    }

    public static C49652Gq valueFromLong(long j) {
        Integer num;
        float fIntBitsToFloat = Float.intBitsToFloat((int) j);
        int i = (int) (j >> 32);
        switch (i) {
            case 0:
                num = C0RG.A00;
                break;
            case 1:
                num = C0RG.A01;
                break;
            case 2:
                num = C0RG.A0C;
                break;
            case 3:
                num = C0RG.A0N;
                break;
            case 4:
                num = C0RG.A0Y;
                break;
            case 5:
                num = C0RG.A0j;
                break;
            case 6:
                num = C0RG.A0u;
                break;
            default:
                throw AbstractC10760Rg.A03("Unknown enum value: ", i);
        }
        C24750yX.A0C(num);
        return new C49652Gq(num, fIntBitsToFloat);
    }

    public final float baseline(float f, float f2) {
        return f2;
    }

    public YogaNodeJNIBase cloneWithChildren() {
        try {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) super.clone();
            List list = yogaNodeJNIBase.mChildren;
            if (list != null) {
                yogaNodeJNIBase.mChildren = new ArrayList(list);
            }
            long jJni_YGNodeCloneJNI = YogaNative.jni_YGNodeCloneJNI(this.mNativePointer);
            yogaNodeJNIBase.mOwner = null;
            yogaNodeJNIBase.mNativePointer = jJni_YGNodeCloneJNI;
            int i = 0;
            while (true) {
                List list2 = yogaNodeJNIBase.mChildren;
                if (i >= (list2 == null ? 0 : list2.size())) {
                    return yogaNodeJNIBase;
                }
                List list3 = yogaNodeJNIBase.mChildren;
                if (list3 == null) {
                    throw AnonymousClass001.A0P(C18M.A00(888));
                }
                YogaNodeJNIBase yogaNodeJNIBaseCloneWithChildren = ((YogaNodeJNIBase) list3.get(i)).cloneWithChildren();
                yogaNodeJNIBase.mChildren.remove(i);
                yogaNodeJNIBase.mChildren.add(i, yogaNodeJNIBaseCloneWithChildren);
                yogaNodeJNIBaseCloneWithChildren.mOwner = yogaNodeJNIBase;
                YogaNative.jni_YGNodeSwapChildJNI(yogaNodeJNIBase.mNativePointer, yogaNodeJNIBaseCloneWithChildren.mNativePointer, i);
                i++;
            }
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000X.C49R
    public /* bridge */ /* synthetic */ C49R cloneWithoutChildren() {
        try {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) super.clone();
            long jJni_YGNodeCloneJNI = YogaNative.jni_YGNodeCloneJNI(this.mNativePointer);
            yogaNodeJNIBase.mOwner = null;
            yogaNodeJNIBase.mNativePointer = jJni_YGNodeCloneJNI;
            yogaNodeJNIBase.mChildren = null;
            YogaNative.jni_YGNodeRemoveAllChildrenJNI(jJni_YGNodeCloneJNI);
            return yogaNodeJNIBase;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // p000X.C49R
    public float getLayoutBorder(AnonymousClass277 anonymousClass277) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        int i = (int) fArr[0];
        if ((i & 4) != 4) {
            return 0.0f;
        }
        int i2 = (14 - ((i & 1) == 1 ? 0 : 4)) - ((i & 2) != 2 ? 4 : 0);
        switch (anonymousClass277) {
            case LEFT:
                break;
            case TOP:
                i2++;
                break;
            case RIGHT:
                i2 += 2;
                break;
            default:
                i2 += 3;
                break;
        }
        return fArr[i2];
    }

    @Override // p000X.C49R
    public C2H0 getLayoutDirection() {
        float[] fArr = this.arr;
        int i = fArr != null ? (int) fArr[5] : this.mLayoutDirection;
        if (i == 0) {
            return C2H0.INHERIT;
        }
        if (i == 1) {
            return C2H0.LTR;
        }
        if (i == 2) {
            return C2H0.RTL;
        }
        throw AbstractC10760Rg.A03("Unknown enum value: ", i);
    }

    @Override // p000X.C49R
    public float getLayoutPadding(AnonymousClass277 anonymousClass277) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        int i = (int) fArr[0];
        if ((i & 2) != 2) {
            return 0.0f;
        }
        int i2 = 10 - ((i & 1) != 1 ? 4 : 0);
        switch (anonymousClass277) {
            case LEFT:
                break;
            case TOP:
                i2++;
                break;
            case RIGHT:
                i2 += 2;
                break;
            default:
                i2 += 3;
                break;
        }
        return fArr[i2];
    }

    public final long measure(float f, int i, float f2, int i2) {
        Integer num;
        Integer num2;
        if (this.mMeasureFunction == null) {
            throw AnonymousClass001.A0T("Measure function isn't defined!");
        }
        if (i == 0) {
            num = C0RG.A00;
        } else if (i == 1) {
            num = C0RG.A01;
        } else {
            if (i != 2) {
                throw AbstractC10760Rg.A03("Unknown enum value: ", i);
            }
            num = C0RG.A0C;
        }
        if (i2 == 0) {
            num2 = C0RG.A00;
        } else if (i2 == 1) {
            num2 = C0RG.A01;
        } else {
            if (i2 != 2) {
                throw AbstractC10760Rg.A03("Unknown enum value: ", i2);
            }
            num2 = C0RG.A0C;
        }
        C24750yX.A0G(num, 2);
        C24750yX.A0G(num2, 4);
        C49642Gp c49642Gp = C49642Gp.A00;
        Object obj = this.mData;
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.util.Pair<*, *>");
        Object obj2 = ((Pair) obj).first;
        C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.rendercore.LayoutContext<com.facebook.litho.LithoLayoutContext>");
        Object obj3 = this.mData;
        C24750yX.A0K(obj3, "null cannot be cast to non-null type android.util.Pair<*, *>");
        Object obj4 = ((Pair) obj3).second;
        C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.litho.LithoLayoutResult");
        C2HX c2hxA08 = c49642Gp.A08((C2H3) obj4, (C49632Go) obj2, A00(num, f), A00(num2, f2));
        int i3 = c2hxA08.A01;
        float f3 = c2hxA08.A00;
        return Float.floatToRawIntBits(f3) | (Float.floatToRawIntBits(i3) << 32);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }
}
