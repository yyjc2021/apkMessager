package p000X;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.lifecycle.LiveData;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4F extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1583$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4F(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(2);
        this.f1583$t = i;
        this.A02 = obj;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A00 = j;
        this.A01 = obj5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f1583$t != 0) {
            C0BU c0bu = (C0BU) obj2;
            C24750yX.A0G(c0bu, 1);
            C41774JnK c41774JnK = (C41774JnK) c0bu.A01;
            C40955JZk c40955JZk = ((C39478Iph) ((AbstractC40180J3u) this.A03)).A00;
            String str = c40955JZk.A06;
            int i = c0bu.A00;
            EnumC39811IvI enumC39811IvI = c40955JZk.A01;
            int iOrdinal = enumC39811IvI.ordinal();
            C29X c29x = (iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4) ? (C29X) this.A01 : C29X.A02;
            C29Y c29y = C29X.A02;
            return C38524IOr.A05((Drawable) this.A02, (C479229a) this.A04, c29x, AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), (C38524IOr) this.A05, c41774JnK, enumC39811IvI, str, i, this.A00);
        }
        C41681s6 c41681s6 = (C41681s6) obj;
        String str2 = (String) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, str2);
        ((C2JG) this.A02).A05(new C22373AkZ(str2, 36));
        CWQ cwq = (CWQ) AbstractC22356AkH.A0m(c41681s6, 82987);
        C25237Bso c25237Bso = (C25237Bso) this.A05;
        if (c25237Bso.A0i) {
            String str3 = str2;
            if (AbstractC18130li.A0Q(str2)) {
                str3 = c25237Bso.A0V;
            }
            C27556CxS c27556CxSA00 = cwq.A00("suggested_sticker_search_loader_key");
            if (c27556CxSA00 != null) {
                c27556CxSA00.A01(new C195009Hp(c25237Bso.A09, false, str3));
            }
            C4H5 c4h5 = c25237Bso.A0F;
            COQ coq = COQ.A09;
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            C24750yX.A0G(immutableMap, zA0Q ? 1 : 0);
            c4h5.ARf(new StickerLoggingEvent(coq, immutableMap));
        }
        String strA00 = Cg0.A00(str2);
        if (c25237Bso.A0d && strA00 != null) {
            C1075453g c1075453g = (C1075453g) this.A03;
            Runnable runnable = (Runnable) AbstractC22352AkD.A0m(c1075453g);
            if (runnable != null) {
                ((Handler) AbstractC22352AkD.A0n(this.A04)).removeCallbacks(runnable);
            }
            RunnableC28835DhY runnableC28835DhY = new RunnableC28835DhY(c25237Bso, cwq, strA00);
            ((Handler) AbstractC22352AkD.A0n(this.A04)).postDelayed(runnableC28835DhY, this.A00);
            c1075453g.A01(runnableC28835DhY);
        }
        C27556CxS c27556CxSA002 = cwq.A00("suggested_gif_search_loader_key");
        if (c27556CxSA002 != null) {
            c27556CxSA002.A01(str2);
        }
        LiveData liveData = (LiveData) this.A01;
        if (AbstractC18130li.A0Q(str2)) {
            str2 = c25237Bso.A0U;
        }
        liveData.setValue(str2);
        return C0Es.A00;
    }
}
