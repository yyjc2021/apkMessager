package p000X;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import redex.C$StoreFenceHelper;

/* renamed from: X.S5z, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56427S5z extends AbstractC58722TbZ implements UCY, UCK, U69 {
    public static final C58681Tat A04 = new C58681Tat();
    public EnumC56735STs A00;
    public C58319T9l A01;
    public InterfaceC60056U5q A02;
    public boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(C57311Skz c57311Skz, C56427S5z c56427S5z, int i) {
        EnumC56735STs enumC56735STs;
        EnumC56735STs enumC56735STs2;
        boolean z;
        if (AnonymousClass001.A1P(i, 5) || i == 6) {
            enumC56735STs = c56427S5z.A00;
            enumC56735STs2 = EnumC56735STs.A02;
        } else {
            if (i != 3 && i != 4) {
                if (i != 1 && i != 2) {
                    throw AnonymousClass001.A0P("Lazy list does not support beyond bounds layout for the specified direction");
                }
                if (!z) {
                    if (A01(c56427S5z, i)) {
                        if (c57311Skz.A00 < MutableState.A00(((TZJ) c56427S5z.A02).A01).A05 - 1) {
                            return true;
                        }
                    } else if (c57311Skz.A01 > 0) {
                        return true;
                    }
                }
                return false;
            }
            enumC56735STs = c56427S5z.A00;
            enumC56735STs2 = EnumC56735STs.A03;
        }
        z = enumC56735STs == enumC56735STs2;
        if (!z) {
        }
        return false;
    }

    public static final boolean A01(C56427S5z c56427S5z, int i) {
        if (AnonymousClass001.A1P(i, 1)) {
            return false;
        }
        if (i != 2) {
            if (i != 5) {
                if (i != 6) {
                    if (AnonymousClass001.A1P(i, 3)) {
                        int iOrdinal = TVU.A02(c56427S5z).A0I.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                throw C18N.A16();
                            }
                        }
                    } else {
                        if (i != 4) {
                            throw AnonymousClass001.A0P("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int iOrdinal2 = TVU.A02(c56427S5z).A0I.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                throw C18N.A16();
                            }
                        }
                    }
                }
                if (c56427S5z.A03) {
                    return false;
                }
            }
            return c56427S5z.A03;
        }
        return true;
    }

    @Override // p000X.InterfaceC60091U7l
    public /* synthetic */ Object AhW(C57099Sdq c57099Sdq) {
        return AbstractC57404Smi.A00(this, c57099Sdq);
    }

    @Override // p000X.UCK
    public AbstractC57284SkI B83() {
        C57099Sdq c57099Sdq = AbstractC57766Suo.A00;
        C56448S6x c56448S6x = new C56448S6x();
        c56448S6x.A01 = c57099Sdq;
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateA03 = AbstractC58634Ta7.A03(null);
        c56448S6x.A00 = parcelableSnapshotMutableStateA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c57099Sdq == c56448S6x.A01) {
            parcelableSnapshotMutableStateA03.D60(this);
            return c56448S6x;
        }
        AbstractC58463THh.A01("Check failed.");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        TUX tuxBju = uci.Bju(j);
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 15), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }
}
