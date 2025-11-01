package p000X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.L9b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44863L9b implements InterfaceC162827jS {
    public final L9W A00;
    public final /* synthetic */ C6UY A01;

    public C44863L9b(L9W l9w, C6UY c6uy) {
        this.A01 = c6uy;
        this.A00 = l9w;
    }

    @Override // p000X.InterfaceC162827jS
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        C24750yX.A0G(inputStream, 0);
        try {
            C6UZ c6uz = this.A01.A02;
            L9W l9w = this.A00;
            c6uz.A00(l9w, inputStream);
            C114045Wp c114045Wp = (C114045Wp) ((L8R) c6uz).A01.BAh(l9w.A00());
            Uri uriFromFile = c114045Wp != null ? Uri.fromFile(c114045Wp.A00) : null;
            if (uriFromFile != null) {
                return uriFromFile;
            }
            throw AnonymousClass001.A0O();
        } finally {
            inputStream.close();
        }
    }
}
