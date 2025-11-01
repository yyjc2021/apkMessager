package com.facebook.p104rp.platform.statemanagement.localmediashare.model;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC09700Me;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.AnonymousClass929;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CN;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C207739tU;
import p000X.C23943BRu;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C78333kU;
import p000X.C80113nm;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.rp.platform.statemanagement.localmediashare.model.LmsImageLoadingAnalyticsMiddlewareProvider$getMiddleware$1$scheduleImageLoadTimeOutAction$job$1", m489f = "LmsImageLoadingAnalyticsMiddlewareProvider.kt", i = {0, 0}, m490l = {154}, m491m = "invokeSuspend", n = {"currentCheckNumber", "checkNumber"}, s = {"L$0", "I$1"})
/* renamed from: com.facebook.rp.platform.statemanagement.localmediashare.model.LmsImageLoadingAnalyticsMiddlewareProvider$getMiddleware$1$scheduleImageLoadTimeOutAction$job$1 */
/* loaded from: classes5.dex */
public final class C0246x1233ab50 extends C0NU implements Function2 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C23943BRu $lmsMediaId;
    public final /* synthetic */ int $numberOfChecks;
    public final /* synthetic */ C80113nm $store;
    public final /* synthetic */ long $timeoutIntervalMs;
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ AnonymousClass929 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0246x1233ab50(FbUserSession fbUserSession, C23943BRu c23943BRu, C80113nm c80113nm, AnonymousClass929 anonymousClass929, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.$numberOfChecks = i;
        this.this$0 = anonymousClass929;
        this.$lmsMediaId = c23943BRu;
        this.$timeoutIntervalMs = j;
        this.$fbUserSession = fbUserSession;
        this.$store = c80113nm;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.$numberOfChecks;
        AnonymousClass929 anonymousClass929 = this.this$0;
        return new C0246x1233ab50(this.$fbUserSession, this.$lmsMediaId, this.$store, anonymousClass929, interfaceC09350Kg, i, this.$timeoutIntervalMs);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0246x1233ab50) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0052 A[Catch: CancellationException -> 0x00c1, TryCatch #0 {CancellationException -> 0x00c1, blocks: (B:39:0x0029, B:42:0x004c, B:44:0x0052, B:48:0x007a, B:50:0x0095, B:51:0x00a7, B:52:0x00ad, B:41:0x0035), top: B:63:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a A[Catch: CancellationException -> 0x00c1, TryCatch #0 {CancellationException -> 0x00c1, blocks: (B:39:0x0029, B:42:0x004c, B:44:0x0052, B:48:0x007a, B:50:0x0095, B:51:0x00a7, B:52:0x00ad, B:41:0x0035), top: B:63:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0075 -> B:47:0x0078). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0CN c0cn;
        int i;
        long j;
        AnonymousClass929 anonymousClass929;
        Object obj2;
        C23943BRu c23943BRu;
        C80113nm c80113nm;
        Iterator it;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c0cn = new C0CN();
                i = this.$numberOfChecks;
                C066307b c066307b = new C066307b(1, i);
                j = this.$timeoutIntervalMs;
                anonymousClass929 = this.this$0;
                obj2 = this.$fbUserSession;
                c23943BRu = this.$lmsMediaId;
                c80113nm = this.$store;
                it = c066307b.iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                int iA00 = this.I$1;
                i = this.I$0;
                j = this.J$0;
                it = (Iterator) this.L$5;
                c80113nm = (C80113nm) this.L$4;
                c23943BRu = (C23943BRu) this.L$3;
                obj2 = this.L$2;
                anonymousClass929 = (AnonymousClass929) this.L$1;
                c0cn = (C0CN) this.L$0;
                C0AX.A01(obj);
                if (iA00 == i) {
                    C207739tU c207739tU = (C207739tU) C273418w.A0D(anonymousClass929.A00);
                    String str = c80113nm.A04;
                    C24750yX.A0H(c23943BRu, 1, str);
                    Number number = (Number) c207739tU.A02.get(C18N.A17(str, c23943BRu));
                    if (number == null) {
                        C78333kU.A00.A05("LmsPerfLogger", AnonymousClass001.A0Z(c23943BRu, "error getting QPL instancekey for image timeout.  lmsMediaId == ", AnonymousClass001.A0k()), null);
                    } else {
                        c207739tU.A01.markerEnd(592456016, number.intValue(), (short) 113);
                    }
                    AnonymousClass929.A00(c23943BRu, anonymousClass929, iA00 * j);
                }
                if (it.hasNext()) {
                    iA00 = ((AbstractC09700Me) it).A00();
                    c0cn.element = iA00;
                    this.L$0 = c0cn;
                    this.L$1 = anonymousClass929;
                    this.L$2 = obj2;
                    this.L$3 = c23943BRu;
                    this.L$4 = c80113nm;
                    this.L$5 = it;
                    this.J$0 = j;
                    this.I$0 = i;
                    this.I$1 = iA00;
                    this.label = 1;
                    if (AbstractC43451vZ.A01(this, j) == c0ay) {
                        return c0ay;
                    }
                    if (iA00 == i) {
                    }
                    if (it.hasNext()) {
                        return C0Es.A00;
                    }
                }
            }
        } catch (CancellationException e) {
            if (c0cn.element <= 1) {
                throw e;
            }
            AnonymousClass929.A00(this.$lmsMediaId, this.this$0, this.$timeoutIntervalMs * (r0 - 1));
            throw e;
        }
    }
}
