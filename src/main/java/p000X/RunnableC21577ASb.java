package p000X;

import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.ASb */
/* loaded from: classes5.dex */
public final class RunnableC21577ASb implements Runnable {
    public static final String __redex_internal_original_name = "AvRecordingTrackMuxer$3";
    public final /* synthetic */ C207149sB A00;
    public final /* synthetic */ C8EC A01;

    public RunnableC21577ASb(C207149sB c207149sB, C8EC c8ec) {
        this.A01 = c8ec;
        this.A00 = c207149sB;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length = "onFirstDataWrittenToFile".length();
        if (length != 0) {
            AbstractC53794QbQ.A01("onFirstDataWrittenToFile");
        }
        try {
            C207149sB c207149sB = this.A00;
            C8E4 c8e4 = c207149sB.A01;
            c8e4.A01 = SystemClock.elapsedRealtime();
            C8E4.A03(c8e4, C0RG.A0Y);
            c8e4.A09.Bgh("recording_first_data_written_to_file");
            InterfaceC22228Ai6 interfaceC22228Ai6 = c8e4.A0C;
            if (interfaceC22228Ai6 != null) {
                c8e4.A07.post(new AU5(interfaceC22228Ai6, c8e4, interfaceC22228Ai6.now()));
            }
            if (!c8e4.A08.BXU(114)) {
                c207149sB.A00.C61();
            }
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
