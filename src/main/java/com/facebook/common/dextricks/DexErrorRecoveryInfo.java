package com.facebook.common.dextricks;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class DexErrorRecoveryInfo {
    public static volatile boolean sDeoptTaint;
    public static DexErrorRecoveryInfo sMainStoreLoadInformation;
    public String dex2oatCmdLine;
    public boolean dexoptDuringColdStart;
    public Throwable fallbackCause;
    public int hacksDesired;
    public int hacksInstalled;
    public long loadAllTime;
    public int loadResult;
    public long odexLastModified;
    public String odexSchemeName;
    public long odexSize;
    public Throwable regenRetryCause;
    public int storageKind;
    public String storeRegenFilename;
    public long vdexLastModified;
    public long vdexSize;
    public Throwable xdexFailureCause;

    public static boolean deoptTaint() {
        return sDeoptTaint;
    }

    public static synchronized DexErrorRecoveryInfo getMainDexStoreLoadInformation() {
        DexErrorRecoveryInfo dexErrorRecoveryInfo;
        dexErrorRecoveryInfo = sMainStoreLoadInformation;
        if (dexErrorRecoveryInfo == null) {
            throw AnonymousClass001.A0J("main dex store not yet loaded");
        }
        return dexErrorRecoveryInfo;
    }

    public static synchronized DexErrorRecoveryInfo getMainDexStoreLoadInformationNoThrow() {
        return sMainStoreLoadInformation;
    }

    public static synchronized void setMainDexStoreLoadInformation(DexErrorRecoveryInfo dexErrorRecoveryInfo) {
        sMainStoreLoadInformation = dexErrorRecoveryInfo;
    }

    @NeverInline
    public long getLastCompilationTime() {
        String str = this.storeRegenFilename;
        if (str == null) {
            return 0L;
        }
        return AnonymousClass001.A0G(str).lastModified();
    }

    public boolean getRegenerated() {
        return (this.loadResult & 1) != 0;
    }

    public String toString() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    printWriter.append((CharSequence) "<DexErrorRecoveryInfo");
                    printWriter.format(" loadResult=%x", Integer.valueOf(this.loadResult));
                    printWriter.format(" odexSchemeName=%s", this.odexSchemeName);
                    printWriter.format(" dexoptDuringColdStart=%b", Boolean.valueOf(this.dexoptDuringColdStart));
                    printWriter.format(" odexSize=%d", Long.valueOf(this.odexSize));
                    printWriter.format(" odexLastModified=%d", Long.valueOf(this.odexLastModified));
                    printWriter.format(" dex2oatCmdLine=%s", this.dex2oatCmdLine);
                    printWriter.format(" vdexSize=%d", Long.valueOf(this.vdexSize));
                    printWriter.format(" vdexLastModified=%d", Long.valueOf(this.vdexLastModified));
                    printWriter.format(" hacksDesired=%d", Integer.valueOf(this.hacksDesired));
                    printWriter.format(" hacksInstalled=%d", Integer.valueOf(this.hacksInstalled));
                    printExOrNull(printWriter, "regenRetryCause", this.regenRetryCause);
                    printExOrNull(printWriter, "fallbackCause", this.fallbackCause);
                    printExOrNull(printWriter, "xdexFailureCause", this.xdexFailureCause);
                    printWriter.append((CharSequence) ">");
                    printWriter.flush();
                    String string = stringWriter.toString();
                    printWriter.close();
                    stringWriter.close();
                    return string;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }

    public static void printExOrNull(PrintWriter printWriter, String str, Throwable th) {
        String str2;
        printWriter.format(" %s=", str);
        if (th == null) {
            str2 = StrictModeDI.empty;
        } else {
            printWriter.append("[");
            th.printStackTrace(printWriter);
            str2 = "]";
        }
        printWriter.append((CharSequence) str2);
    }

    public static void setDeoptTaint(boolean z) {
        sDeoptTaint = z;
    }
}
