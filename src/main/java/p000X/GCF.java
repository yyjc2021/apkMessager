package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GCF {
    public final ClientDataSourceIdentifier A00;
    public final ImmutableList A01;

    public GCF(ClientDataSourceIdentifier clientDataSourceIdentifier, ImmutableList immutableList) {
        this.A00 = clientDataSourceIdentifier;
        this.A01 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCF) {
                GCF gcf = (GCF) obj;
                if (this.A00 != gcf.A00 || !C24750yX.areEqual(this.A01, gcf.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, AbstractC165647oU.A08(this.A00) + 31);
    }
}
