package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DGH implements Observer {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ LiveData A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ D3K A04;
    public final /* synthetic */ C27115Cp7 A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ Integer A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ Function0 A09;

    public DGH(Context context, C0X0 c0x0, LiveData liveData, FbUserSession fbUserSession, D3K d3k, C27115Cp7 c27115Cp7, ThreadSummary threadSummary, Integer num, String str, Function0 function0) {
        this.A04 = d3k;
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A06 = threadSummary;
        this.A01 = c0x0;
        this.A07 = num;
        this.A08 = str;
        this.A05 = c27115Cp7;
        this.A09 = function0;
        this.A02 = liveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        List listA0x = AbstractC22355AkG.A0x(obj);
        D3K d3k = this.A04;
        FbUserSession fbUserSession = this.A03;
        Context context = this.A00;
        ThreadSummary threadSummary = this.A06;
        D3K.A01(context, this.A01, fbUserSession, d3k, this.A05, threadSummary, this.A07, this.A08, listA0x, this.A09);
        LiveData liveData = this.A02;
        if (liveData != null) {
            liveData.removeObserver(this);
        }
    }
}
