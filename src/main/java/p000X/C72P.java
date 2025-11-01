package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.zero.event.ZeroAwareComposerEvent;

/* renamed from: X.72P, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C72P {
    public static final C72O A00(C72O c72o, String str, int i) {
        ZeroAwareComposerEvent zeroAwareComposerEvent = new ZeroAwareComposerEvent(c72o.A04, str, i);
        ComposerEvent composerEvent = c72o.A03;
        ZeroAwareComposerEvent zeroAwareComposerEvent2 = composerEvent != null ? new ZeroAwareComposerEvent(composerEvent, str, i) : null;
        C4F8 c4f8 = c72o.A06;
        int i2 = c72o.A00;
        boolean z = c72o.A07;
        int i3 = c72o.A01;
        InterfaceC22040Aec interfaceC22040Aec = c72o.A02;
        ComposerEvent composerEvent2 = c72o.A05;
        C24750yX.A0G(c4f8, 0);
        return new C72O(interfaceC22040Aec, zeroAwareComposerEvent, zeroAwareComposerEvent2, composerEvent2, c4f8, i2, i3, z);
    }
}
