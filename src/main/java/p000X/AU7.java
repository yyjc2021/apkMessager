package p000X;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes5.dex */
public final class AU7 implements Runnable {
    public static final String __redex_internal_original_name = "AvRecordingTrackMuxer$2";
    public final /* synthetic */ C9TU A00;
    public final /* synthetic */ C207149sB A01;
    public final /* synthetic */ C8EC A02;

    public AU7(C9TU c9tu, C207149sB c207149sB, C8EC c8ec) {
        this.A02 = c8ec;
        this.A01 = c207149sB;
        this.A00 = c9tu;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length = "onFirstDataWrittenToFileError".length();
        if (length != 0) {
            AbstractC53794QbQ.A01("onFirstDataWrittenToFileError");
        }
        try {
            C207149sB c207149sB = this.A01;
            C9TU c9tu = this.A00;
            C8E4 c8e4 = c207149sB.A01;
            c8e4.A06(c9tu);
            c8e4.A07(c207149sB.A00);
            if (length != 0) {
                AbstractC53794QbQ.A00();
            }
        } catch (Throwable th) {
            if (length != 0) {
                try {
                    AbstractC53794QbQ.A00();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
