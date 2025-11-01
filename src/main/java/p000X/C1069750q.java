package p000X;

/* renamed from: X.50q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1069750q implements U8Y {
    public static final C1069750q A00 = new C1069750q();

    @Override // p000X.U8Y
    public void Ct3(InterfaceC78003jp interfaceC78003jp, Runnable runnable) {
        C59289Tld c59289Tld;
        Object obj;
        if (interfaceC78003jp == null || (c59289Tld = (C59289Tld) interfaceC78003jp.BDG()) == null || (obj = c59289Tld.A01) == null) {
            runnable.run();
        } else {
            synchronized (obj) {
                runnable.run();
            }
        }
    }
}
