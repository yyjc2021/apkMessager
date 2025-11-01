package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.ARp */
/* loaded from: classes5.dex */
public final class RunnableC21565ARp implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsSearchController$2$1";
    public final /* synthetic */ AVU A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC21565ARp(AVU avu, ImmutableList immutableList) {
        this.A00 = avu;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA1N;
        AVU avu = this.A00;
        ListenableFuture listenableFuture = avu.A04;
        C137666ce c137666ce = avu.A01;
        if (listenableFuture == c137666ce.A00) {
            C137656cd c137656cd = c137666ce.A06;
            ImmutableList immutableList = this.A01;
            C137606cY c137606cY = c137656cd.A00;
            C0M4 c0m4 = c137606cY.A0X;
            ((C1CI) c0m4.get()).A01();
            c137606cY.A0G(immutableList);
            ((C1CI) c0m4.get()).A01();
            C37509Hs4 c37509Hs4A01 = C137606cY.A01(c137606cY);
            synchronized (c137606cY) {
                zA1N = AnonymousClass001.A1N(c37509Hs4A01.A08.size());
            }
            c137656cd.A00(zA1N);
            c137666ce.A00 = null;
        }
    }
}
