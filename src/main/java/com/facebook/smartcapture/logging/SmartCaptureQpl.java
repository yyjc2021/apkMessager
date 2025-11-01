package com.facebook.smartcapture.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC44812L6r;
import p000X.AnonymousClass001;
import p000X.C0K8;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes9.dex */
public final class SmartCaptureQpl {
    public static final String ANNOTATION_KEY_INFRA = "upload_infra";
    public static final String ANNOTATION_KEY_MEDIUM = "medium";
    public static final String ANNOTATION_KEY_PRODUCT = "product";
    public static final String ANNOTATION_KEY_PRODUCT_FRAMEWORK = "product_framework";
    public static final String ANNOTATION_KEY_SIZE = "upload_size";
    public final C273418w qpl$delegate = AbstractC165607oQ.A0L();
    public static final /* synthetic */ C0K8[] $$delegatedProperties = AbstractC44812L6r.A1b(SmartCaptureQpl.class, "qpl", "getQpl()Lcom/facebook/quicklog/QuickPerformanceLogger;");
    public static final Companion Companion = new Companion();

    private final QuickPerformanceLogger getQpl() {
        return C273418w.A0C(this.qpl$delegate);
    }

    public final void scpUploadFail(FbUserSession fbUserSession) {
        C273418w.A0C(this.qpl$delegate).markerEnd(33882114, (short) 3);
    }

    public final void scpUploadStart(String str, String str2, String str3, File file, String str4) {
        C24750yX.A0G(file, 3);
        C273418w.A0C(this.qpl$delegate).markerStart(33882114, "upload_infra", str);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(33882114, "product", str2);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(33882114, ANNOTATION_KEY_PRODUCT_FRAMEWORK, str3);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(33882114, ANNOTATION_KEY_MEDIUM, str4);
        C273418w.A0C(this.qpl$delegate).markerAnnotate(33882114, ANNOTATION_KEY_SIZE, file.length());
    }

    public final void scpUploadSuccess(FbUserSession fbUserSession) {
        C273418w.A0C(this.qpl$delegate).markerEnd(33882114, (short) 2);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    public final void scpUploadStart(String str, String str2, String str3, String str4, String str5) {
        scpUploadStart(str, str2, str3, AnonymousClass001.A0G(str4), str5);
    }
}
