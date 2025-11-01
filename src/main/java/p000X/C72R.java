package p000X;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.xapp.messaging.composer.event.logging.ComposerButtonLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;

/* renamed from: X.72R, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C72R {
    public static final C72O A00(InterfaceC165457nz interfaceC165457nz, C4F8 c4f8, final boolean z) {
        C24750yX.A0G(interfaceC165457nz, 1);
        return new C72O(new InterfaceC22040Aec() { // from class: X.72S
            @Override // p000X.InterfaceC22040Aec
            public void C9K(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.A0A(z ? C0QJ.A09 : C0QJ.A0H);
            }
        }, new ActivateGalleryEvent(interfaceC165457nz.getClass()), null, new ComposerButtonLoggingEvent(C72L.A04), c4f8, 2132023000, 2, z);
    }
}
