package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gbc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34565Gbc implements Observer {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ LiveData A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ EnumC113335Tj A03;
    public final /* synthetic */ C135276Vx A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ String A06;

    public C34565Gbc(C0X0 c0x0, LiveData liveData, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, C135276Vx c135276Vx, ThreadKey threadKey, String str) {
        this.A01 = liveData;
        this.A04 = c135276Vx;
        this.A03 = enumC113335Tj;
        this.A06 = str;
        this.A05 = threadKey;
        this.A02 = fbUserSession;
        this.A00 = c0x0;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A01.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        GD9 gd9 = new GD9();
        C135276Vx c135276Vx = this.A04;
        gd9.A00(C135276Vx.A02(c135276Vx));
        EnumC113315Th enumC113315Th = EnumC113315Th.A0M;
        gd9.A08 = enumC113315Th;
        EnumC113335Tj enumC113335Tj = this.A03;
        gd9.A00 = enumC113335Tj;
        C2N6.A07(enumC113335Tj, "location");
        String str = this.A06;
        gd9.A0B = str;
        C2N6.A07(str, "objectId");
        ThreadKey threadKey = this.A05;
        gd9.A04 = threadKey;
        gd9.A05 = threadSummary;
        gd9.A0F = true;
        gd9.A01(C0RG.A00);
        FRXParams fRXParams = new FRXParams(gd9);
        C135286Vy c135286Vy = c135276Vx.A05;
        FbUserSession fbUserSession = this.A02;
        c135286Vy.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, null);
        c135276Vx.A06.A03(this.A00, fbUserSession, fRXParams);
    }
}
