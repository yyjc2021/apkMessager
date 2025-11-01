package p000X;

import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23530vH extends ContentProvider {
    public final AtomicBoolean A01 = new AtomicBoolean();
    public final C11D A00 = new C11D(this);

    public abstract MatrixCursor A06(Uri uri, String str);

    @Override // android.content.ContentProvider
    public final ContentProviderResult[] applyBatch(ArrayList arrayList) {
        C24750yX.A0G(arrayList, 0);
        A04("applyBatch");
        A05("applyBatch");
        try {
            A02();
            ContentProviderResult[] contentProviderResultArrApplyBatch = super.applyBatch(arrayList);
            C24750yX.A0C(contentProviderResultArrApplyBatch);
            return contentProviderResultArrApplyBatch;
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        C24750yX.A0G(str, 0);
        A04("call");
        A05("call");
        try {
            A02();
            return null;
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        C24750yX.A0G(uri, 0);
        A04("delete");
        A05("delete");
        try {
            A02();
            throw AnonymousClass001.A0p();
        } catch (Throwable th) {
            A03();
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        C24750yX.A0G(uri, 0);
        A04("getType");
        A05("getType");
        try {
            A01();
            throw AnonymousClass001.A0p();
        } catch (Throwable th) {
            A03();
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        C24750yX.A0G(uri, 0);
        A04("insert");
        A05("insert");
        try {
            A02();
            throw AnonymousClass001.A0p();
        } catch (Throwable th) {
            A03();
            throw th;
        }
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        A04("onConfigurationChanged");
        try {
            if (this.A01.get()) {
                super.onConfigurationChanged(configuration);
            }
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        C24750yX.A0G(uri, 0);
        A04("query");
        A05("query");
        try {
            A01();
            return A06(uri, str);
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C24750yX.A0G(uri, 0);
        A04("update");
        A05("update");
        try {
            A02();
            throw AnonymousClass001.A0p();
        } catch (Throwable th) {
            A03();
            throw th;
        }
    }

    private final void A00() {
        AtomicBoolean atomicBoolean = this.A01;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                A07();
                atomicBoolean.set(true);
            }
        }
    }

    @NeverInline
    public static final void A03() {
        C0CT.A00(512L, -1210567403);
    }

    @NeverInline
    private final void A04(String str) {
        if (Systrace.A0F(512L)) {
            C0CT.A01(512L, AbstractC10760Rg.A0b(AnonymousClass001.A0X(this), str, '.'), -435602247);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r1 = r9.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        r1 = r7.invoke(r5);
        r6.A01(r5, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008d, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        r2.remove(r5);
        r4.notifyAll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b3, code lost:
    
        p000X.AnonymousClass001.A1M(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00a4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[Catch: Exception -> 0x00cf, TRY_ENTER, TryCatch #0 {Exception -> 0x00cf, blocks: (B:11:0x0028, B:12:0x0035, B:54:0x00b3, B:55:0x00b6, B:18:0x005a, B:33:0x008d, B:61:0x00c0, B:23:0x0077, B:27:0x0080, B:44:0x009d, B:60:0x00bd, B:20:0x0069, B:22:0x006f, B:13:0x003e, B:15:0x0048, B:17:0x0057), top: B:75:0x0028, inners: #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A05(String str) {
        C0H5 c0h5A00;
        C15490fM c15490fM;
        C260413o c260413o;
        Object objInvoke;
        C0OX c0ox = C0OW.A00;
        if (c0ox.A00.isEmpty()) {
            return;
        }
        Context context = getContext();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", context != null ? context.getPackageName() : StrictModeDI.empty, AnonymousClass001.A0Y(this));
        C11D c11d = this.A00;
        if (c11d != null) {
            try {
                c15490fM = c11d.A00;
                c260413o = new C260413o();
                Function1 function1 = c11d.A02;
                C24750yX.A0G(function1, 1);
            } catch (Exception e) {
                C18960nH.A0Q("CallerAppIdentity", e, "CallerAppIdentity#getCallerAppIdentity failed to get AppIdentity");
                c0h5A00 = null;
            }
            while (true) {
                ReentrantReadWriteLock reentrantReadWriteLock = c15490fM.A02;
                reentrantReadWriteLock.readLock().lock();
                try {
                    C15480fL c15480fL = (C15480fL) c15490fM.A00.get(c260413o);
                    if (c15480fL != null) {
                        long jNanoTime = System.nanoTime();
                        c15480fL.A00 = jNanoTime;
                        if (c15480fL.A01 - jNanoTime > 0) {
                            break;
                        }
                        AnonymousClass001.A1M(reentrantReadWriteLock);
                        Object objA0S = AnonymousClass001.A0S();
                        ConcurrentHashMap concurrentHashMap = c15490fM.A01;
                        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(c260413o, objA0S);
                        if (objPutIfAbsent == null) {
                            try {
                                if (!c15490fM.A02(c260413o)) {
                                    break;
                                }
                                synchronized (objA0S) {
                                    try {
                                        concurrentHashMap.remove(c260413o);
                                        objA0S.notifyAll();
                                    } finally {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                synchronized (objA0S) {
                                    concurrentHashMap.remove(c260413o);
                                    objA0S.notifyAll();
                                    while (true) {
                                    }
                                }
                            }
                        } else {
                            synchronized (objPutIfAbsent) {
                                while (concurrentHashMap.get(c260413o) == objPutIfAbsent) {
                                    try {
                                        try {
                                            objPutIfAbsent.wait();
                                        } catch (InterruptedException e2) {
                                            C18960nH.A0Q("AppTrayAdapter", e2, "Barrier got interrupted.");
                                            objInvoke = null;
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                    if (c0h5A00 == null) {
                        c0ox.A00(context, strLocaleSafe, str);
                        return;
                    }
                    String strA05 = c0h5A00.A05();
                    C24750yX.A0C(strA05);
                    c0ox.A01(context, strLocaleSafe, str, c0h5A00.toString(), strA05);
                    return;
                } catch (Throwable th2) {
                    AnonymousClass001.A1M(reentrantReadWriteLock);
                    throw th2;
                }
            }
            c0h5A00 = (C0H5) objInvoke;
        } else {
            c0h5A00 = null;
            if (context == null) {
                return;
            }
            try {
                c0h5A00 = C0H5.A00(context, C0n7.A00().A00);
            } catch (SecurityException unused) {
            }
            if (c0h5A00 == null) {
            }
        }
        if (context == null) {
            return;
        }
        if (c0h5A00 == null) {
        }
    }

    public void A07() {
    }

    @Override // android.content.ContentProvider
    public final boolean isTemporary() {
        A04("isTemporary");
        try {
            A01();
            return super.isTemporary();
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onLowMemory() {
        if (this.A01.get()) {
            A04("onLowMemory");
            try {
                super.onLowMemory();
            } finally {
                A03();
            }
        }
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (this.A01.get()) {
            A04("onTrimMemory");
            try {
                super.onTrimMemory(i);
            } finally {
                A03();
            }
        }
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        A04("shutdown");
        A03();
    }

    private final void A01() {
        A00();
        if (Binder.getCallingUid() == Process.myUid() && Binder.getCallingPid() == Process.myPid()) {
            return;
        }
        Set setA00 = C14Y.A00().A00();
        if (!(setA00 instanceof Collection) || !setA00.isEmpty()) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String strA0Y = AnonymousClass001.A0Y(this);
                C24750yX.A0C(strA0Y);
                if (AbstractC18130li.A0V(strA0Y, strA0h, false)) {
                    throw AbstractC10760Rg.A07(this, "Content Provider blocked by kill switch for ", strA0Y);
                }
            }
        }
        AbstractC23540vI abstractC23540vI = (AbstractC23540vI) this;
        if (!C0P0.A00(abstractC23540vI.getContext(), abstractC23540vI.A08())) {
            throw AbstractC10760Rg.A07(this, "Component access not allowed for ", AnonymousClass001.A0Y(this));
        }
    }

    private final void A02() {
        A00();
        if (Binder.getCallingUid() == Process.myUid() && Binder.getCallingPid() == Process.myPid()) {
            return;
        }
        Set setA00 = C14Y.A00().A00();
        if (!(setA00 instanceof Collection) || !setA00.isEmpty()) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String strA0Y = AnonymousClass001.A0Y(this);
                C24750yX.A0C(strA0Y);
                if (AbstractC18130li.A0V(strA0Y, strA0h, false)) {
                    throw AbstractC10760Rg.A07(this, "Content Provider blocked by kill switch for ", strA0Y);
                }
            }
        }
        AbstractC23540vI abstractC23540vI = (AbstractC23540vI) this;
        if (!C0P0.A00(abstractC23540vI.getContext(), abstractC23540vI.A09())) {
            throw AbstractC10760Rg.A07(this, "Component access not allowed for ", AnonymousClass001.A0Y(this));
        }
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        C24750yX.A0I(uri, contentValuesArr);
        A04("bulkInsert");
        A05("bulkInsert");
        try {
            A02();
            return super.bulkInsert(uri, contentValuesArr);
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final String[] getStreamTypes(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("getStreamTypes");
        A05("getStreamTypes");
        try {
            A01();
            return null;
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openAssetFile(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("openAssetFile");
        A05("openAssetFile");
        try {
            if (AbstractC18130li.A0V(str, "w", false)) {
                A02();
            } else {
                A01();
            }
            return super.openAssetFile(uri, str);
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("openFile");
        A05("openFile");
        try {
            if (AbstractC18130li.A0V(str, "w", false)) {
                A02();
            } else {
                A01();
            }
            return super.openFile(uri, str);
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openTypedAssetFile(Uri uri, String str, Bundle bundle) {
        C24750yX.A0I(uri, str);
        A04("openTypedAssetFile");
        A05("openTypedAssetFile");
        try {
            A01();
            return super.openTypedAssetFile(uri, str, bundle);
        } finally {
            A03();
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C24750yX.A0G(uri, 0);
        A04("query");
        A05("query");
        try {
            A01();
            return A06(uri, str);
        } finally {
            A03();
        }
    }
}
