package com.facebook.messaging.contactstab.plugins.loader.activenow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass266;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30227EDy;
import p000X.C30228EDz;
import p000X.C33746Fuv;
import p000X.C46M;
import p000X.C48Q;
import p000X.EDS;
import p000X.EDU;
import p000X.EDV;
import p000X.EXl;
import p000X.EnumC32435FKc;
import p000X.GL5;
import p000X.InterfaceC36283HMj;

/* loaded from: classes7.dex */
public final class ContactsTabActiveNowLoader {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public EnumC32435FKc A05;
    public C33746Fuv A06;
    public C30228EDz A07;
    public C30227EDy A08;

    public static final void A00(ContactsTabActiveNowLoader contactsTabActiveNowLoader, EDS eds) {
        EnumC32435FKc enumC32435FKc;
        C33746Fuv c33746Fuv;
        if (AbstractC22360AkL.A1W(contactsTabActiveNowLoader.A03.A00)) {
            c33746Fuv = contactsTabActiveNowLoader.A06;
            enumC32435FKc = contactsTabActiveNowLoader.A05;
            if (enumC32435FKc == null) {
                return;
            }
        } else {
            enumC32435FKc = EnumC32435FKc.A04;
            contactsTabActiveNowLoader.A05 = enumC32435FKc;
            c33746Fuv = contactsTabActiveNowLoader.A06;
            eds = EDS.A03;
        }
        GL5 gl5 = c33746Fuv.A00;
        EDV edv = gl5.A04;
        edv.A06 = eds;
        EDV.A00(edv, "currentlyAndRecentlyActiveEntities");
        edv.A02 = enumC32435FKc;
        EDV.A00(edv, "activeNowLoaderState");
        InterfaceC36283HMj interfaceC36283HMj = gl5.A00;
        if (interfaceC36283HMj == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC36283HMj.CQY(new EDU(gl5.A04));
    }

    public final void A01() {
        ((C48Q) C273418w.A0D(this.A02)).A01 = new EXl(this, 2);
    }

    public final void A02() {
        FbUserSession fbUserSession = this.A01;
        ((C46M) C273418w.A0D(this.A03)).A64(this);
        ((C46M) C273418w.A0D(this.A03)).A7L(this.A07);
        ((C48Q) C273418w.A0D(this.A02)).DCN(C18N.A0g());
        ((AnonymousClass266) C273418w.A0D(this.A04)).A01(fbUserSession, this.A08);
    }

    public final void A03() {
        ((C46M) C273418w.A0D(this.A03)).CpP(this.A07);
        ((C46M) C273418w.A0D(this.A03)).Col(this);
        ((C48Q) C273418w.A0D(this.A02)).AEA();
        ((AnonymousClass266) C273418w.A0D(this.A04)).A00();
    }
}
