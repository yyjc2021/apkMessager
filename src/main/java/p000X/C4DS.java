package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.4DS */
/* loaded from: classes3.dex */
public abstract class C4DS {
    public static final ByteBuffer A00(File file, String str) throws IOException {
        ByteBuffer byteBufferWrap;
        InputStream inputStream;
        C24750yX.A0G(str, 1);
        StringBuilder sb = new StringBuilder();
        sb.append("assets/");
        sb.append(str);
        sb.append('/');
        sb.append(str);
        sb.append(".bin");
        String string = sb.toString();
        RandomAccessFile randomAccessFile = new RandomAccessFile(file.getPath(), "r");
        try {
            long filePointer = 0;
            randomAccessFile.seek(0L);
            while (true) {
                if (filePointer >= randomAccessFile.length() || randomAccessFile.readInt() != 1347093252) {
                    break;
                }
                randomAccessFile.skipBytes(4);
                short sReverseBytes = Short.reverseBytes(randomAccessFile.readShort());
                randomAccessFile.skipBytes(8);
                int iReverseBytes = Integer.reverseBytes(randomAccessFile.readInt());
                randomAccessFile.skipBytes(4);
                int iReverseBytes2 = Short.reverseBytes(randomAccessFile.readShort());
                short sReverseBytes2 = Short.reverseBytes(randomAccessFile.readShort());
                byte[] bArr = new byte[iReverseBytes2];
                randomAccessFile.read(bArr);
                String str2 = new String(bArr, AnonymousClass062.A05);
                randomAccessFile.skipBytes(sReverseBytes2);
                if (!str2.equals(string)) {
                    randomAccessFile.skipBytes(iReverseBytes);
                    filePointer = randomAccessFile.getFilePointer();
                } else if (sReverseBytes == 0) {
                    randomAccessFile.getFilePointer();
                    byteBufferWrap = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, randomAccessFile.getFilePointer(), iReverseBytes);
                }
            }
            C18960nH.A0O("i18n_VoltronFbtLanguagePackUtil", "No stored %s in module", string);
            ZipFile zipFile = new ZipFile(file);
            try {
                ZipEntry entry = zipFile.getEntry(string);
                byteBufferWrap = null;
                if (entry != null && (inputStream = zipFile.getInputStream(entry)) != null) {
                    byteBufferWrap = ByteBuffer.wrap(AbstractC112445Ot.A01(inputStream));
                }
                zipFile.close();
                randomAccessFile.close();
                return byteBufferWrap;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0156 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ByteBuffer A01(Locale locale) throws Exception {
        ByteBuffer byteBufferA00;
        File fileA00;
        C55132dK c55132dK = (C55132dK) ((C55122dJ) this).A00.A00.get();
        ((C1CI) c55132dK.A00.get()).A00();
        C1FM c1fm = (C1FM) c55132dK.A01.get();
        C55162dN c55162dN = (C55162dN) c55132dK.A03.get();
        C1FM c1fm2 = (C1FM) c55162dN.A05.get();
        try {
            fileA00 = c55162dN.A00(locale);
            boolean z = fileA00 != null;
            if (c1fm2.A00) {
                C1FM.A00(c1fm2).markerAnnotate(30474250, "is_from_cache", z);
                C1FM.A00(c1fm2).markerAnnotate(30474250, "fallback_build_number", 0);
                ((InterfaceC16420iF) c1fm2.A01.A00.get()).Bid(z);
            }
        } catch (Exception e) {
            if (c1fm2.A00) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C1FM.A00(c1fm2);
                String message = e.getMessage();
                if (message == null) {
                    message = StrictModeDI.empty;
                }
                lightweightQuickPerformanceLoggerA00.markerAnnotate(30474250, "fetch_from_voltron_error_message", message);
            }
        }
        if (fileA00 != null) {
            String strA00 = AbstractC55172dO.A00(fileA00);
            ((C55182dP) c55162dN.A06.get()).A00(locale.toString(), strA00, true);
            if (c1fm2.A00) {
                C1FM.A00(c1fm2).markerAnnotate(30474250, "voltron_module_type", strA00);
            }
            C1FM.A00(c1fm2).markerAnnotate(30474250, "file_size", fileA00.length());
            c1fm2.A01("LanguagePackDownloader:downloadFbtLanguagePackUsingVoltron:FoundModuleFileInCache");
            byteBufferA00 = A00(fileA00, c55162dN.A02(locale));
            if (byteBufferA00 == null) {
                return byteBufferA00;
            }
            try {
                C1070050v c1070050v = (C1070050v) c55132dK.A02.get();
                C16390h0 c16390h0A01 = C16320gt.A01(C18N.A0D());
                AtomicReference atomicReference = c1070050v.A01;
                C1GT.A00(atomicReference, null, Integer.valueOf(c16390h0A01.A17));
                Integer num = (Integer) atomicReference.get();
                int iIntValue = num != null ? num.intValue() : 5;
                c1fm.A01("LanguagePackDownloader:downloadFbtLanguagePackUsingVoltron:DownloadStarted");
                C1FM.A00(c1fm).markerAnnotate(30474250, "is_voltron_sideload", true);
                String strA02 = c55162dN.A02(locale);
                File fileA01 = c55162dN.A01(locale, iIntValue, false, true);
                c1fm.A01("LanguagePackDownloader:downloadFbtLanguagePackUsingVoltron:DownloadComplete");
                ByteBuffer byteBufferA002 = A00(fileA01, strA02);
                c1fm.A01("LanguagePackDownloader:downloadFbtLanguagePackUsingVoltron:Succeed");
                return byteBufferA002;
            } catch (Exception e2) {
                C18960nH.A0H(C18M.A00(1396), "fetching fbt language pack using voltron failed with exception", e2);
                c1fm.A01("LanguagePackDownloader:downloadFbtLanguagePackUsingVoltron:Failed");
                throw e2;
            }
        }
        C55182dP c55182dP = (C55182dP) c55162dN.A06.get();
        String string = locale.toString();
        C24750yX.A0G(string, 0);
        String strBGH = C273418w.A0B(c55182dP.A00).BGH(C18O.A0K(c55182dP.A01, string));
        if (c1fm2.A00) {
            C1FM.A00(c1fm2).markerAnnotate(30474250, "debug_info", strBGH);
        }
        byteBufferA00 = null;
        if (byteBufferA00 == null) {
        }
    }

    public boolean A02(Locale locale) {
        return ((C55162dN) ((C55132dK) C273418w.A0D(((C55122dJ) this).A00)).A03.get()).A00(locale) != null;
    }
}
