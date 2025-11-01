package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HIw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36194HIw extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2086$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36194HIw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, int i) {
        super(0);
        this.f2086$t = i;
        this.A04 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A06 = str;
        this.A05 = str2;
        this.A03 = obj4;
        this.A02 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f2086$t != 0) {
            long j = Long.parseLong(this.A05);
            SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs((ThreadKey) this.A04, C0RG.A01, this.A06, j);
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            AbstractC26507Ceg.A00((Context) this.A01, (C0X0) this.A03, fbUserSession, (InterfaceC875145m) this.A00, sharedAlbumArgs);
        } else {
            C34081G3t c34081G3t = (C34081G3t) this.A04;
            C34081G3t.A00((FbUserSession) this.A00, c34081G3t, (ThreadSummary) this.A01, this.A06, this.A05);
            C22G c22gA0G = AbstractC22357AkI.A0G(c34081G3t.A02);
            MutableLiveData mutableLiveData = (MutableLiveData) this.A03;
            ThreadSummary threadSummary = (ThreadSummary) this.A02;
            ThreadSummaryDataModel threadSummaryDataModel = AbstractC112995Rj.A00;
            c22gA0G.A00(mutableLiveData, new ThreadSummaryDataModel(threadSummary, "Failed to update participant nickname", "ERROR"));
        }
        return C0Es.A00;
    }
}
