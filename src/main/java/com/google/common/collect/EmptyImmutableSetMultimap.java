package com.google.common.collect;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class EmptyImmutableSetMultimap extends ImmutableSetMultimap {
    public static final EmptyImmutableSetMultimap A00 = new EmptyImmutableSetMultimap();
    public static final long serialVersionUID = 0;

    public EmptyImmutableSetMultimap() {
        super(RegularImmutableMap.A03, 0);
        ((ImmutableSetMultimap) this).A00 = RegularImmutableSet.A05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Object readResolve() {
        return A00;
    }
}
