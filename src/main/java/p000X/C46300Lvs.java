package p000X;

/* renamed from: X.Lvs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46300Lvs extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "StreamingUploadDataTask$4$1";
    public final /* synthetic */ C47763Mnn A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46300Lvs(C47763Mnn c47763Mnn) {
        super("StreamingUploadDataTask_initial_ask_for_data");
        this.A00 = c47763Mnn;
    }

    @Override // java.lang.Runnable
    public void run() {
        C49605NrK c49605NrK = this.A00.A00;
        C49605NrK.A02(c49605NrK);
        C02M.A05("StreamUploadDataTask.canHandleStreamingUploadUpdate", -1932600931);
        c49605NrK.A0C.canHandleStreamingUploadUpdate(c49605NrK.A0B.mTaskIdentifier);
        C02M.A00(-811583923);
    }
}
