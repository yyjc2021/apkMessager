package p000X;

import com.facebook.messaging.contactstab.plugins.loader.lifeevents.ContactsTabLifeEventsLoader;

/* renamed from: X.GtP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35500GtP implements InterfaceC36321HNw {
    public final /* synthetic */ ContactsTabLifeEventsLoader A00;

    public C35500GtP(ContactsTabLifeEventsLoader contactsTabLifeEventsLoader) {
        this.A00 = contactsTabLifeEventsLoader;
    }

    @Override // p000X.InterfaceC36321HNw
    public void CHM(C31766EsG c31766EsG) {
        ContactsTabLifeEventsLoader contactsTabLifeEventsLoader = this.A00;
        C33746Fuv c33746Fuv = contactsTabLifeEventsLoader.A03;
        C30217EDn c30217EDn = contactsTabLifeEventsLoader.A04;
        if (c30217EDn != null) {
            EE0 ee0 = c30217EDn.A03;
            EDV edv = c33746Fuv.A00.A04;
            edv.A02(c31766EsG);
            edv.A09 = ee0;
            EDV.A00(edv, "lifeEventsLoaderState");
        }
    }
}
