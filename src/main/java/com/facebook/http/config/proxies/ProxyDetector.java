package com.facebook.http.config.proxies;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C4u5;

/* loaded from: classes4.dex */
public final class ProxyDetector {
    public C4u5 A00;
    public final C0M4 A01;
    public final ImmutableList A02;
    public final Set A03;

    public ProxyDetector() {
        C271818c c271818c = new C271818c(49406);
        this.A01 = c271818c;
        this.A03 = AbstractC272018e.A0A(218);
        this.A00 = null;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C272118f.A01(49405));
        arrayList.add(c271818c.get());
        arrayList.add(C272118f.A01(49407));
        arrayList.add(C272118f.A01(49408));
        this.A02 = ImmutableList.copyOf((Collection) arrayList);
    }
}
