package p000X;

/* renamed from: X.SuB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57730SuB {
    public static void A00(Throwable th) {
        if (th == null) {
            th = AnonymousClass001.A0R("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof OKR)) {
            th = new C56854SYw(AnonymousClass001.A0Z(th, "The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | ", AnonymousClass001.A0k()), th);
        }
        th.printStackTrace();
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
