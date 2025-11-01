package p000X;

import android.os.SystemClock;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.UUID;

/* renamed from: X.4dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95354dM extends AbstractC64442vy {
    public final int A00;
    public final C40X A01;
    public final File A02;
    public final String A03;

    @NeverInline
    public C95354dM(C1MS c1ms, C94954cU c94954cU, C40X c40x, AnonymousClass067 anonymousClass067, File file, int i, int i2, int i3, int i4) {
        super(c1ms, c94954cU, anonymousClass067, i, i2, i3);
        this.A02 = file;
        this.A01 = c40x;
        this.A03 = UUID.randomUUID().toString();
        this.A00 = i4;
    }

    private C98884jh A00(C42L c42l, File file) throws IOException {
        if (file.getParentFile().isDirectory() || file.getParentFile().mkdirs()) {
            return new C98884jh(c42l, this, file);
        }
        throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "Unable to create parent directories for: ", AnonymousClass001.A0k()));
    }

    @Override // p000X.AbstractC64442vy
    public /* bridge */ /* synthetic */ AbstractC64462w0 A03(AbstractC64462w0 abstractC64462w0, String str) throws IOException {
        long jElapsedRealtime;
        C98884jh c98884jhA00;
        int i = 0;
        do {
            int i2 = this.A00;
            if (i >= i2) {
                throw new C160127ey(AbstractC10760Rg.A0i("Failed to lock batch file after ", " attempts", i));
            }
            File file = this.A02;
            String str2 = str;
            if (str == null) {
                str2 = StrictModeDI.empty;
            }
            File file2 = new File(file, str2);
            String str3 = this.A03;
            File file3 = new File(new File(file2, String.valueOf(C77303iP.A00() / C77303iP.A00)), String.valueOf(C77303iP.A00() / C77303iP.A01));
            synchronized (C77303iP.class) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            File file4 = new File(file3, AbstractC10760Rg.A15("batch-", String.valueOf(jElapsedRealtime), "-", str3, "-", Integer.toString(C77303iP.A02.getAndIncrement()), ".json"));
            if (abstractC64462w0 != null && file4.getCanonicalPath().equals(((C98884jh) abstractC64462w0).A00.getCanonicalPath())) {
                file4 = AnonymousClass001.A0G(AbstractC10760Rg.A0k(AnonymousClass001.A0d(file4.getCanonicalPath(), r4.length() - 5), "-1", ".json"));
            }
            C42L c42lA02 = this.A01.A02(file4);
            c98884jhA00 = null;
            try {
                if (c42lA02.A0A(this)) {
                    try {
                        try {
                            c98884jhA00 = A00(c42lA02, file4);
                        } catch (FileNotFoundException unused) {
                            c98884jhA00 = A00(c42lA02, file4);
                        }
                        Iterator it = this.A09.iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                    } catch (Throwable th) {
                        c42lA02.A06(this);
                        throw th;
                    }
                } else {
                    if (i >= i2) {
                        C18960nH.A0O("EventBatchFileStore", "Couldn't lock newly created file. File name: %s, length: %d, path: %s, lockname: %s, %s, %s", file4.getName(), Long.valueOf(file4.length()), file.getCanonicalPath(), c42lA02.A00(), c42lA02.toString(), toString());
                    }
                    c42lA02.A05();
                }
                i++;
            } finally {
            }
        } while (c98884jhA00 == null);
        return c98884jhA00;
    }

    @Override // p000X.AbstractC64442vy
    public /* bridge */ /* synthetic */ Object A04() {
        AbstractC64462w0 abstractC64462w0 = super.A02;
        if (abstractC64462w0 == null) {
            return null;
        }
        return ((C98884jh) abstractC64462w0).A00;
    }
}
