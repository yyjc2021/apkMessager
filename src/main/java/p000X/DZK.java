package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ActivateSavedRepliesEvent;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.SavedRepliesAfterSoftInputClosedEvent;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.SavedRepliesCollapseDrawerEvent;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.SavedRepliesNeedsSoftInputEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZK implements InterfaceC164527mK {
    public HashSet A00 = null;
    public boolean A01;
    public final InterfaceC30135E9v A02;

    public DZK(C26959CmN c26959CmN) {
        this.A02 = c26959CmN.A00;
    }

    public static void A00(DZK dzk) {
        if (dzk.A01) {
            return;
        }
        dzk.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DrawerExpandStatusChangedEvent.class, SavedRepliesNeedsSoftInputEvent.class, ActivateEvent.class, ChangeSavedRepliesModeEvent.class, BackPressEvent.class, SavedRepliesAfterSoftInputClosedEvent.class, ActivateSavedRepliesEvent.class, SavedRepliesCollapseDrawerEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SavedRepliesPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        int i;
        ComposerEvent updateSoftInputMode;
        ComposerEvent composerEvent2;
        D3N d3n;
        if (!(composerEvent instanceof ActivateSavedRepliesEvent)) {
            if (composerEvent instanceof ActivateEvent) {
                A00(this);
                C72Y c72y = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                C24750yX.A0H(c137236bs, 0, c72y);
                if (!c72y.A03) {
                    return;
                }
                D3N d3n2 = new D3N();
                d3n2.A03 = false;
                interfaceC1518978u.Cvj(new C72Y(d3n2));
                updateSoftInputMode = SavedRepliesAfterSoftInputClosedEvent.A00;
            } else {
                if (composerEvent instanceof BackPressEvent) {
                    A00(this);
                    InterfaceC30135E9v interfaceC30135E9v = this.A02;
                    C72Y c72y2 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                    AbstractC93754aD.A1L(c137236bs, c72y2);
                    boolean z = c72y2.A03;
                    if (z && c72y2.A04) {
                        Integer numA00 = c72y2.A00();
                        Integer num = C0RG.A00;
                        if (numA00 != num) {
                            AbstractC167517se.A02(c137236bs, new ChangeSavedRepliesModeEvent(null, num));
                        }
                    }
                    if (z) {
                        if (!c72y2.A04 || interfaceC30135E9v == null || !interfaceC30135E9v.AGj()) {
                            D3N d3n3 = new D3N();
                            d3n3.A03 = false;
                            interfaceC1518978u.Cvj(new C72Y(d3n3));
                            AbstractC167517se.A02(c137236bs, SavedRepliesAfterSoftInputClosedEvent.A00);
                        }
                        AbstractC167517se.A00(c137236bs);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                    A00(this);
                    DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                    C72Y c72y3 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                    C24750yX.A0I(c137236bs, drawerExpandStatusChangedEvent);
                    C24750yX.A0G(c72y3, 3);
                    if (!c72y3.A03) {
                        return;
                    }
                    boolean z2 = c72y3.A04;
                    boolean z3 = drawerExpandStatusChangedEvent.isExpanded;
                    if (z2 == z3) {
                        return;
                    }
                    if (!z3) {
                        AbstractC167517se.A02(c137236bs, new ChangeSavedRepliesModeEvent(null, C0RG.A00));
                    }
                    d3n = new D3N(c72y3);
                    d3n.A04 = drawerExpandStatusChangedEvent.isExpanded;
                } else if (composerEvent instanceof ChangeSavedRepliesModeEvent) {
                    A00(this);
                    ChangeSavedRepliesModeEvent changeSavedRepliesModeEvent = (ChangeSavedRepliesModeEvent) composerEvent;
                    C72Y c72y4 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                    InterfaceC30135E9v interfaceC30135E9v2 = this.A02;
                    C24750yX.A0I(c137236bs, changeSavedRepliesModeEvent);
                    C24750yX.A0G(c72y4, 3);
                    if (!c72y4.A03) {
                        return;
                    }
                    Integer numA002 = c72y4.A00();
                    Integer num2 = changeSavedRepliesModeEvent.A01;
                    if (numA002 == num2) {
                        return;
                    }
                    D3N d3n4 = new D3N(c72y4);
                    d3n4.A01 = num2;
                    C2N6.A07(num2, "mode");
                    if (!d3n4.A02.contains("mode")) {
                        HashSet hashSet = new HashSet(d3n4.A02);
                        d3n4.A02 = hashSet;
                        hashSet.add("mode");
                    }
                    d3n4.A00 = changeSavedRepliesModeEvent.A00;
                    interfaceC1518978u.Cvj(new C72Y(d3n4));
                    if (num2 != C0RG.A00) {
                        if (interfaceC30135E9v2 != null) {
                            interfaceC30135E9v2.ASp();
                        }
                        composerEvent2 = SavedRepliesNeedsSoftInputEvent.A00;
                    } else {
                        AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                        composerEvent2 = SavedRepliesAfterSoftInputClosedEvent.A00;
                    }
                    updateSoftInputMode = composerEvent2;
                } else {
                    if (composerEvent instanceof SavedRepliesNeedsSoftInputEvent) {
                        A00(this);
                        C72Y c72y5 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                        C70B c70b = (C70B) interfaceC1518978u.AWb(C70B.class);
                        AbstractC93754aD.A1K(c137236bs, c72y5);
                        if (!c72y5.A03 || c70b == null) {
                            return;
                        }
                        interfaceC1518978u.Cvj(new C70B(c70b.A00, c70b.A01, true, c70b.A03));
                        i = 48;
                    } else {
                        if (!(composerEvent instanceof SavedRepliesAfterSoftInputClosedEvent)) {
                            if (composerEvent instanceof SavedRepliesCollapseDrawerEvent) {
                                A00(this);
                                C72Y c72y6 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                                InterfaceC30135E9v interfaceC30135E9v3 = this.A02;
                                C24750yX.A0G(c72y6, 1);
                                if (c72y6.A03 && c72y6.A04 && interfaceC30135E9v3 != null) {
                                    interfaceC30135E9v3.AGj();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        A00(this);
                        C72Y c72y7 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
                        C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                        C24750yX.A0H(c137236bs, 0, c72y7);
                        if (!c72y7.A03 || c70b2 == null) {
                            return;
                        }
                        interfaceC1518978u.Cvj(new C70B(c70b2.A00, c70b2.A01, false, c70b2.A03));
                        i = 16;
                    }
                    updateSoftInputMode = new UpdateSoftInputMode(i);
                }
            }
            AbstractC167517se.A02(c137236bs, updateSoftInputMode);
            return;
        }
        A00(this);
        C72Y c72y8 = (C72Y) InterfaceC1518978u.A00(interfaceC1518978u, C72Y.class);
        C24750yX.A0G(c72y8, 1);
        if (c72y8.A03) {
            return;
        }
        d3n = new D3N();
        d3n.A03 = true;
        interfaceC1518978u.Cvj(new C72Y(d3n));
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
