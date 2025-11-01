package p000X;

/* renamed from: X.Lvr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46299Lvr extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "StreamingUploadDataTask$3";
    public final /* synthetic */ C49605NrK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46299Lvr(C49605NrK c49605NrK) {
        super("StreamingUploadDataTask_ask_for_data");
        this.A00 = c49605NrK;
    }

    @Override // java.lang.Runnable
    public void run() {
        C49605NrK c49605NrK = this.A00;
        C49605NrK.A02(c49605NrK);
        if (c49605NrK.A0J == EnumC46572MFz.STARTED) {
            c49605NrK.A0C.canHandleStreamingUploadUpdate(c49605NrK.A0B.mTaskIdentifier);
        }
    }
}
