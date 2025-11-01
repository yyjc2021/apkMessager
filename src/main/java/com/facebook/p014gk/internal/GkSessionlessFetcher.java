package com.facebook.p014gk.internal;

import android.os.Bundle;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC272018e;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C1UK;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C43P;
import p000X.HOH;
import p000X.InterfaceC93664a3;

/* loaded from: classes7.dex */
public class GkSessionlessFetcher {
    public final List A01;
    public final C0M4 A03 = C271818c.A00(65733);
    public final C0M4 A02 = C271918d.A00(32923);
    public final List A00 = new CopyOnWriteArrayList();

    public GkSessionlessFetcher() {
        Set setA0A = AbstractC272018e.A0A(361);
        this.A01 = setA0A.isEmpty() ? Collections.emptyList() : AnonymousClass001.A0v(setA0A);
    }

    public boolean A00() {
        try {
            Bundle bundle = (Bundle) ((C1UK) this.A03.get()).A08((InterfaceC93664a3) this.A02.get(), new C43P(RegularImmutableSet.A05, C0RG.A00));
            if (bundle == null || bundle.isEmpty() || !bundle.containsKey(AbstractC76793hO.A00(167))) {
                return true;
            }
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                ((HOH) it.next()).C7T(bundle);
            }
            Iterator it2 = this.A00.iterator();
            while (it2.hasNext()) {
                ((HOH) it2.next()).C7T(bundle);
            }
            return true;
        } catch (Exception e) {
            C18960nH.A05(GkSessionlessFetcher.class, "Sessionless gatekeeper fetch with SingleMethodRunner failed", e);
            Iterator it3 = this.A01.iterator();
            while (it3.hasNext()) {
                it3.next();
            }
            Iterator it4 = this.A00.iterator();
            while (it4.hasNext()) {
                it4.next();
            }
            return false;
        }
    }
}
