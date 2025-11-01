package p000X;

import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import java.util.List;

/* loaded from: classes9.dex */
public final class N1e {
    public List A00 = AnonymousClass001.A0t();

    public RetrieveBytesRequest A00() {
        return new RetrieveBytesRequest(this.A00, false);
    }

    public void A01(List list) {
        C1ZW.A03(list, "Keys cannot be set to null");
        this.A00 = list;
    }
}
