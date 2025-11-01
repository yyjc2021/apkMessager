package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146956tQ implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;

    public C146956tQ(C146946tP c146946tP) {
        Integer numValueOf = Integer.valueOf(c146946tP.A00);
        if (numValueOf == null) {
            Preconditions.checkNotNull(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.A02 = numValueOf.intValue();
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C1513672j.class, C1513872m.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "LocalSendSpeedCriticalPathPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof C1513872m) {
            if (!this.A01) {
                this.A01 = true;
            }
            ((C29321Iv) C272118f.A01(67031)).A04(this.A02);
            return;
        }
        if (composerEvent instanceof C1513672j) {
            if (!this.A01) {
                this.A01 = true;
            }
            ((C29321Iv) C272118f.A01(67031)).A05(this.A02, (short) 2);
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
