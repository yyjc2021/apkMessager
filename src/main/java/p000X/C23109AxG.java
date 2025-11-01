package p000X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.AxG */
/* loaded from: classes6.dex */
public final class C23109AxG extends AndroidViewModel {
    public Application A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C81093pf A04;
    public C27840D9e A05;
    public ThreadKey A06;
    public EnumC28021Bz A07;
    public SurfaceKey A08;
    public Integer A09;
    public InterfaceC17500kW A0A;
    public InterfaceC12030Wt A0B;
    public C0WC A0C;
    public C0WC A0D;
    public boolean A0E;

    public static C23938BRp A00(C23341B4m c23341B4m) {
        return (C23938BRp) C23341B4m.A04(c23341B4m).A0D.getValue();
    }

    public static final List A01(C23109AxG c23109AxG, List list) {
        BTP btp;
        if (!list.isEmpty() && (btp = c23109AxG.A05.A04) != null && btp.A02 != null && !list.isEmpty()) {
            E6D e6d = ((BRU) AbstractC12100Xa.A0W(list)).A06;
            DKE dke = DKE.A00;
            if (!C24750yX.areEqual(e6d, dke)) {
                return AbstractC12100Xa.A0e(C24750yX.A07(new BRU(null, null, null, null, null, null, new BTM(), dke, null, null, null, "", null, null, null, null, null, null, null, null, null, null, null, C17700kr.A00, C05A.A0E(), 0, 0, false, false, false, false, false, false)), list);
            }
        }
        return list;
    }

    public static void A02(AbstractCollection abstractCollection, Iterator it) {
        C23924BRb c23924BRb = (C23924BRb) it.next();
        ThreadKey threadKey = c23924BRb.A0B;
        String str = c23924BRb.A0I;
        String str2 = c23924BRb.A0D;
        Uri uri = c23924BRb.A05;
        String str3 = c23924BRb.A0H;
        String str4 = c23924BRb.A0K;
        int i = c23924BRb.A01;
        boolean z = c23924BRb.A0d;
        boolean z2 = c23924BRb.A0Z;
        BTM btm = c23924BRb.A0A;
        String str5 = c23924BRb.A0L;
        EnumC25989CMj enumC25989CMj = c23924BRb.A08;
        String str6 = c23924BRb.A0E;
        String str7 = c23924BRb.A0J;
        Uri uri2 = c23924BRb.A03;
        Uri uri3 = c23924BRb.A02;
        String str8 = c23924BRb.A0P;
        String str9 = c23924BRb.A0Q;
        String str10 = c23924BRb.A0R;
        String str11 = c23924BRb.A0F;
        String str12 = c23924BRb.A0M;
        String str13 = c23924BRb.A0N;
        String str14 = c23924BRb.A0O;
        DKI dki = DKI.A00;
        boolean z3 = c23924BRb.A0f;
        boolean z4 = c23924BRb.A0e;
        List list = c23924BRb.A0T;
        int i2 = c23924BRb.A00;
        Map map = c23924BRb.A0U;
        abstractCollection.add(new BRU(uri, uri2, uri3, c23924BRb.A07, enumC25989CMj, c23924BRb.A09, btm, dki, threadKey, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, list, map, i, i2, z, z2, z3, z4, c23924BRb.A0c, c23924BRb.A0X));
    }

    public final void A03(LifecycleOwner lifecycleOwner, ThreadKey threadKey, Long l, boolean z) {
        if (threadKey != null && threadKey.A13()) {
            String strName = this.A07.name();
            AbstractC42681u7.A02(null, null, new C29030Dls(this, lifecycleOwner, threadKey, strName, null, 2, z), ViewModelKt.getViewModelScope(this), 3);
        } else {
            if (l == null || threadKey == null || !threadKey.A14()) {
                C29038Dm0.A00(lifecycleOwner, this, ViewModelKt.getViewModelScope(this), 39);
                return;
            }
            long jLongValue = l.longValue();
            AbstractC42681u7.A02(null, null, new C29048DmA(this, threadKey, lifecycleOwner, null, 3, jLongValue), ViewModelKt.getViewModelScope(this), 3);
        }
    }
}
