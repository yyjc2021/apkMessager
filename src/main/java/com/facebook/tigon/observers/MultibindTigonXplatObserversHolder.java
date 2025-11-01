package com.facebook.tigon.observers;

import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C272118f;

/* loaded from: classes2.dex */
public final class MultibindTigonXplatObserversHolder extends TigonXplatObserversHolder {
    public MultibindTigonXplatObserversHolder() {
        Set setA02 = C272118f.A02(133);
        C24750yX.A0C(setA02);
        Iterator it = setA02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("getDisabled");
        }
    }
}
