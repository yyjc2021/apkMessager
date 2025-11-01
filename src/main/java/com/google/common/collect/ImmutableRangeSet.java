package com.google.common.collect;

import com.google.common.collect.Range;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import p000X.AbstractC83793uo;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ImmutableRangeSet extends AbstractC83793uo implements Serializable {
    public static final ImmutableRangeSet A01;
    public static final ImmutableRangeSet A02;
    public transient ImmutableList A00;

    public final class SerializedForm implements Serializable {
        public ImmutableList ranges;

        public Object readResolve() {
            if (this.ranges.isEmpty()) {
                return ImmutableRangeSet.A02;
            }
            if (this.ranges.equals(ImmutableList.m411of((Object) Range.A00))) {
                return ImmutableRangeSet.A01;
            }
            ImmutableList immutableList = this.ranges;
            ImmutableRangeSet immutableRangeSet = new ImmutableRangeSet();
            immutableRangeSet.A00 = immutableList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return immutableRangeSet;
        }
    }

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableRangeSet immutableRangeSet = new ImmutableRangeSet();
        immutableRangeSet.A00 = immutableListM410of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = immutableRangeSet;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) Range.A00);
        ImmutableRangeSet immutableRangeSet2 = new ImmutableRangeSet();
        immutableRangeSet2.A00 = immutableListM411of;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = immutableRangeSet2;
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // p000X.AbstractC83793uo
    public /* bridge */ /* synthetic */ ImmutableSet A00() {
        ImmutableList immutableList = this.A00;
        if (immutableList.isEmpty()) {
            return RegularImmutableSet.A05;
        }
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        Range range = Range.A00;
        return new RegularImmutableSortedSet(immutableList, Range.RangeLexOrdering.A00);
    }

    public Object writeReplace() {
        ImmutableList immutableList = this.A00;
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.ranges = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
