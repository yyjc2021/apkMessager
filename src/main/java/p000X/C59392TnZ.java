package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.TnZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59392TnZ implements C4LW {
    public long A00;
    public final /* synthetic */ C58565TSt A01;

    public C59392TnZ(C58565TSt c58565TSt, long j) {
        this.A01 = c58565TSt;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableListM410of;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C58565TSt c58565TSt = this.A01;
        c58565TSt.A04.A00();
        ReentrantLock reentrantLock = c58565TSt.A0I;
        reentrantLock.lock();
        try {
            c58565TSt.A0H.incrementAndGet();
            if (!c58565TSt.A0N && c58565TSt.A0K != null && abstractC1519679d != null) {
                Object obj2 = abstractC1519679d.A03;
                long j = this.A00;
                C0NH c0nh = c58565TSt.A03;
                SAj sAj = c58565TSt.A0K;
                SAj sAj2 = new SAj();
                Preconditions.checkArgument(AnonymousClass001.A1S(sAj), "previousSnapshot should not be null on consistency update");
                Preconditions.checkNotNull(obj2);
                sAj2.A03 = c0nh;
                ImmutableList immutableList = sAj.A04;
                sAj2.A04 = immutableList;
                sAj2.A01 = immutableList.isEmpty() ? 0L : ((SgC) immutableList.get(0)).A00;
                sAj2.A00 = sAj.A00;
                if (sAj.A05.size() > 0) {
                    int size = sAj.A05.size();
                    ImmutableList immutableList2 = sAj.A05;
                    Preconditions.checkElementIndex(0, immutableList2.size());
                    immutableListM410of = immutableList2.subList(0, Math.min(size, immutableList2.size()));
                } else {
                    immutableListM410of = ImmutableList.m410of();
                }
                SgD sgD = (SgD) sAj.A02.A06(j);
                if (sgD == null) {
                    sAj2.A05 = immutableListM410of;
                    sAj2.A02 = sAj.A02.clone();
                } else {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int i = sgD.A00;
                    builder.addAll(immutableListM410of.subList(0, i));
                    builder.add(obj2);
                    builder.addAll(immutableListM410of.subList(i + 1, immutableListM410of.size()));
                    sAj2.A05 = builder.build();
                    AnonymousClass033 anonymousClass033Clone = sAj.A02.clone();
                    sAj2.A02 = anonymousClass033Clone;
                    long j2 = sgD.A01;
                    SgD sgD2 = new SgD();
                    sgD2.A02 = obj2;
                    sgD2.A00 = i;
                    sgD2.A01 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass033Clone.A0D(j, sgD2);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                SAj sAj3 = c58565TSt.A0K;
                SgD sgD3 = (SgD) sAj2.A02.A06(j);
                if (sgD3 != null) {
                    int i2 = sgD3.A00;
                    EnumC56739STw enumC56739STw = EnumC56739STw.REPLACE;
                    C56493SAi c56493SAi = new C56493SAi();
                    c56493SAi.A03 = enumC56739STw;
                    c56493SAi.A00 = 1;
                    c56493SAi.A02 = i2;
                    c56493SAi.A01 = i2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C58565TSt.A03(c58565TSt, sAj2);
                    c58565TSt.A02.post(new RunnableC59716TwA(c56493SAi, c58565TSt, sAj3, sAj2));
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
