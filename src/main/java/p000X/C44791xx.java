package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1xx */
/* loaded from: classes2.dex */
public final class C44791xx {
    public final C273418w A00;
    public final C44811xz A01;
    public final AnonymousClass033 A02;
    public final FbUserSession A03;

    public C44791xx(FbUserSession fbUserSession, C4A8 c4a8, C4M3 c4m3) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        C273418w c273418wA00 = C273318u.A00(115473);
        this.A00 = c273418wA00;
        this.A02 = new AnonymousClass033(10);
        c273418wA00.A00.get();
        this.A01 = new C44811xz(c4a8, c4m3);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.1xx) */
    public static final synchronized InboxTrackableItem A00(C44791xx c44791xx, InterfaceC877646s interfaceC877646s) {
        InboxTrackableItem inboxTrackableItem;
        synchronized (c44791xx) {
            Object objA06 = c44791xx.A02.A06(((AbstractC877946x) interfaceC877646s).AxD().A04);
            if (objA06 == null) {
                throw C18O.A0S("Item of type ", interfaceC877646s.BO4(), " is not in the impression logging cache (must call notifyItemsCreated)");
            }
            inboxTrackableItem = (InboxTrackableItem) objA06;
        }
        return inboxTrackableItem;
    }

    public final void A01(FbUserSession fbUserSession, InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC877646s, 1);
        this.A01.A02(fbUserSession, A00(this, interfaceC877646s));
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC877646s, 1);
        this.A01.A03(fbUserSession, A00(this, interfaceC877646s));
    }

    public final synchronized void A03(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        InboxTrackableItem inboxTrackableItemAxD = interfaceC877646s.AxD();
        this.A02.A0D(inboxTrackableItemAxD.A04, inboxTrackableItemAxD);
    }

    public final synchronized void A04(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            InterfaceC877646s interfaceC877646s = (InterfaceC877646s) it.next();
            C24750yX.A0F(interfaceC877646s);
            A03(interfaceC877646s);
        }
    }

    public final synchronized void A05(boolean z) {
        this.A01.A04(z);
    }

    public final synchronized void A06(boolean z) {
        this.A01.A05(z);
    }
}
