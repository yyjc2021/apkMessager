package p000X;

import com.facebook.simplejni.fataljavaexceptiondescriptionhandler.breakpad.BreakpadFatalJavaExceptionDescriptionHandler;

/* renamed from: X.2Jd */
/* loaded from: classes2.dex */
public final class RunnableC50232Jd implements Runnable {
    public static final RunnableC50232Jd A00 = new RunnableC50232Jd();
    public static final String __redex_internal_original_name = "BreakpadFatalJavaExceptionDescriptionHandler$Companion$breakpadHandlerRegistrationRunnable$1";

    @Override // java.lang.Runnable
    public final void run() {
        BreakpadFatalJavaExceptionDescriptionHandler.registerBreakpadFatalJavaExceptionDescriptionHandler();
    }
}
