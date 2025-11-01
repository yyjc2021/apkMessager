package com.facebook.fbavatar.artifacto.datasource;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0NX;
import p000X.C18960nH;
import p000X.C44832L7p;
import p000X.C4AO;
import p000X.C5U2;
import p000X.C77013hp;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsysExtensionsKt$awaitTimeout$2", m489f = "AvatarArtifactMsysExtensions.kt", i = {0}, m490l = {26}, m491m = "invokeSuspend", n = {"loggingPrefix"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class AvatarArtifactMsysExtensionsKt$awaitTimeout$2 extends C0NU implements Function2 {
    public final /* synthetic */ Object $defaultValue;
    public final /* synthetic */ C0NX $errorReporter;
    public final /* synthetic */ Integer $loggingId;
    public final /* synthetic */ C4AO $this_awaitTimeout;
    public final /* synthetic */ long $timeoutMs;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarArtifactMsysExtensionsKt$awaitTimeout$2(C4AO c4ao, C0NX c0nx, Integer num, Object obj, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.$loggingId = num;
        this.$timeoutMs = j;
        this.$errorReporter = c0nx;
        this.$defaultValue = obj;
        this.$this_awaitTimeout = c4ao;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Integer num = this.$loggingId;
        long j = this.$timeoutMs;
        return new AvatarArtifactMsysExtensionsKt$awaitTimeout$2(this.$this_awaitTimeout, this.$errorReporter, num, this.$defaultValue, interfaceC09350Kg, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AvatarArtifactMsysExtensionsKt$awaitTimeout$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x005b: INVOKE (r1 I:java.lang.StringBuilder) = (r7 I:java.lang.String) STATIC call: X.001.A0n(java.lang.String):java.lang.StringBuilder A[MD:(java.lang.String):java.lang.StringBuilder (m)], block:B:59:0x005b */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0076: INVOKE (r0 I:java.lang.String) = (r7 I:java.lang.String), (r0 I:java.lang.String) STATIC call: X.0Rg.A0Z(java.lang.String, java.lang.String):java.lang.String A[MD:(java.lang.String, java.lang.String):java.lang.String (m)], block:B:60:0x0074 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0086: INVOKE (r0 I:java.lang.String) = (r7 I:java.lang.String), (r3 I:java.lang.String), (r0 I:java.lang.String), (r1 I:long) STATIC call: X.0Rg.A0v(java.lang.String, java.lang.String, java.lang.String, long):java.lang.String A[MD:(java.lang.String, java.lang.String, java.lang.String, long):java.lang.String (m)], block:B:62:0x0080 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        ?? A0n;
        InterfaceC09250Jq interfaceC09250JqACl;
        String strA0Z;
        String strA0v;
        String strA0e;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                if (!(obj instanceof C0AK)) {
                    return obj;
                }
                C0AX.A01(obj);
                return obj;
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            Integer num = this.$loggingId;
            if (num != null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append('[');
                sbA0k.append(num);
                strA0e = AnonymousClass001.A0e("] ", sbA0k);
            } else {
                strA0e = null;
            }
            if (strA0e == null) {
                strA0e = "";
            }
            long j = this.$timeoutMs;
            C44832L7p c44832L7p = new C44832L7p(this.$this_awaitTimeout, null, 47);
            this.L$0 = strA0e;
            this.label = 1;
            Object objA00 = C5U2.A00(this, c44832L7p, j);
            return objA00 == c0ay ? c0ay : objA00;
        } catch (C77013hp unused) {
            C18960nH.A0E("AVATAR_ARTIFACTO", AbstractC10760Rg.A0v(strA0v, "Operation timed out (", " ms)", this.$timeoutMs));
            interfaceC09250JqACl = this.$errorReporter.ACl("artifacto_timeout", 857487229);
            interfaceC09250JqACl.A8b("timeout", this.$timeoutMs);
            interfaceC09250JqACl.report();
            return this.$defaultValue;
        } catch (CancellationException unused2) {
            C18960nH.A0E("AVATAR_ARTIFACTO", AbstractC10760Rg.A0Z(strA0Z, "Operation was cancelled"));
            return this.$defaultValue;
        } catch (Throwable th) {
            C18960nH.A0H("AVATAR_ARTIFACTO", AnonymousClass001.A0Z(th, "An error occurred: ", AnonymousClass001.A0n(A0n)), th);
            interfaceC09250JqACl = this.$errorReporter.ACl("artifacto_unknown", 857487229);
            interfaceC09250JqACl.CxF(th);
            interfaceC09250JqACl.report();
            return this.$defaultValue;
        }
    }
}
