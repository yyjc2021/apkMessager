package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.L8v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C44859L8v implements Function1 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ String A01;

    @NeverInline
    public /* synthetic */ C44859L8v(long j, String str) {
        this.A00 = j;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.A00;
        String str = this.A01;
        InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj).CiQ("UPDATE workspec SET last_enqueue_time=? WHERE id=?");
        try {
            interfaceC44831L7oCiQ.ABr(1, j);
            interfaceC44831L7oCiQ.ABy(2, str);
            interfaceC44831L7oCiQ.DD4();
            interfaceC44831L7oCiQ.close();
            return null;
        } catch (Throwable th) {
            interfaceC44831L7oCiQ.close();
            throw th;
        }
    }
}
