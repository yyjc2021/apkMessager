package p000X;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: X.SRi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56679SRi extends AbstractC56687SRq {
    public Future A00;
    public volatile String A01;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C56679SRi c56679SRi) throws IOException {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            Context context = TVA.A0A(c56679SRi).A00;
            C1ZW.A04(lowerCase);
            C1ZW.A05("ClientId should be saved from worker thread");
            boolean z = false;
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    c56679SRi.A0H("Storing clientId", lowerCase);
                    fileOutputStreamOpenFileOutput = context.openFileOutput("gaClientId", 0);
                    fileOutputStreamOpenFileOutput.write(lowerCase.getBytes());
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e) {
                        c56679SRi.A0K("Failed to close clientId writing stream", e);
                    }
                    z = true;
                } catch (FileNotFoundException e2) {
                    c56679SRi.A0K("Error creating clientId file", e2);
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e3) {
                            c56679SRi.A0K("Failed to close clientId writing stream", e3);
                        }
                    }
                    if (!z) {
                    }
                } catch (IOException e4) {
                    c56679SRi.A0K("Error writing to clientId file", e4);
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                    if (!z) {
                    }
                }
                return !z ? ConstantsKt.CAMERA_ID_FRONT : lowerCase;
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e5) {
                        c56679SRi.A0K("Failed to close clientId writing stream", e5);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            c56679SRi.A0K("Error saving clientId file", e6);
            return ConstantsKt.CAMERA_ID_FRONT;
        }
    }

    public final String A0O() {
        String str;
        Future futureSubmit;
        A0N();
        synchronized (this) {
            if (this.A01 == null) {
                C58400TDc c58400TDcA0A = TVA.A0A(this);
                CallableC59790Txi callableC59790Txi = new CallableC59790Txi(this);
                if (Thread.currentThread() instanceof C55186Rc8) {
                    FutureTask futureTask = new FutureTask(callableC59790Txi);
                    futureTask.run();
                    futureSubmit = futureTask;
                } else {
                    futureSubmit = c58400TDcA0A.A02.submit(callableC59790Txi);
                }
                this.A00 = futureSubmit;
            }
            Future future = this.A00;
            if (future != null) {
                try {
                    this.A01 = (String) future.get();
                } catch (InterruptedException e) {
                    A0J("ClientId loading or generation was interrupted", e);
                    this.A01 = ConstantsKt.CAMERA_ID_FRONT;
                } catch (ExecutionException e2) {
                    A0K("Failed to load or generate client id", e2);
                    this.A01 = ConstantsKt.CAMERA_ID_FRONT;
                }
                if (this.A01 == null) {
                    this.A01 = ConstantsKt.CAMERA_ID_FRONT;
                }
                A0H("Loaded clientId", this.A01);
                this.A00 = null;
                str = this.A01;
            } else {
                str = this.A01;
            }
        }
        return str;
    }
}
