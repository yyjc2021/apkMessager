package com.facebook.litho;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC11850Vz;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class TestItem {
    public ComponentHost A00;
    public Object A01;
    public String A02;
    public final Rect A03 = new Rect();
    public final AcquireKey A04 = new AcquireKey();

    public final class AcquireKey {
    }

    public final AcquireKey getAcquireKey() {
        return this.A04;
    }

    public final Rect getBounds() {
        return this.A03;
    }

    public final ComponentHost getHost() {
        return this.A00;
    }

    public final String getTestKey() {
        return this.A02;
    }

    public final String getTextContent() {
        List listA07 = C24750yX.A07(this.A01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA07) {
            if (obj instanceof TextContent) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((TextContent) it.next()).BIb(), arrayListA0t2);
        }
        return C18O.A0j(", ", arrayListA0t2, null);
    }
}
