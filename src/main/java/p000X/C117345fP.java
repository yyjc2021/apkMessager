package p000X;

import com.facebook.soloader.NativeLibrary;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;

/* renamed from: X.5fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117345fP extends NativeLibrary {
    @NeverInline
    public C117345fP() {
        Runnable[] runnableArr = {new Runnable() { // from class: X.5fQ
            public static final String __redex_internal_original_name = "FFMpegLib$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C20050pB.loadLibrary("fb_ffmpeg_jni_2_8_20");
            }
        }};
        C08060Dl c08060Dl = new C08060Dl(1);
        Collections.addAll(c08060Dl, runnableArr);
        super(c08060Dl);
    }
}
