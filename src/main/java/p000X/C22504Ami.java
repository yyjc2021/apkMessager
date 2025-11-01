package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Ami, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22504Ami implements C7m4 {
    public final /* synthetic */ C44101wk A00;
    public final /* synthetic */ C142496lY A01;

    public C22504Ami(C44101wk c44101wk, C142496lY c142496lY) {
        this.A00 = c44101wk;
        this.A01 = c142496lY;
    }

    @Override // p000X.C7m4
    public void C4H(Throwable th) {
        C44101wk c44101wk = this.A00;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOAD_ERROR;
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null}, 1), "updateState:GalleryDataServiceSection.updateState");
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0N, th, true);
    }

    @Override // p000X.C7m4
    public void CC0() {
        C44101wk c44101wk = this.A00;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.DOWNLOADING_STATE;
        if (c44101wk.A0V() != null) {
            c44101wk.A0T(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null}, 1), "updateState:GalleryDataServiceSection.updateState");
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A01, null, false);
    }

    @Override // p000X.C7m4
    public void CY6(ImmutableList immutableList) {
        C52052Sj eventTrigger;
        C24750yX.A0G(immutableList, 0);
        C44101wk c44101wk = this.A00;
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.IDLE_STATE;
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, immutableList}, 1), "updateState:GalleryDataServiceSection.updateState");
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, immutableList.isEmpty());
        C142496lY c142496lY = this.A01;
        if (c142496lY == null || (eventTrigger = C1GB.getEventTrigger(c142496lY.A00, 1261848766, c142496lY.A01)) == null) {
            return;
        }
        AbstractC22352AkD.A1J(eventTrigger, new C26598CgN());
    }
}
