package p000X;

import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7U8, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U8 {
    @NeverInline
    public static final int A00(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource) {
        if (composerInitParamsSpec$ComposerLaunchSource != null) {
            int iOrdinal = composerInitParamsSpec$ComposerLaunchSource.ordinal();
            if (iOrdinal == 0) {
                return 5;
            }
            if (iOrdinal == 2) {
                return 1;
            }
            if (iOrdinal == 1) {
                return 3;
            }
        }
        return 999;
    }
}
