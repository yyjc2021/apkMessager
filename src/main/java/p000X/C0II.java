package p000X;

import android.content.Context;
import com.facebook.common.dextricks.ResProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0II, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0II extends ResProvider {
    public final Context A00;
    public final String A01;
    public final List A02;
    public final ZipFile A03;

    @Override // com.facebook.common.dextricks.ResProvider
    public InputStream open(String str) throws IOException {
        InputStream inputStream;
        C24750yX.A0G(str, 0);
        String str2 = this.A01;
        ZipFile zipFile = this.A03;
        if (zipFile != null) {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                ZipEntry entry = zipFile.getEntry(AbstractC10760Rg.A0Z((String) it.next(), str));
                if (entry != null && (inputStream = zipFile.getInputStream(entry)) != null) {
                    return inputStream;
                }
            }
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement != null) {
                    String name = zipEntryNextElement.getName();
                    C24750yX.A0C(name);
                    if (name.endsWith(str)) {
                        C18960nH.A0O("VoltronResProvider", "found %s at %s", str, zipEntryNextElement.getName());
                        InputStream inputStream2 = zipFile.getInputStream(zipEntryNextElement);
                        if (inputStream2 != null) {
                            return inputStream2;
                        }
                    } else {
                        continue;
                    }
                }
            }
        } else {
            try {
                InputStream inputStreamOpen = this.A00.getAssets().open(AbstractC10760Rg.A0k(str2, File.separator, str));
                C24750yX.A0C(inputStreamOpen);
                return inputStreamOpen;
            } catch (IOException unused) {
            }
        }
        throw new FileNotFoundException(AbstractC10760Rg.A0Z("unable to find ", str));
    }

    @Override // com.facebook.common.dextricks.ResProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ZipFile zipFile = this.A03;
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException e) {
                C18960nH.A0M("VoltronResProvider", "failed to close module zip file for module %s", e, this.A01);
            }
        }
    }

    public C0II(Context context, File file, String str) {
        this.A00 = context;
        this.A01 = str;
        this.A03 = file != null ? new ZipFile(file) : null;
        String str2 = File.separator;
        List listSingletonList = Collections.singletonList(AbstractC10760Rg.A0x("assets", str2, str, str2));
        C24750yX.A0C(listSingletonList);
        this.A02 = listSingletonList;
    }
}
