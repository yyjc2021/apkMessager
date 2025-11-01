package p000X;

/* renamed from: X.PkP */
/* loaded from: classes10.dex */
public final class C52310PkP extends Exception {
    public final int audioTrackState;
    public final C132756Mc format;
    public final boolean isRecoverable;

    /* JADX WARN: Illegal instructions before constructor call */
    public C52310PkP(C132756Mc c132756Mc, Exception exc, int i, int i2, int i3, int i4, int i5, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioTrack init failed ");
        sbA0k.append(i);
        sbA0k.append(" ");
        sbA0k.append("Config(");
        sbA0k.append(i2);
        sbA0k.append(", ");
        sbA0k.append(i3);
        sbA0k.append(", ");
        sbA0k.append(i4);
        AbstractC50864Ofz.A1R("), numOfAudioTrackAllocated=", " ", sbA0k, i5);
        sbA0k.append(c132756Mc);
        super(AnonymousClass001.A0e(z ? " (recoverable)" : "", sbA0k), exc);
        this.audioTrackState = i;
        this.isRecoverable = z;
        this.format = c132756Mc;
    }
}
