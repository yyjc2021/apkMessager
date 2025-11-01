package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.4PZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4PZ extends AbstractC90924Mf implements C4CM {
    public final C4CM A00;

    @NeverInline
    public C4PZ(C4CM c4cm) {
        super(ReqContextTypeResolver.resolveName("data_fetch"));
        this.A00 = c4cm;
    }

    @Override // p000X.C4CM
    public boolean BZf() {
        return this.A00.BZf();
    }

    @Override // p000X.C4CM
    public boolean Chr(Runnable runnable, String str) {
        Runnable runnableC93104Xw;
        Runnable runnableA01 = C0w1.A01(runnable, str, ((C45q) this).A00);
        if (runnableA01 != runnable) {
            Map map = ((AbstractC90924Mf) this).A00;
            runnableC93104Xw = new RunnableC93104Xw(runnable, runnableA01, map);
            map.put(runnable, runnableC93104Xw);
        } else {
            runnableC93104Xw = runnableA01;
        }
        return this.A00.Chr(runnableC93104Xw, str);
    }

    @Override // p000X.C4CM
    public void Co1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((AbstractC90924Mf) this).A00.remove(runnable);
        if (runnable2 != null) {
            runnable = runnable2;
        }
        this.A00.Co1(runnable);
    }
}
