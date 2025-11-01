package p000X;

import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateEvent;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cg6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26581Cg6 {
    @NeverInline
    public static final LaunchAiImagineCreateEvent A00(CKZ ckz, String str) {
        LaunchAiImagineCreateEvent launchAiImagineCreateEvent = new LaunchAiImagineCreateEvent();
        launchAiImagineCreateEvent.A00 = ckz;
        launchAiImagineCreateEvent.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return launchAiImagineCreateEvent;
    }
}
