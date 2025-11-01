package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.9AI */
/* loaded from: classes5.dex */
public final class C9AI extends AbstractC57285SkJ implements InterfaceC22213Ahq {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;

    public C9AI(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = AbstractC165627oS.A19(this, 46);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65714);
        this.A04 = AbstractC165607oQ.A0R(context, fbUserSession);
        this.A03 = C273518x.A00(82053);
    }

    @Override // p000X.InterfaceC22213Ahq
    /* renamed from: A00 */
    public C9YM BEk(InterfaceC21876Abv interfaceC21876Abv) {
        ArrayList arrayList;
        C24750yX.A0G(interfaceC21876Abv, 0);
        if (interfaceC21876Abv instanceof AD2) {
            CallModel callModelA00 = AbstractC186988qx.A00(this.A04.A00);
            if (callModelA00 != null && (arrayList = callModelA00.remoteParticipants) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((CallParticipant) it.next()).userId);
                }
            }
            AD2 ad2 = (AD2) interfaceC21876Abv;
            if (ad2.A0D) {
                return C9YM.A08;
            }
            if (C24750yX.areEqual(ad2.A07, this.A05.getValue())) {
                return C9YM.A0B;
            }
            if (ad2.A0E) {
                return C9YM.A0C;
            }
            Integer num = ad2.A04;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 17) {
                    return C9YM.A07;
                }
                if (iIntValue == 6 || iIntValue == 7) {
                    return C9YM.A03;
                }
            }
        } else if (interfaceC21876Abv instanceof AD1) {
            int i = ((AD1) interfaceC21876Abv).A00;
            if (i == 1) {
                return C9YM.A09;
            }
            if (i == 2) {
                return C9YM.A04;
            }
            if (i == 3) {
                return C9YM.A0A;
            }
            if (i == 4) {
                return C9YM.A02;
            }
            if (i == 5) {
                return C9YM.A0D;
            }
        }
        return C9YM.A05;
    }

    @Override // p000X.AbstractC57285SkJ
    public /* bridge */ /* synthetic */ boolean A01(Object obj, Object obj2) {
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) obj;
        InterfaceC21876Abv interfaceC21876Abv2 = (InterfaceC21876Abv) obj2;
        C24750yX.A0I(interfaceC21876Abv, interfaceC21876Abv2);
        return AbstractC209939yo.A00(interfaceC21876Abv, interfaceC21876Abv2);
    }

    @Override // p000X.AbstractC57285SkJ
    public /* bridge */ /* synthetic */ boolean A02(Object obj, Object obj2) {
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) obj;
        InterfaceC21876Abv interfaceC21876Abv2 = (InterfaceC21876Abv) obj2;
        C24750yX.A0I(interfaceC21876Abv, interfaceC21876Abv2);
        return AbstractC209939yo.A01(interfaceC21876Abv, interfaceC21876Abv2);
    }

    @Override // p000X.InterfaceC22213Ahq
    public /* bridge */ /* synthetic */ C9YL Aqf(Object obj) {
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) obj;
        C24750yX.A0G(interfaceC21876Abv, 0);
        switch (BEk(interfaceC21876Abv).ordinal()) {
            case 2:
                return C9YL.A05;
            case 3:
            case 4:
            case 5:
            case 6:
                return C9YL.A02;
            case 7:
                return C9YL.A06;
            case 8:
                return C9YL.A07;
            case 9:
                return C9YL.A09;
            case 10:
                return C9YL.A08;
            case 11:
                return null;
            default:
                return C9YL.A04;
        }
    }

    @Override // p000X.InterfaceC22213Ahq
    public ImmutableList Aqi() {
        ImmutableList immutableListM418of = ImmutableList.m418of((Object) C9YL.A09, (Object) C9YL.A06, (Object) C9YL.A02, (Object) C9YL.A03, (Object) C9YL.A07, (Object) C9YL.A04, (Object) C9YL.A08, (Object) C9YL.A05);
        C24750yX.A0C(immutableListM418of);
        return immutableListM418of;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b9  */
    @Override // p000X.InterfaceC22213Ahq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C35270GpD ArF(Enum r12, List list) {
        int i;
        C8MA c8ma;
        C9YL c9yl = (C9YL) r12;
        C24750yX.A0G(c9yl, 0);
        boolean z = false;
        boolean z2 = true;
        int i2 = 1;
        boolean z3 = true;
        int size = list.size();
        AbstractC165607oQ.A0I(this.A03).get();
        C03S.A01(C18O.A0y(c9yl.name(), list.size()));
        switch (c9yl.ordinal()) {
            case 0:
                i = 2132032315;
                i2 = 2;
                break;
            case 1:
                i2 = 3;
                i = 2132032317;
                break;
            case 2:
                i = 2132032261;
                C8MN c8mn = (C8MN) AbstractC29061Hl.A04(this.A00, this.A01, 66074);
                Set set = c8mn.A01.A07;
                if (set != null) {
                    z = set.contains(EnumC198519Zi.SOFT_MUTE_ALL) && C8R2.A0E(C8QN.A01(AbstractC165637oT.A0k(c8mn.A07)));
                    Set set2 = c8mn.A01.A07;
                    if (set2 == null || !set2.contains(EnumC198519Zi.SOFT_MUTE_ALL) || !C8R2.A0E(C8QN.A01(AbstractC165637oT.A0k(c8mn.A07)))) {
                        z3 = false;
                        z2 = z3;
                        i2 = 0;
                        break;
                    } else {
                        List listA07 = C8R2.A07(AbstractC186988qx.A00(this.A04.A00));
                        if (!(listA07 instanceof Collection) || !listA07.isEmpty()) {
                            Iterator it = listA07.iterator();
                            while (it.hasNext()) {
                                C8MC c8mcA0p = AbstractC165637oT.A0p(this.A02, AnonymousClass001.A0h(it));
                                if (c8mcA0p != null && (c8ma = c8mcA0p.A03) != null && c8ma.A06) {
                                    z2 = z3;
                                    i2 = 0;
                                }
                            }
                            z3 = false;
                            z2 = z3;
                            i2 = 0;
                        }
                    }
                }
                break;
            case 3:
                i = 2132032322;
                break;
            case 4:
                i2 = 4;
                i = 2132032327;
                break;
            case 5:
                i2 = 6;
                i = 2132032152;
                break;
            case 6:
                return null;
            case 7:
                i2 = 5;
                i = 2132032326;
                break;
            default:
                throw C18N.A16();
        }
        return new C35270GpD(i2, size, i, true, z2, false, true, z);
    }

    @Override // p000X.InterfaceC22213Ahq
    public ImmutableList BEl() {
        ImmutableList immutableListM421of = ImmutableList.m421of(C9YM.A0D, C9YM.A0C, C9YM.A07, C9YM.A04, C9YM.A09, C9YM.A0A, C9YM.A02, C9YM.A08, C9YM.A0B, C9YM.A03, C9YM.A06);
        C24750yX.A0C(immutableListM421of);
        return immutableListM421of;
    }
}
