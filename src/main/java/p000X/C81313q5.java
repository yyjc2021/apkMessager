package p000X;

import com.facebook.fury.context.ReqContextTypeResolver;
import java.util.Map;

/* renamed from: X.3q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81313q5 extends AbstractC90924Mf implements InterfaceC873444p {
    public final InterfaceC873444p A00;

    public C81313q5(InterfaceC873444p interfaceC873444p) {
        super(ReqContextTypeResolver.resolveName("litho"));
        this.A00 = interfaceC873444p;
    }

    @Override // p000X.InterfaceC873444p
    public boolean Bc3() {
        return C0w1.A00() == C0w0.FINE;
    }

    @Override // p000X.InterfaceC873444p
    public void Chm(Runnable runnable, String str) {
        Runnable runnableC93104Xw;
        Runnable runnableA01 = C0w1.A01(runnable, str, ((C45q) this).A00);
        if (runnableA01 != runnable) {
            Map map = ((AbstractC90924Mf) this).A00;
            runnableC93104Xw = new RunnableC93104Xw(runnable, runnableA01, map);
            map.put(runnable, runnableC93104Xw);
        } else {
            runnableC93104Xw = runnableA01;
        }
        this.A00.Chm(runnableC93104Xw, str);
    }

    @Override // p000X.InterfaceC873444p
    public void Chq(Runnable runnable, String str) {
        Runnable runnableC93104Xw;
        Runnable runnableA01 = C0w1.A01(runnable, str, ((C45q) this).A00);
        if (runnableA01 != runnable) {
            Map map = ((AbstractC90924Mf) this).A00;
            runnableC93104Xw = new RunnableC93104Xw(runnable, runnableA01, map);
            map.put(runnable, runnableC93104Xw);
        } else {
            runnableC93104Xw = runnableA01;
        }
        this.A00.Chq(runnableC93104Xw, str);
    }

    @Override // p000X.InterfaceC873444p
    public void Co1(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((AbstractC90924Mf) this).A00.remove(runnable);
        if (runnable2 != null) {
            runnable = runnable2;
        }
        this.A00.Co1(runnable);
    }
}
