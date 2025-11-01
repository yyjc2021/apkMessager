package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.6yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150156yt implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C130896Dt A02;
    public final InterfaceC36410HRk A03;

    /* JADX WARN: Multi-variable type inference failed */
    public C150156yt(C150146ys c150146ys) {
        InterfaceC36410HRk interfaceC36410HRk = c150146ys.A01;
        InterfaceC36410HRk interfaceC36410HRk2 = interfaceC36410HRk;
        if (interfaceC36410HRk != null) {
            this.A03 = interfaceC36410HRk;
            C130896Dt c130896Dt = c150146ys.A00;
            interfaceC36410HRk2 = c130896Dt;
            if (c130896Dt != 0) {
                this.A02 = c130896Dt;
                this.A00 = null;
                return;
            }
        }
        Preconditions.checkNotNull(interfaceC36410HRk2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C1513672j.class, PauseActivityEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "MailboxCallbackTrackerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (!(composerEvent instanceof C1513672j)) {
            if (composerEvent instanceof PauseActivityEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C24750yX.A0G(this.A02, 0);
                C130896Dt.A00.clear();
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        C1513672j c1513672j = (C1513672j) composerEvent;
        C130896Dt c130896Dt = this.A02;
        InterfaceC36410HRk interfaceC36410HRk = this.A03;
        C24750yX.A0G(c1513672j, 0);
        C24750yX.A0G(c130896Dt, 1);
        C24750yX.A0G(interfaceC36410HRk, 2);
        List list = c1513672j.A00;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Map map = C130896Dt.A00;
            Integer numValueOf = Integer.valueOf(iIntValue);
            interfaceC36410HRk.A8U(iIntValue, "mailbox_callback_count", String.valueOf((((Number) map.get(numValueOf)) != null ? r0.intValue() : 1) - 1));
            map.remove(numValueOf);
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
