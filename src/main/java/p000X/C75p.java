package p000X;

import com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent;
import java.util.List;

/* renamed from: X.75p, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C75p implements NeedsPermissionsEvent {
    public Class A00;

    @Override // p000X.InterfaceC89144Dq
    public /* synthetic */ String A3X() {
        throw AnonymousClass001.A0P("STUB!\nIf you've reached this, something went wrong, but this method is not the problem.\nThe generatedid compiler plugin probably was not run on this class, or failed to find\nthe @GenerateId annotation on it.");
    }

    @Override // p000X.InterfaceC872644c
    public /* synthetic */ List B4S() {
        return null;
    }

    @Override // com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent
    public Class B5F() {
        return this.A00;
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
        return "PermissionsGrantedEvent";
    }
}
