package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.dextricks.Constants;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.google.common.p123io.Closeables;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* renamed from: X.Jqt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41873Jqt {
    public final C0M4 A00 = C271818c.A00(16433);

    public static void A00(Context context, Uri uri, File file) {
        if (!DGWRegionHintManager.SERVICE_KEY_MSYS.equals(uri.getScheme())) {
            InputStream inputStreamOpenStream = null;
            try {
                inputStreamOpenStream = C53A.A03(uri) ? new URL(uri.toString()).openStream() : context.getContentResolver().openInputStream(uri);
                A01(file, inputStreamOpenStream);
                if (inputStreamOpenStream != null) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (inputStreamOpenStream != null) {
                    Closeables.A01(inputStreamOpenStream);
                }
            }
        }
        AbstractC93744aC.A17(context);
        String strA00 = ECE.A00(322);
        C4LK c4lk = (C4LK) AbstractC272018e.A05(67727);
        final SettableFuture settableFutureA0f = C18N.A0f();
        c4lk.A01(uri, new InterfaceC44264Ktl() { // from class: X.KAx
            @Override // p000X.InterfaceC44264Ktl
            public final void BwR(InputStream inputStream) {
                SettableFuture settableFuture = settableFutureA0f;
                if (inputStream != null) {
                    settableFuture.set(inputStream);
                } else {
                    settableFuture.setException(AnonymousClass001.A0H("Failed to fetch attachment"));
                }
            }
        });
        try {
            A01(file, (InputStream) settableFutureA0f.get());
        } catch (Throwable th) {
            C18960nH.A0H(strA00, "copyMsysUriIntoFile get inputStream failure", th);
            throw new IOException(th);
        }
    }

    public static void A01(File file, InputStream inputStream) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                if (inputStream != null) {
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused) {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public ListenableFuture A02(Context context, Uri uri, File file) {
        return ((AnonymousClass469) this.A00.get()).submit(new CallableC43217Kaz(2, context, uri, this, file));
    }
}
