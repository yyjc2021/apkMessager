package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gbd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34566Gbd implements Observer {
    public final /* synthetic */ LiveData A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C62082rd A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C135276Vx A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ EnumC113315Th A06;
    public final /* synthetic */ String A07;

    public C34566Gbd(LiveData liveData, FbUserSession fbUserSession, C62082rd c62082rd, C273418w c273418w, C135276Vx c135276Vx, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) {
        this.A00 = liveData;
        this.A04 = c135276Vx;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A06 = enumC113315Th;
        this.A07 = str;
        this.A02 = c62082rd;
        this.A03 = c273418w;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
        C24750yX.A0G(threadSummaryDataModel, 0);
        this.A00.removeObserver(this);
        ThreadSummary threadSummary = threadSummaryDataModel.A00;
        if (threadSummary != null) {
            C135276Vx c135276Vx = this.A04;
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            UserKey userKeyA03 = C135276Vx.A03(c135276Vx, immutableList);
            if (userKeyA03 != null) {
                C113325Ti c113325Ti = (C113325Ti) C273418w.A0D(this.A03);
                FbUserSession fbUserSession = this.A01;
                EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A0C);
                if (enumC113335TjA00 == null) {
                    enumC113335TjA00 = EnumC113335Tj.A09;
                }
                ThreadKey threadKey = this.A05;
                String strA0g = C18O.A0g(threadKey);
                GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                EnumC113315Th enumC113315Th = this.A06;
                gd9A0b.A08 = enumC113315Th;
                C2N6.A07(enumC113315Th, "fRXEntryPoint");
                gd9A0b.A00 = enumC113335TjA00;
                gd9A0b.A0B = strA0g;
                C2N6.A07(strA0g, "objectId");
                gd9A0b.A05 = threadSummary;
                gd9A0b.A04 = threadKey;
                gd9A0b.A07 = userKeyA03;
                String str = this.A07;
                C2N6.A07(str, "preSelectedTag");
                gd9A0b.A02 = new ProactiveWarningParams(null, str, "");
                c135276Vx.A06.A03(AbstractC22355AkG.A0C(this.A02), fbUserSession, new FRXParams(gd9A0b));
            }
        }
    }
}
