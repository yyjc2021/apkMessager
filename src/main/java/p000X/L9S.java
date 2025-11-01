package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.tempfile.TempFileDelayedWorker;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes9.dex */
public final class L9S {
    public static final L9R A0C = L9R.ONE_DAY;
    public NGM A00;
    public NGM A01;
    public NGM A02;
    public Map A03;
    public NGM A04;
    public Optional A05;
    public Optional A06;
    public final C0M4 A0B = C271818c.A00(49598);
    public final C0M4 A0A = C271818c.A00(131198);
    public final Context A07 = C18P.A0H();
    public final C0M4 A09 = C271918d.A00(131964);
    public final C0M4 A08 = C271818c.A00(131136);

    public L9S() {
        Absent absent = Absent.INSTANCE;
        this.A06 = absent;
        this.A05 = absent;
        this.A03 = new EnumMap(L9R.class);
    }

    private NGM A00() {
        if (!this.A05.isPresent()) {
            C0M4 c0m4 = this.A09;
            c0m4.get();
            synchronized (C0RC.class) {
            }
            this.A05 = new Present(A04(c0m4, AnonymousClass001.A0F(Environment.getExternalStorageDirectory(), "fb_temp_old")));
        }
        return (NGM) this.A05.get();
    }

    private NGM A01() {
        if (!this.A06.isPresent()) {
            C0M4 c0m4 = this.A09;
            c0m4.get();
            c0m4.get();
            synchronized (C0RC.class) {
            }
            this.A06 = new Present(A04(c0m4, AnonymousClass001.A0F(AnonymousClass001.A0F(Environment.getExternalStorageDirectory(), (String) this.A0A.get()), "fb_temp")));
        }
        return (NGM) this.A06.get();
    }

    private NGM A02() {
        NGM ngm = this.A04;
        if (ngm != null) {
            return ngm;
        }
        NGM ngmA04 = A04(this.A09, ((C46H) this.A08.get()).AZS(1734111267));
        this.A04 = ngmA04;
        return ngmA04;
    }

    public static NGM A03(L9R l9r, L9S l9s, Integer num) {
        if (num == C0RG.A00) {
            return l9s.A02();
        }
        if (num == C0RG.A01) {
            C1BN.A0B();
            return l9s.A01();
        }
        if (num != C0RG.A0C) {
            throw new IllegalArgumentException();
        }
        Map map = l9s.A03;
        if (map.get(l9r) == null) {
            File fileAZS = ((C46H) l9s.A08.get()).AZS(1224554173);
            StringBuilder sbA0o = AnonymousClass001.A0o("fb_temp");
            if (l9r != A0C) {
                sbA0o.append("_");
                sbA0o.append(l9r.mFileDirSuffix);
            }
            C0M4 c0m4 = l9s.A09;
            c0m4.get();
            c0m4.get();
            map.put(l9r, A04(c0m4, AnonymousClass001.A0F(AnonymousClass001.A0F(fileAZS, (String) l9s.A0A.get()), sbA0o.toString())));
        }
        Object obj = map.get(l9r);
        Preconditions.checkNotNull(obj);
        return (NGM) obj;
    }

    public static NGM A04(C0M4 c0m4, File file) {
        return new NGM((C48222MwI) c0m4.get(), file);
    }

    private void A05(L9R l9r) {
        ((C104874vn) this.A0B.get()).A01(TempFileDelayedWorker.class, TimeUnit.SECONDS.convert(l9r.mLengthMs, TimeUnit.MILLISECONDS));
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File A06(L9R l9r, Integer num, String str, String str2) {
        boolean z;
        File fileA0F;
        String strA0Z = str2;
        String str3 = str;
        if (num != C0RG.A0C) {
            z = l9r == A0C;
        }
        Preconditions.checkArgument(z, "%s privacy can only use DEFAULT_TTL as retention", num.intValue() != 0 ? "PREFER_PERSISTENT_PRIVATE_STORAGE" : "REQUIRE_PRIVATE");
        A05(l9r);
        NGM ngmA03 = A03(l9r, this, num);
        if (NGM.A00(ngmA03)) {
            String strA0w = "";
            if (str == null || AbstractC22358AkJ.A06(str3.trim()) == 0) {
                str3 = "";
            }
            if (str2 == null || AbstractC22358AkJ.A06(strA0Z.trim()) == 0) {
                strA0Z = ".tmp";
            } else if (!strA0Z.startsWith(".")) {
                strA0Z = AbstractC10760Rg.A0Z(".", strA0Z);
            }
            do {
                try {
                    strA0w = AbstractC10760Rg.A0w(str3, "_", strA0Z, System.currentTimeMillis(), AbstractC09130Jc.A00());
                    C0MD c0md = new C0MD();
                    File file = ngmA03.A01;
                    c0md.A0E(ngmA03.A00, file, strA0w);
                    File parentFile = c0md.A0A().getParentFile();
                    if (parentFile == null) {
                        parentFile = file;
                    }
                    fileA0F = AnonymousClass001.A0F(parentFile, strA0w);
                } catch (IOException e) {
                    if (C18N.A1X(C1CO.A03(), 72341564390644928L)) {
                        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) AbstractC272018e.A05(66216)).ACl("unable to create temp file", 817903398);
                        interfaceC09250JqACl.CxF(e);
                        File file2 = ngmA03.A01;
                        interfaceC09250JqACl.A8c("directoryName", file2.toString());
                        interfaceC09250JqACl.A8c("fileName", strA0w);
                        interfaceC09250JqACl.A8d("DirectoryWritePermission", file2.canWrite());
                        interfaceC09250JqACl.A8b("directoryUsableSpace", file2.getUsableSpace());
                        interfaceC09250JqACl.A8b("directoryFreeSpace", file2.getFreeSpace());
                        interfaceC09250JqACl.A8b("directoryTotalSpace", file2.getTotalSpace());
                        interfaceC09250JqACl.report();
                    }
                    C18960nH.A08(NGM.class, "Error occurred when creating the temporary file %s in directory %s.", e, strA0w, ngmA03.A01.getName());
                }
            } while (!fileA0F.createNewFile());
            return fileA0F;
        }
        return null;
    }

    public File A07(L9R l9r, Integer num, String str, String str2) {
        AbstractC93764aE.A0i();
        return A06(l9r, num, str, str2);
    }

    @NeverInline
    public File A08(Integer num, String str, String str2) {
        L9R l9r = A0C;
        AbstractC93764aE.A0i();
        return A06(l9r, num, str, str2);
    }

    public File A09(Integer num, String str, String str2, String str3) {
        File fileA0F;
        AbstractC93764aE.A0i();
        L9R l9r = A0C;
        num.intValue();
        A05(l9r);
        NGM ngmA03 = A03(l9r, this, num);
        if (!NGM.A00(ngmA03)) {
            return null;
        }
        String strA0k = "";
        if (str == null || AbstractC22358AkJ.A06(str.trim()) == 0) {
            str = "";
        }
        if (str2 == null || AbstractC22358AkJ.A06(str2.trim()) == 0) {
            str2 = ".tmp";
        }
        do {
            try {
                strA0k = AbstractC10760Rg.A0k(str, str3, str2);
                C0MD c0md = new C0MD();
                File file = ngmA03.A01;
                c0md.A0E(ngmA03.A00, file, strA0k);
                File parentFile = c0md.A0A().getParentFile();
                if (parentFile == null) {
                    parentFile = file;
                }
                fileA0F = AnonymousClass001.A0F(parentFile, strA0k);
                if (ngmA03.A03(fileA0F)) {
                    break;
                }
            } catch (IOException e) {
                C18960nH.A08(NGM.class, AbstractC10760Rg.A12("Error occurred when creating the temporary file ", strA0k, " in directory ", ngmA03.A01.getName(), "."), e, C18N.A1Z());
                return null;
            }
        } while (!fileA0F.createNewFile());
        return fileA0F;
    }

    public void A0A() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        boolean zA02 = Build.VERSION.SDK_INT < 30 ? false | A01().A02(A0C.mLengthMs) : false;
        NGM ngmA02 = A02();
        L9R l9r = A0C;
        boolean zA022 = ngmA02.A02(l9r.mLengthMs) | zA02;
        NGM ngmA04 = this.A01;
        if (ngmA04 == null) {
            Context context = this.A07;
            C0M4 c0m4 = this.A09;
            c0m4.get();
            ngmA04 = A04(c0m4, AnonymousClass001.A0F(context.getCacheDir(), "fb_temp_old"));
            this.A01 = ngmA04;
        }
        if (zA022 | ngmA04.A02(l9r.mLengthMs) | A00().A02(l9r.mLengthMs)) {
            hashSetA0x.add(l9r);
        }
        C272118f.A01(131140);
        Map map = this.A03;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            L9R l9r2 = (L9R) itA0v.next();
            Object obj = map.get(l9r2);
            Preconditions.checkNotNull(obj);
            if (((NGM) obj).A02(l9r2.mLengthMs)) {
                hashSetA0x.add(l9r2);
            }
        }
        Iterator it = hashSetA0x.iterator();
        while (it.hasNext()) {
            A05((L9R) it.next());
        }
    }

    public void A0B(String str) {
        C1BN.A0B();
        if (Build.VERSION.SDK_INT < 30) {
            A01().A01(str);
        }
        A02().A01(str);
        NGM ngmA04 = this.A02;
        if (ngmA04 == null) {
            ngmA04 = A04(this.A09, ((C46H) this.A08.get()).AZS(1224554173));
            this.A02 = ngmA04;
        }
        ngmA04.A01(str);
        NGM ngmA042 = this.A00;
        if (ngmA042 == null) {
            ngmA042 = A04(this.A09, ((C46H) this.A08.get()).AZS(299406435));
            this.A00 = ngmA042;
        }
        ngmA042.A01(str);
        NGM ngmA043 = this.A01;
        if (ngmA043 == null) {
            Context context = this.A07;
            C0M4 c0m4 = this.A09;
            c0m4.get();
            ngmA043 = A04(c0m4, AnonymousClass001.A0F(context.getCacheDir(), "fb_temp_old"));
            this.A01 = ngmA043;
        }
        ngmA043.A01(str);
        A00().A01(str);
        Iterator itA0u = C18O.A0u(this.A03);
        while (itA0u.hasNext()) {
            ((NGM) itA0u.next()).A01(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0036 A[LOOP:0: B:61:0x0008->B:73:0x0036, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0C(FbUserSession fbUserSession, File file) {
        loop0: for (Integer num : C0RG.A00(3)) {
            if (num == C0RG.A0C) {
                Iterator itA0u = C18O.A0u(this.A03);
                while (itA0u.hasNext()) {
                    if (((NGM) itA0u.next()).A03(file)) {
                        break loop0;
                    }
                }
                if (A03(A0C, this, num).A03(file)) {
                }
            } else if (A03(A0C, this, num).A03(file)) {
            }
            return true;
        }
        N22 n22 = (N22) C1C7.A04(fbUserSession, 114893);
        File parentFile = ((C46437M1a) n22.A02.get()).A01(n22.A01, 594169501).getParentFile();
        File parentFile2 = file.getParentFile();
        return parentFile2 != null && parentFile2.equals(parentFile) && file.exists();
    }
}
