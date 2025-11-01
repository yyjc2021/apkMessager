package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: X.1i7 */
/* loaded from: classes2.dex */
public final class C36651i7 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;

    public C36651i7() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A01 = C273518x.A00(65820);
        this.A02 = C273518x.A00(65990);
        this.A03 = C273518x.A00(67163);
        this.A04 = AnonymousClass016.A00(C0RG.A00, new C61762r5(this, 6));
    }

    public static final int A00(File file, File file2) {
        if (!file.exists()) {
            return 6;
        }
        if (C24750yX.areEqual(C1SX.A00(file2), C1SX.A00(file))) {
            return 9;
        }
        if (file2.isDirectory()) {
            return A00(file, AnonymousClass001.A0F(file2, file.getName())) | 32;
        }
        if (file2.isFile() || file2.exists()) {
            return 18;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.isDirectory()) {
            parentFile.mkdirs();
        }
        return file.renameTo(file2) ? 1 : 2;
    }

    private C4F0 A01(C32471a2 c32471a2, C36771iL c36771iL, ImmutableList immutableList, int i) {
        String strA02 = AbstractC36791iN.A02(i);
        if (strA02 == null) {
            throw AnonymousClass001.A0P("Database config id is not a valid database");
        }
        C1S3 c1s3A00 = AbstractC36791iN.A00(i);
        if (c1s3A00 != null && c1s3A00.A02 && c1s3A00.A00) {
            this.A02.A00.get();
            String str = C47D.A02(c32471a2, c1s3A00).A01;
            if (str != null) {
                this.A04.getValue();
                String strA0n = AbstractC10760Rg.A0n("ssus.", str, strA02, '.');
                if (strA0n != null) {
                    strA02 = strA0n;
                }
            }
        }
        if (c36771iL != null) {
            String str2 = c36771iL.A02;
            if (!AbstractC18130li.A0Q(str2) && !str2.equals(strA02)) {
                C0K4 c0k4 = this.A04;
                File file = (File) ((C37391jR) c0k4.getValue()).A01.getValue();
                boolean zExists = new File(file, strA02).exists();
                C37391jR c37391jR = (C37391jR) c0k4.getValue();
                String[] strArr = C37391jR.A03;
                C24750yX.A0G(strArr, 0);
                Iterator it = C09O.A03(C09O.A05(C37461jY.A00, C09O.A0A(new C62012rV(str2, c37391jR, 1), new C268316s(strArr)))).iterator();
                if (zExists) {
                    while (it.hasNext()) {
                        ((C32411Zu) C273418w.A0D(this.A03)).A05((File) it.next());
                    }
                } else {
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        String name = file2.getName();
                        C24750yX.A0C(name);
                        A00(file2, AnonymousClass001.A0F(file, AbstractC18140lj.A0Z(name, str2, strA02)));
                    }
                }
            }
        }
        C4F0 c37521jf = new C37521jf(this.A00, (InterfaceC75613dL) this.A01.A00.get(), c36771iL, immutableList, strA02);
        C1S3 c1s3A002 = AbstractC36791iN.A00(i);
        C24750yX.A0C(c1s3A002);
        if (!c1s3A002.A02) {
            return c37521jf;
        }
        C0M4 c0m4 = this.A02.A00;
        C32471a2 c32471a2A08 = ((C37381jQ) c0m4.get()).A08(c32471a2, strA02, i);
        if (c36771iL == null || !c36771iL.A03) {
            c37521jf = new C37551ji(c37521jf, new C61942rO(i, 1, this, c32471a2A08, c32471a2), new C37541jh(c36771iL, this, immutableList, i));
        }
        C4F0 c4f0 = c37521jf;
        WeakHashMap weakHashMap = ((C37381jQ) c0m4.get()).A02;
        synchronized (weakHashMap) {
            weakHashMap.put(c4f0, strA02);
        }
        return c4f0;
    }

    public final C4F0 A02(FbUserSession fbUserSession, C36771iL c36771iL, ImmutableList immutableList, int i) {
        C24750yX.A0G(immutableList, 1);
        C24750yX.A0G(fbUserSession, 2);
        C1S3 c1s3A00 = AbstractC36791iN.A00(i);
        C24750yX.A0C(c1s3A00);
        if (c1s3A00.A02) {
            C32441Zx.A00.A00(fbUserSession, C32411Zu.A00((C32411Zu) this.A03.A00.get()), ((C32461a0) C272118f.A01(67164)).A00, "FBDatabaseProvider", AbstractC36791iN.A02(i));
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        return A01(new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01), c36771iL, immutableList, i);
    }

    @NeverInline
    public C4F0 A03(C36771iL c36771iL, ImmutableList immutableList, int i) {
        C24750yX.A0G(immutableList, 1);
        return A01(((C32411Zu) C273418w.A0D(this.A03)).A02(), c36771iL, immutableList, i);
    }
}
