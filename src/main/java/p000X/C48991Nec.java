package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.Nec, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48991Nec implements OT1 {
    public final /* synthetic */ C48086MtO A00;
    public final /* synthetic */ SettableFuture A01;

    public C48991Nec(C48086MtO c48086MtO, SettableFuture settableFuture) {
        this.A00 = c48086MtO;
        this.A01 = settableFuture;
    }

    @Override // p000X.OT1
    public void BqY(List list, List list2, List list3, List list4) {
        C24750yX.A0G(list, 0);
        C18Q.A0W(list2, list3, list4);
        HashMap mapA0w = AnonymousClass001.A0w();
        C48086MtO c48086MtO = this.A00;
        mapA0w.put("name-autofill-data", C48086MtO.A00(c48086MtO, "name-autofill-data", list));
        mapA0w.put("telephone-autofill-data", C48086MtO.A00(c48086MtO, "telephone-autofill-data", list2));
        mapA0w.put("address-autofill-data", C48086MtO.A00(c48086MtO, "address-autofill-data", list3));
        mapA0w.put("email-autofill-data", C48086MtO.A00(c48086MtO, "email-autofill-data", list4));
        this.A01.set(mapA0w);
    }
}
