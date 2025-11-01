package com.google.common.collect;

import java.io.Serializable;
import p000X.QGW;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class DiscreteDomain$IntegerDomain extends QGW implements Serializable {
    public static final DiscreteDomain$IntegerDomain A00;
    public static final long serialVersionUID = 0;

    static {
        DiscreteDomain$IntegerDomain discreteDomain$IntegerDomain = new DiscreteDomain$IntegerDomain();
        discreteDomain$IntegerDomain.supportsFastOffset = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = discreteDomain$IntegerDomain;
    }

    public DiscreteDomain$IntegerDomain() {
        this.supportsFastOffset = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Object readResolve() {
        return A00;
    }

    public String toString() {
        return "DiscreteDomain.integers()";
    }
}
