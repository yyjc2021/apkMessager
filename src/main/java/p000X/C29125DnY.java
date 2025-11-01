package p000X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29125DnY extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $isLyricEditorScrollingValue;
    public final /* synthetic */ boolean $isSongPausedValue;
    public final /* synthetic */ boolean $isWaveformScrollingValue;
    public final /* synthetic */ C2JG $shouldRestart;
    public final /* synthetic */ boolean $shouldRestartValue;
    public final /* synthetic */ long $startingTimeMsValue;
    public final /* synthetic */ C1075453g $timer;
    public final /* synthetic */ C25224Bsb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29125DnY(C1075453g c1075453g, C2JG c2jg, C25224Bsb c25224Bsb, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.$isWaveformScrollingValue = z;
        this.$isSongPausedValue = z2;
        this.$isLyricEditorScrollingValue = z3;
        this.this$0 = c25224Bsb;
        this.$timer = c1075453g;
        this.$shouldRestartValue = z4;
        this.$shouldRestart = c2jg;
        this.$startingTimeMsValue = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$isWaveformScrollingValue || this.$isSongPausedValue || this.$isLyricEditorScrollingValue) {
            NotesMusicGrootComponent$Companion.A02(this.this$0.A06);
            AbstractC22359AkK.A1N(this.$timer);
        } else if (this.$shouldRestartValue) {
            NotesMusicGrootComponent$Companion.A02(this.this$0.A06);
            this.$shouldRestart.A02();
        } else {
            AbstractC165627oS.A0N().A03(new RunnableC28767DgS(this.this$0, this.$startingTimeMsValue));
            AbstractC22359AkK.A1N(this.$timer);
            AbstractC22355AkG.A1N(this.$timer);
            ((Timer) AbstractC22352AkD.A0m(this.$timer)).schedule(new C28977Djv(this.$shouldRestart), this.this$0.A00);
        }
        return AbstractC22352AkD.A0K(C29679DwY.A00(this.this$0, this.$timer, 38));
    }
}
