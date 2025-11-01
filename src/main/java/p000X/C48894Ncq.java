package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Ncq */
/* loaded from: classes9.dex */
public final class C48894Ncq implements Observer {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MutableLiveData A01;
    public final /* synthetic */ NGW A02;
    public final /* synthetic */ N0O A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Map A06;
    public final /* synthetic */ Set A07;

    public C48894Ncq(Context context, MutableLiveData mutableLiveData, NGW ngw, N0O n0o, String str, String str2, Map map, Set set) {
        this.A00 = context;
        this.A03 = n0o;
        this.A02 = ngw;
        this.A05 = str;
        this.A04 = str2;
        this.A06 = map;
        this.A07 = set;
        this.A01 = mutableLiveData;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        NPO npo = (NPO) obj;
        C24750yX.A0G(npo, 0);
        if (!NPO.A07(npo)) {
            if (NPO.A05(npo)) {
                this.A01.setValue(NPO.A03(null, npo.A02));
                return;
            }
            return;
        }
        Context context = this.A00;
        N0O n0o = this.A03;
        String str = this.A02.A04;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        String str2 = this.A05;
        String str3 = this.A04;
        Object obj2 = npo.A01;
        C06D.A02(obj2);
        AbstractC47403MhY.A00(AbstractC48467N6h.A01(context, this.A01, n0o, str, str2, str3, C24750yX.A07(obj2), this.A06, this.A07));
    }
}
