package p000X;

import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.codecavatarstatesync.gen.ServerGeneratedVideoConfigurationsModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.log.gen.LogModel;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.OpW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51289OpW extends C0JW {
    public final BTR A00;
    public final AudioModel A01;
    public final CallModel A02;
    public final ServerGeneratedVideoConfigurationsModel A03;
    public final EndedModel A04;
    public final LogModel A05;
    public final State A06;
    public final boolean A07;

    @NeverInline
    public C51289OpW(BTR btr, AudioModel audioModel, CallModel callModel, ServerGeneratedVideoConfigurationsModel serverGeneratedVideoConfigurationsModel, EndedModel endedModel, LogModel logModel, State state, boolean z) {
        C24750yX.A0G(state, 1);
        this.A06 = state;
        this.A02 = callModel;
        this.A04 = endedModel;
        this.A01 = audioModel;
        this.A05 = logModel;
        this.A07 = z;
        this.A00 = btr;
        this.A03 = serverGeneratedVideoConfigurationsModel;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51289OpW) {
                C51289OpW c51289OpW = (C51289OpW) obj;
                if (!C24750yX.areEqual(this.A06, c51289OpW.A06) || !C24750yX.areEqual(this.A02, c51289OpW.A02) || !C24750yX.areEqual(this.A04, c51289OpW.A04) || !C24750yX.areEqual(this.A01, c51289OpW.A01) || !C24750yX.areEqual(this.A05, c51289OpW.A05) || this.A07 != c51289OpW.A07 || !C24750yX.areEqual(this.A00, c51289OpW.A00) || !C24750yX.areEqual(this.A03, c51289OpW.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((((((C18N.A06(this.A06) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A07) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A03);
    }
}
