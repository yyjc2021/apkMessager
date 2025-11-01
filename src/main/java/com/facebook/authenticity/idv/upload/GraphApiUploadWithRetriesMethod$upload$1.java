package com.facebook.authenticity.idv.upload;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.tigon.TigonErrorException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.apache.http.client.HttpResponseException;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.BSX;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C273418w;
import p000X.C49024NfE;
import p000X.C79183m8;
import p000X.InterfaceC09350Kg;
import p000X.L74;
import p000X.MZ6;

@DebugMetadata(m488c = "com.facebook.authenticity.idv.upload.GraphApiUploadWithRetriesMethod$upload$1", m489f = "GraphApiUploadWithRetriesMethod.kt", i = {0}, m490l = {64, 93}, m491m = "invokeSuspend", n = {"attempt"}, s = {"I$2"})
/* loaded from: classes9.dex */
public final class GraphApiUploadWithRetriesMethod$upload$1 extends C0NU implements Function2 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ AuthenticityUploadsMethod$Params $methodParams;
    public final /* synthetic */ BSX $params;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C49024NfE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GraphApiUploadWithRetriesMethod$upload$1(FbUserSession fbUserSession, AuthenticityUploadsMethod$Params authenticityUploadsMethod$Params, C49024NfE c49024NfE, BSX bsx, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$params = bsx;
        this.this$0 = c49024NfE;
        this.$fbUserSession = fbUserSession;
        this.$methodParams = authenticityUploadsMethod$Params;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        BSX bsx = this.$params;
        return new GraphApiUploadWithRetriesMethod$upload$1(this.$fbUserSession, this.$methodParams, this.this$0, bsx, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((GraphApiUploadWithRetriesMethod$upload$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
    
        if (p000X.AbstractC43451vZ.A01(r15, r4) == r12) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:16:0x0063, B:18:0x0069), top: B:50:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0067 -> B:7:0x0023). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0084 -> B:7:0x0023). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b0 -> B:7:0x0023). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d1 -> B:7:0x0023). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C49024NfE c49024NfE;
        Object obj2;
        BSX bsx;
        FbUserSession fbUserSession;
        int i;
        int i2;
        int i3;
        Exception e;
        String str;
        Object objA00 = obj;
        Object obj3 = C0AY.A02;
        int i4 = this.label;
        if (i4 == 0) {
            C0AX.A01(objA00);
            c49024NfE = this.this$0;
            obj2 = this.$methodParams;
            bsx = this.$params;
            fbUserSession = this.$fbUserSession;
            i = 0;
            i2 = 5;
            if (i < i2) {
            }
        } else if (i4 == 1) {
            i = this.I$2;
            i3 = this.I$1;
            i2 = this.I$0;
            fbUserSession = (FbUserSession) this.L$3;
            bsx = (BSX) this.L$2;
            obj2 = this.L$1;
            c49024NfE = (C49024NfE) this.L$0;
            try {
                C0AX.A01(objA00);
            } catch (Exception e2) {
                e = e2;
                if (i == 4) {
                }
                i = i3 + 1;
                if (i < i2) {
                }
            }
            str = ((AuthenticityUploadsMethodResult) objA00).entId1;
            if (str != null) {
            }
            i = i3 + 1;
            if (i < i2) {
            }
        } else {
            if (i4 != 2) {
                throw AnonymousClass001.A0N();
            }
            i3 = this.I$1;
            i2 = this.I$0;
            fbUserSession = (FbUserSession) this.L$3;
            bsx = (BSX) this.L$2;
            obj2 = this.L$1;
            c49024NfE = (C49024NfE) this.L$0;
            C0AX.A01(objA00);
            i = i3 + 1;
            if (i < i2) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    i3 = i;
                    if (i == 4) {
                    }
                    i = i3 + 1;
                    if (i < i2) {
                    }
                }
                AbstractC63382tr abstractC63382tr = c49024NfE.A06;
                L74 l74 = new L74(c49024NfE, obj2, null, 42);
                this.L$0 = c49024NfE;
                this.L$1 = obj2;
                this.L$2 = bsx;
                this.L$3 = fbUserSession;
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = i;
                this.label = 1;
                objA00 = AbstractC42681u7.A00(this, abstractC63382tr, l74);
                if (objA00 != obj3) {
                    i3 = i;
                    try {
                    } catch (Exception e4) {
                        e = e4;
                        if (i == 4) {
                            C273418w.A06(c49024NfE.A02).softReport("AuthenticityUploader", "Exception in retriable uploader", e);
                        } else if ((e instanceof SocketException) || (e instanceof SocketTimeoutException) || (e instanceof InterruptedIOException) || (e instanceof SSLException) || (e instanceof C79183m8) || (e instanceof TigonErrorException) || (e instanceof HttpResponseException) || (e instanceof UnknownHostException)) {
                            long jPow = 2000 * ((long) Math.pow(2.0d, i + 1));
                            this.L$0 = c49024NfE;
                            this.L$1 = obj2;
                            this.L$2 = bsx;
                            this.L$3 = fbUserSession;
                            this.I$0 = i2;
                            this.I$1 = i3;
                            this.label = 2;
                        }
                        i = i3 + 1;
                        if (i < i2) {
                        }
                    }
                    str = ((AuthenticityUploadsMethodResult) objA00).entId1;
                    if (str != null) {
                        ((MZ6) bsx.A01).A01(str);
                        ((SmartCaptureQpl) C273418w.A0D(c49024NfE.A03)).scpUploadSuccess(fbUserSession);
                        obj3 = C0Es.A00;
                        return obj3;
                    }
                    i = i3 + 1;
                    if (i < i2) {
                        ((MZ6) this.$params.A01).A00();
                        ((SmartCaptureQpl) C273418w.A0D(this.this$0.A03)).scpUploadFail(this.$fbUserSession);
                        return C0Es.A00;
                    }
                }
                return obj3;
            }
        }
    }
}
