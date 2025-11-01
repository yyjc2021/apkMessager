package com.facebook.resources.impl;

import android.content.res.Resources;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1Ct;
import p000X.C1G3;
import p000X.C1GR;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C32821ap;
import p000X.C35U;
import p000X.C4DJ;

/* loaded from: classes2.dex */
public final class StringResourcesFetcher {
    public Integer A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(65575);

    public StringResourcesFetcher() {
        this.A01 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 98349);
        this.A02 = new C271818c(65711);
        this.A00 = null;
    }

    public static int A00(StringResourcesFetcher stringResourcesFetcher) {
        Integer numValueOf = stringResourcesFetcher.A00;
        if (numValueOf == null) {
            User user = (User) AbstractC272018e.A05(66265);
            numValueOf = Integer.valueOf(user != null ? user.A0E : 0);
            stringResourcesFetcher.A00 = numValueOf;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public String A01(int i) throws Resources.NotFoundException {
        if (((-65536) & i) != R.string._name_removed__res_0x7f140000) {
            return ((Resources) this.A01.get()).getString(i);
        }
        int iA00 = A00(this);
        C1Ct c1Ct = (C1Ct) this.A03.get();
        C1Ct.A01(c1Ct, "getActiveResources");
        C32821ap c32821ap = new C32821ap(c1Ct);
        while (c32821ap.hasNext()) {
            C1G3 c1g3 = (C1G3) c32821ap.next();
            if (c1g3 != null) {
                try {
                    String strA03 = c1g3.A03(i, iA00);
                    if (strA03 != null) {
                        return strA03;
                    }
                } catch (IndexOutOfBoundsException e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("IndexOutOfBoundsException: (ID #0x");
                    C18N.A1Q(sbA0k, i);
                    sbA0k.append(", gender : ");
                    sbA0k.append(iA00);
                    sbA0k.append(", bundle type: ");
                    sbA0k.append(((c1g3 instanceof C35U) || !(c1g3 instanceof C1GR)) ? "qt" : ((C1GR) c1g3).A03);
                    C18960nH.A0H("i18n_StringResourcesFetcher", AnonymousClass001.A0e(")", sbA0k), e);
                }
            }
        }
        try {
            String string = ((Resources) this.A01.get()).getString(i);
            ((C4DJ) this.A02.get()).Bf9(i, iA00, "arsc");
            return string;
        } catch (Resources.NotFoundException e2) {
            ((C4DJ) this.A02.get()).Bf9(i, iA00, "not_found_error");
            throw e2;
        }
    }
}
