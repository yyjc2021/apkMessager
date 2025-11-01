package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.JVv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40869JVv {
    public final /* synthetic */ C44101wk A00;

    public C40869JVv(C44101wk c44101wk) {
        this.A00 = c44101wk;
    }

    public void A00(ImmutableList immutableList) {
        C44101wk c44101wk = this.A00;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.IDLE_STATE;
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, immutableList, null}, 0), "updateState:AlbumDataServiceSection.updateState");
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, immutableList.isEmpty());
    }
}
