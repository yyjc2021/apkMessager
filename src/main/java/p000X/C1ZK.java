package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.LigerSamplePolicy;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.1ZK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1ZK {
    public long A00;
    public File A02;
    public final Context A03;
    public final InterfaceC17960lN A04;
    public final String A05;
    public final ExecutorService A06;
    public volatile C1ZX A08;
    public final Object A07 = new Object();
    public ArrayList A01 = new ArrayList();

    public C1ZK(Context context, InterfaceC17960lN interfaceC17960lN, String str, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C1ZX c1zx;
        this.A03 = context;
        this.A04 = interfaceC17960lN;
        this.A05 = str;
        this.A06 = executorService;
        File file = new File(context.getCacheDir(), AbstractC10760Rg.A0Z(this.A05, ".idx"));
        if (file.exists()) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));
                try {
                    dataInputStream.readByte();
                    c1zx = new C1ZX(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    dataInputStream.close();
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0I("PushBugReportBuffer", "Failed to read index", e);
            }
        } else {
            c1zx = new C1ZX(0, 0, 1);
        }
        this.A08 = c1zx;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        this.A02 = A00();
        scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: X.1Zn
            public static final String __redex_internal_original_name = "PushBugReportBuffer$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A04();
            }
        }, 0L, 60000L, TimeUnit.MILLISECONDS);
    }

    private File A00() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C1ZX c1zx = this.A08;
        int i = c1zx.A00;
        int i2 = c1zx.A02;
        int i3 = c1zx.A01;
        Context context = this.A03;
        File cacheDir = context.getCacheDir();
        String str = this.A05;
        File file = new File(cacheDir, AbstractC10760Rg.A0i(str, ".txt", i));
        if (i3 == 5) {
            File file2 = new File(context.getCacheDir(), AbstractC10760Rg.A0i(str, ".txt", i2));
            if (file.length() >= 20000) {
                file2.delete();
                File fileA0F = AnonymousClass001.A0F(context.getCacheDir(), AbstractC10760Rg.A0i(str, ".txt", i2));
                try {
                    fileA0F.createNewFile();
                } catch (IOException unused) {
                }
                A01(i2, (i2 + 1) % 5, i3);
                return fileA0F;
            }
        } else {
            if (file.length() >= 20000) {
                int i4 = (i + 1) % 5;
                File fileA0F2 = AnonymousClass001.A0F(context.getCacheDir(), AbstractC10760Rg.A0i(str, ".txt", i4));
                A01(i4, i2, i3 + 1);
                return fileA0F2;
            }
        }
        return file;
    }

    private void A01(int i, int i2, int i3) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(AbstractC10760Rg.A01(this.A05, ".idx", this.A03.getCacheDir()))));
            try {
                dataOutputStream.writeByte(0);
                dataOutputStream.writeInt(i);
                dataOutputStream.writeInt(i2);
                dataOutputStream.writeInt(i3);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0I("PushBugReportBuffer", "Failed to write index", e);
        }
        this.A08 = new C1ZX(i, i2, i3);
    }

    public static void A02(final FbUserSession fbUserSession, final C1ZK c1zk, String str) {
        synchronized (c1zk.A07) {
            c1zk.A01.add(str);
            if (c1zk.A01.size() >= 50 || c1zk.A04.now() - c1zk.A00 > 60000) {
                final ArrayList arrayList = c1zk.A01;
                c1zk.A01 = new ArrayList();
                c1zk.A00 = c1zk.A04.now();
                c1zk.A06.execute(new Runnable() { // from class: X.1aw
                    public static final String __redex_internal_original_name = "PushBugReportBuffer$1";

                    @Override // java.lang.Runnable
                    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        C1ZK.A03(c1zk, arrayList);
                    }
                });
            }
        }
    }

    public static void A03(C1ZK c1zk, List list) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            FileWriter fileWriter = new FileWriter(c1zk.A02, true);
            for (int i = 0; i < list.size(); i++) {
                try {
                    fileWriter.write(AbstractC10760Rg.A0M((String) list.get(i), '\n'));
                } finally {
                }
            }
            fileWriter.close();
        } catch (IOException e) {
            C18960nH.A0H("PushBugReportBuffer", "Failed to flush logs", e);
        }
        c1zk.A02 = c1zk.A00();
    }

    public void A04() {
        synchronized (this.A07) {
            final ArrayList arrayList = this.A01;
            if (arrayList.isEmpty()) {
                return;
            }
            this.A01 = new ArrayList();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(this.A03, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            Future<?> futureSubmit = this.A06.submit(new Runnable() { // from class: X.5KF
                public static final String __redex_internal_original_name = "PushBugReportBuffer$2";

                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                    C1ZK.A03(this, arrayList);
                }
            });
            try {
                futureSubmit.get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
            }
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(1546412791);
        A04();
        C0DX.A09(-2090339995, iA03);
    }
}
