package p000X;

import android.content.Intent;
import android.os.Looper;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.work.impl.WorkDatabase_Impl;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function2;

/* renamed from: X.79B */
/* loaded from: classes4.dex */
public abstract class C79B {
    public C102364qE A00;
    public C4q7 A01;
    public Executor A02;
    public Executor A03;
    public InterfaceC09530Lf A04;
    public C4D0 A05;
    public final C102304q5 A07 = new C102304q5(new C102294q4(this));
    public final ThreadLocal A08 = new ThreadLocal();
    public final Map A09 = C18N.A10();
    public boolean A06 = true;

    private InterfaceC165537oA A00() {
        C102354qD c102354qD;
        C4q7 c4q7 = this.A01;
        if (c4q7 == null) {
            C24750yX.A0O("connectionManager");
            throw C0RU.createAndThrow();
        }
        InterfaceC165567oD interfaceC165567oD = c4q7.A05;
        if (!(interfaceC165567oD instanceof C102354qD) || (c102354qD = (C102354qD) interfaceC165567oD) == null) {
            throw AnonymousClass001.A0P("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        }
        return c102354qD.A00.A00;
    }

    public static final void A01(C79B c79b) {
        c79b.A00().BP6().ARY();
        if (c79b.A0E()) {
            return;
        }
        C102364qE c102364qEA03 = c79b.A00;
        if (c102364qEA03 == null) {
            c102364qEA03 = c79b.A03();
        }
        c102364qEA03.A03.A07(c102364qEA03.A08, c102364qEA03.A07);
    }

    public C102364qE A02() {
        return new C102364qE(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    public C102364qE A03() {
        C102364qE c102364qE = this.A00;
        if (c102364qE != null) {
            return c102364qE;
        }
        C24750yX.A0O("internalTracker");
        throw C0RU.createAndThrow();
    }

    public InterfaceC161297gt A04() {
        return new C102314q6((WorkDatabase_Impl) this);
    }

    public Object A05(Callable callable) {
        A0A();
        try {
            Object objCall = callable.call();
            A0B();
            return objCall;
        } finally {
            A01(this);
        }
    }

    @NeverInline
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, boolean z) {
        C4q7 c4q7 = this.A01;
        if (c4q7 != null) {
            return c4q7.A05.DJv(interfaceC09350Kg, function2, z);
        }
        C24750yX.A0O("connectionManager");
        throw C0RU.createAndThrow();
    }

    @Deprecated(message = "No longer implemented by generated")
    public ArrayList A07() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C79D() { // from class: X.4qJ
        });
        arrayListA0t.add(new C102404qK());
        arrayListA0t.add(new C79D() { // from class: X.4qN
        });
        arrayListA0t.add(new C79D() { // from class: X.4qO
        });
        arrayListA0t.add(new C79D() { // from class: X.4qQ
        });
        arrayListA0t.add(new C102464qR());
        arrayListA0t.add(new C79D() { // from class: X.4qT
        });
        arrayListA0t.add(new C79D() { // from class: X.4qU
        });
        return arrayListA0t;
    }

    public HashMap A08() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(InterfaceC102504qV.class, Collections.emptyList());
        mapA0w.put(InterfaceC102514qW.class, Collections.emptyList());
        mapA0w.put(InterfaceC102524qX.class, Collections.emptyList());
        mapA0w.put(InterfaceC102534qY.class, Collections.emptyList());
        mapA0w.put(InterfaceC102544qZ.class, Collections.emptyList());
        mapA0w.put(InterfaceC102554qa.class, Collections.emptyList());
        mapA0w.put(InterfaceC102564qb.class, Collections.emptyList());
        mapA0w.put(InterfaceC102574qc.class, Collections.emptyList());
        return mapA0w;
    }

    public void A09() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw AnonymousClass001.A0P("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    @Deprecated(message = "beginTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void A0A() {
        A09();
        A09();
        InterfaceC165557oC interfaceC165557oCBP6 = A00().BP6();
        if (!interfaceC165557oCBP6.BSy()) {
            C102364qE c102364qEA03 = this.A00;
            if (c102364qEA03 == null) {
                c102364qEA03 = A03();
            }
            C8q5 c8q5 = new C8q5(c102364qEA03, null, 0);
            Thread.interrupted();
            AbstractC102924rJ.A00(C0AR.A00, new C186478q6(null, c8q5));
        }
        if (interfaceC165557oCBP6.Bcj()) {
            interfaceC165557oCBP6.ABQ();
        } else {
            interfaceC165557oCBP6.ABP();
        }
    }

    @Deprecated(message = "setTransactionSuccessful() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void A0B() {
        A00().BP6().D5i();
    }

    public final void A0C(InterfaceC50857OfT interfaceC50857OfT) {
        C24750yX.A0G(interfaceC50857OfT, 0);
        C102364qE c102364qEA03 = this.A00;
        if (c102364qEA03 == null) {
            c102364qEA03 = A03();
        }
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = c102364qEA03.A03;
        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ("PRAGMA query_only");
        try {
            interfaceC44831L7oCiQ.DD4();
            boolean zAc8 = interfaceC44831L7oCiQ.Ac8();
            interfaceC44831L7oCiQ.close();
            if (!zAc8) {
                AbstractC103134ru.A00(interfaceC50857OfT, "PRAGMA temp_store = MEMORY");
                AbstractC103134ru.A00(interfaceC50857OfT, "PRAGMA recursive_triggers = 1");
                AbstractC103134ru.A00(interfaceC50857OfT, "DROP TABLE IF EXISTS room_table_modification_log");
                AbstractC103134ru.A00(interfaceC50857OfT, triggerBasedInvalidationTracker.A05 ? "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)" : AbstractC18140lj.A0Y("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                C102374qG c102374qG = triggerBasedInvalidationTracker.A01;
                ReentrantLock reentrantLock = c102374qG.A01;
                reentrantLock.lock();
                try {
                    c102374qG.A00 = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (c102364qEA03.A04) {
                CXd cXd = c102364qEA03.A01;
                if (cXd != null) {
                    Intent intent = c102364qEA03.A00;
                    if (intent == null) {
                        throw AnonymousClass001.A0O();
                    }
                    cXd.A00(intent);
                }
            }
        } finally {
        }
    }

    public void A0D(Runnable runnable) {
        A0A();
        try {
            runnable.run();
            A0B();
        } finally {
            A01(this);
        }
    }

    public boolean A0E() {
        return A0G() && A00().BP6().BSy();
    }

    @NeverInline
    public final boolean A0F() {
        C4q7 c4q7 = this.A01;
        if (c4q7 == null) {
            C24750yX.A0O("connectionManager");
            throw C0RU.createAndThrow();
        }
        InterfaceC165567oD interfaceC165567oD = c4q7.A05;
        return (interfaceC165567oD instanceof C102354qD) && interfaceC165567oD != null;
    }

    @NeverInline
    public final boolean A0G() {
        C4q7 c4q7 = this.A01;
        if (c4q7 == null) {
            C24750yX.A0O("connectionManager");
            throw C0RU.createAndThrow();
        }
        InterfaceC165557oC interfaceC165557oC = c4q7.A00;
        if (interfaceC165557oC != null) {
            return interfaceC165557oC.isOpen();
        }
        return false;
    }
}
