package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableList;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34664GdI implements CallerContextable {
    public static final String __redex_internal_original_name = "BlockPeopleV2PresenterImpl";
    public FbUserSession A00;
    public C4EB A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public FKW A0B;
    public C32809FcT A0C;
    public EVd A0D;
    public C34139G8q A0E;
    public ImmutableList A0F;
    public SimpleDateFormat A0G;
    public SimpleDateFormat A0H;
    public ArrayList A0I;

    public static final void A00(C34664GdI c34664GdI) {
        C32809FcT c32809FcT;
        C34139G8q c34139G8q;
        AnonymousClass469 anonymousClass469A0p;
        HGE hge;
        C2AH c2ahA0Z;
        FKW fkw = c34664GdI.A0B;
        if (fkw == FKW.A02) {
            c32809FcT = c34664GdI.A0C;
            c34139G8q = c34664GdI.A0E;
            FbUserSession fbUserSession = c34664GdI.A00;
            boolean zA0Q = C24750yX.A0Q(0, c34139G8q, fbUserSession);
            C273418w.A0G(c32809FcT.A04);
            if (!C18N.A1X(C180958fI.A00((C180958fI) C273418w.A0D(c32809FcT.A06)), 36314674337686168L)) {
                C2XC c2xcA01 = C1E6.A01(ImmutableList.m411of((Object) ECG.A09(C1EO.A00(C18N.A0G(), fbUserSession, c32809FcT.A01, ECH.A0A(c32809FcT.A02), "GetBlockedPeople", -537069403), zA0Q)));
                c2ahA0Z = ECJ.A0Z(c32809FcT.A05, ECW.A01(new ED7(43, fbUserSession, c32809FcT), 65), c2xcA01);
                H86 h86 = new H86();
                h86.A00 = c34139G8q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C273418w.A0J(c32809FcT.A07, h86, c2ahA0Z);
            }
            anonymousClass469A0p = ECH.A0p(c32809FcT.A05);
            hge = new HGE(fbUserSession, c32809FcT, false);
        } else {
            if (fkw != FKW.A03) {
                return;
            }
            c32809FcT = c34664GdI.A0C;
            c34139G8q = c34664GdI.A0E;
            FbUserSession fbUserSession2 = c34664GdI.A00;
            C24750yX.A0G(fbUserSession2, 1);
            anonymousClass469A0p = ECH.A0p(c32809FcT.A05);
            hge = new HGE(fbUserSession2, c32809FcT, true);
        }
        C2XC c2xcA012 = C1E6.A01(AbstractC93734aB.A0y(ECG.A0k(anonymousClass469A0p, hge)));
        c2ahA0Z = ECJ.A0Z(c32809FcT.A05, ECW.A01(new ECa(c32809FcT, 24), 65), c2xcA012);
        H86 h862 = new H86();
        h862.A00 = c34139G8q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C273418w.A0J(c32809FcT.A07, h862, c2ahA0Z);
    }

    public void A01() {
        ArrayList arrayList = this.A0I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, ImmutableList.m410of());
        }
        C4EB c4ebA0N = this.A01;
        if (c4ebA0N == null) {
            c4ebA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC165627oS.A12(this.A0D.requireContext(), 65619)), new EGR(this, 18), "com.facebook.orca.users.ACTION_USERS_UPDATED");
            this.A01 = c4ebA0N;
        }
        c4ebA0N.Cm1();
        EVd.A01(this.A0D, (ImmutableList) this.A0I.get(2), AbstractC93734aB.A0y(""), 0, true, false);
        A00(this);
    }
}
