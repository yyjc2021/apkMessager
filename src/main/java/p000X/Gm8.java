package p000X;

import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemClicked;
import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemThreadKeyResolve;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gm8 implements InterfaceC36295HMw {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ OnSearchItemClicked A02;
    public final /* synthetic */ Gr7 A03;
    public final /* synthetic */ C30246EEu A04;

    public Gm8(OnSearchItemClicked onSearchItemClicked, Gr7 gr7, C30246EEu c30246EEu, int i, int i2) {
        this.A04 = c30246EEu;
        this.A02 = onSearchItemClicked;
        this.A03 = gr7;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        C30246EEu c30246EEu = this.A04;
        Object objA07 = c30246EEu.A07(C35402GrS.A00, threadKey);
        if (objA07 == null) {
            throw AnonymousClass001.A0O();
        }
        C32689FWt c32689FWt = (C32689FWt) objA07;
        OnSearchItemClicked onSearchItemClicked = this.A02;
        OnSearchItemThreadKeyResolve onSearchItemThreadKeyResolve = new OnSearchItemThreadKeyResolve("search/item_click/thread_key_resolve");
        onSearchItemThreadKeyResolve.A00 = onSearchItemClicked;
        onSearchItemThreadKeyResolve.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC875945w interfaceC875945w = C25W.A00;
        if (interfaceC875945w != null) {
            interfaceC875945w.Cjl(onSearchItemThreadKeyResolve);
        }
        Gr7 gr7 = this.A03;
        Go3 go3 = gr7.A08;
        String str = gr7.A0C.length() == 0 ? "null_state" : "search";
        go3.Bxo(c32689FWt, null, null, c30246EEu.A08, EnumC28021Bz.A25, null, str, this.A00, this.A01);
    }
}
