package p000X;

import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F0d extends FZC {
    public final FetchThreadResult A00;
    public final ImmutableList A01;

    public F0d(FetchThreadResult fetchThreadResult, ImmutableList immutableList, String str, int i, boolean z, boolean z2) {
        this.A03 = z;
        super.A00 = i;
        this.A02 = z2;
        super.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fetchThreadResult;
        this.A01 = immutableList;
    }
}
