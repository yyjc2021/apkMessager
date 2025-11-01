package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28378DYp implements InterfaceC164527mK {
    public CR8 A00;
    public HashSet A01;
    public boolean A02;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(UpdateSoftInputMode.class);
        this.A01 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OrcaSoftInputPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof UpdateSoftInputMode) {
            if (!this.A02) {
                this.A02 = true;
            }
            UpdateSoftInputMode updateSoftInputMode = (UpdateSoftInputMode) composerEvent;
            CR8 cr8 = this.A00;
            C24750yX.A0I(updateSoftInputMode, cr8);
            cr8.A00.D4n(updateSoftInputMode.A00);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A02 = true;
    }
}
