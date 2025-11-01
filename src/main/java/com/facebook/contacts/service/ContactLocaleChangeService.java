package com.facebook.contacts.service;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.base.Preconditions;
import p000X.AbstractC272018e;
import p000X.AbstractServiceC44822L7e;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C1EO;
import p000X.C1ER;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273618z;
import p000X.C59562n5;
import p000X.C62952t3;
import p000X.EnumC59572n6;
import p000X.InterfaceC12750aj;

/* loaded from: classes2.dex */
public class ContactLocaleChangeService extends AbstractServiceC44822L7e implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(ContactLocaleChangeService.class);
    public C59562n5 A00;
    public C0M4 A01;
    public InterfaceC12750aj A02;
    public final C0M4 A03;

    public ContactLocaleChangeService() {
        super(ContactLocaleChangeService.class.getSimpleName());
        this.A03 = C271818c.A00(67309);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
        this.A02 = new C62952t3(this, 4);
        this.A01 = C271918d.A00(65947);
        this.A00 = (C59562n5) AbstractC272018e.A05(67644);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) {
        ((C273618z) this.A03.get()).A02();
        InterfaceC12750aj interfaceC12750aj = this.A02;
        Preconditions.checkNotNull(interfaceC12750aj);
        if (interfaceC12750aj.get() != null) {
            Bundle bundleA0G = C18N.A0G();
            FbUserSession fbUserSessionA02 = C18O.A0C().A02();
            C0M4 c0m4 = this.A01;
            Preconditions.checkNotNull(c0m4);
            BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) c0m4.get();
            CallerContext callerContext = A04;
            C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSessionA02, callerContext, blueServiceOperationFactory, "mark_full_contact_sync_required", -69664728);
            c1erA00.A0A = true;
            C1ER.A00(c1erA00, true);
            Preconditions.checkNotNull(this.A00);
            Preconditions.checkNotNull(this.A00);
            if (C59562n5.A03.contains(EnumC59572n6.A03)) {
                C0M4 c0m42 = this.A01;
                Preconditions.checkNotNull(c0m42);
                C1ER c1erA002 = C1EO.A00(bundleA0G, fbUserSessionA02, callerContext, (BlueServiceOperationFactory) c0m42.get(), "reindex_omnistore_contacts", 853245141);
                c1erA002.A0A = true;
                C1ER.A00(c1erA002, true);
            }
        }
    }
}
