package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.1vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43291vI {
    public final Object A00;
    public final Object A01;
    public final Throwable A02;
    public final Function3 A03;
    public final InterfaceC76783hN A04;

    public C43291vI(Object obj, Object obj2, Throwable th, Function3 function3, InterfaceC76783hN interfaceC76783hN) {
        this.A01 = obj;
        this.A04 = interfaceC76783hN;
        this.A03 = function3;
        this.A00 = obj2;
        this.A02 = th;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C43291vI) {
                C43291vI c43291vI = (C43291vI) obj;
                if (!C24750yX.areEqual(this.A01, c43291vI.A01) || !C24750yX.areEqual(this.A04, c43291vI.A04) || !C24750yX.areEqual(this.A03, c43291vI.A03) || !C24750yX.areEqual(this.A00, c43291vI.A00) || !C24750yX.areEqual(this.A02, c43291vI.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((((((AnonymousClass001.A00(this.A01) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A00)) * 31;
        Throwable th = this.A02;
        return iA00 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CompletedContinuation(result=");
        sbA0k.append(this.A01);
        sbA0k.append(", cancelHandler=");
        sbA0k.append(this.A04);
        sbA0k.append(", onCancellation=");
        sbA0k.append(this.A03);
        sbA0k.append(", idempotentResume=");
        sbA0k.append(this.A00);
        sbA0k.append(", cancelCause=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
