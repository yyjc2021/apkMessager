package p000X;

/* renamed from: X.Lvt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46301Lvt extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "StreamingUploadDataTask$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C49605NrK A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46301Lvt(C49605NrK c49605NrK, int i) {
        super("StreamingUploadDataTask_update");
        this.A01 = c49605NrK;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C49605NrK c49605NrK = this.A01;
        c49605NrK.A0C.updateDataTaskUploadProgress(c49605NrK.A0B.mTaskIdentifier, this.A00, c49605NrK.A03, c49605NrK.A0E.longValue());
    }
}
