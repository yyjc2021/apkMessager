package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.84j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1726284j extends C1H4 {
    public final FbUserSession A00;
    public final C29X A01;
    public final MigColorScheme A02;
    public final C4H5 A03;
    public final InterfaceC875945w A04;
    public final InterfaceC22180Ah9 A05;
    public final InterfaceC164647mX A06;
    public final Long A07;
    public final C1GB A08;

    @NeverInline
    public C1726284j(FbUserSession fbUserSession, C1GB c1gb, C29X c29x, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC875945w interfaceC875945w, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC164647mX interfaceC164647mX, Long l) {
        this.A00 = fbUserSession;
        this.A08 = c1gb;
        this.A06 = interfaceC164647mX;
        this.A02 = migColorScheme;
        this.A03 = c4h5;
        this.A04 = interfaceC875945w;
        this.A01 = c29x;
        this.A05 = interfaceC22180Ah9;
        this.A07 = l;
    }

    public static final String A05(InterfaceC881248q interfaceC881248q, InterfaceC164647mX interfaceC164647mX) {
        int i;
        Object[] objArr;
        C41681s6 c41681s6AgU;
        int i2;
        C41681s6 c41681s6AgU2;
        int i3;
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132022830);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A05.A07;
        C24750yX.A0C(str);
        String strA01 = C2VJ.A01((C2VJ) C28231Dh.A01(AbstractC480329m.A00(interfaceC881248q), 68519), abstractC187088rA.A02, false);
        if (!(interfaceC164647mX instanceof C113955Wf)) {
            if (!(interfaceC164647mX instanceof C113945We)) {
                if (interfaceC164647mX instanceof C5WZ) {
                    i = 2132022831;
                    objArr = new Object[3];
                    c41681s6AgU2 = interfaceC881248q.AgU();
                    i3 = 2132022855;
                }
                return strA08;
            }
            i = 2132022831;
            objArr = new Object[3];
            c41681s6AgU2 = interfaceC881248q.AgU();
            i3 = 2132022859;
            objArr[0] = c41681s6AgU2.A0P(i3);
            objArr[1] = str;
            objArr[2] = strA01;
            return AbstractC480029j.A0A(interfaceC881248q, objArr, i);
        }
        C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
        C186228pe c186228pe = (C186228pe) c113955Wf.B09(C1295168c.A00);
        Integer numValueOf = c186228pe != null ? Integer.valueOf(c186228pe.A00) : null;
        String str2 = c113955Wf.A0E;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue == 2000 || iIntValue == 2004 || iIntValue == 2009) {
                i = 2132022832;
                objArr = new Object[4];
                c41681s6AgU = interfaceC881248q.AgU();
                i2 = 2132035616;
            } else if (iIntValue == 3000) {
                i = 2132022832;
                objArr = new Object[4];
                c41681s6AgU = interfaceC881248q.AgU();
                i2 = 2132035615;
            }
            objArr[0] = c41681s6AgU.A0P(i2);
            objArr[1] = str2;
            objArr[2] = str;
            objArr[3] = strA01;
            return AbstractC480029j.A0A(interfaceC881248q, objArr, i);
        }
        return strA08;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC34141dR enumC34141dR;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(68328);
        InterfaceC164647mX interfaceC164647mX = this.A06;
        if ((interfaceC164647mX instanceof C113945We) || (interfaceC164647mX instanceof C5WZ)) {
            C24750yX.A0G(this.A00, 0);
            enumC34141dR = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343926622660871L) ? EnumC34141dR.A1Y : EnumC34141dR.A3C;
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, C21705AXs.A00);
        C2JI.A00(c479229a, new C186738qX(4, C5EN.A00(c479229a, C21704AXr.A00), this, c2jgA00), new Object[]{C0Es.A00});
        if (c2jgA00.A00() != EnumC1728985n.A05) {
            C24750yX.A0G(this.A00, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343926622726408L)) {
                return new C26T(null, null, null, null, null, null, false);
            }
        }
        C03R[] c03rArr = {new C03R(C2Y9.A00(C53582a8.class), new C53582a8(557220298628848L))};
        String strA05 = A05(c479229a, interfaceC164647mX);
        FbUserSession fbUserSession = this.A00;
        C2JK c2jk = C2JK.SIZE_36;
        C8r4 c8r4 = new C8r4(this, 20);
        MigColorScheme migColorScheme = this.A02;
        C29Y c29y = C29X.A02;
        return new C2YA(new C83C(c8r4, fbUserSession, enumC34141dR, c2jk, new C29X(new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1)), new C61692qy(C0RG.A0N, A05(c479229a, interfaceC164647mX), 0)).A00(this.A01), migColorScheme, strA05), null, c03rArr);
    }
}
