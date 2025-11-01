package p000X;

import android.content.res.Resources;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* loaded from: classes6.dex */
public final class DH5 implements InterfaceC161917ht {

    /* renamed from: $t */
    public final int f1213$t;
    public final Object A00;

    public DH5(Object obj, int i) {
        this.f1213$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC161917ht
    public /* bridge */ /* synthetic */ void onResult(Object obj) throws Resources.NotFoundException {
        String str;
        Object[] objArr;
        String str2;
        switch (this.f1213$t) {
            case 0:
                C111875Me c111875Me = (C111875Me) obj;
                C24750yX.A0G(c111875Me, 0);
                MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = (MontageViewerReactionsComposerEmojiView) this.A00;
                C5MC c5mc = new C5MC();
                montageViewerReactionsComposerEmojiView.A00 = c5mc;
                c5mc.A0C(c111875Me);
                C5MC c5mc2 = montageViewerReactionsComposerEmojiView.A00;
                if (c5mc2 != null) {
                    c5mc2.A0U.setRepeatCount(-1);
                }
                int dimensionPixelSize = montageViewerReactionsComposerEmojiView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
                montageViewerReactionsComposerEmojiView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                montageViewerReactionsComposerEmojiView.setImageDrawable(montageViewerReactionsComposerEmojiView.A00);
                C5MC c5mc3 = montageViewerReactionsComposerEmojiView.A00;
                if (c5mc3 != null) {
                    c5mc3.A07();
                    return;
                }
                return;
            case 1:
                List list = C44C.A0J;
                str = "StickerItemLottieViewHolder";
                objArr = new Object[]{this.A00.toString(), obj};
                str2 = "fail to load lottie media for sticker: %s, error: %s";
                break;
            case 2:
                C18960nH.A0N("LottieStickerImageComponent", "fail to load lottie media for lottieUri: %s, error: %s", ((C25259BtF) this.A00).A03.toString(), obj);
                return;
            case 3:
                BtT btT = (BtT) this.A00;
                String str3 = btT.A05;
                str = "LottieStickerComponent";
                if (str3 != null) {
                    objArr = new Object[]{str3, obj};
                    str2 = "fail to load lottie media for lottieJSON: %s, error: %s";
                    break;
                } else {
                    String str4 = btT.A03;
                    if (str4 != null) {
                        objArr = new Object[]{str4, obj};
                        str2 = "fail to load lottie media for lottieUri: %s, error: %s";
                        break;
                    } else {
                        return;
                    }
                }
            default:
                C18960nH.A0E("MetaAiLottieComponent", AbstractC10760Rg.A1C("Failed to load Lottie animation in LottieComponent ", (Throwable) obj));
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00;
                lottieAnimationView.A04();
                lottieAnimationView.setImageResource(0);
                return;
        }
        C18960nH.A0N(str, str2, objArr);
    }
}
