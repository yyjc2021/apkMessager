package p000X;

import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KX2 implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedStickerGridPageView$fetchStickers$1$onSuccess$1$1";
    public final /* synthetic */ BTP A00;
    public final /* synthetic */ C39058IfU A01;
    public final /* synthetic */ StickerGridView A02;

    public KX2(BTP btp, C39058IfU c39058IfU, StickerGridView stickerGridView) {
        this.A00 = btp;
        this.A02 = stickerGridView;
        this.A01 = c39058IfU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BTP btp = this.A00;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(btp == null ? C17700kr.A00 : (ImmutableCollection) btp.A01);
        StickerGridView stickerGridView = this.A02;
        C24750yX.A0F(immutableListCopyOf);
        C39058IfU c39058IfU = this.A01;
        String str = c39058IfU.A0A;
        boolean z = ((AbstractC57340Slf) c39058IfU).A00;
        Integer num = C0RG.A01;
        InterfaceC30094E8g interfaceC30094E8g = c39058IfU.A08;
        C24750yX.A0G(immutableListCopyOf, 0);
        stickerGridView.A0e(interfaceC30094E8g, StickerGridView.A00(immutableListCopyOf, num), str, null, z);
    }
}
