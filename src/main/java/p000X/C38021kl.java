package p000X;

/* renamed from: X.1kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38021kl {
    public static void A00(Throwable th) throws Throwable {
        if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof InterruptedException) || (th instanceof ClassCircularityError) || (th instanceof ClassFormatError) || (th instanceof IncompatibleClassChangeError) || (th instanceof VerifyError)) {
            if (!(th instanceof Error) && !(th instanceof RuntimeException)) {
                throw AnonymousClass001.A0U(th);
            }
            throw th;
        }
    }
}
