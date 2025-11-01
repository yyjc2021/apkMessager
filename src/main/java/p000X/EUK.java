package p000X;

import com.facebook.assistant.stella.ipc.common.model.StellaPaginatedContactsResult;
import java.util.List;

/* loaded from: classes7.dex */
public final class EUK extends StellaPaginatedContactsResult {
    public final /* synthetic */ H7J A00;
    public final /* synthetic */ List A01;

    public EUK(H7J h7j, List list) {
        this.A00 = h7j;
        this.A01 = list;
        if (h7j.A07) {
            this.totalPages = GG0.A00(h7j.A04.A01, h7j.A00);
            this.pageNumber = h7j.A01;
        }
        this.contacts = new EUI(this);
    }
}
