package p000X;

import android.app.Application;

/* renamed from: X.0dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14280dL {
    public static Application A00;

    public static final synchronized Application A00() {
        Application application;
        application = A00;
        if (application == null) {
            throw AnonymousClass001.A0P("ApplicationHolder#set never called");
        }
        return application;
    }
}
