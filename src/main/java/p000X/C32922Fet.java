package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ConcurrentMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fet */
/* loaded from: classes7.dex */
public final class C32922Fet {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public ConcurrentMap A04;

    public LiveData A00(long j) {
        ConcurrentMap concurrentMap = this.A04;
        Long lValueOf = Long.valueOf(j);
        Object objPutIfAbsent = concurrentMap.get(lValueOf);
        if (objPutIfAbsent == null) {
            FbUserSession fbUserSession = this.A00;
            C273418w.A0G(this.A02);
            C273418w.A0G(this.A03);
            C273418w.A0G(this.A01);
            C23K c23kA0k = ECH.A0k(this.A02);
            C30396ELf c30396ELf = (C30396ELf) C273418w.A0D(this.A03);
            AbstractC93764aE.A0j(0, fbUserSession, c23kA0k, c30396ELf);
            C30429EMs c30429EMs = new C30429EMs();
            c30429EMs.A01 = fbUserSession;
            c30429EMs.A00 = j;
            c30429EMs.A05 = c23kA0k;
            c30429EMs.A03 = c30396ELf;
            c30429EMs.A06 = AbstractC93744aC.A10();
            c30429EMs.A02 = AbstractC22354AkF.A0F();
            c30429EMs.A04 = new C30260EFn(c30429EMs, 5);
            c30429EMs.A08 = new C22395Akv(c30429EMs, 17);
            c30429EMs.A07 = new C22395Akv(c30429EMs, 16);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(c30429EMs);
            objPutIfAbsent = concurrentMap.putIfAbsent(lValueOf, liveDataDistinctUntilChanged);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = liveDataDistinctUntilChanged;
            }
        }
        return (LiveData) objPutIfAbsent;
    }
}
