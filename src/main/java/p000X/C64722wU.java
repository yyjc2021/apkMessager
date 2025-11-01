package p000X;

/* renamed from: X.2wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64722wU implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f281$t;
    public final Object A00;

    public C64722wU(Object obj, int i) {
        this.f281$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        String str;
        if (this.f281$t != 0) {
            C3AX c3ax = ((C3AZ) this.A00).A00;
            if (c3ax != null) {
                C57209Sir c57209Sir = c3ax.A00.A00;
                C18N.A19();
                C1YE c1ye = c57209Sir.A08;
                c1ye.A05("messaging.inboxfolders.stickyfooter.FoldersStickyFooterInterfaceSpec", "unsubscribe");
                c1ye.A00();
                return;
            }
            str = "foldersStickyFooterInterfaceSpec";
        } else {
            C44061wg c44061wg = ((C3C1) this.A00).A02;
            if (c44061wg != null) {
                c44061wg.A00.A00.DHE();
                return;
            }
            str = "promotionBannerInterface";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC878747m
    public void C6q() {
        String str;
        if (this.f281$t != 0) {
            C3AX c3ax = ((C3AZ) this.A00).A00;
            if (c3ax != null) {
                C57209Sir c57209Sir = c3ax.A00.A00;
                C18N.A19();
                C1YE c1ye = c57209Sir.A08;
                c1ye.A05("messaging.inboxfolders.stickyfooter.FoldersStickyFooterInterfaceSpec", "subscribe");
                c1ye.A00();
                return;
            }
            str = "foldersStickyFooterInterfaceSpec";
        } else {
            C44061wg c44061wg = ((C3C1) this.A00).A02;
            if (c44061wg != null) {
                c44061wg.A00.A00.DDt();
                return;
            }
            str = "promotionBannerInterface";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
