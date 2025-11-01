package p000X;

import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nhe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49154Nhe implements InterfaceC50562OYs {
    public long A00;
    public InterfaceC50562OYs A01;

    @Override // p000X.InterfaceC50562OYs
    public ImmutableList AYa() {
        ImmutableList immutableListAYa = this.A01.AYa();
        C24750yX.A0C(immutableListAYa);
        C4GG c4ggA0e = C18N.A0e(immutableListAYa);
        while (c4ggA0e.hasNext()) {
            CategoryInfo categoryInfo = (CategoryInfo) c4ggA0e.next();
            if (categoryInfo.A00 == this.A00) {
                return AbstractC93734aB.A0y(categoryInfo);
            }
        }
        return immutableListAYa;
    }

    @Override // p000X.InterfaceC50562OYs
    public ImmutableList Aec(NE8 ne8) {
        ImmutableList immutableListAec = this.A01.Aec(null);
        C24750yX.A0C(immutableListAec);
        return immutableListAec;
    }

    @Override // p000X.InterfaceC50562OYs
    public String Afl() {
        return this.A01.Afl();
    }

    @Override // p000X.InterfaceC50562OYs
    public String Aig() {
        return this.A01.Aig();
    }

    @Override // p000X.InterfaceC50562OYs
    public String BAF() {
        return this.A01.BAF();
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BAV() {
        return this.A01.BAV();
    }

    @Override // p000X.InterfaceC50562OYs
    public boolean BE5() {
        return this.A01.BE5();
    }

    @Override // p000X.InterfaceC50562OYs
    public /* bridge */ /* synthetic */ Boolean BWO() {
        Boolean boolBWO = this.A01.BWO();
        C24750yX.A0C(boolBWO);
        return Boolean.valueOf(boolBWO.booleanValue());
    }

    @Override // p000X.InterfaceC50562OYs
    public /* bridge */ /* synthetic */ Boolean BYz() {
        Boolean boolBYz = this.A01.BYz();
        C24750yX.A0C(boolBYz);
        return Boolean.valueOf(boolBYz.booleanValue());
    }
}
