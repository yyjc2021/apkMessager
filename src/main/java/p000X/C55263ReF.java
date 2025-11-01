package p000X;

import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.ReF */
/* loaded from: classes10.dex */
public final class C55263ReF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3244$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55263ReF(int i, long j, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f3244$t = i;
        this.A00 = j;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap immutableMapCopyOf;
        String strA03;
        RGt rGt;
        C142236l4 c142236l4;
        switch (this.f3244$t) {
            case 0:
                int iHashCode = AbstractC066106z.A00().hashCode();
                C51712Oyg c51712Oyg = (C51712Oyg) this.A03;
                c51712Oyg.A01().A02("getFeatureDataForMediaItem", iHashCode, true);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C53578QPf c53578QPf = (C53578QPf) this.A02;
                long j = this.A00;
                C0M4 c0m4 = ((AbstractC53594QQj) c51712Oyg).A00.A00;
                ((C1CI) c0m4.get()).A00();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC52966PwS.A00(c53578QPf.A01));
                QPS qps = c53578QPf.A00;
                sbA0k.append(qps != null ? qps.A02 : null);
                sbA0k.append('_');
                String strA032 = c51712Oyg.A03(fbUserSession, AbstractC50863Ofy.A0u(sbA0k, j), iHashCode);
                if (strA032 == null || strA032.length() == 0) {
                    ((C1CI) c0m4.get()).A00();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    Iterator it = ((AbstractC89994Hs) ((AbstractC53594QQj) c51712Oyg).A02.getValue()).getAllKeys().iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        if (AbstractC18140lj.A0d(strA0h, "camera_roll_inspiration_feature_data_set", false) && (strA03 = c51712Oyg.A03(fbUserSession, strA0h, iHashCode)) != null && strA03.length() != 0) {
                            mapA0w.putAll(C51712Oyg.A00(c51712Oyg, strA03, iHashCode));
                        }
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
                    C24750yX.A0C(immutableMapCopyOf);
                } else {
                    immutableMapCopyOf = C51712Oyg.A00(c51712Oyg, strA032, iHashCode);
                }
                Object obj = immutableMapCopyOf.get(Long.valueOf(j));
                C273418w.A0C(c51712Oyg.A01().A00).markerEnd(970525681, iHashCode, (short) 2);
                return obj;
            case 1:
                EA3 ea3 = (EA3) C273418w.A0D((C273418w) ((C0M4) this.A01));
                long j2 = ((C10700Qz) this.A03).element;
                long j3 = this.A00;
                String str = ((BusinessInboxPlacedOrder) this.A02).A03;
                C24750yX.A0C(str);
                ea3.BhW(j2, j3, Long.parseLong(str));
                return C0Es.A00;
            case 2:
                long j4 = this.A00;
                C22394Aku c22394Aku = new C22394Aku(47, this.A01, this.A03, this.A02);
                HandlerC51350OrT handlerC51350OrT = new HandlerC51350OrT(Looper.getMainLooper());
                handlerC51350OrT.A00 = j4;
                handlerC51350OrT.A02 = c22394Aku;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return handlerC51350OrT;
            case 3:
                rGt = (RGt) this.A03;
                c142236l4 = (C142236l4) this.A02;
                rGt.onFinishLogging(c142236l4, this.A00, null, true, null, (AbstractC56275RzR) this.A01);
                rGt.A00.markerDrop(c142236l4.A08.A00, c142236l4.A06);
                break;
            default:
                rGt = (RGt) this.A03;
                c142236l4 = (C142236l4) this.A02;
                rGt.onFinishLogging(c142236l4, this.A00, null, true, null, (AbstractC56275RzR) this.A01);
                rGt.A00.markerDropForUserFlow(c142236l4.A08.A00, c142236l4.A06);
                break;
        }
        rGt.A06(EnumC142226l3.A04, c142236l4);
        return C0Es.A00;
    }
}
