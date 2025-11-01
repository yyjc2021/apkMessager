package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.Ctn */
/* loaded from: classes6.dex */
public final class C27374Ctn {
    public boolean A00;
    public final Context A01;
    public final LiveData A02;
    public final LiveData A03;
    public final MediatorLiveData A04;
    public final FbUserSession A05;
    public final C2NS A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final String A0B;
    public final MutableLiveData A0C;

    public C27374Ctn(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0J(threadKey, fbUserSession);
        this.A01 = context;
        this.A05 = fbUserSession;
        this.A0B = str;
        this.A09 = C273318u.A01(context, 83082);
        this.A07 = AbstractC22354AkF.A0F();
        this.A0A = C273518x.A00(65894);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68115);
        this.A06 = new C2NS((ScheduledExecutorService) C271818c.A00(16426).get(), 1200L, 0L);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        this.A0C = mutableLiveDataA0A;
        this.A03 = Transformations.switchMap(mutableLiveDataA0A, C22597AoG.A00(this, 47));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(this.A03, new DGK(mediatorLiveData, this));
        this.A02 = mediatorLiveData;
        this.A04 = new MediatorLiveData();
        this.A00 = true;
        AbstractC22360AkL.A13(mutableLiveDataA0A, this.A07, threadKey);
        C22G c22gA0G = AbstractC22357AkI.A0G(this.A07);
        MediatorLiveData mediatorLiveData2 = this.A04;
        Integer num = C0RG.A01;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0F(immutableListM410of);
        c22gA0G.A00(mediatorLiveData2, new BTQ((ThreadSummary) null, immutableListM410of, num));
        DGL.A01(this.A02, mediatorLiveData2, C22597AoG.A00(this, 46), 97);
    }
}
