package p000X;

import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dnc */
/* loaded from: classes6.dex */
public final class C29129Dnc extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $isEditingValue;
    public final /* synthetic */ C2JG $isSongPausedByUser;
    public final /* synthetic */ C2JG $isWaveformScrolling;
    public final /* synthetic */ C2JG $isWaveformScrollingByUser;
    public final /* synthetic */ MusicStickerPickerUiState $musicState;
    public final /* synthetic */ C2JG $shouldRestart;
    public final /* synthetic */ boolean $shouldRestartValue;
    public final /* synthetic */ C1075453g $timer;
    public final /* synthetic */ C25174Brf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29129Dnc(C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C25174Brf c25174Brf, MusicStickerPickerUiState musicStickerPickerUiState, boolean z, boolean z2) {
        super(0);
        this.$musicState = musicStickerPickerUiState;
        this.$isEditingValue = z;
        this.this$0 = c25174Brf;
        this.$timer = c1075453g;
        this.$shouldRestartValue = z2;
        this.$shouldRestart = c2jg;
        this.$isSongPausedByUser = c2jg2;
        this.$isWaveformScrolling = c2jg3;
        this.$isWaveformScrollingByUser = c2jg4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C2JG c2jg;
        if (this.$musicState != null) {
            if (this.$isEditingValue) {
                if (AbstractC165627oS.A1Y(this.$isSongPausedByUser) || AbstractC165627oS.A1Y(this.$isWaveformScrolling) || AbstractC165627oS.A1Y(this.$isWaveformScrollingByUser)) {
                    this.this$0.A02.invoke();
                } else {
                    boolean zA1Y = AbstractC165627oS.A1Y(this.$shouldRestart);
                    C25174Brf c25174Brf = this.this$0;
                    if (zA1Y) {
                        c25174Brf.A02.invoke();
                        c2jg = this.$shouldRestart;
                        c2jg.A02();
                    } else {
                        c25174Brf.A03.invoke();
                        AbstractC22359AkK.A1N(this.$timer);
                        AbstractC22355AkG.A1N(this.$timer);
                        ((Timer) AbstractC22352AkD.A0m(this.$timer)).schedule(new C28975Djt(this.$shouldRestart), this.$musicState.A00);
                    }
                }
            }
            return AbstractC22352AkD.A0K(new C22387Akn(this.$timer, 18));
        }
        this.this$0.A02.invoke();
        AbstractC22359AkK.A1N(this.$timer);
        if (!this.$shouldRestartValue) {
            this.$shouldRestart.A01();
        }
        if (!this.$isEditingValue) {
            c2jg = this.$isSongPausedByUser;
            if (AbstractC165627oS.A1Y(c2jg)) {
                c2jg.A02();
            }
        }
        return AbstractC22352AkD.A0K(new C22387Akn(this.$timer, 18));
    }
}
