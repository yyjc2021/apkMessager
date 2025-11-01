package p000X;

import android.net.Uri;
import com.facebook.storage.cask.fbapps.FBCask;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.52H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C52H {
    public final C52J A00;
    public final C52I A01;
    public final AnonymousClass473 A02;

    public C52H(FBCask fBCask, C1HD c1hd, AnonymousClass473 anonymousClass473) {
        C52I c52i;
        this.A02 = anonymousClass473;
        if (fBCask != null) {
            c52i = new C52I(fBCask, c1hd == null ? new C1HD() : c1hd);
        } else {
            c52i = null;
        }
        this.A01 = c52i;
        this.A00 = new C52J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Uri A00(C52H c52h, byte[] bArr) throws IOException {
        Uri uri;
        String path;
        C52I c52i = c52h.A01;
        if (!AnonymousClass001.A1S(c52i) || bArr == null) {
            return null;
        }
        C7TH c7th = new C7TH();
        c7th.A00 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52J c52j = c52h.A00;
        Uri uri2 = (Uri) c52j.get(c7th);
        if (uri2 == null || (path = uri2.getPath()) == null) {
            uri2 = null;
        } else {
            if (!AnonymousClass001.A1V(path)) {
                c52j.remove(c7th);
            } else if (c52h.A02 != null && !C18N.A1X(C1CO.A03(), 2378182924337942086L)) {
            }
            uri2 = null;
        }
        if (uri2 != null) {
            return uri2;
        }
        Uri uriFromFile = null;
        if (c52i != null) {
            String strA03 = C24750yX.A03(UUID.randomUUID());
            InterfaceC884049y interfaceC884049y = c52i.A01;
            C2OQ c2oq = new C2OQ();
            c2oq.A01(AbstractC47386MhH.A00(2041904105));
            C09370Kj c09370KjA00 = AbstractC47387MhI.A00(interfaceC884049y.AZT(new C2OR(c2oq), 2041904105), strA03);
            if (c09370KjA00.exists()) {
                c09370KjA00.setLastModified(System.currentTimeMillis());
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(c09370KjA00);
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    uriFromFile = Uri.fromFile(c09370KjA00);
                    uri = uriFromFile;
                } finally {
                }
            } catch (IOException unused) {
                uri = null;
            }
        } else {
            uri = uriFromFile;
        }
        if (uriFromFile == null) {
            return uri;
        }
        C7TH c7th2 = new C7TH();
        c7th2.A00 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c52j.put(c7th2, uriFromFile);
        return uriFromFile;
    }
}
