package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.state.gen.State;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F32 extends F3F {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public C273418w A0P;
    public C273418w A0Q;
    public C273418w A0R;
    public C26997Cmz A0S;
    public C33873FxN A0T;
    public InterfaceC22214Ahr A0U;
    public C32785Fbj A0V;
    public C4JB A0W;
    public C4H8 A0X;
    public C0K4 A0Y;
    public C0K4 A0Z;
    public C0K4 A0a;

    private final BS0 A00() {
        if (!((C8I7) C273418w.A0D(this.A05)).A06().A00) {
            return null;
        }
        if (((C125315v5) C273418w.A0D(this.A06)).A01(this.A01, AbstractC165637oT.A0m(this.A0L).A05)) {
            return null;
        }
        C273418w.A0G(this.A0D);
        String strA08 = A08(((C8GS) C273418w.A0D(this.A04)).A03() ? 2132032157 : 2132032131, new Object[0]);
        return new BS0(AnonymousClass701.A00().migButtonIconName, AnonymousClass701.A00().migIconName, (Boolean) null, C0RG.A0N, (Integer) null, strA08, (String) null, 100);
    }

    private final BS0 A01() {
        String strA08 = A08(2132032132, C18N.A1Z());
        Integer num = C0RG.A0j;
        return new BS0(EnumC34141dR.A3A, EnumC34131dQ.A6h, (Boolean) null, num, (Integer) null, strA08, (String) null, 100);
    }

    private final BS0 A02() {
        int i;
        Integer numA00 = ((GAE) this.A0a.getValue()).A00();
        if (numA00 == null) {
            return null;
        }
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            i = 2132032137;
        } else if (iIntValue == 1) {
            i = 2132032150;
        } else {
            if (iIntValue != 2) {
                return null;
            }
            i = 2132032149;
        }
        String strA08 = A08(i, new Object[0]);
        Integer num = C0RG.A15;
        return new BS0(EnumC34141dR.A0n, EnumC34131dQ.A1h, (Boolean) null, num, (Integer) null, strA08, (String) null, 100);
    }

    private final BS0 A03() {
        if (!((C8BV) C273418w.A0D(this.A0A)).A01(this.A01, C0RG.A04)) {
            return null;
        }
        String strA08 = A08(2132032140, C18N.A1Z());
        Integer num = C0RG.A01;
        return new BS0(EnumC34141dR.A1f, EnumC34131dQ.A3p, (Boolean) null, num, (Integer) null, strA08, (String) null, 100);
    }

    private final BS0 A04() throws Resources.NotFoundException {
        String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A06(((FxT) C273418w.A0D(this.A0J)).A00), 2132032267);
        Integer num = C0RG.A0u;
        return new BS0(EnumC34141dR.A0n, EnumC34131dQ.A1h, (Boolean) null, num, (Integer) null, strA0k, (String) null, 100);
    }

    private final BS0 A05(String str) {
        int i;
        Object[] objArr;
        Object objA09;
        String strA08 = str;
        Integer numA0s = null;
        if (str == null || str.length() == 0) {
            C273418w.A0G(this.A0G);
            ImmutableList immutableListA00 = C189728wg.A00(this.A01);
            int size = immutableListA00.size();
            if (size != 0) {
                if (size != 1) {
                    if (size != 2) {
                        i = 2132032146;
                        objArr = new Object[2];
                        objArr[0] = A09(immutableListA00, 0);
                        objA09 = Integer.valueOf(immutableListA00.size() - 1);
                    } else {
                        i = 2132032148;
                        objArr = new Object[2];
                        objArr[0] = A09(immutableListA00, 0);
                        objA09 = A09(immutableListA00, 1);
                    }
                    objArr[1] = objA09;
                } else {
                    i = 2132032147;
                    objArr = new Object[]{A09(immutableListA00, 0)};
                }
                strA08 = A08(i, objArr);
                if (strA08.length() != 0) {
                    numA0s = ECH.A0s(immutableListA00);
                }
            } else {
                strA08 = null;
            }
        }
        String strA082 = A08(2132032144, C18N.A1Z());
        Integer num = C0RG.A00;
        return new BS0(EnumC34141dR.A1a, EnumC34131dQ.A3d, (Boolean) null, num, numA0s, strA082, strA08, 32);
    }

    public static CLN A06(F32 f32) {
        Object objPeek = A07(f32).A03.peek();
        C24750yX.A0C(objPeek);
        return (CLN) objPeek;
    }

    public static final CX6 A07(F32 f32) {
        return (CX6) C273418w.A0D(f32.A0C);
    }

    private final String A08(int i, Object... objArr) {
        String string = InterfaceC36421HSb.A00(this).getString(i, Arrays.copyOf(objArr, objArr.length));
        C24750yX.A0C(string);
        return string;
    }

    public static String A09(List list, int i) {
        return C8MF.A01((C8MC) list.get(i));
    }

    public static void A0A(BS0 bs0, BS0 bs02, AbstractCollection abstractCollection) {
        abstractCollection.add(new BTP((String) null, AbstractC16250gj.A1H(bs0, bs02), 6));
    }

    public static final void A0B(F32 f32) {
        if (f32.A0V().isPresent()) {
            C273318u.A05(f32.A00, 66974);
            Object obj = f32.A0V().get();
            C24750yX.A0K(obj, C18M.A00(0));
            FbUserSession fbUserSession = f32.A01;
            AbstractC165627oS.A0j(f32.A0P).A0I();
            GFX.A00((View) obj, fbUserSession);
        }
    }

    @Override // p000X.C8r3
    public void A0W() {
        ((InterfaceC89804Gu) C273418w.A0D(this.A0K)).Coy(this.A0X);
        AbstractC165627oS.A0d(this.A02).Cov(this.A0U);
        ((C8I7) C273418w.A0D(this.A05)).A0C(((F3F) this).A01);
        ((C49W) C273418w.A0D(this.A0L)).CpX(((F3F) this).A03);
        ((C190238xc) C273418w.A0D(this.A0H)).A02(((F3F) this).A02);
        AbstractC165617oR.A0P(this.A0E).A03(this.A0W);
        CX6 cx6A07 = A07(this);
        C33874FxO c33874FxO = ((F3F) this).A00;
        C24750yX.A0G(c33874FxO, 0);
        cx6A07.A02.remove(c33874FxO);
        C32785Fbj c32785Fbj = this.A0V;
        c32785Fbj.A02 = null;
        C189988xC c189988xC = (C189988xC) C273418w.A0D(c32785Fbj.A00);
        c189988xC.A00 = null;
        AbstractC165617oR.A0M(c189988xC.A07).A02(c189988xC.A09);
        ((C209649yE) this.A0Y.getValue()).A04();
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        ((InterfaceC89804Gu) C273418w.A0D(this.A0K)).A6Q(this.A0X);
        AbstractC165627oS.A0d(this.A02).A6M(this.A0U);
        ((C8I7) C273418w.A0D(this.A05)).A0B(((F3F) this).A01);
        ((C49W) C273418w.A0D(this.A0L)).A7U(((F3F) this).A03);
        ((C190238xc) C273418w.A0D(this.A0H)).A01(((F3F) this).A02);
        C40601pw c40601pwA0P = AbstractC165617oR.A0P(this.A0E);
        C4JB c4jb = this.A0W;
        c40601pwA0P.A02(c4jb);
        CX6 cx6A07 = A07(this);
        C33874FxO c33874FxO = ((F3F) this).A00;
        C24750yX.A0G(c33874FxO, 0);
        cx6A07.A02.add(c33874FxO);
        ((C8p4) AbstractC93754aD.A0l(67089)).A03(((C191188zH) ((InterfaceC22288Aj8) C273418w.A0D(this.A0M))).A01, AbstractC165597oP.A00(291));
        c4jb.CK3();
        C32785Fbj c32785Fbj = this.A0V;
        C33873FxN c33873FxN = this.A0T;
        C24750yX.A0G(c33873FxN, 0);
        c32785Fbj.A02 = c33873FxN;
        C189988xC c189988xC = (C189988xC) C273418w.A0D(c32785Fbj.A00);
        G8Q g8q = c32785Fbj.A03;
        c189988xC.A00(g8q);
        g8q.A00(((C189988xC) C273418w.A0D(c32785Fbj.A00)).A01(AbstractC165637oT.A0k(c32785Fbj.A01)));
        A0c(new C22819AsD(this, 9), true);
        ((C209649yE) this.A0Y.getValue()).A03();
        A0d(null, null);
    }

    @Override // p000X.AbstractC191338zW
    public String A0b() {
        return "HaloDetailsPresenter";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0106 A[PHI: r3
      0x0106: PHI (r3v14 X.3nd) = (r3v1 X.3nd), (r3v1 X.3nd), (r3v16 X.3nd) binds: [B:134:0x00fe, B:136:0x0104, B:132:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x049f  */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.8r3, X.8zW, X.F32, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [X.0kr, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.F3F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C80023nd c80023nd, Boolean bool) {
        CryptoE2eeModel cryptoE2eeModel;
        String strA0t;
        int i;
        List listA07;
        BS0 bs0A03;
        BTP btp;
        String strA08;
        int i2;
        Object[] objArrA1a;
        ArrayList arrayListA0m;
        BTS bts;
        ?? A1R;
        BW2 bw2;
        CallModel callModel;
        ArrayList arrayList;
        ArrayList arrayList2;
        Boolean bool2;
        BTP btp2;
        String strA0t2;
        List listA1H;
        C80023nd c80023nd2 = c80023nd;
        if (A0V().isPresent()) {
            int iOrdinal = A06(this).ordinal();
            if (iOrdinal == 0) {
                if ((c80023nd != null || (c80023nd2 = (C80023nd) this.A00.getState()) != null) && (cryptoE2eeModel = (CryptoE2eeModel) c80023nd2.A00(CryptoE2eeModel.class)) != null) {
                    boolean z = cryptoE2eeModel.mode == 2;
                    if (C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A04)) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        boolean zA1Z = C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A02);
                        Context context = this.A00;
                        if (zA1Z) {
                            bool2 = null;
                            btp2 = new BTP(new BTR(C18N.A0t(context, 2132032321), new EGH(this, 33)), C18N.A0t(context, 2132032153), C24750yX.A07(new BS0((EnumC34141dR) null, (EnumC34131dQ) null, (Boolean) null, C0RG.A0A, (Integer) null, "", (String) null, 124)));
                        } else {
                            bool2 = null;
                            btp2 = new BTP(C18N.A0t(context, 2132032144), AbstractC16250gj.A1H(A05(null), A03()), 4);
                        }
                        arrayListA0t.add(btp2);
                        if (C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A01)) {
                            i = 4;
                            arrayListA0t.add(new BTP(C18N.A0t(context, 2132032132), AbstractC16250gj.A1H(((C209649yE) this.A0Y.getValue()).A00(), ((C209649yE) this.A0Y.getValue()).A02(), ((C209649yE) this.A0Y.getValue()).A01()), 4));
                            strA0t2 = C18N.A0t(context, 2132032141);
                            listA1H = C24750yX.A07(A00());
                        } else {
                            strA0t2 = C18N.A0t(context, 2132032155);
                            listA1H = AbstractC16250gj.A1H(A01(), A00());
                            i = 4;
                        }
                        arrayListA0t.add(new BTP(strA0t2, listA1H, i));
                        strA0t = C18N.A0t(context, 2132032145);
                        listA07 = AbstractC16250gj.A1H(z ? new BS0(EnumC34141dR.A26, EnumC34131dQ.A4n, bool2, C0RG.A06, (Integer) bool2, A08(2132032158, new Object[0]), (String) bool2, 100) : null, A04());
                        arrayList2 = arrayListA0t;
                    } else if (AbstractC165627oS.A0j(this.A0P).A0I()) {
                        boolean zA0F = AbstractC165627oS.A0j(this.A0P).A0F();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        String strA082 = A08(2132032156, new Object[0]);
                        Integer num = C0RG.A0Y;
                        String strA09 = AbstractC165627oS.A0j(this.A0P).A09();
                        if (zA0F) {
                            arrayListA0t2.add(new BTP((String) null, C24750yX.A07(new BS0(EnumC34141dR.A3C, EnumC34131dQ.A6l, (Boolean) null, num, (Integer) null, strA082, strA09, 96)), 6));
                            ImmutableList immutableListAdJ = ((C4FH) C273418w.A0D(this.A0K)).AdJ(C1q6.PENDING_APPROVAL);
                            if (immutableListAdJ.isEmpty()) {
                                strA08 = null;
                            } else {
                                int size = immutableListAdJ.size();
                                if (size == 1) {
                                    i2 = 2132029552;
                                    objArrA1a = new Object[]{A09(immutableListAdJ, 0)};
                                } else if (size != 2) {
                                    i2 = 2132025097;
                                    objArrA1a = C18O.A1a(A09(immutableListAdJ, 0), A09(immutableListAdJ, 1), immutableListAdJ.size() - 2);
                                } else {
                                    i2 = 2132034711;
                                    objArrA1a = new Object[]{A09(immutableListAdJ, 0), A09(immutableListAdJ, 1)};
                                }
                                strA08 = A08(i2, objArrA1a);
                            }
                            A0A(A05(strA08), A03(), arrayListA0t2);
                            A0A(A01(), A00(), arrayListA0t2);
                            C273418w.A0G(this.A0J);
                            A0A(A04(), A02(), arrayListA0t2);
                            btp = new BTP((String) null, C24750yX.A07(new BS0((EnumC34141dR) null, (EnumC34131dQ) null, (Boolean) null, C0RG.A1G, (Integer) null, A08(2132032136, new Object[0]), (String) null, 124)), 6);
                        } else {
                            arrayListA0t2.add(new BTP((String) null, C24750yX.A07(new BS0(EnumC34141dR.A3C, EnumC34131dQ.A6l, (Boolean) null, num, (Integer) null, strA082, strA09, 96)), 6));
                            A0A(A05(null), A03(), arrayListA0t2);
                            A0A(A01(), A00(), arrayListA0t2);
                            C273418w.A0G(this.A0J);
                            btp = new BTP((String) null, AbstractC16250gj.A1H(A04(), A02()), 6);
                        }
                        arrayListA0t2.add(btp);
                        arrayListA0m = AbstractC12100Xa.A0m(arrayListA0t2);
                        CLN clnA06 = A06(this);
                        CLN cln = !A0U().isPresent() ? ((BW2) A0U().get()).A03 : null;
                        A1R = C17700kr.A00;
                        if (C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A04) && c80023nd2 != null && (callModel = (CallModel) c80023nd2.A00(CallModel.class)) != null) {
                            CallParticipant callParticipant = callModel.selfParticipant;
                            bts = callParticipant != null ? new BTS(callParticipant, (List) A1R) : null;
                            arrayList = callModel.remoteParticipants;
                            if (arrayList != null) {
                                A1R = AnonymousClass177.A1R(arrayList);
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    CallParticipant callParticipant2 = (CallParticipant) it.next();
                                    C24750yX.A0F(callParticipant2);
                                    A1R.add(new BTS(callParticipant2, ((C209079wl) this.A0Z.getValue()).A00(this.A00, callParticipant2)));
                                }
                            }
                        }
                        C32785Fbj c32785Fbj = this.A0V;
                        C194979Hm c194979Hm = new C194979Hm(!c32785Fbj.A05 && C8R2.A08(AbstractC186988qx.A00(c32785Fbj.A01.A00)).size() <= 2, ((C189728wg) C273418w.A0D(this.A0G)).A01(this.A01), 6);
                        boolean zA1Z2 = C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A04);
                        C24750yX.A0G(clnA06, 3);
                        bw2 = new BW2();
                        bw2.A06 = arrayListA0m;
                        bw2.A08 = z;
                        bw2.A03 = clnA06;
                        bw2.A02 = cln;
                        bw2.A04 = null;
                        bw2.A00 = c194979Hm;
                        bw2.A01 = bts;
                        bw2.A07 = A1R;
                        bw2.A05 = bool;
                        bw2.A09 = zA1Z2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        C80023nd c80023nd3 = c80023nd2;
                        if (c80023nd2 == null) {
                            c80023nd3 = (C80023nd) this.A00.getState();
                        }
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        strA0t = null;
                        ArrayList arrayListA15 = ECG.A15(A05(null));
                        State state = (State) c80023nd3.A00(State.class);
                        if (state != null && state.callState == 2 && (bs0A03 = A03()) != null) {
                            arrayListA15.add(bs0A03);
                        }
                        i = 6;
                        arrayListA0t3.add(new BTP((String) null, arrayListA15, 6));
                        A0A(A01(), A00(), arrayListA0t3);
                        C273418w.A0G(this.A0J);
                        listA07 = C24750yX.A07(A04());
                        arrayList2 = arrayListA0t3;
                    }
                    arrayList2.add(new BTP(strA0t, listA07, i));
                    arrayListA0m = arrayList2;
                    CLN clnA062 = A06(this);
                    if (!A0U().isPresent()) {
                    }
                    A1R = C17700kr.A00;
                    if (C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A04)) {
                        CallParticipant callParticipant3 = callModel.selfParticipant;
                        if (callParticipant3 != null) {
                        }
                        arrayList = callModel.remoteParticipants;
                        if (arrayList != null) {
                        }
                    }
                    C32785Fbj c32785Fbj2 = this.A0V;
                    if (c32785Fbj2.A05) {
                        C194979Hm c194979Hm2 = new C194979Hm(!c32785Fbj2.A05 && C8R2.A08(AbstractC186988qx.A00(c32785Fbj2.A01.A00)).size() <= 2, ((C189728wg) C273418w.A0D(this.A0G)).A01(this.A01), 6);
                        boolean zA1Z22 = C18P.A1Z(((Ff3) C273418w.A0D(this.A08)).A04);
                        C24750yX.A0G(clnA062, 3);
                        bw2 = new BW2();
                        bw2.A06 = arrayListA0m;
                        bw2.A08 = z;
                        bw2.A03 = clnA062;
                        bw2.A02 = cln;
                        bw2.A04 = null;
                        bw2.A00 = c194979Hm2;
                        bw2.A01 = bts;
                        bw2.A07 = A1R;
                        bw2.A05 = bool;
                        bw2.A09 = zA1Z22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            } else if (iOrdinal == 1) {
                CLN clnA063 = A06(this);
                CLN cln2 = A0U().isPresent() ? ((BW2) A0U().get()).A03 : null;
                C17700kr c17700kr = C17700kr.A00;
                C194979Hm c194979Hm3 = new C194979Hm(null, 3, 6, false, false);
                C24750yX.A0G(c17700kr, 1);
                C24750yX.A0G(clnA063, 3);
                bw2 = new BW2();
                bw2.A06 = c17700kr;
                bw2.A08 = false;
                bw2.A03 = clnA063;
                bw2.A02 = cln2;
                bw2.A04 = null;
                bw2.A00 = c194979Hm3;
                bw2.A01 = null;
                bw2.A07 = c17700kr;
                bw2.A05 = bool;
                bw2.A09 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else if (iOrdinal == 3) {
                CLN clnA064 = A06(this);
                CLN cln3 = A0U().isPresent() ? ((BW2) A0U().get()).A03 : null;
                C26997Cmz c26997Cmz = ((C27610CyY) C273418w.A0D(A07(this).A01)).A04;
                C26997Cmz c26997Cmz2 = this.A0S;
                if (!C24750yX.areEqual(c26997Cmz, c26997Cmz2)) {
                    ((C27610CyY) C273418w.A0D(A07(this).A01)).A02(c26997Cmz2);
                }
                C17700kr c17700kr2 = C17700kr.A00;
                C27610CyY c27610CyY = (C27610CyY) C273418w.A0D(A07(this).A01);
                C194979Hm c194979Hm4 = new C194979Hm(null, 3, 6, false, false);
                C24750yX.A0G(c17700kr2, 1);
                C24750yX.A0G(clnA064, 3);
                bw2 = new BW2();
                bw2.A06 = c17700kr2;
                bw2.A08 = false;
                bw2.A03 = clnA064;
                bw2.A02 = cln3;
                bw2.A04 = c27610CyY;
                bw2.A00 = c194979Hm4;
                bw2.A01 = null;
                bw2.A07 = c17700kr2;
                bw2.A05 = bool;
                bw2.A09 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            A0a(bw2);
        }
    }
}
