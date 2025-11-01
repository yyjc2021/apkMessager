package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fwp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33847Fwp {
    public ImmutableList A00;

    public C33847Fwp(ImmutableList immutableList) {
        Preconditions.checkNotNull(immutableList);
        this.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
