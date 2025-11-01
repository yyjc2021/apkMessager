package p000X;

import com.facebook.messaging.filesharing.composer.FileShareCreation;
import com.facebook.messaging.msys.thread.composer.plugin.businesstools.event.ActivateBusinessToolsRowSelectorEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZA implements InterfaceC164527mK {
    public InterfaceC30110E8w A00;
    public ImmutableList A01;
    public HashSet A02;
    public boolean A03;

    public static final void A00(C70J c70j, C72X c72x, C72Z c72z, C72Y c72y, InterfaceC1518978u interfaceC1518978u, InterfaceC30110E8w interfaceC30110E8w) {
        AbstractC22363AkO.A1U(c72x, c72y, c72z, c70j);
        C24750yX.A0G(interfaceC30110E8w, 5);
        boolean z = (c72z.A01 && c72z.A00) || (c72y.A03 && c72y.A04) || (c70j.A06 && c70j.A07);
        if (!c72x.A02 || z) {
            return;
        }
        interfaceC1518978u.Cvj(new C72X(c72x.A01, interfaceC30110E8w.AjJ(interfaceC1518978u), false));
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ActivateBusinessToolsRowSelectorEvent.class, ActivateEvent.class, BackPressEvent.class, FileShareCreation.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "BusinessToolsRowSelectorPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C72X c72x;
        C72Y c72y;
        C72Z c72z;
        C70J c70j;
        InterfaceC30110E8w interfaceC30110E8w;
        if (composerEvent instanceof ActivateBusinessToolsRowSelectorEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            C72X c72x2 = (C72X) InterfaceC1518978u.A00(interfaceC1518978u, C72X.class);
            C72Y c72y2 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
            C72Z c72z2 = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
            C70J c70j2 = (C70J) InterfaceC1518978u.A00(interfaceC1518978u, C70J.class);
            InterfaceC30110E8w interfaceC30110E8w2 = this.A00;
            C24750yX.A0G(c137236bs, 0);
            AbstractC22363AkO.A1V(c72x2, c72y2, c72z2, c70j2, interfaceC30110E8w2);
            if (!c72x2.A02) {
                ImmutableList immutableList = c72x2.A01;
                if (!immutableList.isEmpty()) {
                    AnonymousClass700 anonymousClass700 = (AnonymousClass700) AbstractC93744aC.A0g(immutableList, interfaceC30110E8w2.AjJ(interfaceC1518978u));
                    C24750yX.A0G(anonymousClass700, 1);
                    AbstractC167517se.A02(c137236bs, anonymousClass700.A03);
                    return;
                }
            }
            A00(c70j2, c72x2, c72z2, c72y2, interfaceC1518978u, interfaceC30110E8w2);
            return;
        }
        if (composerEvent instanceof FileShareCreation) {
            if (this.A03) {
                return;
            }
            this.A03 = true;
            return;
        }
        if (composerEvent instanceof ActivateEvent) {
            if (!this.A03) {
                this.A03 = true;
            }
            c72x = (C72X) InterfaceC1518978u.A00(interfaceC1518978u, C72X.class);
            c72y = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
            c72z = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
            c70j = (C70J) InterfaceC1518978u.A00(interfaceC1518978u, C70J.class);
            interfaceC30110E8w = this.A00;
            ImmutableList immutableList2 = this.A01;
            C24750yX.A0G(composerEvent, 1);
            AbstractC22363AkO.A0u(3, c72x, c72y, c72z, c70j);
            AbstractC22360AkL.A1Q(interfaceC30110E8w, immutableList2);
            Class<?> cls = composerEvent.getClass();
            if (immutableList2.contains(cls)) {
                ImmutableList immutableList3 = c72x.A01;
                C24750yX.A0C(immutableList3);
                Iterator<E> it = immutableList3.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    } else if (C24750yX.areEqual(((AnonymousClass700) it.next()).A03.getClass(), cls)) {
                        break;
                    } else {
                        i++;
                    }
                }
                int i2 = c72x.A00;
                if (i == -1) {
                    i = i2;
                }
                interfaceC1518978u.Cvj(new C72X(immutableList3, i, true));
                return;
            }
        } else {
            if (!(composerEvent instanceof BackPressEvent)) {
                return;
            }
            if (!this.A03) {
                this.A03 = true;
            }
            c72x = (C72X) InterfaceC1518978u.A00(interfaceC1518978u, C72X.class);
            c72y = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
            c72z = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
            c70j = (C70J) InterfaceC1518978u.A00(interfaceC1518978u, C70J.class);
            interfaceC30110E8w = this.A00;
        }
        A00(c70j, c72x, c72z, c72y, interfaceC1518978u, interfaceC30110E8w);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A03) {
            return;
        }
        this.A03 = true;
    }
}
