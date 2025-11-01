package p000X;

/* renamed from: X.TaO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58651TaO implements U7d {
    public final /* synthetic */ S74 A00;

    public C58651TaO(S74 s74) {
        this.A00 = s74;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r3 != 16) goto L8;
     */
    @Override // p000X.U7d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long BUp() {
        S74 s74 = this.A00;
        long jBUp = s74.A02.BUp();
        if (jBUp == 16) {
            C57308Skv c57308Skv = (C57308Skv) AbstractC57405Smj.A00(T9S.A03, s74);
            if (c57308Skv != null) {
                jBUp = c57308Skv.A00;
            }
            long j = ((TVs) AbstractC57405Smj.A00(T9S.A02, s74)).A00;
            TSS.A00(j);
            return j;
        }
        return jBUp;
    }
}
