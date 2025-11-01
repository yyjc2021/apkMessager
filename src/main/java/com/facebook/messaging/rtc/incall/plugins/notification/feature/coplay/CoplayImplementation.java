package com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165637oT;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18N;
import p000X.C18P;
import p000X.C21311AGr;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C8MC;
import p000X.C9RI;
import p000X.E7W;

/* loaded from: classes5.dex */
public final class CoplayImplementation extends AbstractC199529br {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final E7W A08;
    public final C9RI A09;

    public CoplayImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67469);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A02 = C273318u.A00(83310);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 69040);
        this.A07 = C273318u.A00(16396);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A08 = new E7W() { // from class: X.92x
            @Override // p000X.E7W
            public final void CJj() {
                CoplayImplementation coplayImplementation = this.A00;
                AbstractC93754aD.A0I(coplayImplementation.A07).post(new AQL(coplayImplementation));
            }
        };
        this.A09 = new C9RI(this, 3);
    }

    public static final String A00(CoplayImplementation coplayImplementation, List list) {
        String str;
        C8MC c8mcA0p = AbstractC165637oT.A0p(coplayImplementation.A06, (String) C18N.A0p(list));
        if (c8mcA0p != null) {
            str = c8mcA0p.A08;
            if (str == null || str.length() == 0) {
                str = c8mcA0p.A07;
            }
        } else {
            str = "";
        }
        if (list.size() > 1 && str != null) {
            list.size();
        }
        return str;
    }

    public static final void A01(CoplayImplementation coplayImplementation, List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((C21311AGr) it.next()).userId.toString();
            if (!C24750yX.areEqual(string, ((FbUserSessionImpl) coplayImplementation.A01).A00)) {
                list2.add(string);
            }
        }
    }
}
