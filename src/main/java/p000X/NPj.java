package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NPj {
    public static final BigInteger A00;
    public static final BigInteger A01;
    public static final BigInteger A02;
    public static final BigInteger A03;
    public static final BigInteger A04;
    public static final BigInteger A05;
    public static final BigInteger A06;
    public static final BigInteger A07;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        A02 = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        A03 = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        A01 = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        A05 = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        A04 = bigIntegerMultiply4;
        A00 = bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED).multiply(BigInteger.valueOf(1152921504606846976L));
        A07 = bigIntegerMultiply5;
        A06 = bigIntegerValueOf.multiply(bigIntegerMultiply5);
    }

    public static OutputStream A00(File file) throws IOException {
        Path parent;
        AbstractC83773um.A00(file, "file");
        Path path = file.toPath();
        LinkOption[] linkOptionArr = AbstractC47616MlL.A00;
        OpenOption[] openOptionArr = AbstractC47616MlL.A02;
        if (path == null || !Files.exists(path, linkOptionArr)) {
            FileAttribute[] fileAttributeArr = new FileAttribute[0];
            if (path != null && (parent = path.getParent()) != null && ((!Files.isSymbolicLink(parent) || (parent = Files.readSymbolicLink(parent)) != null) && !Files.exists(parent, new LinkOption[0]))) {
                Files.createDirectories(parent, fileAttributeArr);
            }
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(openOptionArr));
        arrayListA0v.addAll(Arrays.asList(linkOptionArr));
        return Files.newOutputStream(path, (OpenOption[]) arrayListA0v.toArray(AbstractC47616MlL.A01));
    }

    public static void A01(File file) throws IOException {
        if (file == null || file.mkdirs() || file.isDirectory()) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot create directory '");
        sbA0k.append(file);
        throw AnonymousClass001.A0H(AnonymousClass001.A0e("'.", sbA0k));
    }

    public static void A02(File file, File file2) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        if (canonicalPath.equals(file2.getCanonicalPath())) {
            throw C18O.A0T("File canonical paths are equal: '%s' (file1='%s', file2='%s')", new Object[]{canonicalPath, file, file2});
        }
    }

    public static void A03(File file, File file2, List list, CopyOption... copyOptionArr) throws IOException {
        A04(file, "directory");
        File[] fileArrListFiles = file.listFiles((FileFilter) null);
        if (fileArrListFiles == null) {
            throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "Unknown I/O error listing contents of directory: ", AnonymousClass001.A0k()));
        }
        A05(file2, "destDir");
        A01(file2);
        for (File file3 : fileArrListFiles) {
            File fileA0F = AnonymousClass001.A0F(file2, file3.getName());
            if (list == null || !list.contains(file3.getCanonicalPath())) {
                if (file3.isDirectory()) {
                    A03(file3, fileA0F, list, copyOptionArr);
                } else {
                    A06(file3, "srcFile");
                    A02(file3, fileA0F);
                    A01(fileA0F.getParentFile());
                    if (fileA0F.exists()) {
                        A06(fileA0F, "destFile");
                    }
                    Path path = file3.toPath();
                    Files.copy(path, fileA0F.toPath(), copyOptionArr);
                    if (!Files.isSymbolicLink(path) && !A07(file3, fileA0F)) {
                        throw AnonymousClass001.A0H("Cannot set the file time.");
                    }
                }
            }
        }
        A07(file, file2);
    }

    public static void A04(File file, String str) throws FileNotFoundException {
        AbstractC83773um.A00(file, str);
        if (file.isDirectory()) {
            return;
        }
        boolean zExists = file.exists();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (!zExists) {
            sbA0k.append("Directory '");
            sbA0k.append(file);
            throw new FileNotFoundException(AnonymousClass001.A0e("' does not exist.", sbA0k));
        }
        sbA0k.append("Parameter '");
        sbA0k.append(str);
        sbA0k.append("' is not a directory: '");
        sbA0k.append(file);
        throw AnonymousClass001.A0M("'", sbA0k);
    }

    public static void A05(File file, String str) {
        AbstractC83773um.A00(file, str);
        if (!file.exists() || file.isDirectory()) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Parameter '");
        sbA0k.append(str);
        sbA0k.append("' is not a directory: '");
        sbA0k.append(file);
        throw AnonymousClass001.A0M("'", sbA0k);
    }

    public static void A06(File file, String str) throws FileNotFoundException {
        if (file.isFile()) {
            return;
        }
        if (file.exists()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Parameter '");
            sbA0k.append(str);
            throw AnonymousClass002.A05(file, "' is not a file: ", sbA0k);
        }
        if (Files.isSymbolicLink(file.toPath())) {
            return;
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Source '");
        sbA0k2.append(file);
        throw new FileNotFoundException(AnonymousClass001.A0e("' does not exist", sbA0k2));
    }

    public static boolean A07(File file, File file2) throws IOException {
        AbstractC83773um.A00(file2, "targetFile");
        try {
            BasicFileAttributes attributes = Files.readAttributes(file.toPath(), (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
            ((BasicFileAttributeView) Files.getFileAttributeView(file2.toPath(), BasicFileAttributeView.class, new LinkOption[0])).setTimes(attributes.lastModifiedTime(), attributes.lastAccessTime(), attributes.creationTime());
            return true;
        } catch (IOException unused) {
            return file2.setLastModified(file.lastModified());
        }
    }
}
