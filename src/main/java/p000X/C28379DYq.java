package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28379DYq implements InterfaceC164527mK {
    public InterfaceC30145EAf A00;
    public HashSet A01;
    public boolean A02;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(UpdateSoftInput.class);
        this.A01 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "HighlightsTabSoftInputPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof UpdateSoftInput) {
            if (!this.A02) {
                this.A02 = true;
            }
            InterfaceC30145EAf interfaceC30145EAf = this.A00;
            UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
            Preconditions.checkNotNull(interfaceC1518978u.AW9(C70B.class));
            AbstractC93754aD.A1K(interfaceC30145EAf, updateSoftInput);
            if (updateSoftInput.A01) {
                return;
            }
            interfaceC30145EAf.CV6();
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
