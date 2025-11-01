package p000X;

import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class EXl extends C36821iQ {

    /* renamed from: $t */
    public final int f1713$t;
    public final Object A00;

    public EXl(Object obj, int i) {
        this.f1713$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        switch (this.f1713$t) {
            case 0:
                EVg.A01((EVg) this.A00);
                return;
            case 1:
                ((C30222EDt) this.A00).A0F.CCL();
                return;
            case 2:
                if (((ContactsTabActiveNowLoader) this.A00).A06.A00.A00 == null) {
                    C24750yX.A0O("callback");
                    throw C0RU.createAndThrow();
                }
                return;
            case 3:
            case 5:
            default:
                return;
            case 4:
                EVq eVq = (EVq) this.A00;
                GBs gBs = eVq.A0A;
                AnonymousClass066.A00(eVq.A05);
                gBs.A01((short) 3);
                return;
            case 6:
                GLL gll = ((C30606EVx) this.A00).A05;
                if (gll != null) {
                    gll.A03();
                    return;
                }
                return;
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        switch (this.f1713$t) {
            case 0:
                C36061h6 c36061h6 = (C36061h6) obj2;
                if (c36061h6 != C36061h6.A0F) {
                    C4GG it = c36061h6.A07.iterator();
                    while (it.hasNext()) {
                        User userA0Z = C18N.A0Z(it);
                        ((EVg) this.A00).A0B.put(userA0Z.A17, userA0Z);
                    }
                }
                EVg.A01((EVg) this.A00);
                break;
            case 4:
                EVq eVq = (EVq) this.A00;
                GBs gBs = eVq.A0A;
                AnonymousClass066.A00(eVq.A05);
                gBs.A01((short) 2);
                break;
            case 6:
                C33847Fwp c33847Fwp = (C33847Fwp) obj2;
                C24750yX.A0G(c33847Fwp, 1);
                ((C30606EVx) this.A00).A00 = c33847Fwp.A00.size();
                break;
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        switch (this.f1713$t) {
            case 1:
                C30222EDt c30222EDt = (C30222EDt) this.A00;
                EDU edu = c30222EDt.A00;
                if (edu.AXO() != EnumC32435FKc.A02) {
                    EDV edv = new EDV(edu);
                    edv.A02 = EnumC32435FKc.A03;
                    EDU.A01(c30222EDt, edv, "activeNowLoaderState");
                    break;
                }
                break;
            case 2:
                ContactsTabActiveNowLoader contactsTabActiveNowLoader = (ContactsTabActiveNowLoader) this.A00;
                if (contactsTabActiveNowLoader.A05 != EnumC32435FKc.A02) {
                    contactsTabActiveNowLoader.A05 = EnumC32435FKc.A03;
                    EDS eds = EDS.A03;
                    C24750yX.A0D(eds);
                    ContactsTabActiveNowLoader.A00(contactsTabActiveNowLoader, eds);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        switch (this.f1713$t) {
            case 1:
                EK0 ek0 = (EK0) obj2;
                C24750yX.A0G(ek0, 1);
                C30222EDt c30222EDt = (C30222EDt) this.A00;
                EDV edv = new EDV(c30222EDt.A00);
                edv.A06 = ek0.A00;
                EDV.A00(edv, "currentlyAndRecentlyActiveEntities");
                edv.A02 = EnumC32435FKc.A02;
                EDU.A01(c30222EDt, edv, "activeNowLoaderState");
                break;
            case 2:
                EK0 ek02 = (EK0) obj2;
                C24750yX.A0G(ek02, 1);
                ContactsTabActiveNowLoader contactsTabActiveNowLoader = (ContactsTabActiveNowLoader) this.A00;
                contactsTabActiveNowLoader.A05 = EnumC32435FKc.A02;
                ContactsTabActiveNowLoader.A00(contactsTabActiveNowLoader, ek02.A00);
                break;
            case 3:
                C32842Fd9 c32842Fd9 = (C32842Fd9) obj2;
                C24750yX.A0G(c32842Fd9, 1);
                ((GRi) this.A00).A0N = c32842Fd9.A00();
                break;
            case 5:
                ((EVq) this.A00).A0E = ((C32842Fd9) obj2).A00();
                break;
            case 7:
                ImmutableList immutableList = (ImmutableList) obj2;
                MontageViewerSwipeableMediaPickerContainerView montageViewerSwipeableMediaPickerContainerView = (MontageViewerSwipeableMediaPickerContainerView) this.A00;
                C37520HsF c37520HsF = montageViewerSwipeableMediaPickerContainerView.A03;
                if (immutableList != null && !immutableList.isEmpty() && c37520HsF != null) {
                    montageViewerSwipeableMediaPickerContainerView.A05 = immutableList;
                    c37520HsF.A0K(immutableList);
                    InterfaceC44577Kyx interfaceC44577Kyx = montageViewerSwipeableMediaPickerContainerView.A04;
                    if (interfaceC44577Kyx != null) {
                        interfaceC44577Kyx.CDu();
                        break;
                    }
                }
                break;
            case 8:
                C32842Fd9 c32842Fd92 = (C32842Fd9) obj2;
                ImmutableList immutableList2 = c32842Fd92.A00;
                if (immutableList2 != null) {
                    ((F2m) this.A00).A0H = !immutableList2.isEmpty() ? (ThreadSummary) C18N.A0p(immutableList2) : null;
                }
                F2m f2m = (F2m) this.A00;
                ThreadKey threadKeyA00 = c32842Fd92.A00();
                f2m.A0G = threadKeyA00;
                if (f2m.A0f && threadKeyA00 != null) {
                    f2m.A1c(threadKeyA00, true);
                    break;
                }
                break;
            case 9:
                C32842Fd9 c32842Fd93 = (C32842Fd9) obj2;
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                ImmutableSet immutableSet = ((C32739Faa) obj).A01;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C4GG it = c30607EVz.A0S.iterator();
                while (it.hasNext()) {
                    hashSetA0x.add(C18N.A0Z(it).A0n);
                }
                hashSetA0x.add(C30607EVz.A02(c30607EVz).A0n);
                if (Objects.equal(immutableSet, hashSetA0x)) {
                    ImmutableList immutableList3 = c32842Fd93.A00;
                    boolean z = false;
                    if (!immutableList3.isEmpty()) {
                        ThreadSummary threadSummary = (ThreadSummary) immutableList3.get(0);
                        if (threadSummary.A0i.A11() && threadSummary.A2V) {
                            z = true;
                        }
                    }
                    c30607EVz.A0b = z;
                    ImmutableList immutableList4 = c32842Fd93.A00;
                    if (immutableList4 != null) {
                        c30607EVz.A0J = !immutableList4.isEmpty() ? (ThreadSummary) C18N.A0p(immutableList4) : null;
                    }
                    C30607EVz.A08(c32842Fd93.A00(), c30607EVz);
                    break;
                }
                break;
        }
    }
}
