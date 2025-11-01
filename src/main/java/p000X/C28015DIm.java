package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DIm */
/* loaded from: classes6.dex */
public final class C28015DIm implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1230$t;
    public final Object A00;

    public C28015DIm(Function1 function1, int i) {
        this.f1230$t = i;
        this.A00 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0068 A[PHI: r0 r4 r5 r8
      0x0068: PHI (r0v16 X.HT4) = (r0v5 X.HT4), (r0v21 X.HT4) binds: [B:74:0x00fc, B:55:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r4v5 X.EBg) = (r4v1 X.EBg), (r4v7 X.EBg) binds: [B:74:0x00fc, B:55:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r5v5 X.EBd) = (r5v1 X.EBd), (r5v7 X.EBd) binds: [B:74:0x00fc, B:55:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r8v2 X.HT4) = (r8v0 X.HT4), (r8v3 X.HT4) binds: [B:74:0x00fc, B:55:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws ClassNotFoundException {
        HT4 ht4A0I;
        InterfaceC30169EBd interfaceC30169EBd;
        InterfaceC30172EBg interfaceC30172EBg;
        HT4 ht4A0J;
        int i = this.f1230$t;
        Function1 function1 = (Function1) this.A00;
        InterfaceC30171EBf interfaceC30171EBf = null;
        if (i != 0) {
            if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
                HT4 ht4A0J2 = C18N.A0J(ht4A0I, C23402B6x.class, -1475026643, 1183364360);
                if (ht4A0J2 != null) {
                    Object objA0J = ht4A0J2.A0J(-1419509697, -302753489);
                    C24750yX.A0K(objA0J, "null cannot be cast to non-null type com.encryptedbackups.statemanager.graphql.EBFetchBackup");
                    interfaceC30169EBd = (InterfaceC30169EBd) objA0J;
                } else {
                    interfaceC30169EBd = null;
                }
                HT4 ht4A0J3 = C18N.A0J(ht4A0I, C23403B6y.class, -1797583269, 227234416);
                if (ht4A0J3 != null) {
                    Object objA0J2 = ht4A0J3.A0J(-1833852976, 829648844);
                    C24750yX.A0K(objA0J2, "null cannot be cast to non-null type com.encryptedbackups.statemanager.graphql.EBUserPreferences");
                    interfaceC30172EBg = (InterfaceC30172EBg) objA0J2;
                } else {
                    interfaceC30172EBg = null;
                }
                HT4 ht4A0F = AbstractC165607oQ.A0F(ht4A0I, C23401B6w.class, 1950380645);
                if (ht4A0F != null && (ht4A0J = C18N.A0J(ht4A0F, C23400B6v.class, 92645877, 2071952045)) != null) {
                    interfaceC30171EBf = (InterfaceC30171EBf) ht4A0J.A0H();
                }
                Integer numValueOf = Integer.valueOf(ht4A0I.getIntValue(1821880301));
                Integer numValueOf2 = Integer.valueOf(ht4A0I.getIntValue(-2061260532));
                CZB czb = new CZB();
                czb.A00 = interfaceC30169EBd;
                czb.A02 = interfaceC30172EBg;
                czb.A01 = interfaceC30171EBf;
                czb.A04 = numValueOf;
                czb.A03 = numValueOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC30171EBf = czb;
            }
        } else if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null) {
            HT4 ht4A0J4 = C18N.A0J(ht4A0I, B71.class, -1475026643, -350464949);
            if (ht4A0J4 != null) {
                Object objA0J3 = ht4A0J4.A0J(-1419509697, -302753489);
                C24750yX.A0K(objA0J3, "null cannot be cast to non-null type com.encryptedbackups.statemanager.graphql.EBFetchBackup");
                interfaceC30169EBd = (InterfaceC30169EBd) objA0J3;
            } else {
                interfaceC30169EBd = null;
            }
            HT4 ht4A0J5 = C18N.A0J(ht4A0I, B72.class, -1797583269, -1629214601);
            if (ht4A0J5 != null) {
                Object objA0J4 = ht4A0J5.A0J(-1833852976, 829648844);
                C24750yX.A0K(objA0J4, "null cannot be cast to non-null type com.encryptedbackups.statemanager.graphql.EBUserPreferences");
                interfaceC30172EBg = (InterfaceC30172EBg) objA0J4;
            } else {
                interfaceC30172EBg = null;
            }
            HT4 ht4A0F2 = AbstractC165607oQ.A0F(ht4A0I, B70.class, -2131587827);
            if (ht4A0F2 != null && (ht4A0J = C18N.A0J(ht4A0F2, C23404B6z.class, 92645877, 206738583)) != null) {
            }
            Integer numValueOf3 = Integer.valueOf(ht4A0I.getIntValue(1821880301));
            Integer numValueOf22 = Integer.valueOf(ht4A0I.getIntValue(-2061260532));
            CZB czb2 = new CZB();
            czb2.A00 = interfaceC30169EBd;
            czb2.A02 = interfaceC30172EBg;
            czb2.A01 = interfaceC30171EBf;
            czb2.A04 = numValueOf3;
            czb2.A03 = numValueOf22;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC30171EBf = czb2;
        }
        function1.invoke(interfaceC30171EBf);
    }
}
