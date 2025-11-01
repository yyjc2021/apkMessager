package p000X;

import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0v3 */
/* loaded from: classes.dex */
public final class C0v3 {
    public static EnumC22360tE A0A;
    public static C0v3 A0B;
    public static Map A0C;
    public long A00;
    public final int A01;
    public final long A02;
    public final C20430po A03;
    public final C0q2 A04;
    public final File A05;
    public final File A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public static final List A0E = AnonymousClass001.A0t();
    public static final Object A0D = AnonymousClass001.A0S();

    @NeverInline
    public C20430po A01() {
        C20430po c20430po = this.A03;
        if (c20430po != null) {
            return c20430po;
        }
        C06D.A03(c20430po, "Did you call SessionManager.init()?");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public File A02() {
        File file = this.A05;
        if (file != null) {
            return file;
        }
        C06D.A03(file, "Did you call SessionManager.init()?");
        throw C0RU.createAndThrow();
    }

    public File[] A05(String str) {
        AbstractC14480df.A01(AbstractC10760Rg.A0Z("getOrderedSessionDirs.", str));
        try {
            File[] fileArrListFiles = this.A06.listFiles(new AnonymousClass186(str, 2));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            } else {
                Arrays.sort(fileArrListFiles, new C270617p(2));
            }
            return fileArrListFiles;
        } finally {
            AbstractC14480df.A00();
        }
    }

    public C0v3(C0q2 c0q2, InterfaceC20660qI interfaceC20660qI, File file, String str, String str2, int i, long j, boolean z) {
        File fileA01;
        A0C = AnonymousClass001.A0w();
        this.A07 = str2;
        this.A06 = file;
        this.A08 = str;
        synchronized (this) {
            File file2 = this.A06;
            String strA0k = AbstractC10760Rg.A0k("sess_", str2, "_");
            File[] fileArrA05 = A05(str2);
            int length = fileArrA05.length;
            String strValueOf = String.valueOf(length >= 1 ? 1 + A00(fileArrA05[length - 1], str2) : 1L);
            StringBuffer stringBuffer = new StringBuffer(AbstractC10760Rg.A0Z("000000000", strValueOf).substring(strValueOf.length()));
            stringBuffer.append("-");
            stringBuffer.append(str);
            fileA01 = AbstractC10760Rg.A01(strA0k, stringBuffer.toString(), file2);
            fileA01.mkdirs();
        }
        this.A05 = fileA01;
        this.A04 = c0q2;
        this.A09 = z;
        this.A01 = i;
        File fileA0F = AnonymousClass001.A0F(fileA01, "state.txt");
        C20670qJ c20670qJAIv = interfaceC20660qI.AIv(fileA0F, 4096);
        this.A03 = new C20430po(c20670qJAIv == null ? new C20670qJ(fileA0F, 4096) : c20670qJAIv);
        this.A00 = SystemClock.uptimeMillis();
        this.A02 = j;
        C21660s1 c21660s1 = C19510oB.A04;
        if (c21660s1 != null) {
            c21660s1.A05 = str;
            c21660s1.A00 = j;
            c21660s1.A0C = fileA01;
        }
        List list = A0E;
        synchronized (list) {
            A0B = this;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C15970gH) it.next()).A00(this);
            }
            list.clear();
        }
    }

    public static long A00(File file, String str) {
        String strReplace = file.getName().replace(AbstractC10760Rg.A0k("sess_", str, "_"), "");
        int iIndexOf = strReplace.indexOf(45);
        if (iIndexOf != -1) {
            strReplace = AnonymousClass001.A0d(strReplace, iIndexOf);
        }
        try {
            return Long.parseLong(strReplace);
        } catch (NumberFormatException e) {
            AbstractC23000uN.A00().C3q("SessMgrSessCount", e, null);
            return 0L;
        }
    }

    public File A03(String str) {
        File[] fileArrA05 = A05(str);
        int length = fileArrA05.length;
        if (length < 2) {
            return null;
        }
        return fileArrA05[length - 2];
    }

    public HashSet A04() {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        File[] fileArrListFiles = this.A06.listFiles(new AnonymousClass184(4));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String strReplaceFirst = file.getName().replaceFirst("session_", "").replaceFirst("sess_", "");
                int iLastIndexOf = strReplaceFirst.lastIndexOf("_");
                if (iLastIndexOf != -1) {
                    hashSetA0x.add(strReplaceFirst.substring(0, iLastIndexOf));
                }
            }
        }
        return hashSetA0x;
    }
}
