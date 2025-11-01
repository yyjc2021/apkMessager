package p000X;

import java.io.File;
import java.nio.channels.FileChannel;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nd5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48904Nd5 implements C5KH {
    public final C5KH A00;
    public final /* synthetic */ C4q7 A01;

    public C48904Nd5(C4q7 c4q7, C5KH c5kh) {
        this.A01 = c4q7;
        this.A00 = c5kh;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    @Override // p000X.C5KH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC50857OfT CfC(String str) {
        boolean z;
        ReentrantLock reentrantLock;
        boolean z2;
        Object objA0u;
        FileChannel channel = null;
        String strA0Z = null;
        C4q7 c4q7 = this.A01;
        if (!str.equals(":memory:")) {
            str = c4q7.A03.A00.getDatabasePath(str).getAbsolutePath();
            C24750yX.A0F(str);
        }
        if (c4q7.A01 || c4q7.A02) {
            z = false;
        } else {
            z = true;
            if (C24750yX.areEqual(str, ":memory:")) {
            }
        }
        C24750yX.A0G(str, 1);
        synchronized (AbstractC47554MkK.A00) {
            Map map = AbstractC47554MkK.A01;
            Object reentrantLock2 = map.get(str);
            if (reentrantLock2 == null) {
                reentrantLock2 = new ReentrantLock();
                map.put(str, reentrantLock2);
            }
            reentrantLock = (ReentrantLock) reentrantLock2;
        }
        if (z) {
            strA0Z = AbstractC10760Rg.A0Z(str, ".lck");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            z2 = true;
        } else {
            z2 = false;
        }
        reentrantLock.lock();
        if (z2) {
            try {
                try {
                    File fileA0G = AnonymousClass001.A0G(strA0Z);
                    File parentFile = fileA0G.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    channel = AbstractC44810L6p.A0b(fileA0G).getChannel();
                    if (channel != null) {
                        channel.lock();
                    }
                } catch (Throwable th) {
                    try {
                        if (0 != 0) {
                            throw th;
                        }
                        throw new IllegalStateException(AbstractC10760Rg.A0k("Unable to open database '", str, "'. Was a proper path / name used in Room's database builder?"), th);
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            } catch (Throwable th2) {
                if (channel != null) {
                    channel.close();
                }
                throw new IllegalStateException(AbstractC10760Rg.A0k("Unable to lock file: '", strA0Z, "'."), th2);
            }
        }
        try {
            try {
                if (c4q7.A02) {
                    throw AnonymousClass001.A0P("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                InterfaceC50857OfT interfaceC50857OfTCfC = this.A00.CfC(str);
                if (c4q7.A01) {
                    AbstractC103134ru.A00(interfaceC50857OfTCfC, c4q7.A03.A06 == C0RG.A0C ? "PRAGMA synchronous = NORMAL" : "PRAGMA synchronous = FULL");
                    C4q7.A02(interfaceC50857OfTCfC);
                    c4q7.A04.A08(interfaceC50857OfTCfC);
                } else {
                    try {
                        c4q7.A02 = true;
                        Integer num = c4q7.A03.A06;
                        Integer num2 = C0RG.A0C;
                        AbstractC103134ru.A00(interfaceC50857OfTCfC, num == num2 ? "PRAGMA journal_mode = WAL" : "PRAGMA journal_mode = TRUNCATE");
                        AbstractC103134ru.A00(interfaceC50857OfTCfC, num == num2 ? "PRAGMA synchronous = NORMAL" : "PRAGMA synchronous = FULL");
                        C4q7.A02(interfaceC50857OfTCfC);
                        InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfTCfC.CiQ("PRAGMA user_version");
                        try {
                            interfaceC44831L7oCiQ.DD4();
                            int iA00 = InterfaceC44831L7o.A00(interfaceC44831L7oCiQ, 0);
                            interfaceC44831L7oCiQ.close();
                            int i = c4q7.A04.A00;
                            if (iA00 != i) {
                                AbstractC103134ru.A00(interfaceC50857OfTCfC, "BEGIN EXCLUSIVE TRANSACTION");
                                try {
                                    if (iA00 == 0) {
                                        c4q7.A03(interfaceC50857OfTCfC);
                                    } else {
                                        c4q7.A05(interfaceC50857OfTCfC, iA00, i);
                                    }
                                    AbstractC103134ru.A00(interfaceC50857OfTCfC, AbstractC10760Rg.A0V("PRAGMA user_version = ", i));
                                    objA0u = C0Es.A00;
                                } catch (Throwable th3) {
                                    objA0u = AbstractC22352AkD.A0u(th3);
                                }
                                if (!(objA0u instanceof C0AK)) {
                                    AbstractC103134ru.A00(interfaceC50857OfTCfC, "END TRANSACTION");
                                }
                                Throwable thA00 = C0AW.A00(objA0u);
                                if (thA00 != null) {
                                    AbstractC103134ru.A00(interfaceC50857OfTCfC, "ROLLBACK TRANSACTION");
                                    throw thA00;
                                }
                            }
                            c4q7.A04(interfaceC50857OfTCfC);
                            c4q7.A02 = false;
                        } finally {
                        }
                    } catch (Throwable th4) {
                        c4q7.A02 = false;
                        throw th4;
                    }
                }
                if (z2 && channel != null) {
                    channel.close();
                }
                return interfaceC50857OfTCfC;
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Throwable th6) {
            if (!z2 || channel == null) {
                throw th6;
            }
            channel.close();
            throw th6;
        }
    }
}
