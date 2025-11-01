package com.facebook.common.dextricks;

import android.content.Context;
import com.facebook.common.dextricks.SuperpackInputDexIterator;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p000X.AbstractC10760Rg;

/* loaded from: classes.dex */
public class DexIteratorFactory {
    public static final String SECONDARY_XZS_FILENAME = "secondary.dex.jar.xzs";
    public static final String XZS_EXTENSION = ".dex.jar.xzs";
    public final ResProvider mResProvider;

    private SuperpackInputDexIterator openSuperpackDexIterator(DexManifest dexManifest, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        SuperpackInputDexIterator.Builder builder = new SuperpackInputDexIterator.Builder(dexManifest, lightweightQuickPerformanceLogger);
        String archiveExtension = SuperpackInputDexIterator.getArchiveExtension(builder);
        for (int i = 0; i < dexManifest.superpackFiles; i++) {
            builder.addRawArchive(this.mResProvider.open(AbstractC10760Rg.A0i("store-", archiveExtension, i)));
        }
        for (int i2 = 0; i2 < dexManifest.dexes.length; i2++) {
            builder.assignDexToArchive(i2, i2 % dexManifest.superpackFiles);
        }
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InputDexIterator openDexIterator(String str, DexManifest dexManifest, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Context context) throws IOException {
        if (dexManifest.superpackFiles > 0) {
            return openSuperpackDexIterator(dexManifest, lightweightQuickPerformanceLogger);
        }
        if (str != null) {
            String strConcat = !DexStoreUtils.MAIN_DEX_STORE_ID.equals(str) ? str.concat(XZS_EXTENSION) : SECONDARY_XZS_FILENAME;
            try {
                try {
                    InputStream inputStreamOpen = this.mResProvider.open(strConcat);
                    if (inputStreamOpen != null) {
                        return new SolidXzInputDexIterator(dexManifest, lightweightQuickPerformanceLogger, this.mResProvider, inputStreamOpen);
                    }
                } catch (FileNotFoundException unused) {
                }
                return new DiscreteFileInputDexIterator(dexManifest, this.mResProvider);
            } catch (Throwable th) {
                if (0 != 0) {
                    C0096Fs.safeClose((Closeable) null);
                }
                throw th;
            }
        }
    }

    public DexIteratorFactory(ResProvider resProvider) {
        this.mResProvider = resProvider;
    }
}
