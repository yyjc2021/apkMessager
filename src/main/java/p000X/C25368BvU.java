package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25368BvU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C52052Sj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27610CyY A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25368BvU() {
        super("CryptoKeysContainer");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C25554ByU c25554ByU = (C25554ByU) AbstractC165617oR.A0K(c41681s6);
        boolean z = c25554ByU.A01;
        CYD cyd = c25554ByU.A00;
        C24750yX.A0G(cyd, 2);
        if (!z && cyd.A00 == null) {
            return null;
        }
        String str = "CryptoKeysParticipantsList";
        String str2 = "CryptoKeysDeviceView";
        if (z) {
            str2 = "CryptoKeysParticipantsList";
            str = "CryptoKeysDeviceView";
        }
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, str2);
        AnonymousClass488 anonymousClass488 = C2IU.A07;
        c51932RwA00.A03(anonymousClass488);
        InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A02;
        c51932RwA00.A02 = interfaceC89594Fw;
        float f = z ? -100.0f : 100.0f;
        Integer num = C0RG.A0C;
        c51932RwA00.A04(new C125505vU(num, f));
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, str);
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A02 = interfaceC89594Fw;
        c51932RwA002.A05(new C125505vU(num, z ? 100.0f : -100.0f));
        return AbstractC22357AkI.A0K(c51932RwA00, c51932RwA002);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb;
        C25554ByU c25554ByU = (C25554ByU) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C27610CyY c27610CyY = this.A03;
        boolean z = this.A04;
        CYD cyd = c25554ByU.A00;
        C18Q.A0W(fbUserSession, migColorScheme, c27610CyY);
        C24750yX.A0G(cyd, 5);
        Object[] objArr = new Object[0];
        if (!AnonymousClass001.A1S(c27610CyY.A04)) {
            throw C18O.A0T("Must set a HostCallback on CryptoKeysViewController before creating CryptoKeysContainerSpec", objArr);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0K();
        CYW cyw = cyd.A00;
        if (cyw == null) {
            C25312Bua c25312Bua = new C25312Bua();
            C24028BYb c24028BYb = new C24028BYb(c25312Bua, c41681s6, 0, 0);
            String[] strArr = {"colorScheme", "fbUserSession", "viewController"};
            c24028BYb.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c24028BYb.A02 = bitSetA1D;
            c24028BYb.A01 = c25312Bua;
            c24028BYb.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25312Bua.A00 = fbUserSession;
            bitSetA1D.set(1);
            c25312Bua.A01 = migColorScheme;
            bitSetA1D.set(0);
            c25312Bua.A02 = c27610CyY;
            bitSetA1D.set(2);
            c24028BYb.A2C("CryptoKeysParticipantsList");
            AbstractC88894Cm.A05(bitSetA1D, strArr, 3);
            c24028BYb.A0D();
            c1gb = c24028BYb.A01;
        } else {
            BuA buA = new BuA();
            C24027BYa c24027BYa = new C24027BYa(buA, c41681s6, 0, 0);
            String[] strArr2 = {"colorScheme", "fbUserSession", "isHaloLayout", "participantData"};
            c24027BYa.A03 = strArr2;
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
            c24027BYa.A02 = bitSetA1D2;
            c24027BYa.A01 = buA;
            c24027BYa.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            buA.A00 = fbUserSession;
            bitSetA1D2.set(1);
            buA.A01 = migColorScheme;
            bitSetA1D2.set(0);
            buA.A02 = cyw;
            bitSetA1D2.set(3);
            c24027BYa.A2C("CryptoKeysDeviceView");
            buA.A03 = z;
            AbstractC93744aC.A1G(c24027BYa, bitSetA1D2, strArr2, 2, 4);
            c1gb = c24027BYa.A01;
        }
        C24750yX.A0C(c1gb);
        return AbstractC165607oQ.A0X(c26uA00, c1gb);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25554ByU();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 1753227300) {
            C41681s6 c41681s6 = c52052Sj.A00;
            Object obj2 = objArr[0];
            C18O.A1K(c41681s6, 0, obj2);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(obj2, 0), "updateState:CryptoKeysContainer.updateViewState");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A01;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        FbUserSession fbUserSession = this.A00;
        C27610CyY c27610CyY = this.A03;
        C24750yX.A0J(fbUserSession, c27610CyY);
        ((C25554ByU) abstractC64162vT).A00 = c27610CyY.A01(fbUserSession);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, Boolean.valueOf(this.A04), this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
