package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29725DxI extends C0RQ implements Function1 {
    public final /* synthetic */ C22641Ap3 $avatarSticker;
    public final /* synthetic */ C4H5 $composerEventEnqueuer;
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isAnimatedSticker;
    public final /* synthetic */ IO6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29725DxI(C22641Ap3 c22641Ap3, IO6 io6, C4H5 c4h5, int i, boolean z) {
        super(1);
        this.this$0 = io6;
        this.$avatarSticker = c22641Ap3;
        this.$isAnimatedSticker = z;
        this.$index = i;
        this.$composerEventEnqueuer = c4h5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ComposerEvent composerEventA0j = AbstractC22360AkL.A0j(obj);
        if (composerEventA0j instanceof StickerClickEvent) {
            IO6 io6 = this.this$0;
            C40988JaI c40988JaI = io6.A06;
            C22641Ap3 c22641Ap3 = this.$avatarSticker;
            EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
            ThreadKey threadKey = io6.A07;
            c40988JaI.A02(enumC39761IuU, c22641Ap3, this.$index, threadKey.A0w(), this.$isAnimatedSticker, threadKey.A1T());
            this.this$0.A09.A08(((StickerClickEvent) composerEventA0j).A00);
            InterfaceC30135E9v interfaceC30135E9v = this.this$0.A0D;
            if (interfaceC30135E9v != null) {
                interfaceC30135E9v.AGj();
            }
        }
        this.$composerEventEnqueuer.ARf(composerEventA0j);
        return C0Es.A00;
    }
}
