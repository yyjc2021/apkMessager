package p000X;

/* renamed from: X.7Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C155227Mv extends Exception {
    public final int errorCode;
    public final C132756Mc format;
    public final boolean isRecoverable;

    public C155227Mv(C132756Mc c132756Mc, int i, boolean z) {
        super(AbstractC10760Rg.A0V("AudioTrack write failed: ", i));
        this.isRecoverable = z;
        this.errorCode = i;
        this.format = c132756Mc;
    }
}
