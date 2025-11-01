package p000X;

/* renamed from: X.DhU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28831DhU implements Runnable {
    public static final String __redex_internal_original_name = "MigStyledTextInputSpec$onPasswordToggleClick$1";
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C57162hE A01;
    public final /* synthetic */ boolean A02;

    public RunnableC28831DhU(C41681s6 c41681s6, C57162hE c57162hE, boolean z) {
        this.A00 = c41681s6;
        this.A02 = z;
        this.A01 = c57162hE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CharSequence charSequenceA08;
        int length;
        C41681s6 c41681s6 = this.A00;
        boolean z = this.A02;
        C57162hE c57162hE = this.A01;
        if (z) {
            C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -609894101, c57162hE);
            if (eventTrigger != null) {
                charSequenceA08 = (CharSequence) AbstractC22361AkM.A0m(eventTrigger);
            }
            if (z) {
                C169037vG.A0B(c41681s6, c57162hE, length, length);
                return;
            }
            C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s6, 263127608, c57162hE);
            if (eventTrigger2 != null) {
                AnonymousClass816 anonymousClass816 = new AnonymousClass816();
                anonymousClass816.A01 = length;
                anonymousClass816.A00 = length;
                AbstractC165617oR.A1N(eventTrigger2, anonymousClass816);
                return;
            }
            return;
        }
        charSequenceA08 = C169037vG.A08(c41681s6, c57162hE);
        length = charSequenceA08 != null ? charSequenceA08.length() : 0;
        if (z) {
        }
    }
}
