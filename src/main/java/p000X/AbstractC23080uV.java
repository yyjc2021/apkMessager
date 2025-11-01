package p000X;

import android.app.Application;
import com.facebook.common.build.BuildConstants;
import com.facebook.errorreporting.field.ReportFieldString;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.0uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23080uV {
    public final Application A00;
    public final C23030uQ A01;
    public final C23050uS A02;

    public abstract C19700oY A01(EnumC20320pd enumC20320pd);

    public abstract EnumC22360tE A02();

    public abstract Integer A03();

    public static void A00(ReportFieldString reportFieldString, C19700oY c19700oY, Integer num, String str) {
        String str2;
        switch (num.intValue()) {
            case 0:
                str2 = "anr";
                break;
            case 1:
                str2 = "java";
                break;
            case 2:
                str2 = "javascript";
                break;
            case 3:
                str2 = "native";
                break;
            case 4:
                str2 = "soft_error";
                break;
            default:
                str2 = "unexplained";
                break;
        }
        c19700oY.A0A(reportFieldString, AbstractC10760Rg.A0k("android_", str, str2));
    }

    public void A04(final EnumC20320pd enumC20320pd, File file, File file2) {
        File[] fileArrListFiles;
        StringBuilder sb;
        String strA0W;
        final boolean z;
        File[] fileArrListFiles2;
        File[] fileArrListFiles3;
        File[] fileArrListFiles4;
        File file3 = file;
        if (A03() == C0RG.A00) {
            file3 = file2;
        }
        if (file3 != null) {
            C23050uS c23050uS = this.A02;
            final EnumC22360tE enumC22360tEA02 = A02();
            Object obj = C23050uS.A08;
            synchronized (obj) {
                fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.04m
                    @Override // java.io.FileFilter
                    public final boolean accept(File file4) {
                        return file4 != null && file4.getName().startsWith(enumC20320pd.prefix) && file4.getName().endsWith(AbstractC10760Rg.A0Z(enumC22360tEA02.mName, "_prop.txt"));
                    }
                });
                if (fileArrListFiles == null) {
                    fileArrListFiles = C23050uS.A09;
                }
            }
            if (fileArrListFiles.length != 0) {
                for (File file4 : fileArrListFiles) {
                    if (!C23050uS.A01(file, file4.getName())) {
                        file4.getName();
                        String name = file4.getName();
                        if (AbstractC20300pb.A00 == 3) {
                            String name2 = file.getName();
                            strA0W = AnonymousClass001.A0W(name2.indexOf(45), name2);
                            sb = AnonymousClass001.A0k();
                            sb.append(name.replace("_prop.txt", "_"));
                        } else {
                            if (C23050uS.A07 == null) {
                                C23050uS.A07 = AbstractC19310nr.A00();
                            }
                            sb = new StringBuilder();
                            sb.append(name.replace("_prop.txt", "_"));
                            strA0W = C23050uS.A07;
                        }
                        sb.append(strA0W);
                        File file5 = new File(c23050uS.A01, sb.toString());
                        file5.mkdirs();
                        synchronized (obj) {
                            z = true;
                            fileArrListFiles2 = file3.listFiles(new AnonymousClass185(enumC20320pd, 1));
                            if (fileArrListFiles2 == null) {
                                fileArrListFiles2 = C23050uS.A09;
                            }
                        }
                        C19700oY c19700oYA01 = A01(enumC20320pd);
                        C19700oY.A02(AbstractC19630oQ.A2z, c19700oYA01, BuildConstants.A00());
                        C19700oY.A02(AbstractC19630oQ.A30, c19700oYA01, BuildConstants.A01());
                        c19700oYA01.A07(AbstractC19630oQ.A0A, true);
                        ReportFieldString reportFieldString = AbstractC19630oQ.A9f;
                        Application application = this.A00;
                        c19700oYA01.A0A(reportFieldString, application.getApplicationInfo().publicSourceDir);
                        String installerPackageName = application.getPackageManager().getInstallerPackageName(application.getPackageName());
                        if (installerPackageName != null) {
                            c19700oYA01.A0A(AbstractC19630oQ.A9e, installerPackageName);
                        }
                        ArrayList arrayList = new ArrayList(Arrays.asList(fileArrListFiles2));
                        if (!arrayList.contains(file4)) {
                            arrayList.add(file4);
                        }
                        File[] fileArrA05 = A05(enumC20320pd, file);
                        if (fileArrA05 != null) {
                            for (File file6 : fileArrA05) {
                                arrayList.add(file6);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        synchronized (obj) {
                            fileArrListFiles3 = file3.listFiles(new FileFilter() { // from class: X.0uR
                                @Override // java.io.FileFilter
                                public final boolean accept(File file7) {
                                    EnumC20320pd enumC20320pd2 = enumC20320pd;
                                    boolean z2 = z;
                                    if (file7 == null) {
                                        return false;
                                    }
                                    if (file7.getName().startsWith(enumC20320pd2.prefix) || enumC20320pd2 == EnumC20320pd.LARGE_REPORT) {
                                        return (!z2 || file7.getName().contains("suppl_")) && file7.getName().endsWith("_attach.txt");
                                    }
                                    return false;
                                }
                            });
                            if (fileArrListFiles3 == null) {
                                fileArrListFiles3 = C23050uS.A09;
                            }
                        }
                        for (File file7 : fileArrListFiles3) {
                            if (!C23050uS.A01(file, file7.getName())) {
                                arrayList2.add(file7);
                            }
                        }
                        final boolean z2 = false;
                        synchronized (obj) {
                            fileArrListFiles4 = file.listFiles(new FileFilter() { // from class: X.0uR
                                @Override // java.io.FileFilter
                                public final boolean accept(File file72) {
                                    EnumC20320pd enumC20320pd2 = enumC20320pd;
                                    boolean z22 = z2;
                                    if (file72 == null) {
                                        return false;
                                    }
                                    if (file72.getName().startsWith(enumC20320pd2.prefix) || enumC20320pd2 == EnumC20320pd.LARGE_REPORT) {
                                        return (!z22 || file72.getName().contains("suppl_")) && file72.getName().endsWith("_attach.txt");
                                    }
                                    return false;
                                }
                            });
                            if (fileArrListFiles4 == null) {
                                fileArrListFiles4 = C23050uS.A09;
                            }
                        }
                        for (File file8 : fileArrListFiles4) {
                            if (!C23050uS.A01(file, file8.getName())) {
                                arrayList2.add(file8);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            c23050uS.A02(null, file5, AbstractC10760Rg.A0Z(enumC20320pd.prefix, AbstractC10760Rg.A0Z(enumC22360tEA02.mName, "_attach.txt")), arrayList2);
                        }
                        arrayList.addAll(arrayList2);
                        c23050uS.A02(c19700oYA01, file5, AbstractC10760Rg.A0Z(enumC20320pd.prefix, AbstractC10760Rg.A0Z(enumC22360tEA02.mName, "_report.txt")), arrayList);
                        String name3 = file4.getName();
                        synchronized (obj) {
                            AbstractC060504l.A00(file, name3);
                        }
                        String strReplace = file4.getName().replace("_prop.txt", "_attach.txt");
                        synchronized (obj) {
                            AbstractC060504l.A00(file, strReplace);
                        }
                    }
                }
            }
        }
    }

    public AbstractC23080uV(Application application, C23030uQ c23030uQ, C23050uS c23050uS) {
        this.A00 = application;
        this.A01 = c23030uQ;
        this.A02 = c23050uS;
    }

    public File[] A05(EnumC20320pd enumC20320pd, File file) {
        return null;
    }
}
