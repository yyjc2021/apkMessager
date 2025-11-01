package p000X;

import android.util.Base64;
import com.facebook.acra.anr.SigquitRecord;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.03y */
/* loaded from: classes.dex */
public final class C060003y {
    public int A00;
    public int A01;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public C0FD A0C;
    public C0FD A0D;
    public AnonymousClass048 A0E;
    public File A0F;
    public Long A0G;
    public Long A0H;
    public Long A0I;
    public Long A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public Long A0W;
    public Long A0X;
    public Long A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public boolean A0c;
    public final C0v3 A0d;
    public final InterfaceC12750aj A0f;
    public final InterfaceC12750aj A0g;
    public final InterfaceC12750aj A0h;
    public final List A0e = new ArrayList();
    public int A02 = 0;

    /* JADX WARN: Removed duplicated region for block: B:129:0x0050 A[Catch: all -> 0x01fa, TryCatch #4 {all -> 0x01fa, blocks: (B:106:0x0006, B:108:0x000a, B:110:0x000e, B:112:0x0012, B:114:0x001c, B:115:0x0020, B:119:0x002e, B:127:0x004a, B:124:0x003b, B:123:0x0038, B:126:0x003d, B:131:0x0054, B:133:0x0058, B:129:0x0050, B:128:0x004e, B:135:0x005b, B:137:0x0075, B:139:0x007e, B:141:0x0087, B:144:0x00b5, B:143:0x00ae, B:145:0x00b8, B:148:0x00c0, B:150:0x0170, B:151:0x0179, B:153:0x0192, B:154:0x019b, B:156:0x019f, B:157:0x01a8, B:159:0x01ac, B:160:0x01b7, B:162:0x01bb, B:163:0x01c0, B:165:0x01c4, B:166:0x01c9, B:168:0x01cd, B:169:0x01d6, B:170:0x01dd, B:172:0x01e3), top: B:198:0x0006, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0058 A[Catch: all -> 0x01fa, TryCatch #4 {all -> 0x01fa, blocks: (B:106:0x0006, B:108:0x000a, B:110:0x000e, B:112:0x0012, B:114:0x001c, B:115:0x0020, B:119:0x002e, B:127:0x004a, B:124:0x003b, B:123:0x0038, B:126:0x003d, B:131:0x0054, B:133:0x0058, B:129:0x0050, B:128:0x004e, B:135:0x005b, B:137:0x0075, B:139:0x007e, B:141:0x0087, B:144:0x00b5, B:143:0x00ae, B:145:0x00b8, B:148:0x00c0, B:150:0x0170, B:151:0x0179, B:153:0x0192, B:154:0x019b, B:156:0x019f, B:157:0x01a8, B:159:0x01ac, B:160:0x01b7, B:162:0x01bb, B:163:0x01c0, B:165:0x01c4, B:166:0x01c9, B:168:0x01cd, B:169:0x01d6, B:170:0x01dd, B:172:0x01e3), top: B:198:0x0006, inners: #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0242 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C060003y c060003y) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        C19700oY c19700oY = new C19700oY(null);
        try {
            str = c060003y.A0Q;
        } catch (Throwable th) {
            AbstractC23000uN.A00().C3q("AnrDataSaveReport", th, null);
            c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
        }
        if (str == null) {
            String string = c060003y.A0M;
            if (string != null) {
                c060003y.A0Q = string;
                str = c060003y.A0Q;
                if (str == null) {
                    if (c060003y.A0R) {
                        c060003y.A0F = null;
                        return;
                    }
                }
            } else {
                String str2 = c060003y.A0N;
                if (str2 != null) {
                    File fileA0G = AnonymousClass001.A0G(str2);
                    if (fileA0G.exists()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        try {
                            BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0G);
                            while (true) {
                                try {
                                    String line = bufferedReaderA0E.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        AnonymousClass001.A1I(sbA0k, line);
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        bufferedReaderA0E.close();
                                    } catch (Throwable th3) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    }
                                    throw th2;
                                }
                            }
                            bufferedReaderA0E.close();
                            string = sbA0k.toString();
                            c060003y.A0Q = string;
                            str = c060003y.A0Q;
                            if (str == null) {
                            }
                        } catch (IOException e) {
                            str = null;
                            AbstractC23000uN.A00().C3q("AnrDataGetTrace", e, null);
                            c060003y.A0Q = null;
                        }
                    } else {
                        str = c060003y.A0Q;
                        if (str == null) {
                        }
                    }
                    if (c060003y.A0R) {
                    }
                }
            }
            if (c060003y.A0F == null) {
                try {
                    Properties properties = new Properties();
                    c19700oY.A0D(properties);
                    FileOutputStream fileOutputStream = new FileOutputStream(c060003y.A0F);
                    try {
                        properties.store(fileOutputStream, "no pool");
                        fileOutputStream.close();
                        return;
                    } finally {
                    }
                } catch (IOException e2) {
                    AbstractC23000uN.A02("lacrima", "Could not save ANR report file", e2).C3q("AnrSaveProp", e2, null);
                    return;
                }
            }
            return;
        }
        C0v3 c0v3 = c060003y.A0d;
        c060003y.A0F = AnonymousClass001.A0F(c0v3.A02(), AbstractC10760Rg.A0i("anr_report_", ".dmp", c060003y.A02));
        if (!c060003y.A0R) {
            c19700oY.A0A(AbstractC19630oQ.A9C, "true");
        }
        if (str != null) {
            ReportFieldString reportFieldString = AbstractC19630oQ.A9z;
            String strEncodeToString = null;
            if (str.length() != 0) {
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    C24750yX.A0D(charset);
                    byte[] bytes = str.getBytes(charset);
                    C24750yX.A0C(bytes);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(bytes);
                    gZIPOutputStream.close();
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (IOException e3) {
                    C18960nH.A0Q("ReportFieldHelper", e3, "Failed to compress string");
                }
            }
            c19700oY.A0A(reportFieldString, strEncodeToString);
        }
        c19700oY.A0A(AbstractC19630oQ.A4Q, c060003y.A0V ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        long j = c060003y.A04;
        long j2 = j - c0v3.A02;
        C19700oY.A02(AbstractC19630oQ.A0r, c19700oY, j);
        C19700oY.A02(AbstractC19630oQ.A0w, c19700oY, j2);
        c19700oY.A0A(AbstractC19630oQ.A42, Boolean.toString(c060003y.A0U));
        C19700oY.A02(AbstractC19630oQ.A0t, c19700oY, c060003y.A00);
        C19700oY.A02(AbstractC19630oQ.A0u, c19700oY, c060003y.A05);
        c19700oY.A07(AbstractC19630oQ.A00, c060003y.A0S);
        c19700oY.A07(AbstractC19630oQ.A01, c060003y.A0T);
        c19700oY.A09(AbstractC19630oQ.A0z, c060003y.A0H);
        c19700oY.A09(AbstractC19630oQ.A0y, c060003y.A0G);
        c19700oY.A09(AbstractC19630oQ.A19, c060003y.A0J);
        c19700oY.A09(AbstractC19630oQ.A18, c060003y.A0I);
        c19700oY.A0A(AbstractC19630oQ.A4J, c060003y.A0P);
        c19700oY.A0A(AbstractC19630oQ.A4I, c060003y.A0O);
        C19700oY.A02(AbstractC19630oQ.A0o, c19700oY, c060003y.A03);
        C19700oY.A02(AbstractC19630oQ.A13, c19700oY, c060003y.A09);
        C19700oY.A02(AbstractC19630oQ.A12, c19700oY, c060003y.A01);
        C19700oY.A02(AbstractC19630oQ.A14, c19700oY, c060003y.A0A);
        C19700oY.A02(AbstractC19630oQ.A0x, c19700oY, c060003y.A06);
        C19700oY.A02(AbstractC19630oQ.A11, c19700oY, c060003y.A08);
        C19700oY.A02(AbstractC19630oQ.A10, c19700oY, c060003y.A07);
        c19700oY.A0A(AbstractC19630oQ.AAZ, c060003y.A0b);
        c19700oY.A0A(AbstractC19630oQ.A3s, c060003y.A0a);
        c19700oY.A0A(AbstractC19630oQ.A3o, c060003y.A0Z);
        AnonymousClass048 anonymousClass048 = c060003y.A0E;
        if (anonymousClass048 != null) {
            c19700oY.A0A(AbstractC19630oQ.A4G, anonymousClass048.name());
        }
        c19700oY.A0A(AbstractC19630oQ.A4z, c060003y.A0L);
        c19700oY.A0A(AbstractC19630oQ.A7Q, c060003y.A0K);
        C19700oY.A02(AbstractC19630oQ.A15, c19700oY, c060003y.A0B);
        C0FD c0fd = c060003y.A0C;
        if (c0fd != null) {
            c19700oY.A0A(AbstractC19630oQ.A5M, c0fd.A00());
        }
        C0FD c0fd2 = c060003y.A0D;
        if (c0fd2 != null) {
            c19700oY.A0A(AbstractC19630oQ.A5N, c0fd2.A00());
        }
        if (c060003y.A0c) {
            c19700oY.A0A(AbstractC19630oQ.A4E, SigquitRecord.getRecordsJson(c060003y.A0H));
        }
        Long l = c060003y.A0W;
        if (l != null) {
            c19700oY.A09(AbstractC19630oQ.A16, l);
        }
        Long l2 = c060003y.A0X;
        if (l2 != null) {
            c19700oY.A09(AbstractC19630oQ.A17, l2);
        }
        Long l3 = c060003y.A0Y;
        if (l3 != null) {
            c19700oY.A0A(AbstractC19630oQ.A4F, l3.toString());
        }
        Iterator it = c060003y.A0e.iterator();
        int i = 0;
        while (it.hasNext()) {
            c19700oY.A0C(AbstractC10760Rg.A0V(AbstractC19630oQ.A48.name, i), AnonymousClass001.A0h(it));
            i++;
        }
        if (c060003y.A0F == null) {
        }
    }

    public C060003y(C0v3 c0v3, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3) {
        this.A0d = c0v3;
        this.A0h = interfaceC12750aj;
        this.A0g = interfaceC12750aj2;
        this.A0f = interfaceC12750aj3;
        File file = c0v3.A05;
        this.A0F = new File(file == null ? c0v3.A02() : file, AbstractC10760Rg.A0i("anr_report_", ".dmp", 0));
    }

    public void A01(C0FD c0fd, C0FD c0fd2, AnonymousClass048 anonymousClass048, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str, String str2, String str3, String str4, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        this.A0B = -1L;
        this.A0e.clear();
        this.A03 = -1L;
        this.A06 = -1L;
        this.A09 = -1L;
        this.A01 = 0;
        this.A07 = -1L;
        this.A0O = null;
        this.A0P = null;
        this.A08 = -1L;
        this.A0L = str;
        this.A0K = str2;
        this.A00 = i;
        this.A0S = z2;
        this.A0T = z3;
        this.A0U = z;
        this.A04 = j;
        this.A05 = j2;
        this.A0H = l;
        this.A0G = l2;
        this.A0J = l3;
        this.A0I = l4;
        this.A0M = str3;
        this.A0N = str4;
        this.A0Q = null;
        this.A0C = c0fd;
        this.A0D = c0fd2;
        this.A0V = z4;
        this.A0c = z5;
        this.A0b = InterfaceC12750aj.A00(this.A0h);
        this.A0a = InterfaceC12750aj.A00(this.A0g);
        this.A0Z = InterfaceC12750aj.A00(this.A0f);
        this.A0R = true;
        this.A0E = anonymousClass048;
        this.A0W = l5;
        this.A0X = l6;
        this.A0Y = l7;
        A00(this);
    }
}
