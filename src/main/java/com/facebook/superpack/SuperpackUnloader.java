package com.facebook.superpack;

import com.facebook.common.dextricks.DalvikInternals;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0ME;
import p000X.C18960nH;
import p000X.InterfaceC17600kh;

/* loaded from: classes.dex */
public class SuperpackUnloader implements InterfaceC17600kh {
    public static final Set COLD_START_LIBS;
    public static final Set HOLDOUT_LIBRARIES;
    public static final List sInMemoryLibraries;

    public static native long getProcessMappings(String str);

    public static native void releaseProcessMappings(long j);

    public static native void unload(long j, String str);

    static {
        String[] strArr = new String[34];
        System.arraycopy(new String[]{"libbreakpad.so", "libliger.so", DalvikInternals.LIBCOLDSTART_BASE_NAME, "libdexload.so", "libreliabilitymerged.so", "libsigquit.so", "libappstatelogger2.so", "libnative_allocation_hooks_installer_jni.so", "libforker.so", "libgrimsey.so", "libfb_mboost.so", "libplthooks.so", "libfbandroid_native_cppdistract_cppdistract.so", "libbreakpad_extra.so", "libfbandroid_native_sigmuxutils_sigmuxutils.so", "libxplat_pvd_segmentation_model_holder_plc_pytorch_model_holdersAndroid.so", "libdistractutil.so", "libchipsetmerged.so", "libvmasaver.so", "libdalvikdistract.so", "libfbandroid_native_museum_museum.so", "libglog.so", "libpando-core.so", "libpando-engine.so", "libxplat_third-party_jsoncpp_jsoncppAndroid.so", "libxplat_mobilenetwork_fbdomainsAndroid.so", "libfmt.so"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"libthird-party_boost_boost_contextAndroid.so", "libthird-party_boost_boostAndroid.so", "liblinkerutils.so", "libmem_alloc_marker.so", "libfbunwindstack.so", "liblive-query-jni.so", "libaospbugfixmerged.so"}, 0, strArr, 27, 7);
        HOLDOUT_LIBRARIES = AnonymousClass001.A0y(strArr);
        String[] strArr2 = new String[35];
        System.arraycopy(new String[]{"libfbandroid_native_cppdistract_cppdistract.so", "libfbandroid_native_museum_museum.so", "libglog.so", "libfbandroid_native_sigmuxutils_sigmuxutils.so", "libbreakpad.so", "libdexload.so", "libxplat_third-party_jsoncpp_jsoncppAndroid.so", "libappstatelogger2.so", "libpreconnector.so", "libxplat_mobilenetwork_fbdomainsAndroid.so", "libfmt.so", "libthird-party_boost_boost_contextAndroid.so", "libthird-party_boost_boostAndroid.so", "liblinkerutils.so", "libplthooks.so", "libmem_alloc_marker.so", "libfbunwindstack.so", "liblive-query-jni.so", DalvikInternals.LIBCOLDSTART_BASE_NAME, "libaospbugfixmerged.so", "libsigquit.so", "libreliabilitymerged.so", "libfb_mboost.so", "libtigonnativeauthedservice.so", "libimagepipeline.so", "libxplat_arfx_versioning_sdk_version_constants_constantsAndroid.so", "libard-upload.so"}, 0, strArr2, 0, 27);
        System.arraycopy(new String[]{"libIGL.so", "libimagesmerged.so", "libthreadutils-jni.so", "libclasstracing.so", "libunwindstack_stream.so", "libbreakpad_extra.so", "libfbnightwatch.so", "libreliablemediamonitor.so"}, 0, strArr2, 27, 8);
        COLD_START_LIBS = AnonymousClass001.A0y(strArr2);
        sInMemoryLibraries = Collections.synchronizedList(AnonymousClass001.A0t());
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.AbstractCollection, java.util.ArrayList, long] */
    @Override // p000X.InterfaceC17600kh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTrim(C0ME c0me) {
        long processMappings;
        if (c0me != C0ME.A08) {
            List list = sInMemoryLibraries;
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            ?? A0t = AnonymousClass001.A0t();
            if (c0me != C0ME.A03) {
                int size = arrayListA0v.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        arrayListA0v.get(size);
                        switch (c0me.ordinal()) {
                            case 0:
                            case 5:
                                A0t.add(null);
                            case 1:
                                throw AnonymousClass001.A0R("loadTime");
                            case 2:
                                throw AnonymousClass001.A0R("loadTime");
                            case 3:
                            case 4:
                                throw AnonymousClass001.A0R("name");
                        }
                    }
                }
            }
            try {
                try {
                    processMappings = getProcessMappings(".spk");
                } catch (RuntimeException e) {
                    e = e;
                    processMappings = 0;
                }
                try {
                    Iterator it = arrayListA0v.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("path");
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    C18960nH.A0H("SuperpackUnloader", "Failed to unload in-memory compressed libraries. Ignoring.", e);
                    if (processMappings == 0) {
                    }
                }
                if (processMappings == 0) {
                    releaseProcessMappings(processMappings);
                }
            } catch (Throwable th) {
                if (A0t != 0) {
                    releaseProcessMappings(A0t);
                }
                throw th;
            }
        }
    }
}
