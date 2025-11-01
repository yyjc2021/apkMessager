package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes5.dex */
public final class AOO implements C4LW {
    public FbUserSession A00;
    public BlueServiceOperationFactory A01;
    public C273418w A02;
    public C273418w A03;
    public volatile long A04;

    private final boolean A00() {
        if (this.A04 != 0) {
            return C273418w.A01(this.A02) - this.A04 >= C18N.A0B(C1CO.A08(), 36597308956151586L) * 1000;
        }
        return true;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        List<Sticker> list = (List) obj;
        if (list == null || list.isEmpty() || !A00()) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        for (Sticker sticker : list) {
            C139276fd c139276fd = (C139276fd) C273418w.A0D(this.A03);
            C24750yX.A0G(sticker, 0);
            if (c139276fd.A0B(sticker.A01) || c139276fd.A0B(sticker.A08) || c139276fd.A0B(sticker.A06)) {
                String str = sticker.A0D;
                if (str != null) {
                    builder.add((Object) str);
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        if (immutableListA01.isEmpty() || !A00()) {
            return;
        }
        long jA01 = C273418w.A01(this.A02);
        synchronized (this) {
            if (A00()) {
                this.A04 = jA01;
                FetchStickersParams fetchStickersParams = new FetchStickersParams(C0RG.A00, immutableListA01);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("fetchStickersParams", fetchStickersParams);
                BlueServiceOperationFactory blueServiceOperationFactory = this.A01;
                C1ER.A00(C1EO.A00(bundleA0G, this.A00, AJu.A04, blueServiceOperationFactory, "fetch_stickers", 1499664787), true);
            }
        }
    }
}
