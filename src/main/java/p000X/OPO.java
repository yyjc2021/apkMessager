package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPO extends C0RQ implements Function1 {
    public static final OPO A00 = new OPO();

    public OPO() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context contextA02 = AbstractC44811L6q.A02(obj);
        C49063Nft c49063Nft = new C49063Nft();
        c49063Nft.A00 = contextA02;
        c49063Nft.A01 = new NGe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49063Nft;
    }
}
