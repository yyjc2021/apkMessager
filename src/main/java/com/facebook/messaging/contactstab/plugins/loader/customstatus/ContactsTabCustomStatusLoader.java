package com.facebook.messaging.contactstab.plugins.loader.customstatus;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass177;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C29054DmG;
import p000X.C33746Fuv;
import p000X.EDU;
import p000X.EDV;
import p000X.GL5;
import p000X.HOJ;
import p000X.InterfaceC36283HMj;

/* loaded from: classes7.dex */
public final class ContactsTabCustomStatusLoader {
    public Context A00;
    public FbUserSession A01;
    public C33746Fuv A02;
    public HOJ A03;

    public static final void A00(ContactsTabCustomStatusLoader contactsTabCustomStatusLoader) {
        AbstractC42681u7.A02(null, new C0138x587db3f4(CoroutineExceptionHandler.Key, contactsTabCustomStatusLoader), new C29054DmG(contactsTabCustomStatusLoader, null, 0), AbstractC93754aD.A10(), 2);
    }

    public static final void A01(ContactsTabCustomStatusLoader contactsTabCustomStatusLoader, List list) {
        C33746Fuv c33746Fuv = contactsTabCustomStatusLoader.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((NoteWithUserInfo) it.next()).A00);
        }
        GL5 gl5 = c33746Fuv.A00;
        EDV edv = gl5.A04;
        edv.A0C = arrayListA1R;
        EDV.A00(edv, "notes");
        InterfaceC36283HMj interfaceC36283HMj = gl5.A00;
        if (interfaceC36283HMj == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        interfaceC36283HMj.CQY(new EDU(edv));
    }
}
