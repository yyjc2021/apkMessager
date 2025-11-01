package p000X;

import com.facebook.xapp.messaging.composer.logger.event.ComposerLoggingEvent;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.CgE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26589CgE {
    @NeverInline
    public static final ComposerLoggingEvent A00(InterfaceC30057E6u interfaceC30057E6u, DYb dYb, ImmutableMap immutableMap) {
        C24750yX.A0G(dYb, 1);
        ComposerLoggingEvent composerLoggingEvent = new ComposerLoggingEvent();
        composerLoggingEvent.A00 = interfaceC30057E6u;
        composerLoggingEvent.A01 = dYb;
        composerLoggingEvent.A02 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return composerLoggingEvent;
    }
}
