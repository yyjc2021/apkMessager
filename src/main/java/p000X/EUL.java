package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaPaginatedContactsResult;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;

/* loaded from: classes7.dex */
public final class EUL extends StellaPaginatedContactsResult {
    public final /* synthetic */ F4u A00;
    public final /* synthetic */ List A01;

    public EUL(F4u f4u, List list, int i, int i2, boolean z) {
        this.A00 = f4u;
        this.A01 = list;
        this.contacts = new EUJ(this);
        if (z) {
            CallerContext callerContext = F4u.A06;
            this.totalPages = GG0.A00(f4u.A02, i);
            this.pageNumber = i2;
        }
    }
}
