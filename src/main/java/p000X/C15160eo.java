package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.superpack.AssetDecompressionException;
import com.facebook.superpack.AssetDecompressor;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import redex.C$StoreFenceHelper;

/* renamed from: X.0eo */
/* loaded from: classes.dex */
public final class C15160eo extends AbstractC258612w implements C15E {
    public EnumC15200es A00;
    public C24190xA[] A01;
    public final File A02;
    public final String A03;
    public final String A04;
    public final LightweightQuickPerformanceLogger A05;
    public final String A06;
    public final File A07;

    public C15160eo(Context context, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, EnumC15200es enumC15200es) {
        super(context, AbstractC14970eT.A01(context, 114712842), false);
        this.A01 = null;
        this.A06 = "";
        File fileA0G = AnonymousClass001.A0G(((AbstractC258612w) this).A01.getApplicationInfo().sourceDir);
        this.A07 = fileA0G;
        this.A02 = fileA0G;
        this.A00 = enumC15200es;
        this.A04 = enumC15200es.mAssetPath;
        this.A03 = "assets/lib/metadata.txt";
        this.A05 = lightweightQuickPerformanceLogger;
    }

    @Override // p000X.AnonymousClass144, p000X.C15G
    public String A06() {
        return "SuperpackSoSource";
    }

    @Override // p000X.AbstractC258612w
    public AbstractC263114q A0A() {
        return new AbstractC263114q() { // from class: X.0eq
            public final ZipEntry A00;
            public final ZipFile A01;

            {
                ZipFile zipFile = new ZipFile(this.A02.A02);
                try {
                    this.A00 = zipFile.getEntry(this.A02.A04);
                    this.A01 = zipFile;
                } catch (Throwable th) {
                    zipFile.close();
                    throw th;
                }
            }

            @Override // p000X.AbstractC263114q
            public void A00(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                ZipEntry zipEntry = this.A00;
                if (zipEntry == null) {
                    Log.e("SoLoader", "Trying to unpack, but the compressed asset is null.");
                    return;
                }
                String str = this.A02.A00.mExtension;
                String strA0W = AnonymousClass001.A0W(str.lastIndexOf(46), str);
                C20050pB.loadLibrary("superpack-jni");
                try {
                    InputStream inputStream = this.A01.getInputStream(zipEntry);
                    try {
                        Log.w("SoLoader", AbstractC10760Rg.A0i("Extracted ", " libs using Superpack", AssetDecompressor.decompress_legacy(inputStream, strA0W, file.getCanonicalPath()).length));
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } finally {
                    }
                } catch (AssetDecompressionException e) {
                    throw new IOException(e);
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
            
                android.util.Log.w("SoLoader", p000X.AbstractC10760Rg.A0k("Illegal line in compressed metadata: [", r13, "]"));
                r0 = new p000X.C24190xA[0];
             */
            @Override // p000X.AbstractC263114q
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C24190xA[] A01() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                String next;
                String next2;
                C15160eo c15160eo = this.A02;
                C24190xA[] c24190xAArr = c15160eo.A01;
                if (c24190xAArr == null) {
                    ZipFile zipFile = this.A01;
                    ZipEntry entry = zipFile.getEntry(c15160eo.A03);
                    if (entry == null) {
                        Log.w("SoLoader", "Metadata file not found in Superpack asset");
                        c24190xAArr = new C24190xA[0];
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        try {
                            InputStream inputStream = zipFile.getInputStream(entry);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(' ');
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        c24190xAArr = (C24190xA[]) arrayListA0t.toArray(new C24190xA[arrayListA0t.size()]);
                                    } else if (line.length() != 0) {
                                        simpleStringSplitter.setString(line);
                                        if (simpleStringSplitter.hasNext()) {
                                            String next3 = simpleStringSplitter.next();
                                            if (simpleStringSplitter.hasNext()) {
                                                next2 = simpleStringSplitter.next();
                                                next = simpleStringSplitter.hasNext() ? simpleStringSplitter.next() : null;
                                                str = next3;
                                            } else {
                                                next2 = null;
                                                str = next3;
                                                next = null;
                                            }
                                        } else {
                                            next = null;
                                            next2 = null;
                                        }
                                        if (str == null || next2 == null || next == null) {
                                            break;
                                        }
                                        int iLastIndexOf = str.lastIndexOf(47);
                                        if (iLastIndexOf == -1) {
                                            Log.w("SoLoader", AbstractC10760Rg.A0k("Illegal line in compressed metadata: [", line, "]"));
                                            c24190xAArr = new C24190xA[0];
                                            break;
                                        }
                                        String strA0W = AnonymousClass001.A0W(iLastIndexOf, str);
                                        C24190xA c24190xA = new C24190xA();
                                        c24190xA.A01 = strA0W;
                                        c24190xA.A00 = next;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0t.add(c24190xA);
                                    }
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } finally {
                            }
                        } catch (IOException e) {
                            Log.w("SoLoader", "Error reading metadata file", e);
                            c24190xAArr = new C24190xA[0];
                        }
                    }
                    c15160eo.A01 = c24190xAArr;
                }
                return c24190xAArr;
            }

            @Override // p000X.AbstractC263114q, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.A01.close();
            }
        };
    }

    @Override // p000X.AbstractC258612w
    public byte[] A0C() {
        return AbstractC15220eu.A00(((AbstractC258612w) this).A01, this.A07, this.A06);
    }

    @Override // p000X.C15E
    public C15G Clc(ApplicationInfo applicationInfo) {
        ((AnonymousClass144) this).A00 |= 1;
        return this;
    }

    @Override // p000X.AnonymousClass144, p000X.C15G
    public String toString() {
        String name;
        try {
            name = String.valueOf(((AnonymousClass144) this).A01.getCanonicalPath());
        } catch (IOException unused) {
            name = ((AnonymousClass144) this).A01.getName();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuperpackSoSource");
        sbA0k.append("[root = ");
        sbA0k.append(name);
        sbA0k.append(" flags = ");
        sbA0k.append(((AnonymousClass144) this).A00);
        sbA0k.append(" zipSource = ");
        sbA0k.append(this.A02.getPath());
        sbA0k.append(" compressedPath = ");
        sbA0k.append(this.A04);
        sbA0k.append(" identity = ");
        sbA0k.append(this.A06);
        return AnonymousClass001.A0g(sbA0k, ']');
    }

    @Override // p000X.AbstractC258612w
    public boolean A0B(C23720vn c23720vn, int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean zA0B = super.A0B(c23720vn, i);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A05;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(34606016, "did_unpack", zA0B);
            if (zA0B) {
                ActivityManager activityManager = (ActivityManager) ((AbstractC258612w) this).A01.getSystemService("activity");
                boolean z = false;
                if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                    int iMyPid = Process.myPid();
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == iMyPid) {
                            int i2 = next.importance;
                            if (i2 == 100 || i2 == 200) {
                                z = true;
                            }
                        }
                    }
                }
                lightweightQuickPerformanceLogger.markerAnnotate(34606016, "app_in_foreground", z);
            }
        }
        return zA0B;
    }

    public C15160eo(Context context, EnumC15200es enumC15200es, File file, File file2, String str, String str2, String str3) {
        super(context, file, true);
        this.A01 = null;
        this.A06 = str;
        this.A07 = AnonymousClass001.A0G(context.getApplicationInfo().sourceDir);
        this.A02 = file2;
        this.A00 = enumC15200es;
        this.A04 = str2;
        this.A03 = str3;
        this.A05 = null;
    }
}
