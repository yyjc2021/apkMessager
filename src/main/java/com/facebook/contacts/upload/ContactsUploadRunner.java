package com.facebook.contacts.upload;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.interfaces.model.ContactsUploadVisibility;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC76803hP;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02S;
import p000X.C18M;
import p000X.C18N;
import p000X.C1E6;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C1EZ;
import p000X.C35291fi;
import p000X.C45215LZz;
import p000X.C47g;
import p000X.C48403N2z;
import p000X.C49Y;
import p000X.C4H3;
import p000X.C51H;
import p000X.EnumC46566MFt;
import p000X.InterfaceC17960lN;
import p000X.LFk;

/* loaded from: classes9.dex */
public final class ContactsUploadRunner implements C4H3, CallerContextable {
    public C35291fi A00;
    public FbUserSession A01;
    public C49Y A02;
    public InterfaceC17960lN A03;
    public C02S A04;
    public ContactsUploadState A05;
    public ContactsUploadVisibility A06;
    public C48403N2z A07;
    public C47g A08;
    public BlueServiceOperationFactory A09;
    public FbSharedPreferences A0A;
    public Set A0B;

    public static void A00(ContactsUploadState contactsUploadState, ContactsUploadRunner contactsUploadRunner) {
        ContactsUploadVisibility contactsUploadVisibility;
        synchronized (contactsUploadRunner) {
            contactsUploadRunner.A05 = contactsUploadState;
        }
        synchronized (contactsUploadRunner) {
            contactsUploadVisibility = contactsUploadRunner.A06;
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction(C18M.A00(366));
        intentA03.putExtra("state", contactsUploadState);
        intentA03.putExtra("visibility", (Parcelable) contactsUploadVisibility);
        contactsUploadRunner.A02.Cur(intentA03);
        if (contactsUploadState.A03 == EnumC46566MFt.SUCCEEDED) {
            Iterator it = contactsUploadRunner.A0B.iterator();
            if (it.hasNext()) {
                it.next();
                throw AnonymousClass001.A0R("onContactsUploadSucceeded");
            }
        }
    }

    public synchronized void A01() {
        this.A06 = ContactsUploadVisibility.HIDE;
        A00(new ContactsUploadState(EnumC46566MFt.NOT_STARTED, null, null, 0, 0, 0), this);
    }

    public synchronized void A02(ContactsUploadVisibility contactsUploadVisibility, String str) {
        if (this.A08 == null) {
            this.A06 = contactsUploadVisibility;
            this.A05 = ContactsUploadState.A00(0, 0, 0);
            this.A07.A01(true);
            AbstractC93754aD.A1A(this.A03, this.A0A.edit(), C51H.A01);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("forceFullUploadAndTurnOffGlobalKillSwitch", true);
            String strA00 = C18M.A00(385);
            bundleA0G.putString("messengerCILegalScreenSource", str);
            BlueServiceOperationFactory blueServiceOperationFactory = this.A09;
            C1ER c1erA00 = C1EO.A00(bundleA0G, this.A01, CallerContext.A06(ContactsUploadRunner.class), blueServiceOperationFactory, strA00, 2007659804);
            c1erA00.A03 = new C45215LZz(this);
            C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
            this.A08 = c1ezA00;
            C1E6.A0D(LFk.A00(this, 8), c1ezA00);
            A00(ContactsUploadState.A00(0, 0, 0), this);
        } else if (this.A06 == ContactsUploadVisibility.HIDE && contactsUploadVisibility == ContactsUploadVisibility.SHOW) {
            this.A06 = contactsUploadVisibility;
            ContactsUploadState contactsUploadState = this.A05;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction(C18M.A00(366));
            intentA03.putExtra("state", contactsUploadState);
            intentA03.putExtra("visibility", (Parcelable) contactsUploadVisibility);
            this.A02.Cur(intentA03);
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        A01();
    }
}
