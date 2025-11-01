package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3OH */
/* loaded from: classes2.dex */
public final class C3OH implements CallerContextable {
    public static final String __redex_internal_original_name = "FrescoWebpTranscoder";
    public final L9S A00;
    public final CallerContext A01 = CallerContext.A06(C3OH.class);
    public final C2DT A02;

    public C3OH() {
        L9S l9s = (L9S) C272118f.A01(131280);
        this.A02 = (C2DT) C272118f.A01(32785);
        this.A00 = l9s;
    }

    public static final void A00(File file, InputStream inputStream) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
            try {
                C0DY.A00(inputStream, bufferedOutputStream2);
                bufferedOutputStream2.flush();
                AbstractC27591Ad.A00(bufferedOutputStream2, false);
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                AbstractC27591Ad.A00(bufferedOutputStream, true);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void A01(BufferedInputStream bufferedInputStream, File file, Integer num) throws Throwable {
        C54342bY c54342bY;
        C24750yX.A0G(num, 2);
        C2Da c2DaA01 = ((C2E4) C2E4.A04.getValue()).A01(bufferedInputStream);
        if (c2DaA01 == C2E0.A0D || !((c2DaA01 == C2E0.A0C || c2DaA01 == C2E0.A0A || c2DaA01 == C2E0.A0B) && (!AbstractC54362ba.A00))) {
            A00(file, bufferedInputStream);
            return;
        }
        File fileA08 = this.A00.A08(num, "twebp", "tmp");
        if (fileA08 == null) {
            throw AnonymousClass001.A0H("Input file null");
        }
        A00(fileA08, bufferedInputStream);
        Uri uri = C0CP.A00;
        C2CD c2cdA00 = C2CD.A00(Uri.fromFile(fileA08));
        if (c2cdA00 == null) {
            throw AnonymousClass001.A0H("Could not create image request");
        }
        AbstractC29761Kr abstractC29761KrA08 = this.A02.A08(null, c2cdA00, this.A01);
        try {
            try {
                C2D2 c2d2 = (C2D2) AbstractC40378JBv.A00(abstractC29761KrA08, TimeUnit.MILLISECONDS, -1L);
                if (c2d2 == null || !c2d2.A0A()) {
                    throw AnonymousClass001.A0H("Returned result is not valid");
                }
                InterfaceC76753fy interfaceC76753fy = (InterfaceC76753fy) c2d2.A09();
                C54342bY c54342bY2 = null;
                try {
                    c54342bY = new C54342bY(interfaceC76753fy);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    A00(file, c54342bY);
                    AbstractC27591Ad.A01(c54342bY);
                } catch (Throwable th2) {
                    th = th2;
                    c54342bY2 = c54342bY;
                    AbstractC27591Ad.A01(c54342bY2);
                }
            } catch (Throwable th3) {
            }
        } finally {
            abstractC29761KrA08.AGF();
            fileA08.delete();
        }
    }
}
