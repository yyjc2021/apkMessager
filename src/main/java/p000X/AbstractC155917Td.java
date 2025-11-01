package p000X;

import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC155917Td {
    public static final InterfaceC09530Lf A00(C79B c79b, C17K c17k) {
        C24750yX.A0G(c17k, 1);
        C103744tA c103744tA = new C103744tA();
        c103744tA.A01 = c17k;
        c103744tA.A00 = new AtomicInteger(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c17k.plus(c103744tA).plus(new C74363az(Integer.valueOf(System.identityHashCode(c103744tA)), c79b.A08));
    }
}
