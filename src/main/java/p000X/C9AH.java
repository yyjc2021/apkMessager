package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.9AH */
/* loaded from: classes5.dex */
public final class C9AH extends AbstractC57285SkJ implements InterfaceC22213Ahq {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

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
        int iIntValue;
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) obj;
        C24750yX.A0G(interfaceC21876Abv, 0);
        if (interfaceC21876Abv instanceof AD2) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(this.A00, 68192);
            AD2 ad2 = (AD2) interfaceC21876Abv;
            if (ad2.A0D) {
                return C9YL.A07;
            }
            Integer num = ad2.A04;
            return ((num == null || !((iIntValue = num.intValue()) == 6 || iIntValue == 7)) && !C24750yX.areEqual(ad2.A07, ((C8M8) C273418w.A0D(c273418wA02)).A00())) ? C9YL.A05 : C9YL.A04;
        }
        boolean z = interfaceC21876Abv instanceof AD1;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (z) {
            sbA0k.append("GroupCallRosterDelegate.getGroup() called on RosterSheetActionItemViewData with ActionType: ");
            sbA0k.append(((AD1) interfaceC21876Abv).A00);
        } else {
            sbA0k.append("GroupCallRosterDelegate.getGroup() called on an invalid type: ");
            sbA0k.append(AnonymousClass001.A0Y(interfaceC21876Abv));
        }
        C18P.A0O().DBI("GroupCallRosterDelegate", AbstractC10760Rg.A0Z("T90379892: ", sbA0k.toString()));
        return null;
    }

    @Override // p000X.InterfaceC22213Ahq
    public ImmutableList Aqi() {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) C9YL.A07, (Object) C9YL.A04, (Object) C9YL.A05);
        C24750yX.A0C(immutableListM413of);
        return immutableListM413of;
    }

    @Override // p000X.InterfaceC22213Ahq
    public /* bridge */ /* synthetic */ C35270GpD ArF(Enum r11, List list) {
        int i;
        C9YL c9yl = (C9YL) r11;
        C24750yX.A0G(c9yl, 0);
        int iOrdinal = c9yl.ordinal();
        int i2 = 1;
        if (iOrdinal == 2) {
            i2 = 0;
        } else if (iOrdinal == 5) {
            i2 = 6;
        }
        C174138Be c174138Be = (C174138Be) AbstractC29061Hl.A06(this.A00, 68443);
        int size = list.size();
        C273418w.A0G(this.A01);
        boolean zA02 = c174138Be.A02();
        if (i2 == 0) {
            C273418w.A0G(this.A01);
            C273418w.A0G(this.A02);
            i = 2132032151;
        } else if (i2 == 1) {
            i = 2132032323;
        } else {
            if (i2 != 6) {
                throw AnonymousClass001.A0L("HeaderType not supported in GroupCallRoster");
            }
            i = 2132032152;
        }
        return new C35270GpD(i2, size, i, zA02, true, true, false, false);
    }

    @Override // p000X.InterfaceC22213Ahq
    public /* bridge */ /* synthetic */ C9YM BEk(Object obj) {
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) obj;
        C24750yX.A0G(interfaceC21876Abv, 0);
        if (interfaceC21876Abv instanceof AD2) {
            AD2 ad2 = (AD2) interfaceC21876Abv;
            C8M8 c8m8 = (C8M8) AbstractC29061Hl.A06(this.A00, 68192);
            if (ad2.A0D) {
                return C9YM.A08;
            }
            if (C24750yX.areEqual(ad2.A07, c8m8.A00())) {
                return C9YM.A0B;
            }
            Integer num = ad2.A04;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return C9YM.A06;
                }
                if (iIntValue == 6 || iIntValue == 7) {
                    return C9YM.A03;
                }
            }
        }
        return C9YM.A05;
    }

    @Override // p000X.InterfaceC22213Ahq
    public ImmutableList BEl() {
        ImmutableList immutableListM415of = ImmutableList.m415of((Object) C9YM.A08, (Object) C9YM.A0B, (Object) C9YM.A03, (Object) C9YM.A06, (Object) C9YM.A05);
        C24750yX.A0C(immutableListM415of);
        return immutableListM415of;
    }
}
