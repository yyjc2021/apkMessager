package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EMV {
    public final int A00;
    public final ImmutableList A01;
    public final Integer A02;
    public static final EMV A05 = new EMV(ImmutableList.m410of(), C0RG.A00);
    public static final EMV A03 = new EMV(ImmutableList.m410of(), C0RG.A0N);
    public static final EMV A04 = ECI.A0U();

    public EMV(ImmutableList immutableList, Integer num, int i) {
        if (immutableList == null) {
            Preconditions.checkNotNull(immutableList, "Please use ImmutableList.of()");
            throw C0RU.createAndThrow();
        }
        this.A01 = immutableList;
        this.A02 = num;
        this.A00 = i;
    }

    public EMV(ImmutableList immutableList, Integer num) {
        this(immutableList, num, immutableList.size());
    }
}
