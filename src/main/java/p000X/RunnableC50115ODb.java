package p000X;

/* renamed from: X.ODb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50115ODb implements Runnable {
    public static final String __redex_internal_original_name = "StreamingUploadDataTask$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C49605NrK A01;
    public final /* synthetic */ byte[] A02;

    public RunnableC50115ODb(C49605NrK c49605NrK, byte[] bArr, int i) {
        this.A01 = c49605NrK;
        this.A02 = bArr;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C49605NrK.A03(this.A01, this.A02, this.A00);
    }
}
