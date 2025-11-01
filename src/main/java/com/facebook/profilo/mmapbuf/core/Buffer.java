package com.facebook.profilo.mmapbuf.core;

import android.util.Log;
import com.facebook.jni.HybridData;
import java.io.File;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C055301o;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class Buffer {
    public final HybridData mHybridData;

    private native void nativeUpdateId(String str);

    public synchronized String generateLocalSymbolsFilePath() {
        if (!AnonymousClass001.A1S(getFilePath())) {
            return null;
        }
        String localSymbolsFilePath = getLocalSymbolsFilePath();
        if (localSymbolsFilePath == null && (localSymbolsFilePath = new C055301o(AnonymousClass001.A0G(getFilePath()).getParentFile()).A01(AbstractC10760Rg.A0Z(C055301o.A00(UUID.randomUUID().toString()), ".sym"))) != null) {
            updateLocalSymbolsFilePath(localSymbolsFilePath);
        }
        return localSymbolsFilePath;
    }

    public synchronized String generateMemoryMappingFilePath() {
        if (!AnonymousClass001.A1S(getFilePath())) {
            return null;
        }
        String memoryMappingFilePath = getMemoryMappingFilePath();
        if (memoryMappingFilePath == null && (memoryMappingFilePath = new C055301o(AnonymousClass001.A0G(getFilePath()).getParentFile()).A01(AbstractC10760Rg.A0Z(C055301o.A00(UUID.randomUUID().toString()), ".maps"))) != null) {
            updateMemoryMappingFilePath(memoryMappingFilePath);
        }
        return memoryMappingFilePath;
    }

    public native synchronized String getFilePath();

    public native synchronized String getLocalSymbolsFilePath();

    public native synchronized String getMemoryMappingFilePath();

    public native synchronized boolean isForeground();

    public native void nativeSetCoinflip(int i);

    public native void nativeUpdateTraceConfigId(String str);

    public synchronized void setForegroundState(boolean z) {
        setForegroundStateNative(z);
    }

    public native synchronized void setForegroundStateNative(boolean z);

    public native synchronized void updateFilePath(String str);

    public native synchronized void updateHeader(int i, long j, long j2, long j3);

    public synchronized void updateId(String str, String str2) {
        if (getFilePath() != null) {
            String strA01 = new C055301o(new File(getFilePath()).getParentFile()).A01(AbstractC10760Rg.A0Z(C055301o.A00(str == null ? str2 : AbstractC10760Rg.A0k(str, "_", str2)), ".buff"));
            if (strA01 != null) {
                try {
                    nativeUpdateId(str2);
                    updateFilePath(strA01);
                } catch (Exception e) {
                    Log.e("Prflo/Buffer", "Id update failed", e);
                }
            }
        }
    }

    public native synchronized void updateLocalSymbolsFilePath(String str);

    public native synchronized void updateMemoryMappingFilePath(String str);

    static {
        C20050pB.loadLibrary("profilo_mmapbuf");
    }

    public Buffer(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
