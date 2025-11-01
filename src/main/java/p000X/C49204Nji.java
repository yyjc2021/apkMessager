package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Nji */
/* loaded from: classes9.dex */
public final class C49204Nji implements C4G2 {
    public final /* synthetic */ C7US A00;
    public final /* synthetic */ C6U9 A01;
    public final /* synthetic */ boolean A02;

    public C49204Nji(C7US c7us, C6U9 c6u9, boolean z) {
        this.A01 = c6u9;
        this.A00 = c7us;
        this.A02 = z;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        C32649FTj c32649FTj = (C32649FTj) obj;
        Throwable th = (Throwable) obj2;
        C24750yX.A0I(c32649FTj, th);
        C6U9 c6u9 = this.A01;
        C273418w.A07(c6u9.A09).A06(new O8R(c6u9));
        C273418w.A06(c6u9.A06).softReport("ViewStickerPackHandlerImpl", AbstractC10760Rg.A0a("View sticker pack failed (id = ", c32649FTj.A00, ')'), th);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        AbstractC46714MMu abstractC46714MMu = (AbstractC46714MMu) obj2;
        C24750yX.A0G(abstractC46714MMu, 1);
        C6U9 c6u9 = this.A01;
        C273418w.A07(c6u9.A09).A06(new RunnableC50154OEo(this.A00, c6u9, abstractC46714MMu, this.A02));
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        C6U9 c6u9 = this.A01;
        C273418w.A07(c6u9.A09).A06(new O8S(c6u9));
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}
