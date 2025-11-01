package com.facebook.rtc.photosnapshots.jni;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.jni.HybridClassBase;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C18N;
import p000X.C21487AOp;
import p000X.C24750yX;
import p000X.C2CI;
import p000X.C2CJ;
import p000X.C2CZ;
import p000X.C2D2;
import p000X.C4GG;
import p000X.C53696QXf;

/* loaded from: classes5.dex */
public final class NativeSnapshotHelper extends HybridClassBase {
    public static final C53696QXf Companion = new C53696QXf();
    public Context context;

    /* renamed from: id */
    public long f3822id;
    public final Object pendingResultsLock = new Object();
    public final Object longTermStateLock = new Object();
    public final List pendingResults = AnonymousClass001.A0t();

    public NativeSnapshotHelper() {
        initHybrid();
    }

    public static final ByteBuffer getDirectByteBuffer(int i) {
        return Companion.getDirectByteBuffer(i);
    }

    private final native void initHybrid();

    public final boolean hasPendingRequests() {
        boolean zA1b;
        synchronized (this.pendingResultsLock) {
            zA1b = AbstractC165607oQ.A1b(this.pendingResults);
        }
        return zA1b;
    }

    public final void init(Context context, long j) {
        synchronized (this.longTermStateLock) {
            if (this.context == null && context != null) {
                this.context = context.getApplicationContext();
                this.f3822id = j;
            }
        }
    }

    public final void onSnapshotReady(ByteBuffer byteBuffer, int i, int i2) {
        Context context;
        ImmutableList immutableListCopyOf;
        C24750yX.A0G(byteBuffer, 0);
        synchronized (this.longTermStateLock) {
            context = this.context;
        }
        synchronized (this.pendingResultsLock) {
            immutableListCopyOf = ImmutableList.copyOf((Collection) this.pendingResults);
            this.pendingResults.clear();
        }
        if (context == null) {
            C53696QXf.A00("NativeSnapshotHelper::mContext is null", immutableListCopyOf);
            return;
        }
        byteBuffer.rewind();
        C2D2 c2d2A03 = null;
        try {
            C2D2 c2d2A032 = new C2CI(new C2CJ(new C2CZ(context))).A05().A03(i, i2);
            try {
                try {
                    ((Bitmap) c2d2A032.A09()).copyPixelsFromBuffer(byteBuffer);
                    C06D.A04(c2d2A032.A0A());
                    C2D2 c2d2A07 = c2d2A032.A07();
                    C21487AOp c21487AOp = new C21487AOp();
                    c21487AOp.A00 = c2d2A07;
                    c2d2A03 = C2D2.A03(c21487AOp);
                } catch (IllegalArgumentException unused) {
                    C53696QXf.A00("NativeSnapshotHelper: invalid bitmapReference", immutableListCopyOf);
                }
                if (c2d2A03 != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableListCopyOf);
                    while (c4ggA0e.hasNext()) {
                        SettableFuture settableFuture = (SettableFuture) c4ggA0e.next();
                        if (!settableFuture.isCancelled()) {
                            settableFuture.set(c2d2A03.A07());
                        }
                    }
                }
            } finally {
                C2D2.A04(c2d2A032);
            }
        } finally {
            C2D2.A04(c2d2A03);
        }
    }
}
