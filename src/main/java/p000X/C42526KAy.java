package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KAy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42526KAy implements InterfaceC44264Ktl {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41996JtR A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ boolean A06;

    public C42526KAy(Context context, Uri uri, FbUserSession fbUserSession, C41996JtR c41996JtR, String str, Function1 function1, boolean z) {
        this.A03 = c41996JtR;
        this.A06 = z;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = uri;
        this.A04 = str;
        this.A05 = function1;
    }

    @Override // p000X.InterfaceC44264Ktl
    public void BwR(InputStream inputStream) throws Throwable {
        boolean z;
        C41996JtR c41996JtR;
        Context context;
        if (inputStream != null) {
            c41996JtR = this.A03;
            z = this.A06;
            FbUserSession fbUserSession = this.A02;
            context = this.A00;
            Uri uri = this.A01;
            String str = this.A04;
            Function1 function1 = this.A05;
            File fileA08 = ((L9S) C273418w.A0D(c41996JtR.A08)).A08(C0RG.A00, "backing_file_copy", ".tmp");
            if (fileA08 != null) {
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileA08);
                        try {
                            AbstractC112445Ot.A00(inputStream, fileOutputStream2);
                            C41996JtR.A00(context, uri, fbUserSession, new L9Q(fileA08, true), c41996JtR, str, function1, z, true);
                            fileOutputStream2.close();
                            return;
                        } catch (IOException e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            C18960nH.A0H("SaveToGalleryDownloader", "Failed to save video file", e);
                            if (!z) {
                                C41996JtR.A03(context, c41996JtR);
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            fileOutputStream.close();
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 == 0) {
                        throw th;
                    }
                }
            }
        } else {
            z = this.A06;
            c41996JtR = this.A03;
            context = this.A00;
        }
        if (z) {
            return;
        }
        C41996JtR.A03(context, c41996JtR);
    }
}
