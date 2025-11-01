package com.facebook.java2js;

import android.content.res.AssetManager;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.jni.HybridClassBase;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Stack;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C18O;
import p000X.C20050pB;
import p000X.InterfaceC44099Kr5;
import p000X.J1N;
import p000X.J1U;
import p000X.J35;
import p000X.J50;
import p000X.J51;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class JSContext extends HybridClassBase {
    public static final JSContext $redex_init_class = null;
    public JSExecutionScope mCurrentLocalScope;
    public final JSExecutionScope mGlobalScope;
    public volatile boolean mMainThreadHoldingLock;
    public long mNativeCtx;
    public volatile long mNextBackgroundLockTime;

    static {
        if (J1N.A00) {
            return;
        }
        J1N.A00 = true;
        C20050pB.loadLibrary("java2js");
    }

    public JSContext(String str, String str2, String str3, String str4, ScheduledExecutorService scheduledExecutorService, String str5, boolean z, boolean z2, int i, int i2, long j, InterfaceC44099Kr5 interfaceC44099Kr5) {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.mNextBackgroundLockTime = SystemClock.uptimeMillis();
        this.mMainThreadHoldingLock = false;
        initHybrid("Global", "com.facebook.orca", str3, "NT:State", null, false, 33554432, 67108864);
        int andDecrement = JSMemoryArena.sGlobalArenaCounter.getAndDecrement();
        JSMemoryArena jSMemoryArena = new JSMemoryArena();
        J51 j51 = new J51();
        j51.A03 = new J50[4];
        j51.A02 = new J50[4];
        j51.A00 = 65535;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jSMemoryArena.mTable = j51;
        AnonymousClass066.A04(AbstractC36437HSs.A1Z(andDecrement, 8388607));
        AnonymousClass066.A04(andDecrement >= -8388607);
        jSMemoryArena.mArenaId = andDecrement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JSMemoryArena.sArenas.put(Integer.valueOf(andDecrement), jSMemoryArena);
        JSExecutionScope jSExecutionScope = new JSExecutionScope();
        jSExecutionScope.jsContext = this;
        jSExecutionScope.memoryArena = jSMemoryArena;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.mGlobalScope = jSExecutionScope;
    }

    private native JSValue callModuleMethodNative(String str, String str2, JSValue[] jSValueArr);

    private native void evaluateSourceCodeNative(AssetManager assetManager, String str);

    private native void evaluateSourceCodeNative(File file);

    private native void evaluateSourceCodeNative(File file, String str);

    private native void evaluateSourceCodeNative(byte[] bArr, String str);

    private native long getGlobalObjectNative();

    private native void initHybrid(String str, String str2, String str3, String str4, ScheduledExecutorService scheduledExecutorService, boolean z, int i, int i2);

    private native long jsiRuntime();

    private native void lock();

    private native void registerSegmentNative(int i, String str);

    private native void setScopeNative(JSExecutionScope jSExecutionScope);

    private native void unlock();

    public void evaluateSourceCode(byte[] bArr, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        JSExecutionScope jSExecutionScope = this.mGlobalScope;
        jSExecutionScope.enter();
        try {
            evaluateSourceCodeNative(bArr, "NTStateUtil");
            jSExecutionScope.close();
        } catch (Throwable th) {
            try {
                jSExecutionScope.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public void finalize() {
        C0DX.A09(-1066917983, C0DX.A03(-646510810));
    }

    public final LocalJSRef getGlobalObject(JSExecutionScope jSExecutionScope) {
        AnonymousClass066.A06(C18O.A1W(jSExecutionScope.jsContext, this), "scope is not associated with this context");
        Stack stack = (Stack) JSExecutionScope.sThreadScopes.get();
        AnonymousClass066.A05(!stack.empty());
        AnonymousClass066.A06(jSExecutionScope == ((J35) stack.peek()).A01, "scope is not the current scope");
        return new LocalJSRef(getGlobalObjectNative());
    }

    public native int localReferences();

    public void lockWrapper() {
        lock();
    }

    public void setScope(JSExecutionScope jSExecutionScope) {
        J1U.A01++;
        if (jSExecutionScope != this.mCurrentLocalScope) {
            this.mCurrentLocalScope = jSExecutionScope;
            setScopeNative(jSExecutionScope);
        }
    }

    public native void shrinkLocalReferencesTable(int i);

    public void unlockWrapper() {
        unlock();
    }
}
