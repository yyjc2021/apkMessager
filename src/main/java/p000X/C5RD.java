package p000X;

import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.5RD */
/* loaded from: classes4.dex */
public final class C5RD extends GED {
    public int A00;
    public FbUserSession A01;
    public C02P A02;
    public C5R1 A03;
    public C84883x4 A04;
    public FbSharedPreferences A05;
    public C5R3 A06;
    public C5R5 A07;
    public C2A6 A08;

    private C2L6 A00(FbUserSession fbUserSession) {
        byte[] bArr;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        C34182GBf c34182GBf = ((C32849FdJ) C1C7.A04(fbUserSession, 100273)).A00;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        AnonymousClass001.A1J(hashSetA0x, 7);
        AnonymousClass001.A1J(hashSetA0x, 10);
        AnonymousClass001.A1J(hashSetA0x, 11);
        AnonymousClass001.A1J(hashSetA0x, 15);
        AnonymousClass001.A1J(hashSetA0x, 14);
        AnonymousClass001.A1J(hashSetA0x, 86);
        AnonymousClass001.A1J(hashSetA0x, 30);
        AnonymousClass001.A1J(hashSetA0x, 48);
        AnonymousClass001.A1J(hashSetA0x, 47);
        AnonymousClass001.A1J(hashSetA0x, 52);
        AnonymousClass001.A1J(hashSetA0x, 73);
        AnonymousClass001.A1J(hashSetA0x, 78);
        AnonymousClass001.A1J(hashSetA0x, 83);
        AnonymousClass001.A1J(hashSetA0x, 89);
        AnonymousClass001.A1J(hashSetA0x, 92);
        AnonymousClass001.A1J(hashSetA0x, 94);
        AnonymousClass001.A1J(hashSetA0x, 93);
        AnonymousClass001.A1J(hashSetA0x, 98);
        AnonymousClass001.A1J(hashSetA0x, 105);
        AnonymousClass001.A1J(hashSetA0x, 122);
        AnonymousClass001.A1J(hashSetA0x, 137);
        AnonymousClass001.A1J(hashSetA0x, 140);
        Iterator it = c34182GBf.A16.iterator();
        while (it.hasNext()) {
            hashSetA0x.add(((FVk) it.next()).A01);
        }
        AnonymousClass001.A1J(hashSetA0x, 8);
        AnonymousClass001.A1J(hashSetA0x, 17);
        AnonymousClass001.A1J(hashSetA0x, 23);
        AnonymousClass001.A1J(hashSetA0x, 20);
        AnonymousClass001.A1J(hashSetA0x, 32);
        AnonymousClass001.A1J(hashSetA0x, 24);
        AnonymousClass001.A1J(hashSetA0x, 25);
        AnonymousClass001.A1J(hashSetA0x, 26);
        AnonymousClass001.A1J(hashSetA0x, 29);
        AnonymousClass001.A1J(hashSetA0x, 28);
        AnonymousClass001.A1J(hashSetA0x, 27);
        AnonymousClass001.A1J(hashSetA0x, 34);
        AnonymousClass001.A1J(hashSetA0x, 77);
        AnonymousClass001.A1J(hashSetA0x, 91);
        AnonymousClass001.A1J(hashSetA0x, 82);
        AnonymousClass001.A1J(hashSetA0x, 54);
        AnonymousClass001.A1J(hashSetA0x, 55);
        AnonymousClass001.A1J(hashSetA0x, 57);
        AnonymousClass001.A1J(hashSetA0x, 90);
        AnonymousClass001.A1J(hashSetA0x, 124);
        AbstractC272018e.A05(68151);
        FbUserSession fbUserSession2 = c34182GBf.A00;
        InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession2, 0);
        C1DO c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA0B, 36314807481213774L)) {
            AnonymousClass001.A1J(hashSetA0x, 99);
        }
        if (C18N.A1X(C1CO.A09(c34182GBf.A15), 2342157516047196685L) && C18N.A1X(C1CO.A09(c34182GBf.A14), 36311487472536809L)) {
            AnonymousClass001.A1J(hashSetA0x, 70);
        }
        AnonymousClass001.A1J(hashSetA0x, 61);
        AnonymousClass001.A1J(hashSetA0x, 65);
        AnonymousClass001.A1J(hashSetA0x, 63);
        AnonymousClass001.A1J(hashSetA0x, 64);
        AnonymousClass001.A1J(hashSetA0x, 84);
        AnonymousClass001.A1J(hashSetA0x, 67);
        AbstractC272018e.A05(82069);
        if (C18N.A1X(AbstractC93744aC.A0L(((C136276a9) AbstractC272018e.A05(68078)).A00), 36313531876121869L)) {
            AnonymousClass001.A1J(hashSetA0x, 95);
        }
        C272118f.A01(67916);
        if (C18N.A1X(C1CO.A08(), 2342158108753274297L)) {
            AnonymousClass001.A1J(hashSetA0x, 100);
        }
        AnonymousClass001.A1J(hashSetA0x, 103);
        AnonymousClass001.A1J(hashSetA0x, 110);
        if (!((C33840Fwi) c34182GBf.A01.get()).A00.A0A() && C18N.A1V(c1do, C1CO.A08(), 2342159014990785023L)) {
            AnonymousClass001.A1J(hashSetA0x, 107);
        }
        AnonymousClass001.A1J(hashSetA0x, 106);
        AnonymousClass001.A1J(hashSetA0x, 115);
        c34182GBf.A13.get();
        if (AnonymousClass235.A00(fbUserSession2)) {
            AnonymousClass001.A1J(hashSetA0x, 117);
        }
        Iterator it2 = hashSetA0x.iterator();
        while (it2.hasNext()) {
            Number number = (Number) it2.next();
            if (c34182GBf.A01(number.intValue()) == null) {
                C18N.A0I(c34182GBf.A11).DBI("ClientOnlyDeltas", AnonymousClass001.A0Z(number, "No handler for client-only delta type: ", AnonymousClass001.A0k()));
                it2.remove();
            }
        }
        if (hashSetA0x.isEmpty()) {
            bArr = new byte[0];
        } else {
            int iA01 = (AnonymousClass001.A01(Collections.max(hashSetA0x)) / 8) + 1;
            bArr = new byte[iA01];
            Iterator it3 = hashSetA0x.iterator();
            while (it3.hasNext()) {
                int iA08 = C18P.A08(it3);
                int i = (iA01 - (iA08 / 8)) - 1;
                bArr[i] = (byte) ((1 << (iA08 % 8)) | bArr[i]);
            }
        }
        c2l6A0w.A0r("client_delta_sync_bitmask", Base64.encodeToString(bArr, 3));
        C2L6 c2l6A0w2 = (C2L6) c2l6A0w.A0G("graphql_query_hashes");
        if (c2l6A0w2 == null) {
            c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0i(c2l6A0w2, "graphql_query_hashes");
        }
        C2L6 c2l6A0w3 = (C2L6) c2l6A0w.A0G("graphql_query_params");
        if (c2l6A0w3 == null) {
            c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w.A0i(c2l6A0w3, "graphql_query_params");
        }
        c2l6A0w2.A0r("xma_query_id", ConstantsKt.CAMERA_ID_FRONT);
        C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w4.A0r("xma_id", "<ID>");
        C5R1 c5r1 = this.A03;
        int iA09 = c5r1.A09();
        int iA07 = c5r1.A07();
        C24750yX.A0G(this.A01, 0);
        int iA00 = C5R1.A00(c5r1);
        int iA002 = C5R1.A00(c5r1);
        c2l6A0w4.A0n("small_preview_width", iA09 * 2);
        c2l6A0w4.A0n("small_preview_height", iA09);
        c2l6A0w4.A0n("large_preview_width", iA07 * 2);
        c2l6A0w4.A0n("large_preview_height", iA07);
        c2l6A0w4.A0n(AbstractC22351AkC.A00(MapboxConstants.ANIMATION_DURATION_SHORT), iA00);
        c2l6A0w4.A0n("full_screen_height", iA002);
        c2l6A0w4.A0m("blur", this.A08.A03(C0RG.A00) ? 50.0f : 0.0f);
        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w5.A0r("styles_id", "f120dca679661913f8c3201dfabaad01");
        c2l6A0w5.A0l(AbstractC76793hO.A00(207), C84883x4.A03);
        c2l6A0w4.A0i(c2l6A0w5, "nt_context");
        c2l6A0w4.A0s("use_oss_id", true);
        c2l6A0w4.A0r(AbstractC44809L6o.A00(105), C58482jf.A01("fbandroid").createClientDocIdForQueryNameHash(2226725815L));
        c2l6A0w3.A0i(c2l6A0w4, ConstantsKt.CAMERA_ID_FRONT);
        return c2l6A0w;
    }

    @Override // p000X.GED
    public FLP A03() {
        return FLP.MESSAGES_QUEUE_TYPE;
    }

    @Override // p000X.GED
    public void A04() {
        if (this.A00 != Integer.MIN_VALUE) {
            C48c c48cEdit = this.A05.edit();
            C28051Cd c28051Cd = C1DM.A2t;
            String str = (String) AbstractC93744aC.A0b(66270);
            if (str == null) {
                str = StrictModeDI.empty;
            }
            c48cEdit.Ck8(C18N.A0S(c28051Cd, str), this.A00);
            c48cEdit.commit();
        }
    }

    @Override // p000X.GED
    public void A05(FbUserSession fbUserSession, C2L6 c2l6) {
        C2L6 c2l6A00 = A00(fbUserSession);
        this.A00 = c2l6A00.hashCode();
        c2l6.A0i(c2l6A00, "queue_params");
    }

    @Override // p000X.GED
    public void A06(C2L6 c2l6) {
        FbSharedPreferences fbSharedPreferences = this.A05;
        C28051Cd c28051Cd = C1DM.A2t;
        String str = (String) AbstractC93744aC.A0b(66270);
        if (str == null) {
            str = StrictModeDI.empty;
        }
        int iAtr = fbSharedPreferences.Atr(C18N.A0S(c28051Cd, str), Integer.MIN_VALUE);
        if (iAtr != Integer.MIN_VALUE) {
            FbUserSession fbUserSession = this.A01;
            if (iAtr == A00(fbUserSession).hashCode()) {
                AbstractC272018e.A07(FbInjector.A00(), 66270);
                A00(fbUserSession).hashCode();
                return;
            }
        }
        AbstractC272018e.A07(FbInjector.A00(), 66270);
        C2L6 c2l6A00 = A00(this.A01);
        this.A00 = c2l6A00.hashCode();
        c2l6.A0i(c2l6A00, "queue_params");
    }

    @Override // p000X.GED
    public void A07(C2L6 c2l6) {
    }

    @Override // p000X.GED
    public void A08(C2L6 c2l6, String str) throws NumberFormatException {
        if (this.A02 != C02P.A0Q || C18P.A1Q(98344)) {
            A09(c2l6, str);
        }
    }
}
