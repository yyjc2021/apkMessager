package p000X;

import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;

/* renamed from: X.2Gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49702Gw extends YogaNodeJNIBase {
    public C49702Gw(C4FT c4ft) {
        super(YogaNative.jni_YGNodeNewWithConfigJNI(((C49682Gt) c4ft).A00));
        this.mConfig = c4ft;
    }

    public void finalize() {
        int iA03 = C0DX.A03(-1925225205);
        try {
            long j = this.mNativePointer;
            if (j != 0) {
                this.mNativePointer = 0L;
                YogaNative.jni_YGNodeFinalizeJNI(j);
            }
            C0DX.A09(1539719056, iA03);
        } catch (Throwable th) {
            C0DX.A09(330946702, iA03);
            throw th;
        }
    }

    public C49702Gw() {
    }
}
