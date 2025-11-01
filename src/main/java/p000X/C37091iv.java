package p000X;

import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.google.common.base.MoreObjects;

/* renamed from: X.1iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37091iv {
    public static final C37091iv A04 = new C37091iv(DataFetchDisposition.A0I, ThreadsCollection.A03, EnumC37101iw.A03, 0);
    public final long A00;
    public final DataFetchDisposition A01;
    public final ThreadsCollection A02;
    public final EnumC37101iw A03;

    public C37091iv(DataFetchDisposition dataFetchDisposition, ThreadsCollection threadsCollection, EnumC37101iw enumC37101iw, long j) {
        this.A02 = threadsCollection;
        this.A00 = j;
        this.A03 = enumC37101iw;
        this.A01 = dataFetchDisposition;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("dataSource", this.A01.A07);
        stringHelper.add("lastUpdatedTimeMs", this.A00);
        stringHelper.add("threadsCollection", this.A02);
        return C24750yX.A03(stringHelper);
    }
}
