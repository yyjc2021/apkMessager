package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.OnCreateViewEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Anx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22578Anx implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final boolean A02;

    public C22578Anx(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null) {
            Preconditions.checkNotNull(boolValueOf);
            throw C0RU.createAndThrow();
        }
        this.A02 = boolValueOf.booleanValue();
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0t = AbstractC22361AkM.A0t(OnCreateViewEvent.class);
        this.A00 = hashSetA0t;
        return hashSetA0t;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ComposerFocusPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof OnCreateViewEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            boolean z = this.A02;
            C24750yX.A0G(c137236bs, 0);
            AbstractC167517se.A02(c137236bs, z ? ActivateText.A04 : ActivateText.A03);
            AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
