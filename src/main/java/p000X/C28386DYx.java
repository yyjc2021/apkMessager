package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.DYx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28386DYx implements InterfaceC164527mK {
    public InterfaceC30114E9a A00;
    public C146906tL A01;
    public EBO A02;
    public HashSet A03;
    public boolean A04;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{TextChangedEventInternal.class, DeactivateAllEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MontageViewerTextPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DeactivateAllEvent) {
            if (!this.A04) {
                C146906tL c146906tL = this.A01;
                C24750yX.A0G(c146906tL, 1);
                c146906tL.A00 = AbstractC93734aB.A10();
                this.A04 = true;
            }
            InterfaceC30114E9a interfaceC30114E9a = this.A00;
            EBO ebo = this.A02;
            C24750yX.A0I(interfaceC30114E9a, ebo);
            interfaceC30114E9a.DIy(EBO.A01(ebo));
            ebo.D5M("");
            return;
        }
        if (composerEvent instanceof TextChangedEventInternal) {
            if (!this.A04) {
                C146906tL c146906tL2 = this.A01;
                C24750yX.A0G(c146906tL2, 1);
                c146906tL2.A00 = AbstractC93734aB.A10();
                this.A04 = true;
            }
            InterfaceC30114E9a interfaceC30114E9a2 = this.A00;
            EBO ebo2 = this.A02;
            C146906tL c146906tL3 = this.A01;
            AbstractC93764aE.A13(interfaceC30114E9a2, ebo2, c146906tL3);
            int iAwA = ebo2.AwA();
            Number number = (Number) c146906tL3.A00;
            if (number == null || number.intValue() != iAwA) {
                c146906tL3.A00 = Integer.valueOf(iAwA);
            }
            interfaceC30114E9a2.DEq(EBO.A01(ebo2));
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A04) {
            return;
        }
        C146906tL c146906tL = this.A01;
        C24750yX.A0G(c146906tL, 1);
        c146906tL.A00 = AbstractC93734aB.A10();
        this.A04 = true;
    }
}
