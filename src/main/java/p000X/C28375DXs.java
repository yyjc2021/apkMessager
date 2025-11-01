package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DXs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28375DXs implements ComposerEvent {
    public String A00 = null;
    public String A01 = null;

    public C28375DXs() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC89144Dq
    public /* synthetic */ String A3X() {
        throw AnonymousClass001.A0P(AbstractC93724aA.A00(274));
    }

    @Override // p000X.InterfaceC872644c
    public /* synthetic */ List B4S() {
        return null;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "AiVoiceStartSessionEvent";
    }
}
