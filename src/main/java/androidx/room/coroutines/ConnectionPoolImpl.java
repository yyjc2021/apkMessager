package androidx.room.coroutines;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC065506r;
import p000X.AbstractC103134ru;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22810u3;
import p000X.AbstractC36435HSq;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C06E;
import p000X.C06q;
import p000X.C0AQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RU;
import p000X.C18N;
import p000X.C22389Akp;
import p000X.C24750yX;
import p000X.C50233OHt;
import p000X.C5KH;
import p000X.C5U2;
import p000X.C74363az;
import p000X.C77013hp;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC165567oD;
import p000X.L74;
import p000X.OI0;
import p000X.OIC;
import p000X.OLT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ConnectionPoolImpl implements InterfaceC165567oD {
    public Pool A01;
    public Pool A02;
    public C5KH A03;
    public ThreadLocal A04 = new ThreadLocal();
    public AtomicBoolean A05 = AbstractC93744aC.A10();
    public long A00 = AbstractC065506r.A02(C06q.A08, 30);

    public ConnectionPoolImpl(C5KH c5kh) {
        this.A03 = c5kh;
        Pool pool = new Pool(new C50233OHt(c5kh, 1), 1);
        this.A01 = pool;
        this.A02 = pool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01a2: IGET (r2 I:java.lang.Object) = (r5 I:X.03G) A[Catch: all -> 0x022b, TRY_ENTER] X.03G.element java.lang.Object, block:B:77:0x01a2 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3 A[Catch: all -> 0x019f, TryCatch #7 {all -> 0x019f, blocks: (B:15:0x003e, B:49:0x00dd, B:51:0x00e3, B:56:0x00fa, B:59:0x0114, B:63:0x011e, B:72:0x019a, B:73:0x019e, B:70:0x015c, B:42:0x00ad), top: B:122:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.03G] */
    @Override // p000X.InterfaceC165567oD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DJv(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, boolean z) throws Throwable {
        OLT olt;
        ?? r5;
        String str;
        Pool pool;
        C03G c03gA0x;
        InterfaceC09530Lf context;
        C03G c03gA0x2;
        ConnectionPoolImpl connectionPoolImpl;
        long j;
        C22389Akp c22389Akp;
        Object objInvoke;
        OIC oic;
        PooledConnectionImpl pooledConnectionImpl;
        Object obj = function2;
        boolean z2 = z;
        if (interfaceC09350Kg instanceof OLT) {
            olt = (OLT) interfaceC09350Kg;
            int i = olt.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olt.label = i - Integer.MIN_VALUE;
            } else {
                olt = new OLT(this, interfaceC09350Kg);
            }
        }
        Object objA00 = olt.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olt.label;
        int i3 = 1;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                if (!this.A05.get()) {
                    PooledConnectionImpl pooledConnectionImpl2 = (PooledConnectionImpl) this.A04.get();
                    if (pooledConnectionImpl2 == null) {
                        OI0 oi0 = (OI0) olt.getContext().get(OI0.A01);
                        pooledConnectionImpl2 = oi0 != null ? oi0.A00 : null;
                    }
                    if (pooledConnectionImpl2 == null) {
                        pool = z ? this.A01 : this.A02;
                        c03gA0x = AbstractC22352AkD.A0x();
                        context = olt.getContext();
                        c03gA0x2 = AbstractC22352AkD.A0x();
                        try {
                            j = this.A00;
                            c22389Akp = new C22389Akp(pool, c03gA0x2, null, 17);
                            olt.L$0 = this;
                            olt.L$1 = obj;
                            olt.L$2 = pool;
                            olt.L$3 = c03gA0x;
                            olt.L$4 = context;
                            olt.L$5 = c03gA0x2;
                            olt.Z$0 = z2;
                            olt.label = 3;
                        } catch (Throwable th) {
                            th = th;
                            connectionPoolImpl = this;
                        }
                        if (C5U2.A00(olt, c22389Akp, AbstractC43451vZ.A00(j)) != c0ay) {
                            connectionPoolImpl = this;
                            obj = obj;
                            th = null;
                            oic = (OIC) c03gA0x2.element;
                            if (oic == null) {
                            }
                            c03gA0x.element = pooledConnectionImpl;
                            if (!(th instanceof C77013hp)) {
                            }
                        }
                    } else if (z || !pooledConnectionImpl2.A03) {
                        if (olt.getContext().get(OI0.A01) == null) {
                            OI0 oi02 = new OI0();
                            oi02.A00 = pooledConnectionImpl2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ThreadLocal threadLocal = this.A04;
                            C24750yX.A0G(threadLocal, 0);
                            InterfaceC09530Lf interfaceC09530LfA02 = C0AQ.A02(oi02, new C74363az(pooledConnectionImpl2, threadLocal));
                            L74 l74 = new L74(pooledConnectionImpl2, obj, null, 28);
                            olt.label = 1;
                            objInvoke = AbstractC42681u7.A00(olt, interfaceC09530LfA02, l74);
                        } else {
                            olt.label = 2;
                            objInvoke = obj.invoke(pooledConnectionImpl2, olt);
                        }
                        if (objInvoke != c0ay) {
                            return objInvoke;
                        }
                    } else {
                        str = "Cannot upgrade connection from reader to writer";
                    }
                    return c0ay;
                }
                i3 = 21;
                str = "Connection pool is closed";
                AbstractC103134ru.A02(str, i3);
                throw C0RU.createAndThrow();
            }
            if (i2 == 1 || i2 == 2) {
                C0AX.A01(objA00);
                return objA00;
            }
            if (i2 == 3) {
                z2 = olt.Z$0;
                c03gA0x2 = (C03G) olt.L$5;
                context = (InterfaceC09530Lf) olt.L$4;
                c03gA0x = (C03G) olt.L$3;
                pool = (Pool) olt.L$2;
                obj = olt.L$1;
                connectionPoolImpl = (ConnectionPoolImpl) olt.L$0;
                try {
                    C0AX.A01(objA00);
                    obj = obj;
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                oic = (OIC) c03gA0x2.element;
                if (oic == null) {
                    C24750yX.A0G(context, 0);
                    oic.A02 = context;
                    oic.A01 = new Throwable();
                    if (connectionPoolImpl.A01 != connectionPoolImpl.A02) {
                        boolean z3 = z2;
                        pooledConnectionImpl = new PooledConnectionImpl();
                        pooledConnectionImpl.A00 = oic;
                        pooledConnectionImpl.A03 = z3;
                        pooledConnectionImpl.A02 = new C06E();
                        pooledConnectionImpl.A01 = AbstractC36435HSq.A1K(false);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    pooledConnectionImpl = null;
                }
                c03gA0x.element = pooledConnectionImpl;
                if (!(th instanceof C77013hp)) {
                    String str2 = z2 ? "reader" : "writer";
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AbstractC10760Rg.A0k("Timed out attempting to acquire a ", str2, " connection."));
                    sbA0k.append('\n');
                    sbA0k.append('\n');
                    sbA0k.append("Writer pool:");
                    sbA0k.append('\n');
                    connectionPoolImpl.A02.A03(sbA0k);
                    sbA0k.append("Reader pool:");
                    sbA0k.append('\n');
                    connectionPoolImpl.A01.A03(sbA0k);
                    AbstractC103134ru.A02(sbA0k.toString(), 5);
                    throw C0RU.createAndThrow();
                }
                if (th != null) {
                    throw th;
                }
                if (pooledConnectionImpl == null) {
                    throw C18N.A0j();
                }
                OI0 oi03 = new OI0();
                oi03.A00 = pooledConnectionImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ThreadLocal threadLocal2 = connectionPoolImpl.A04;
                C24750yX.A0G(threadLocal2, 0);
                InterfaceC09530Lf interfaceC09530LfA022 = C0AQ.A02(oi03, new C74363az(pooledConnectionImpl, threadLocal2));
                L74 l742 = new L74(c03gA0x, obj, null, 29);
                olt.L$0 = pool;
                olt.L$1 = c03gA0x;
                olt.L$2 = null;
                olt.L$3 = null;
                olt.L$4 = null;
                olt.L$5 = null;
                olt.label = 4;
                objA00 = AbstractC42681u7.A00(olt, interfaceC09530LfA022, l742);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                c03gA0x = (C03G) olt.L$1;
                pool = (Pool) olt.L$0;
                C0AX.A01(objA00);
            }
            try {
                PooledConnectionImpl pooledConnectionImpl3 = (PooledConnectionImpl) c03gA0x.element;
                if (pooledConnectionImpl3 != null) {
                    if (pooledConnectionImpl3.A01.compareAndSet(false, true)) {
                        try {
                            AbstractC103134ru.A00(pooledConnectionImpl3.A00, "ROLLBACK TRANSACTION");
                        } catch (SQLException unused) {
                        }
                    }
                    OIC oic2 = pooledConnectionImpl3.A00;
                    oic2.A02 = null;
                    oic2.A01 = null;
                    pool.A02(oic2);
                }
            } catch (Throwable unused2) {
            }
            return objA00;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                try {
                    PooledConnectionImpl pooledConnectionImpl4 = (PooledConnectionImpl) r5.element;
                    if (pooledConnectionImpl4 == null) {
                        throw th4;
                    }
                    if (pooledConnectionImpl4.A01.compareAndSet(false, true)) {
                        try {
                            AbstractC103134ru.A00(pooledConnectionImpl4.A00, "ROLLBACK TRANSACTION");
                        } catch (SQLException unused3) {
                        }
                    }
                    OIC oic3 = pooledConnectionImpl4.A00;
                    oic3.A02 = null;
                    oic3.A01 = null;
                    interfaceC09350Kg.A02(oic3);
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC22810u3.A01(th3, th5);
                    throw th4;
                }
            }
        }
    }

    @Override // p000X.InterfaceC165567oD, java.lang.AutoCloseable
    public void close() {
        if (AbstractC44812L6r.A1Y(this.A05)) {
            this.A01.A01();
            this.A02.A01();
        }
    }
}
