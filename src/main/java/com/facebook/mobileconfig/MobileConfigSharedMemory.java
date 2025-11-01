package com.facebook.mobileconfig;

import android.os.ParcelFileDescriptor;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.HashSet;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C20050pB;
import p000X.C68553Ba;
import p000X.C74603bS;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class MobileConfigSharedMemory {
    public static String TAG = "MobileConfigSharedMemory";
    public static final ReferenceQueue mBufferQueue;
    public static final HashSet references;

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
        mBufferQueue = new ReferenceQueue();
        references = AnonymousClass001.A0x();
    }

    public static synchronized void cleanupUnusedBuffers() {
        while (true) {
            Reference referencePoll = mBufferQueue.poll();
            if (referencePoll != null) {
                C74603bS c74603bS = (C74603bS) referencePoll;
                references.remove(c74603bS);
                int i = c74603bS.A00;
                long j = c74603bS.A02;
                int i2 = c74603bS.A01;
                String str = c74603bS.A03;
                if (!closeMemoryResources(i, j, i2, str)) {
                    C18960nH.A0N(TAG, "Failed to close memory resources %d %s", Integer.valueOf(i), str);
                }
                referencePoll.clear();
            }
        }
    }

    public static native int closeMemoryFile(int i);

    public static native int closeMemoryMap(long j, int i);

    public static boolean closeMemoryResources(int i, long j, int i2, String str) {
        String str2;
        Object[] objArrA1a;
        String str3;
        int iCloseMemoryMap = closeMemoryMap(j, i2);
        if (iCloseMemoryMap != 0) {
            str2 = TAG;
            objArrA1a = C18O.A1a(Integer.valueOf(i), str, iCloseMemoryMap);
            str3 = "Failed to close mmap %d %s result: %d";
        } else {
            int iCloseMemoryFile = closeMemoryFile(i);
            if (iCloseMemoryFile == 0) {
                return true;
            }
            str2 = TAG;
            objArrA1a = C18O.A1a(Integer.valueOf(i), str, iCloseMemoryFile);
            str3 = "Failed to close file %d %s result: %d";
        }
        C18960nH.A0N(str2, str3, objArrA1a);
        return false;
    }

    public static native Object createByteBufferFromMap(long j, int i);

    public static native int createNewSharedMemoryRegion(int i, String str);

    public static C68553Ba createSharedMemory(int i, String str) {
        int iCreateNewSharedMemoryRegion = createNewSharedMemoryRegion(i, str);
        if (iCreateNewSharedMemoryRegion < 0) {
            C18960nH.A0N(TAG, "Failed to create shared memory region %s Error: %d", AnonymousClass001.A1a(str, iCreateNewSharedMemoryRegion));
            return null;
        }
        C68553Ba c68553Ba = new C68553Ba();
        c68553Ba.A02 = -1L;
        c68553Ba.A00 = iCreateNewSharedMemoryRegion;
        c68553Ba.A01 = i;
        c68553Ba.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c68553Ba;
    }

    public static C68553Ba fromFd(ParcelFileDescriptor parcelFileDescriptor, int i, String str) {
        if (parcelFileDescriptor == null) {
            return null;
        }
        int iDetachFd = parcelFileDescriptor.detachFd();
        C68553Ba c68553Ba = new C68553Ba();
        c68553Ba.A02 = -1L;
        c68553Ba.A00 = iDetachFd;
        c68553Ba.A01 = i;
        c68553Ba.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c68553Ba;
    }

    public static synchronized ByteBuffer getByteBuffer(C68553Ba c68553Ba) {
        ByteBuffer byteBuffer;
        byteBuffer = null;
        if (c68553Ba == null) {
            C18960nH.A0E(TAG, "Failed to create buffer. Invalid memory info");
        } else if (c68553Ba.A02 > 0) {
            C18960nH.A0E(TAG, "Failed to create buffer. Buffer already created for shared memory region");
        } else {
            int i = c68553Ba.A01;
            int i2 = c68553Ba.A00;
            long jMemoryMapRegion = memoryMapRegion(i, i2);
            if (jMemoryMapRegion < 0) {
                C18960nH.A0N(TAG, "Failed to create memory region for shared memory %d %s", Integer.valueOf(i2), c68553Ba.A03);
            } else {
                c68553Ba.A02 = jMemoryMapRegion;
                byteBuffer = (ByteBuffer) createByteBufferFromMap(jMemoryMapRegion, i);
                ReferenceQueue referenceQueue = mBufferQueue;
                long j = c68553Ba.A02;
                String str = c68553Ba.A03;
                C74603bS c74603bS = new C74603bS(byteBuffer, referenceQueue);
                c74603bS.A00 = i2;
                c74603bS.A01 = i;
                c74603bS.A02 = j;
                c74603bS.A03 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                references.add(c74603bS);
            }
        }
        return byteBuffer;
    }

    public static ParcelFileDescriptor getParcelFileDescriptor(C68553Ba c68553Ba) {
        if (c68553Ba == null) {
            return null;
        }
        return ParcelFileDescriptor.fromFd(c68553Ba.A00);
    }

    public static native long memoryMapRegion(int i, int i2);
}
