package p000X;

import com.facebook.common.callercontext.ContextChain;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7BE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BE {
    public final ContextChain A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Throwable A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    @NeverInline
    public C7BE(ContextChain contextChain, String str, String str2, String str3, Throwable th, boolean z, boolean z2, boolean z3) {
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A00 = contextChain;
        this.A04 = th;
        this.A07 = z;
        this.A05 = z2;
        this.A06 = z3;
    }
}
