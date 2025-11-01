package com.facebook.simplejni.fataljavaexceptiondescriptionhandler.breakpad;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C20050pB;
import p000X.RunnableC50232Jd;

/* loaded from: classes2.dex */
public final class BreakpadFatalJavaExceptionDescriptionHandler {
    public static final Companion Companion = new Companion();

    static {
        C20050pB.loadLibrary("breakpad-fatal-java-exception-description-handler-jni");
    }

    public static final Runnable breakpadHandlerRegistrationRunnable() {
        return RunnableC50232Jd.A00;
    }

    public static final native void registerBreakpadFatalJavaExceptionDescriptionHandler();

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final Runnable breakpadHandlerRegistrationRunnable() {
            return RunnableC50232Jd.A00;
        }

        public final void registerBreakpadFatalJavaExceptionDescriptionHandler() {
            BreakpadFatalJavaExceptionDescriptionHandler.registerBreakpadFatalJavaExceptionDescriptionHandler();
        }

        public Companion() {
        }
    }
}
