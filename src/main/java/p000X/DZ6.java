package p000X;

import com.facebook.messaging.nativepagereply.orders.mtv.event.ActivateOrdersEvent;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZ6 implements InterfaceC164527mK {
    public HashSet A00 = null;
    public boolean A01;
    public final InterfaceC30135E9v A02;

    public DZ6(C26958CmM c26958CmM) {
        this.A02 = c26958CmM.A00;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{DrawerExpandStatusChangedEvent.class, ActivateEvent.class, BackPressEvent.class, ActivateOrdersEvent.class});
        this.A00 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "OrdersPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        boolean z;
        boolean z2;
        C27153Cpk c27153Cpk;
        boolean zA1W;
        if (composerEvent instanceof ActivateOrdersEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            C72Z c72z = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
            zA1W = true;
            C24750yX.A0G(c72z, 1);
            if (c72z.A00) {
                return;
            }
        } else {
            if (!(composerEvent instanceof ActivateEvent)) {
                if (composerEvent instanceof BackPressEvent) {
                    if (!this.A01) {
                        this.A01 = true;
                    }
                    InterfaceC30135E9v interfaceC30135E9v = this.A02;
                    C72Z c72z2 = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
                    AbstractC93754aD.A1L(c137236bs, c72z2);
                    boolean z3 = c72z2.A00;
                    if (!z3 || !c72z2.A01 || interfaceC30135E9v == null || !interfaceC30135E9v.AGj()) {
                        if (!z3) {
                            return;
                        } else {
                            interfaceC1518978u.Cvj(new C72Z());
                        }
                    }
                    AbstractC167517se.A00(c137236bs);
                    return;
                }
                if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                    if (!this.A01) {
                        this.A01 = true;
                    }
                    DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                    C72Z c72z3 = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
                    AbstractC93754aD.A1K(drawerExpandStatusChangedEvent, c72z3);
                    boolean z4 = c72z3.A00;
                    if (!z4 || (z = c72z3.A01) == (z2 = drawerExpandStatusChangedEvent.isExpanded)) {
                        return;
                    }
                    c27153Cpk = new C27153Cpk();
                    c27153Cpk.A00 = z4;
                    c27153Cpk.A01 = z;
                    c27153Cpk.A01 = z2;
                    C72Z c72z4 = new C72Z();
                    c72z4.A00 = c27153Cpk.A00;
                    c72z4.A01 = c27153Cpk.A01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC1518978u.Cvj(c72z4);
                }
                return;
            }
            if (!this.A01) {
                this.A01 = true;
            }
            C72Z c72z5 = (C72Z) InterfaceC1518978u.A00(interfaceC1518978u, C72Z.class);
            zA1W = AbstractC93744aC.A1W(c72z5);
            if (!c72z5.A00) {
                return;
            }
        }
        c27153Cpk = new C27153Cpk();
        c27153Cpk.A00 = zA1W;
        C72Z c72z42 = new C72Z();
        c72z42.A00 = c27153Cpk.A00;
        c72z42.A01 = c27153Cpk.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC1518978u.Cvj(c72z42);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
