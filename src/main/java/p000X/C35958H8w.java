package p000X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.facebook.mantle.logger.MantleLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.H8w */
/* loaded from: classes7.dex */
public final class C35958H8w implements C4LW {

    /* renamed from: $t */
    public final int f2050$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C35958H8w(int i, Object obj, Object obj2, boolean z) {
        this.f2050$t = i;
        this.A00 = obj2;
        this.A02 = z;
        this.A01 = obj;
    }

    public void A00(InterfaceC50532OXf interfaceC50532OXf) {
        C58462jc c58462jc;
        if (interfaceC50532OXf == null || (c58462jc = (C58462jc) interfaceC50532OXf.BAr()) == null) {
            onFailure(ECF.A1I("Received null result from graphql fetch"));
            return;
        }
        ((C95214d3) C273418w.A0D(((C32885Fdz) this.A01).A02)).A0C();
        AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
        boolean z = this.A02;
        String strA0m = null;
        String strA0m2 = null;
        MarketplaceThreadUserData marketplaceThreadUserData = null;
        C58462jc c58462jcA0y = c58462jc.A0y();
        if (c58462jcA0y != null) {
            HT4 ht4A0J = C18N.A0J(c58462jcA0y, C58462jc.class, 94110131, -243669009);
            marketplaceThreadUserData = ht4A0J != null ? new MarketplaceThreadUserData(null, null, null, ht4A0J.A0m(), 0.0f, 0, 0, 0, 0L, false, false) : null;
            HT4 ht4A0J2 = C18N.A0J(c58462jcA0y, C58462jc.class, -906014849, 1913970260);
            if (ht4A0J2 != null) {
                marketplaceThreadUserData = new MarketplaceThreadUserData(null, null, null, ht4A0J2.A0m(), 0.0f, 0, 0, 0, 0L, false, false);
            }
        }
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, 869797367, -538753547);
        if (c58462jcA0K != null) {
            strA0m = c58462jcA0K.A0m();
            HT4 ht4A0J3 = C18N.A0J(c58462jcA0K, C58462jc.class, 181975684, 1528327258);
            if (ht4A0J3 != null && z) {
                strA0m2 = ht4A0J3.A0m();
            }
        }
        MarketplaceThreadData marketplaceThreadData = new MarketplaceThreadData();
        marketplaceThreadData.A02 = null;
        marketplaceThreadData.A00 = marketplaceThreadUserData;
        marketplaceThreadData.A06 = false;
        marketplaceThreadData.A04 = strA0m;
        marketplaceThreadData.A05 = strA0m2;
        marketplaceThreadData.A07 = false;
        marketplaceThreadData.A08 = false;
        marketplaceThreadData.A09 = false;
        marketplaceThreadData.A0A = false;
        marketplaceThreadData.A0B = false;
        marketplaceThreadData.A0C = false;
        marketplaceThreadData.A0D = false;
        marketplaceThreadData.A01 = marketplaceThreadUserData;
        marketplaceThreadData.A03 = null;
        marketplaceThreadData.A0E = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC62992t9.set(marketplaceThreadData);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        NPK npk;
        EnumC46611MHt enumC46611MHt;
        switch (this.f2050$t) {
            case 0:
                boolean z = this.A02;
                NNZ nnz = (NNZ) this.A00;
                OZR ozr = nnz.A09;
                if (z) {
                    ozr.CI9(2132030085);
                    npk = (NPK) nnz.A04.get();
                    enumC46611MHt = EnumC46611MHt.A1s;
                } else {
                    ozr.CI9(2132024880);
                    npk = (NPK) nnz.A04.get();
                    enumC46611MHt = EnumC46611MHt.A26;
                }
                npk.A0M(enumC46611MHt, th.getMessage(), nnz.A0G);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A00).set(new BTM(C17700kr.A00, "Fail", AbstractC93744aC.A0v("SmartCompose runMantleWithConfigStr callback onFailure: %s", Arrays.copyOf(new Object[]{th.getMessage()}, 1)), (String) null, 8, (DefaultConstructorMarker) null, 10));
                MantleLogger.log(EnumC39883IwS.A02, "SmartCompose runMantleWithConfigStr callback onFailure.");
                C18960nH.A0Q("MantleSmartCompose", th, "SmartCompose runMantleWithConfigStr callback onFailure.");
                break;
            case 2:
                ((C95214d3) C273418w.A0D(((C32885Fdz) this.A01).A02)).A0C();
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                if (th == null) {
                    th = ECF.A1I("Error in graph service fetch");
                }
                abstractC62992t9.setException(th);
                break;
            case 3:
                F2j f2j = (F2j) this.A00;
                F2j.A0B(f2j, ((G8M) f2j.A0P.get()).A00((ImmutableList) this.A01, null, false), this.A02);
                f2j.A06.A0f = false;
                break;
            case 4:
                ((F2m) this.A00).A1b((ThreadKey) this.A01, this.A02);
                break;
            case 5:
                F2m f2m = (F2m) this.A00;
                F2m.A0N(f2m, (ImmutableList) this.A01, this.A02);
                f2m.A0c = false;
                break;
            default:
                GKR.A00((GKR) this.A01, (ImmutableList) this.A00, this.A02);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        MantleDataValue mantleDataValue;
        MantleDataValue mantleDataValue2;
        OZR ozr;
        int i;
        switch (this.f2050$t) {
            case 0:
                String str = (String) obj;
                if (!AbstractC29281Ij.A0A(str)) {
                    NNZ nnz = (NNZ) this.A00;
                    Activity activity = nnz.A00;
                    Preconditions.checkNotNull(activity);
                    activity.runOnUiThread(new RunnableC36011HBf(this, str));
                    if (!this.A02) {
                        ((NPK) nnz.A04.get()).A0E(EnumC46611MHt.A27, nnz.A0G);
                        break;
                    }
                } else {
                    boolean z = this.A02;
                    NNZ nnz2 = (NNZ) this.A00;
                    NPK npk = (NPK) nnz2.A04.get();
                    if (z) {
                        npk.A0M(EnumC46611MHt.A1s, "empty token", nnz2.A0G);
                        ozr = nnz2.A09;
                        i = 2132030085;
                    } else {
                        npk.A0M(EnumC46611MHt.A26, "empty token", nnz2.A0G);
                        ozr = nnz2.A09;
                        i = 2132024880;
                    }
                    ozr.CI9(i);
                    break;
                }
                break;
            case 1:
                ImmutableMap immutableMap = (ImmutableMap) obj;
                Object obj2 = null;
                Iterable iterable = (Iterable) ((immutableMap == null || (mantleDataValue2 = (MantleDataValue) immutableMap.get("smart-compose-suggestion")) == null) ? null : mantleDataValue2.value);
                if (immutableMap != null && (mantleDataValue = (MantleDataValue) immutableMap.get("smart-compose-confidences")) != null) {
                    obj2 = mantleDataValue.value;
                }
                Iterable iterable2 = (Iterable) obj2;
                String str2 = (immutableMap == null || immutableMap.isEmpty()) ? "Success::empty" : "Success::nonEmpty";
                String strA0i = C18P.A0i();
                if (iterable == null) {
                    iterable = C17700kr.A00;
                }
                if (iterable2 == null) {
                    iterable2 = C17700kr.A00;
                }
                ArrayList arrayListA0d = AbstractC12100Xa.A0d(iterable, iterable2);
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0d);
                Iterator it = arrayListA0d.iterator();
                while (it.hasNext()) {
                    C03R c03r = (C03R) it.next();
                    String str3 = (String) c03r.first;
                    double dDoubleValue = ((Number) c03r.second).doubleValue();
                    C24750yX.A0G(str3, 1);
                    C31728ErT c31728ErT = new C31728ErT();
                    c31728ErT.A01 = str3;
                    c31728ErT.A00 = dDoubleValue;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1S.add(c31728ErT);
                }
                ECF.A1Z(this.A00, this.A02 ? new BTM(C17700kr.A00, str2, (String) null, strA0i, 4, (DefaultConstructorMarker) null, 10) : new BTM(arrayListA1S, str2, (String) null, strA0i, 4, (DefaultConstructorMarker) null, 10));
                break;
            case 2:
                A00((InterfaceC50532OXf) obj);
                break;
            case 3:
                ImmutableList immutableList = (ImmutableList) obj;
                if (immutableList.isEmpty()) {
                    immutableList = (ImmutableList) this.A01;
                }
                F2j f2j = (F2j) this.A00;
                FragmentActivity activity2 = f2j.getActivity();
                if (activity2 != null) {
                    activity2.runOnUiThread(new HCZ(this, immutableList));
                }
                f2j.A06.A0f = false;
                break;
            case 4:
                ThreadKey threadKey = (ThreadKey) obj;
                F2m f2m = (F2m) this.A00;
                if (threadKey == null) {
                    f2m.A1b((ThreadKey) this.A01, this.A02);
                    break;
                } else {
                    f2m.A1b(threadKey, this.A02);
                    break;
                }
            case 5:
                ImmutableList immutableList2 = (ImmutableList) obj;
                boolean zIsEmpty = immutableList2.isEmpty();
                F2m f2m2 = (F2m) this.A00;
                if (zIsEmpty) {
                    F2m.A0N(f2m2, (ImmutableList) this.A01, this.A02);
                } else {
                    F2m.A0N(f2m2, immutableList2, this.A02);
                }
                f2m2.A0c = false;
                break;
            default:
                ImmutableList immutableList3 = (ImmutableList) obj;
                if (immutableList3 != null) {
                    GKR gkr = (GKR) this.A01;
                    ImmutableList immutableList4 = (ImmutableList) this.A00;
                    boolean z2 = this.A02;
                    if (!immutableList3.isEmpty()) {
                        GKR.A00(gkr, immutableList3, z2);
                        break;
                    } else {
                        GKR.A00(gkr, immutableList4, z2);
                        break;
                    }
                }
                break;
        }
    }
}
