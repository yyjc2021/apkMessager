package p000X;

import com.facebook.xapp.messaging.composer.gif.event.GifLoggingEvent;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VK */
/* loaded from: classes4.dex */
public abstract class C7VK {
    @NeverInline
    public static final GifLoggingEvent A00(COP cop, COS cos, ImmutableMap immutableMap, String str, String str2, int i) {
        AbstractC93764aE.A0k(2, immutableMap, cos, str);
        GifLoggingEvent gifLoggingEvent = new GifLoggingEvent();
        gifLoggingEvent.A01 = cop;
        gifLoggingEvent.A03 = immutableMap;
        gifLoggingEvent.A02 = cos;
        gifLoggingEvent.A04 = str;
        gifLoggingEvent.A05 = str2;
        gifLoggingEvent.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gifLoggingEvent;
    }
}
