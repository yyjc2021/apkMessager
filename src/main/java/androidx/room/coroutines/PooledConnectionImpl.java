package androidx.room.coroutines;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC103134ru;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22810u3;
import p000X.AnonymousClass001;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C18N;
import p000X.C22712AqD;
import p000X.C28998Dko;
import p000X.C29005Dkv;
import p000X.C29008Dky;
import p000X.C48906Nd7;
import p000X.C48M;
import p000X.EnumC103264sD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50424OSc;
import p000X.InterfaceC50574Oap;
import p000X.InterfaceC50575Oaq;
import p000X.InterfaceC50857OfT;
import p000X.MOA;
import p000X.OI0;
import p000X.OIC;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PooledConnectionImpl implements InterfaceC50575Oaq, InterfaceC50424OSc {
    public OIC A00;
    public AtomicBoolean A01;
    public C06E A02;
    public boolean A03;

    public final class TransactionImpl implements InterfaceC50424OSc, InterfaceC50574Oap {
        public TransactionImpl() {
        }

        @Override // p000X.InterfaceC50424OSc
        public InterfaceC50857OfT B8W() {
            return PooledConnectionImpl.this.A00;
        }

        @Override // p000X.InterfaceC161867ho
        public Object DK4(String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
            return PooledConnectionImpl.this.DK4(str, interfaceC09350Kg, function1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.48M] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(EnumC103264sD enumC103264sD, PooledConnectionImpl pooledConnectionImpl, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        OIC oic;
        if (C22712AqD.A02(1, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(pooledConnectionImpl, interfaceC09350Kg, 1);
            }
        }
        Object obj = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            OIC oic2 = pooledConnectionImpl.A00;
            C22712AqD.A00(pooledConnectionImpl, enumC103264sD, oic2, c22712AqD, 1);
            Object objBej = oic2.A03.Bej(c22712AqD);
            oic = oic2;
            if (objBej == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r3 = (C48M) c22712AqD.A03;
            enumC103264sD = (EnumC103264sD) c22712AqD.A02;
            pooledConnectionImpl = (PooledConnectionImpl) c22712AqD.A01;
            C0AX.A01(obj);
            oic = r3;
        }
        try {
            C06E c06e = pooledConnectionImpl.A02;
            int size = c06e.size();
            if (c06e.isEmpty()) {
                int iOrdinal = enumC103264sD.ordinal();
                if (iOrdinal == 0) {
                    AbstractC103134ru.A00(pooledConnectionImpl.A00, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    AbstractC103134ru.A00(pooledConnectionImpl.A00, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    AbstractC103134ru.A00(pooledConnectionImpl.A00, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                AbstractC103134ru.A00(pooledConnectionImpl.A00, AbstractC10760Rg.A0R("SAVEPOINT '", '\'', size));
            }
            MOA moa = new MOA();
            moa.A00 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c06e.addLast(moa);
            return C0Es.A00;
        } finally {
            oic.DGa(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(EnumC103264sD enumC103264sD, PooledConnectionImpl pooledConnectionImpl, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) throws Throwable {
        C29005Dkv c29005Dkv;
        if (C29005Dkv.A01(0, interfaceC09350Kg)) {
            c29005Dkv = (C29005Dkv) interfaceC09350Kg;
            int i = c29005Dkv.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29005Dkv.A01 = i - Integer.MIN_VALUE;
            } else {
                c29005Dkv = new C29005Dkv(pooledConnectionImpl, interfaceC09350Kg, 0);
            }
        }
        Object objInvoke = c29005Dkv.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c29005Dkv.A01;
        ?? th = 4;
        try {
            try {
                if (i2 == 0) {
                    C0AX.A01(objInvoke);
                    if (enumC103264sD == null) {
                        enumC103264sD = EnumC103264sD.A02;
                    }
                    c29005Dkv.A02 = pooledConnectionImpl;
                    c29005Dkv.A03 = function2;
                    c29005Dkv.A01 = 1;
                    if (A00(enumC103264sD, pooledConnectionImpl, c29005Dkv) != c0ay) {
                    }
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        int i3 = c29005Dkv.A00;
                        pooledConnectionImpl = (PooledConnectionImpl) c29005Dkv.A02;
                        C0AX.A01(objInvoke);
                        th = i3;
                        boolean z = th != 0;
                        c29005Dkv.A02 = objInvoke;
                        c29005Dkv.A01 = 3;
                        return A02(pooledConnectionImpl, c29005Dkv, z) == c0ay ? objInvoke : c0ay;
                    }
                    if (i2 == 3 || i2 == 4) {
                        Object obj = c29005Dkv.A02;
                        C0AX.A01(objInvoke);
                        return obj;
                    }
                    if (i2 != 5) {
                        throw AnonymousClass001.A0N();
                    }
                    Throwable th2 = (Throwable) c29005Dkv.A03;
                    C0AX.A01(objInvoke);
                    throw th2;
                }
                function2 = (Function2) c29005Dkv.A03;
                pooledConnectionImpl = (PooledConnectionImpl) c29005Dkv.A02;
                C0AX.A01(objInvoke);
                TransactionImpl transactionImpl = pooledConnectionImpl.new TransactionImpl();
                c29005Dkv.A02 = pooledConnectionImpl;
                c29005Dkv.A03 = null;
                c29005Dkv.A00 = 1;
                c29005Dkv.A01 = 2;
                objInvoke = function2.invoke(transactionImpl, c29005Dkv);
                if (objInvoke != c0ay) {
                    th = 1;
                    if (th != 0) {
                    }
                    c29005Dkv.A02 = objInvoke;
                    c29005Dkv.A01 = 3;
                    if (A02(pooledConnectionImpl, c29005Dkv, z) == c0ay) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    c29005Dkv.A02 = th;
                    c29005Dkv.A03 = th4;
                    c29005Dkv.A01 = 5;
                    if (A02(pooledConnectionImpl, c29005Dkv, false) == c0ay) {
                        return c0ay;
                    }
                    throw th4;
                }
            }
        } catch (SQLException e) {
            if (th == 0) {
                throw e;
            }
            AbstractC22810u3.A01(th, e);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.48M] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(PooledConnectionImpl pooledConnectionImpl, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28998Dko c28998Dko;
        OIC oic;
        OIC oic2;
        String strA0R;
        if (C28998Dko.A00(0, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i = c28998Dko.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(pooledConnectionImpl, interfaceC09350Kg, 0);
            }
        }
        Object obj = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28998Dko.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            OIC oic3 = pooledConnectionImpl.A00;
            c28998Dko.A01 = pooledConnectionImpl;
            c28998Dko.A02 = oic3;
            c28998Dko.A04 = z;
            c28998Dko.A00 = 1;
            Object objBej = oic3.A03.Bej(c28998Dko);
            oic = oic3;
            if (objBej == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z = c28998Dko.A04;
            ?? r4 = (C48M) c28998Dko.A02;
            pooledConnectionImpl = (PooledConnectionImpl) c28998Dko.A01;
            C0AX.A01(obj);
            oic = r4;
        }
        try {
            C06E c06e = pooledConnectionImpl.A02;
            if (c06e.isEmpty()) {
                throw AnonymousClass001.A0P("Not in a transaction");
            }
            MOA moa = (MOA) AbstractC11850Vz.A03(c06e);
            if (z) {
                if (c06e.isEmpty()) {
                    oic2 = pooledConnectionImpl.A00;
                    strA0R = "END TRANSACTION";
                } else {
                    oic2 = pooledConnectionImpl.A00;
                    strA0R = AbstractC10760Rg.A0R("RELEASE SAVEPOINT '", '\'', moa.A00);
                }
            } else if (c06e.isEmpty()) {
                oic2 = pooledConnectionImpl.A00;
                strA0R = "ROLLBACK TRANSACTION";
            } else {
                oic2 = pooledConnectionImpl.A00;
                strA0R = AbstractC10760Rg.A0R("ROLLBACK TRANSACTION TO SAVEPOINT '", '\'', moa.A00);
            }
            AbstractC103134ru.A00(oic2, strA0R);
            return C0Es.A00;
        } finally {
            oic.DGa(null);
        }
    }

    @Override // p000X.InterfaceC50424OSc
    public InterfaceC50857OfT B8W() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50575Oaq
    public Boolean BSx(InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        if (this.A01.get()) {
            str = "Connection is recycled";
        } else {
            OI0 oi0 = (OI0) interfaceC09350Kg.getContext().get(OI0.A01);
            if (oi0 != null && oi0.A00 == this) {
                return AbstractC22353AkE.A0q(this.A02.isEmpty());
            }
            str = "Attempted to use connection on a different coroutine";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.48M] */
    @Override // p000X.InterfaceC161867ho
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DK4(String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C29008Dky c29008Dky;
        String str2;
        PooledConnectionImpl pooledConnectionImpl;
        OIC oic;
        if (C29008Dky.A02(1, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 1);
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (this.A01.get()) {
                str2 = "Connection is recycled";
            } else {
                OI0 oi0 = (OI0) c29008Dky.getContext().get(OI0.A01);
                if (oi0 == null || oi0.A00 != this) {
                    str2 = "Attempted to use connection on a different coroutine";
                } else {
                    OIC oic2 = this.A00;
                    c29008Dky.A01 = this;
                    C29008Dky.A00(str, function1, oic2, c29008Dky, 1);
                    if (oic2.A03.Bej(c29008Dky) == c0ay) {
                        return c0ay;
                    }
                    pooledConnectionImpl = this;
                    oic = oic2;
                }
            }
            AbstractC103134ru.A01(str2);
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ?? r4 = (C48M) c29008Dky.A04;
        function1 = (Function1) c29008Dky.A03;
        str = (String) c29008Dky.A02;
        pooledConnectionImpl = (PooledConnectionImpl) c29008Dky.A01;
        C0AX.A01(obj);
        oic = r4;
        try {
            C48906Nd7 c48906Nd7 = new C48906Nd7(pooledConnectionImpl, pooledConnectionImpl.A00.CiQ(str));
            try {
                Object objInvoke = function1.invoke(c48906Nd7);
                c48906Nd7.close();
                return objInvoke;
            } finally {
            }
        } finally {
            oic.DGa(null);
        }
    }

    @Override // p000X.InterfaceC50575Oaq
    public Object DLx(EnumC103264sD enumC103264sD, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        String str;
        if (this.A01.get()) {
            str = "Connection is recycled";
        } else {
            OI0 oi0 = (OI0) interfaceC09350Kg.getContext().get(OI0.A01);
            if (oi0 != null && oi0.A00 == this) {
                return A01(enumC103264sD, this, interfaceC09350Kg, function2);
            }
            str = "Attempted to use connection on a different coroutine";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }
}
