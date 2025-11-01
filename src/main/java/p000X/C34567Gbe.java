package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gbe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34567Gbe implements Observer {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ LiveData A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ EnumC113315Th A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public C34567Gbe(Context context, C0X0 c0x0, LiveData liveData, FbUserSession fbUserSession, EnumC113315Th enumC113315Th, String str, String str2, String str3, boolean z) {
        this.A02 = liveData;
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A04 = enumC113315Th;
        this.A08 = z;
        this.A06 = str;
        this.A05 = str2;
        this.A07 = str3;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A02.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        if (threadSummary != null) {
            GE3 ge3 = (GE3) C272118f.A01(99686);
            C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
            FbUserSession fbUserSession = this.A03;
            EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A00);
            if (enumC113335TjA00 != null) {
                EnumC113335Tj enumC113335Tj = EnumC113335Tj.A12;
                if (enumC113335TjA00 == enumC113335Tj) {
                    ((HRJ) C273318u.A05(this.A00, 65696)).D9z(this.A01, fbUserSession, enumC113335Tj, threadSummary);
                    return;
                }
                ge3.A02(787560780, enumC113335TjA00.serverLocation);
                Context context = this.A00;
                GD9 gd9A00 = C7U7.A00(context, fbUserSession, enumC113335TjA00, threadSummary, this.A04);
                if (this.A08) {
                    gd9A00.A0E = true;
                }
                ((C2BR) AbstractC272018e.A05(66826)).A00(context, fbUserSession, C18N.A0a(this.A06)).A02(new C35086GkK(context, this.A01, fbUserSession, gd9A00, this.A05, this.A07));
            }
        }
    }
}
