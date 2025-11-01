package com.facebook.mobileconfig;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C1BS;
import p000X.C3BN;

/* loaded from: classes2.dex */
public class MobileConfigFileRepository {
    public static final String TAG = "MobileConfigFileRepository";
    public static final Map mFileCache = AnonymousClass001.A0w();
    public final Object mFileCacheLock = AnonymousClass001.A0S();

    public MobileConfigFileRepository() {
        throw AnonymousClass001.A0J("Cannot instantiate MobileConfigFileRepository.");
    }

    public static ByteBuffer getJavaByteBuffer(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (str == null || str.isEmpty()) {
            C18960nH.A0F(TAG, "Filename should not be null or empty.");
        }
        Map map = mFileCache;
        C3BN c3bn = (C3BN) map.get(str);
        if (c3bn != null) {
            if (c3bn.A00 != null) {
                c3bn.A01.incrementAndGet();
                return c3bn.A00;
            }
            C18960nH.A0E(TAG, "Cannot create new reference for null buffer.");
            throw AnonymousClass001.A0P("ByteBuffer has already been released.");
        }
        ByteBuffer buffer = readBuffer(str);
        if (buffer == null) {
            return null;
        }
        C3BN c3bn2 = new C3BN();
        c3bn2.A00 = buffer;
        c3bn2.A01 = new AtomicInteger(0);
        c3bn2.A02 = false;
        map.put(str, c3bn2);
        if (c3bn2.A00 != null) {
            c3bn2.A01.incrementAndGet();
            return c3bn2.A00;
        }
        C18960nH.A0E(TAG, "Cannot create new reference for null buffer.");
        throw AnonymousClass001.A0P("ByteBuffer has already been released.");
    }

    public static ByteBuffer readBuffer(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        File fileA0G = AnonymousClass001.A0G(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(fileA0G);
            try {
                FileChannel channel = fileInputStream.getChannel();
                try {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) channel.size());
                    byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                    channel.read(byteBufferAllocateDirect);
                    byteBufferAllocateDirect.flip();
                    String strA00 = C1BS.A00(byteBufferAllocateDirect, (int) fileA0G.length());
                    if (strA00.isEmpty()) {
                        channel.close();
                        fileInputStream.close();
                        return byteBufferAllocateDirect;
                    }
                    C18960nH.A0O(TAG, "Cannot validate (from direct read) \"%s\", err:%s", str, strA00);
                    channel.close();
                    fileInputStream.close();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0L(TAG, "Cannot open \"%s\"", e, str);
            return null;
        }
    }

    public static void releaseBuffer(String str) {
        if (str == null || str.isEmpty()) {
            C18960nH.A0F(TAG, "Filename should not be null or empty.");
        }
        Map map = mFileCache;
        C3BN c3bn = (C3BN) map.get(str);
        if (c3bn != null) {
            if (c3bn.A01.decrementAndGet() <= 0) {
                c3bn.A00 = null;
                c3bn.A02 = true;
            }
            if (c3bn.A02) {
                map.remove(str);
            }
        }
    }
}
