package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0uS */
/* loaded from: classes.dex */
public final class C23050uS {
    public static String A07;
    public final C0v3 A00;
    public final File A01;
    public final List A02;
    public final Set A03;
    public final boolean A04;
    public final C20880qi A05;
    public final boolean A06;
    public static final File[] A09 = new File[0];
    public static final Object A08 = AnonymousClass001.A0S();

    public static void A00(EnumC20320pd enumC20320pd, C23050uS c23050uS, File file, File file2) {
        AbstractC14480df.A01(AbstractC10760Rg.A0Z("maybeAssembleReport.", enumC20320pd.name()));
        try {
            synchronized (A08) {
                List<AbstractC23080uV> list = c23050uS.A02;
                list.size();
                for (AbstractC23080uV abstractC23080uV : list) {
                    file.getName();
                    if (file2 != null) {
                        file2.getName();
                    }
                    abstractC23080uV.A04(enumC20320pd, file, file2);
                }
                AbstractC060504l.A00(file, "mixers");
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    @NeverInline
    public static boolean A01(File file, String str) {
        boolean zA1R;
        synchronized (A08) {
            zA1R = AnonymousClass001.A1R(file, AbstractC10760Rg.A0Z(str, "_done"));
        }
        return zA1R;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00a4 A[Catch: all -> 0x0152, Merged into TryCatch #3 {all -> 0x0155, blocks: (B:91:0x0005, B:92:0x0007, B:152:0x0154, B:93:0x0008, B:112:0x007c, B:114:0x008f, B:115:0x0095, B:117:0x009a, B:119:0x00a4, B:120:0x00b2, B:121:0x00b7, B:123:0x00c3, B:127:0x00d1, B:129:0x00da, B:131:0x00e2, B:133:0x00ec, B:135:0x00f6, B:137:0x0100, B:139:0x010a, B:142:0x0146, B:141:0x0130, B:148:0x014e, B:149:0x0151, B:94:0x000d, B:95:0x0024, B:97:0x002a, B:108:0x0073, B:110:0x0078, B:111:0x007b, B:146:0x014c), top: B:161:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C19700oY c19700oY, File file, String str, List list) {
        File fileA0F;
        FileInputStream fileInputStream;
        AbstractC14480df.A01("combineIntoReport");
        try {
            synchronized (A08) {
                AbstractC14480df.A01("combineIntoProperties");
                try {
                    file.getName();
                    Collections.sort(list, new C270617p(1));
                    Properties properties = new Properties();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        AbstractC14480df.A01(AbstractC10760Rg.A0Z("include property file: ", file2.getName()));
                        Properties properties2 = new Properties();
                        try {
                            try {
                                fileInputStream = new FileInputStream(file2);
                            } catch (IOException | IllegalArgumentException e) {
                                C18960nH.A0N("lacrima", "Could not read property file %s", file2.getName(), e);
                                AbstractC23000uN.A00().C3q("AssemblerReadPropFile", e, null);
                            }
                            try {
                                properties2.load(fileInputStream);
                                properties.putAll(properties2);
                                fileInputStream.close();
                                AbstractC14480df.A00();
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                }
                                throw th;
                            }
                        } finally {
                        }
                    }
                    AbstractC14480df.A00();
                    if ("true".equals(properties.getProperty(AbstractC19630oQ.A03.name))) {
                        try {
                            AnonymousClass001.A0F(file, "_foreground").createNewFile();
                        } catch (IOException e2) {
                            C18960nH.A0H("lacrima", "Failed to save FG flag", e2);
                            InterfaceC22950uI.A01("Failed to save FG flag", e2);
                        }
                        if (c19700oY != null) {
                            properties.put(AbstractC19630oQ.A9d.name, file.getName());
                            c19700oY.A0D(properties);
                        }
                        fileA0F = AnonymousClass001.A0F(file, str);
                        try {
                            C20880qi c20880qi = this.A05;
                            EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                            c20880qi.A02(fileA0F, (!str.startsWith(enumC20320pd.prefix) || str.contains(EnumC22360tE.A0C.mName)) ? "reports" : null, properties, this.A06);
                            if (AbstractC22980uL.A04 && str.startsWith(enumC20320pd.prefix) && (str.contains(EnumC22360tE.A0E.mName) || str.contains(EnumC22360tE.A0M.mName) || str.contains(EnumC22360tE.A03.mName) || str.contains(EnumC22360tE.A0V.mName))) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.put("report_name", str);
                                mapA0w.put("report_size", String.valueOf(fileA0F.length()));
                                mapA0w.put("report_id", file.getName());
                                AbstractC22980uL.A00("report_assembled", mapA0w);
                            }
                        } catch (IOException e3) {
                            C18960nH.A0N("lacrima", "Assembling report failed: %s %s", file.getName(), str, e3);
                            AbstractC23000uN.A00().C3q("AssembleFail", e3, null);
                        }
                    } else {
                        if (c19700oY != null) {
                        }
                        fileA0F = AnonymousClass001.A0F(file, str);
                        C20880qi c20880qi2 = this.A05;
                        EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
                        c20880qi2.A02(fileA0F, (!str.startsWith(enumC20320pd2.prefix) || str.contains(EnumC22360tE.A0C.mName)) ? "reports" : null, properties, this.A06);
                        if (AbstractC22980uL.A04) {
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            mapA0w2.put("report_name", str);
                            mapA0w2.put("report_size", String.valueOf(fileA0F.length()));
                            mapA0w2.put("report_id", file.getName());
                            AbstractC22980uL.A00("report_assembled", mapA0w2);
                        }
                    }
                } finally {
                }
            }
        } finally {
        }
    }

    public C23050uS(C20880qi c20880qi, C0v3 c0v3, boolean z, boolean z2) {
        this.A00 = c0v3;
        this.A05 = c20880qi;
        File fileA0F = AnonymousClass001.A0F(c0v3.A06, "reports");
        this.A01 = fileA0F;
        fileA0F.mkdirs();
        this.A06 = z;
        this.A04 = z2;
        this.A02 = z2 ? new CopyOnWriteArrayList() : AnonymousClass001.A0t();
        this.A03 = Collections.newSetFromMap(new ConcurrentHashMap());
    }
}
