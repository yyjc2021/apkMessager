package p000X;

import com.facebook.yoga.YogaNative;

/* renamed from: X.2Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49672Gs {
    public static final C4FT A00;

    static {
        C49682Gt c49682Gt = new C49682Gt(0);
        YogaNative.jni_YGConfigSetUseWebDefaultsJNI(c49682Gt.A00, true);
        YogaNative.jni_YGConfigSetErrataJNI(c49682Gt.A00, 2147483646);
        YogaNative.jni_YGConfigSetExperimentalFeatureEnabledJNI(c49682Gt.A00, 0, AnonymousClass050.isYogaFlexBasisFixEnabled);
        A00 = c49682Gt;
    }
}
