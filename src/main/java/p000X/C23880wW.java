package p000X;

import android.util.Log;
import com.facebook.common.dextricks.Constants;
import com.facebook.soloader.SysUtil$LollipopSysdeps;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import redex.C$StoreFenceHelper;

/* renamed from: X.0wW */
/* loaded from: classes.dex */
public final class C23880wW extends AbstractC263114q {
    public C23890wX[] A00;
    public final AbstractC258612w A01;
    public final ZipFile A02;
    public final /* synthetic */ C23800vx A03;

    public C23880wW(C23800vx c23800vx, AbstractC258612w abstractC258612w) {
        this.A03 = c23800vx;
        this.A02 = new ZipFile(c23800vx.A00);
        this.A01 = abstractC258612w;
    }

    @Override // p000X.AbstractC263114q
    public void A00(File file) throws IOException {
        C23890wX[] c23890wXArrA02 = this.A00;
        if (c23890wXArrA02 == null) {
            c23890wXArrA02 = A02();
            this.A00 = c23890wXArrA02;
        }
        byte[] bArr = new byte[Constants.LOAD_RESULT_PGO];
        for (C23890wX c23890wX : c23890wXArrA02) {
            InputStream inputStream = this.A02.getInputStream(c23890wX.A01);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                File fileA0F = AnonymousClass001.A0F(file, ((C24190xA) c23890wX).A01);
                try {
                    try {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(fileA0F, "rw");
                        try {
                            int iAvailable = inputStream.available();
                            if (iAvailable > 1) {
                                SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile.getFD(), iAvailable);
                            }
                            int i = 0;
                            do {
                                int i2 = inputStream.read(bArr, 0, Math.min(Constants.LOAD_RESULT_PGO, Integer.MAX_VALUE - i));
                                if (i2 == -1) {
                                    break;
                                }
                                randomAccessFile.write(bArr, 0, i2);
                                i += i2;
                            } while (i < Integer.MAX_VALUE);
                            randomAccessFile.setLength(randomAccessFile.getFilePointer());
                            if (!fileA0F.setExecutable(true, false)) {
                                throw AnonymousClass001.A0H(AnonymousClass001.A0Z(fileA0F, "cannot make file executable: ", AnonymousClass001.A0k()));
                            }
                            randomAccessFile.close();
                            inputStream.close();
                        } finally {
                        }
                    } catch (IOException e) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("error extracting dso  ");
                        sbA0k.append(fileA0F);
                        Log.e("fb-UnpackingSoSource", AnonymousClass001.A0Z(e, " due to: ", sbA0k));
                        AbstractC19130nY.A03(fileA0F);
                        throw e;
                    }
                } finally {
                    if (fileA0F.exists() && !fileA0F.setWritable(false)) {
                        StringBuilder sbA0n = AnonymousClass001.A0n("Error removing ");
                        sbA0n.append(fileA0F);
                        sbA0n.append(" write permission from directory ");
                        sbA0n.append(file);
                        sbA0n.append(" (writable: ");
                        sbA0n.append(file.canWrite());
                        Log.e("SoLoader", AnonymousClass001.A0e(")", sbA0n));
                    }
                }
            } finally {
            }
        }
    }

    @Override // p000X.AbstractC263114q
    public final C24190xA[] A01() {
        C23890wX[] c23890wXArr = this.A00;
        if (c23890wXArr != null) {
            return c23890wXArr;
        }
        C23890wX[] c23890wXArrA02 = A02();
        this.A00 = c23890wXArrA02;
        return c23890wXArrA02;
    }

    public C23890wX[] A02() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap mapA0w = AnonymousClass001.A0w();
        Pattern patternCompile = Pattern.compile(this.A03.A01);
        String[] strArrA03 = AbstractC19500oA.A03();
        Enumeration<? extends ZipEntry> enumerationEntries = this.A02.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
            if (matcher.matches()) {
                int iGroupCount = matcher.groupCount();
                String strGroup = matcher.group(iGroupCount - 1);
                String strGroup2 = matcher.group(iGroupCount);
                int i = 0;
                while (true) {
                    if (i >= strArrA03.length) {
                        break;
                    }
                    String str = strArrA03[i];
                    if (str == null || !strGroup.equals(str)) {
                        i++;
                    } else if (i >= 0) {
                        linkedHashSet.add(strGroup);
                        C23890wX c23890wX = (C23890wX) mapA0w.get(strGroup2);
                        if (c23890wX == null || i < c23890wX.A00) {
                            mapA0w.put(strGroup2, new C23890wX(strGroup2, zipEntryNextElement, i));
                        }
                    }
                }
            }
        }
        this.A01.A00 = AnonymousClass001.A1b(linkedHashSet);
        C23890wX[] c23890wXArr = (C23890wX[]) mapA0w.values().toArray(new C23890wX[mapA0w.size()]);
        Arrays.sort(c23890wXArr);
        return c23890wXArr;
    }

    @Override // p000X.AbstractC263114q, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A02.close();
    }
}
