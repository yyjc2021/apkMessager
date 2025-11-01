package p000X;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.logging.ComposerButtonLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.standalone.event.ActivateStandaloneMediaPickerEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.717, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass717 implements InterfaceC162977jh {
    public final C0K4 A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public AnonymousClass717(boolean z, boolean z2, boolean z3) {
        this.A02 = z;
        this.A01 = z2;
        this.A03 = z3;
        this.A00 = AnonymousClass016.A00(C0RG.A0C, AnonymousClass718.A00);
    }

    public static final C72O A00(InterfaceC165457nz interfaceC165457nz, C4F8 c4f8) {
        Class clsA0z = AbstractC93734aB.A0z(interfaceC165457nz, 1);
        ActivateStandaloneMediaPickerEvent activateStandaloneMediaPickerEvent = new ActivateStandaloneMediaPickerEvent();
        activateStandaloneMediaPickerEvent.A00 = clsA0z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C72O(new InterfaceC22040Aec() { // from class: X.7dQ
            @Override // p000X.InterfaceC22040Aec
            public void C9K(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.A0A(C0QJ.A0H);
            }
        }, activateStandaloneMediaPickerEvent, null, new ComposerButtonLoggingEvent(C72L.A04), c4f8, 2132023000, 2, false);
    }

    @Override // p000X.InterfaceC162977jh
    public List CjW(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        C72O c72oAfT;
        C72O c72oA00 = null;
        if (!this.A03 && (c72oAfT = ((C72E) this.A00.getValue()).A00.A00.AfT()) != null) {
            c72oA00 = C72P.A00(c72oAfT, "upload_video_interstitial", 2132035710);
        }
        boolean z = this.A01;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5e;
        return AbstractC061004r.A0C(new C72O[]{c72oA00, z ? A00((InterfaceC165457nz) interfaceC1518978u.AW9(DYf.class), new C2ZU(enumC34131dQ)) : C72R.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70F.class), new C2ZU(enumC34131dQ), ((C70F) interfaceC1518978u.AW9(C70F.class)).A06), C72P.A00(C72T.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70K.class), new C2ZU(EnumC34131dQ.A55), ((C70K) interfaceC1518978u.AW9(C70K.class)).A05, this.A02), "upload_audio_interstitial", 2132035709)});
    }

    public AnonymousClass717() {
        this(false, false, false);
    }
}
