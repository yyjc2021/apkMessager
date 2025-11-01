package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6G0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6G0 implements InterfaceC164627mV {
    public static volatile C6G0 A06;
    public final C0NH A00;
    public final C0Js A01;
    public final ArrayList A03 = new ArrayList();
    public final ArrayList A04 = new ArrayList();
    public final ArrayList A05 = new ArrayList();
    public final C6G2 A02 = new C6G2();

    public C6G0(C0NH c0nh, C0Js c0Js) {
        this.A00 = c0nh;
        this.A01 = c0Js;
    }

    public static final void A00(C36504HWa c36504HWa, ArrayList arrayList) {
        synchronized (arrayList) {
            if (arrayList.size() >= 50) {
                arrayList.remove(0);
            }
            arrayList.add(c36504HWa);
        }
    }

    public static final void A01(C6G0 c6g0, String str, String str2, String str3) {
        ArrayList arrayList = c6g0.A05;
        long jNow = c6g0.A01.now();
        String str4 = EnumC51121OkR.A0Z.value;
        C24750yX.A0B(str4);
        A00(new C36504HWa(str3, str4, jNow, str, str2), arrayList);
    }

    public final void A02(C09D c09d, String str) {
        this.A00.DBH(c09d);
        String str2 = c09d.A02;
        C24750yX.A0C(str2);
        String str3 = c09d.A03;
        C24750yX.A0C(str3);
        A01(this, str2, str3, str);
    }

    public final void A03(EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2) {
        C24750yX.A0G(str2, 3);
        String strA00 = enumC51000OiK.reliabilityLabel.A00();
        C24750yX.A0C(strA00);
        ArrayList arrayList = this.A04;
        long jNow = this.A01.now();
        String str3 = enumC51121OkR.value;
        C24750yX.A0B(str3);
        A00(new C36504HWa(str, str3, jNow, strA00, str2), arrayList);
    }

    public final void A04(EnumC51000OiK enumC51000OiK, EnumC51121OkR enumC51121OkR, String str, String str2, String str3) {
        C24750yX.A0G(str3, 4);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(enumC51121OkR);
        sbA0k.append(": ");
        sbA0k.append(enumC51000OiK);
        this.A00.DBH(new C09D(C09D.A01(str, C18P.A0n(" | ", str3, sbA0k))));
        ArrayList arrayList = this.A03;
        long jNow = this.A01.now();
        String str4 = enumC51121OkR.value;
        C24750yX.A0B(str4);
        String strA00 = enumC51000OiK.reliabilityLabel.A00();
        C24750yX.A0C(strA00);
        A00(new C36504HWa(str2, str4, jNow, strA00, str3), arrayList);
    }

    public final void A05(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        this.A00.DBI(str, str2);
        A01(this, str, str2, str3);
    }

    @Override // p000X.InterfaceC164627mV
    public long Ai4() {
        return this.A01.now();
    }

    @Override // p000X.InterfaceC164627mV
    public List B60() {
        return AbstractC12100Xa.A0m(this.A03);
    }

    @Override // p000X.InterfaceC164627mV
    public List B69() {
        return AbstractC12100Xa.A0m(this.A04);
    }

    @Override // p000X.InterfaceC164627mV
    public List BEg() {
        return AbstractC12100Xa.A0m(this.A05);
    }

    @Override // p000X.InterfaceC164627mV
    public boolean BRT() {
        return (this.A03.isEmpty() && this.A04.isEmpty() && this.A05.isEmpty()) ? false : true;
    }
}
