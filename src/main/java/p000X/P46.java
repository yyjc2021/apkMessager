package p000X;

import android.os.Handler;
import android.os.Process;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P46 extends AnonymousClass493 {
    public final /* synthetic */ C53454QIa A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P46(C53454QIa c53454QIa, String[] strArr) {
        super(strArr);
        this.A00 = c53454QIa;
    }

    @Override // p000X.AnonymousClass493
    public void A01(AbstractC82143rW abstractC82143rW) {
        String str;
        C52793PtT c52793PtT;
        Number numberA0m;
        if (!C2IO.A03()) {
            C53454QIa c53454QIa = this.A00;
            int iMyTid = Process.myTid();
            ConcurrentHashMap concurrentHashMap = c53454QIa.A01;
            Integer numValueOf = Integer.valueOf(iMyTid);
            if (concurrentHashMap.containsKey(numValueOf)) {
                return;
            }
            concurrentHashMap.put(numValueOf, AbstractC93734aB.A1C(Thread.currentThread()));
            Reference reference = (Reference) concurrentHashMap.get(numValueOf);
            if (reference != null) {
                reference.get();
                return;
            }
            return;
        }
        C53454QIa c53454QIa2 = this.A00;
        String str2 = abstractC82143rW.A03;
        int iHashCode = str2.hashCode();
        if (iHashCode == -1695461095) {
            str = "Litho.TreeFuture.Get";
        } else {
            if (iHashCode == -1019213806) {
                if (!str2.equals("Litho.TreeFuture.Wait") || (numberA0m = C18N.A0m("waiting-on", abstractC82143rW.A04)) == null) {
                    return;
                }
                int iIntValue = numberA0m.intValue();
                WeakReference weakReference = (WeakReference) c53454QIa2.A01.get(numberA0m);
                if (weakReference != null) {
                    C13640cB.A00 = weakReference;
                    C52793PtT c52793PtT2 = new C52793PtT();
                    c52793PtT2.A04 = abstractC82143rW;
                    c52793PtT2.A02 = System.currentTimeMillis();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC53344QDa.A03 = c52793PtT2;
                    if (c53454QIa2.A02) {
                        Handler handler = c53454QIa2.A00;
                        if (handler == null) {
                            C24750yX.A0O("backgroundHandler");
                            throw C0RU.createAndThrow();
                        }
                        handler.postDelayed(new RunnableC54915RSu(c52793PtT2, weakReference, iIntValue), 2500L);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iHashCode != -351073398) {
                return;
            } else {
                str = "Litho.TreeFuture.Resume";
            }
        }
        if (!str2.equals(str) || (c52793PtT = AbstractC53344QDa.A03) == null) {
            return;
        }
        C13640cB.A00 = null;
        AbstractC53344QDa.A03 = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c52793PtT.A00 = jCurrentTimeMillis;
        AbstractC53344QDa.A01++;
        long j = AbstractC53344QDa.A02;
        long j2 = jCurrentTimeMillis != 0 ? jCurrentTimeMillis - c52793PtT.A02 : 0L;
        AbstractC53344QDa.A02 = j + j2;
        if (j2 > 1000) {
            int i = AbstractC53344QDa.A00;
            if (i == 0) {
                C24750yX.A0F(AbstractC53344QDa.A04.removeFirst());
            } else {
                AbstractC53344QDa.A00 = i - 1;
            }
            AbstractC53344QDa.A04.add(c52793PtT);
        }
    }
}
