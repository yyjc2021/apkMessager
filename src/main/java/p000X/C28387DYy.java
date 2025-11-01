package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchInThreadAiBotEditEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28387DYy implements InterfaceC164527mK {
    public C0X0 A00;
    public InterfaceC30097E8j A01;
    public String A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(LaunchInThreadAiBotEditEvent.class);
        this.A03 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotInThreadEditingPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof LaunchInThreadAiBotEditEvent) {
            if (!this.A04) {
                this.A04 = true;
            }
            LaunchInThreadAiBotEditEvent launchInThreadAiBotEditEvent = (LaunchInThreadAiBotEditEvent) composerEvent;
            C0X0 c0x0 = this.A00;
            InterfaceC30097E8j interfaceC30097E8j = this.A01;
            String str = this.A02;
            C24750yX.A0I(launchInThreadAiBotEditEvent, c0x0);
            if (interfaceC30097E8j != null) {
                interfaceC30097E8j.BdB(c0x0, str, launchInThreadAiBotEditEvent.A00);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        this.A04 = true;
    }
}
