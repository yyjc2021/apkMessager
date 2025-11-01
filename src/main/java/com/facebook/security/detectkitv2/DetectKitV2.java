package com.facebook.security.detectkitv2;

import com.facebook.jni.HybridData;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16950jO;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass062;
import p000X.C09H;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C1J8;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C5HV;
import p000X.C5HW;
import p000X.L7E;

/* loaded from: classes4.dex */
public final class DetectKitV2 {
    public static final C5HV Companion = new C5HV();
    public static final C0K4 INSTANCE$delegate = AnonymousClass016.A00(C0RG.A00, C5HW.A00);
    public static final String TAG = "DetectKit";
    public List ignoreHashes;
    public final HybridData mHybridData;
    public final QuickPerformanceLogger qpl;

    static {
        C20050pB.loadLibrary("detectkit2-jni");
    }

    public DetectKitV2() {
        HybridData hybridDataInitHybrid = initHybrid();
        this.mHybridData = hybridDataInitHybrid;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.qpl = qPLInstance == null ? QuickPerformanceLoggerProvider.A01 : qPLInstance;
        this.ignoreHashes = C17700kr.A00;
        if (!hybridDataInitHybrid.isValid()) {
            throw AnonymousClass001.A0P("HybridData is invalid");
        }
    }

    public static /* synthetic */ ElfMetadata collectLibraryMetadata$default(DetectKitV2 detectKitV2, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return detectKitV2.collectLibraryMetadata(str, z, z2);
    }

    private final native ElfMetadata collectLibraryMetadataNative(String str, boolean z);

    public static /* synthetic */ ElfMetadata collectLibraryMetadataNative$default(DetectKitV2 detectKitV2, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return detectKitV2.collectLibraryMetadataNative(str, z);
    }

    private final native List fetchLoadedLibraries();

    private final native int getLibraryScanQueueLength();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    private final void logSymbol(String str, ElfMetadata elfMetadata, ElfSymbol elfSymbol) {
        this.qpl.markerStart(1051465388, 0);
        this.qpl.markerAnnotate(1051465388, 0, "library_path", str);
        this.qpl.markerAnnotate(1051465388, 0, "64bit", elfMetadata.is64Bit);
        this.qpl.markerAnnotate(1051465388, 0, "text_hash", elfMetadata.textSectionHash);
        this.qpl.markerAnnotate(1051465388, 0, "symbol", elfSymbol.name);
        this.qpl.markerAnnotate(1051465388, 0, "exported", elfSymbol.exported);
        this.qpl.markerEnd(1051465388, 0, (short) 2);
    }

    private final native void queueLibraryForScan(String str);

    public static /* synthetic */ List runLibraryScan$default(DetectKitV2 detectKitV2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return detectKitV2.runLibraryScan(z);
    }

    private final native List scanNextLibrary();

    public final ElfMetadata collectLibraryMetadata(String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        ElfMetadata elfMetadataCollectLibraryMetadataNative = collectLibraryMetadataNative(str, z);
        if (z2) {
            Iterator it = elfMetadataCollectLibraryMetadataNative.symbols.iterator();
            while (it.hasNext()) {
                logSymbol(str, elfMetadataCollectLibraryMetadataNative, (ElfSymbol) it.next());
            }
        }
        return elfMetadataCollectLibraryMetadataNative;
    }

    public final boolean isLibraryQueueEmpty() {
        return getLibraryScanQueueLength() == 0;
    }

    public final List runLibraryScan(boolean z) {
        if (getLibraryScanQueueLength() == 0) {
            Iterator it = fetchLoadedLibraries().iterator();
            while (it.hasNext()) {
                queueLibraryForScan(AnonymousClass001.A0h(it));
            }
        }
        C09H c09hA1O = AbstractC16950jO.A1O();
        while (getLibraryScanQueueLength() > 0) {
            for (NativeCodeModification nativeCodeModification : scanNextLibrary()) {
                L7E l7e = C1J8.A00;
                String strA0Z = AbstractC10760Rg.A0Z("FILE:", nativeCodeModification.libraryName);
                Charset charset = AnonymousClass062.A05;
                String strA03 = C24750yX.A03(l7e.A01(strA0Z, charset));
                String strA032 = C24750yX.A03(l7e.A01(AbstractC10760Rg.A0Z("SYMBOL:", nativeCodeModification.name), charset));
                if (!this.ignoreHashes.contains(strA03) && !this.ignoreHashes.contains(strA032)) {
                    c09hA1O.add(nativeCodeModification);
                }
            }
            if (!z) {
                break;
            }
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    public final void setIgnoreHashes(List list) {
        C24750yX.A0G(list, 0);
        this.ignoreHashes = list;
    }
}
