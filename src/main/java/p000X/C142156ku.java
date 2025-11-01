package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;

/* renamed from: X.6ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142156ku implements InterfaceC164347m0 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final FbUserSession A09;
    public final ThreadKey A0A;
    public final AnonymousClass154 A0B;

    public C142156ku(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A09 = fbUserSession;
        this.A0A = threadKey;
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A02 = C273318u.A00(101086);
        this.A07 = C273518x.A00(32821);
        this.A0B = new AnonymousClass154();
        this.A05 = C273318u.A00(66038);
        this.A04 = C273518x.A00(68501);
        this.A08 = C273518x.A00(67596);
        this.A01 = C273518x.A00(69194);
        this.A06 = C273518x.A00(82106);
    }

    public static final boolean A00(C7JN c7jn) {
        return AbstractC30267EFv.A00(c7jn.A0I) && C18N.A1X(C1CO.A03(), 72339915125427791L);
    }

    public final void A01(Bitmap bitmap, InterfaceC114275Yq interfaceC114275Yq, SendTamXMAMessageParams sendTamXMAMessageParams, Boolean bool, Long l, Number number, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, long j) {
        C35885H5x c35885H5x = new C35885H5x(interfaceC114275Yq, this, sendTamXMAMessageParams, bool, l, number, str7, str, str9, str10, str5, str6, str2, str3, str4, str8, list, j);
        if (bitmap != null) {
            c35885H5x.A00(bitmap, null, number, "image/jpeg", null);
            return;
        }
        String str11 = sendTamXMAMessageParams.A0J;
        Uri uriA04 = null;
        if (!StrictModeDI.empty.equals(str11) && str11 != null) {
            try {
                uriA04 = C0C4.A04(str11);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        if (uriA04 == null || sendTamXMAMessageParams.A0N) {
            c35885H5x.BR1(C17700kr.A00, C24750yX.A07("image/jpeg"));
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C2F8 c2f8A01 = C2F8.A01(uriA04);
        C112745Qc c112745Qc = new C112745Qc();
        c112745Qc.A08 = true;
        c112745Qc.A0A = true;
        c2f8A01.A04 = new C82713sZ(c112745Qc);
        arrayListA0t.add(c2f8A01.A04());
        String str12 = sendTamXMAMessageParams.A0G;
        if (str12 != null) {
            try {
                Uri uriA042 = C0C4.A04(str12);
                if (uriA042 != null) {
                    C2F8 c2f8A012 = C2F8.A01(uriA042);
                    C112745Qc c112745Qc2 = new C112745Qc();
                    c112745Qc2.A08 = true;
                    c112745Qc2.A0A = true;
                    c2f8A012.A04 = new C82713sZ(c112745Qc2);
                    arrayListA0t.add(c2f8A012.A04());
                }
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
        }
        ((C41739Jmk) C273418w.A0D(this.A02)).A03(c35885H5x, arrayListA0t);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "XMAMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C5W2)) {
            return false;
        }
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        if (c5w2.A01 == null || ((C81H) C273418w.A0D(this.A04)).A02(c5w2.A02)) {
            ThreadKey threadKey = this.A0A;
            if (threadKey == null || !((C81F) C273418w.A0D(this.A08)).A02(c5w2.A03)) {
                return false;
            }
            C273418w.A0G(this.A06);
            if (!C157617aK.A00(threadKey)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0326  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws JSONException {
        String str3;
        String string;
        String str4;
        String str5;
        String str6;
        String strA0Y;
        String strA03;
        Phonenumber$PhoneNumber phonenumber$PhoneNumberA00;
        C24750yX.A0G(threadKey, 0);
        C18P.A1J(interfaceC164647mX, fbUserSession);
        C5W2 c5w2 = (C5W2) interfaceC164647mX;
        C0M4 c0m4 = this.A08.A00;
        C81F c81f = (C81F) c0m4.get();
        String str7 = c5w2.A03;
        if (c81f.A02(str7)) {
            C273418w.A0G(this.A06);
            if (C157617aK.A00(threadKey)) {
                C81F c81f2 = (C81F) c0m4.get();
                String strA0r = AbstractC93744aC.A0r(str7);
                if (c81f2.A01.A08(strA0r) && (phonenumber$PhoneNumberA00 = C81F.A00(c81f2, strA0r, C81F.A01(c81f2, new C03L("[\\s\\-\\(\\)]").A01(strA0r, "")))) != null) {
                    ((A2L) C273418w.A0D(c81f2.A00)).A03(phonenumber$PhoneNumberA00);
                }
                C81F c81f3 = (C81F) c0m4.get();
                C09S c09s = new C09S(C09O.A0A(C160697fv.A00, c81f3.A01.A05(str7)));
                while (true) {
                    if (!c09s.hasNext()) {
                        str6 = null;
                        break;
                    }
                    str6 = (String) c09s.next();
                    Phonenumber$PhoneNumber phonenumber$PhoneNumberA002 = C81F.A00(c81f3, str6, C81F.A01(c81f3, new C03L("[\\s\\-\\(\\)]").A01(str6, "")));
                    if (phonenumber$PhoneNumberA002 != null && ((A2L) C273418w.A0D(c81f3.A00)).A03(phonenumber$PhoneNumberA002)) {
                        break;
                    }
                }
                CharSequence charSequence = c5w2.A02;
                if (charSequence != null) {
                    ((C81H) C273418w.A0D(this.A04)).A01(threadKey, charSequence);
                }
                long jA0x = threadKey.A0x();
                String strA01 = C6EQ.A01(interfaceC164647mX);
                Long lA0c = strA01 != null ? C18O.A0c(strA01) : null;
                String str8 = c5w2.A0A;
                Long lA0g = str8 != null ? AbstractC18180ln.A0g(str8) : null;
                if (str6 != null) {
                    String strA0r2 = AbstractC93744aC.A0r(str6);
                    C0M4 c0m42 = this.A01.A00;
                    String strA02 = ((A2L) c0m42.get()).A02(strA0r2);
                    if (strA02 != null) {
                        strA0Y = AbstractC18140lj.A0Y(strA02, "+", "");
                        strA03 = C24750yX.A03(AbstractC93734aB.A0F(AbstractC10760Rg.A0Z("https://api.whatsapp.com/send?phone=", strA0Y)).buildUpon().appendQueryParameter("app", "messenger").appendQueryParameter(AbstractC76793hO.A00(18), "37").appendQueryParameter("ct", "e2e_thread_pn_xma").appendQueryParameter("id", "310633997").appendQueryParameter("pt", "217218").appendQueryParameter("mt", "8").build());
                    } else {
                        strA0Y = null;
                        strA03 = "https://api.whatsapp.com/send";
                    }
                    C37781kC c37781kC = (C37781kC) C273418w.A0D(this.A03);
                    String strA0Z = AbstractC10760Rg.A0Z("tel://", strA0Y);
                    Context context = this.A00;
                    String string2 = context.getString(2132021211);
                    String string3 = context.getString(2132021211);
                    String strA0Z2 = AbstractC10760Rg.A0Z("tel://", strA0Y);
                    String strA0Z3 = AbstractC10760Rg.A0Z("tel://", strA0Y);
                    String string4 = context.getString(2132021215);
                    String string5 = context.getString(2132025048);
                    String strA012 = ((A2L) c0m42.get()).A01(strA0r2);
                    c37781kC.A03(null, null, null, null, 1, 1, null, null, null, null, lA0c, lA0g, null, null, strA0Z, string2, "XMA_OPEN_NATIVE", string3, strA0Z2, strA0Z3, "XMA_OPEN_NATIVE", string4, strA03, strA03, str7, null, null, string5, strA012 != null ? AbstractC18140lj.A0Y(strA012, " ", "") : null, null, null, null, null, null, null, str, str2, null, null, 0, 3048, C34412GQc.A00(null, false), jA0x);
                    return;
                }
                return;
            }
        }
        C7JN c7jn = c5w2.A01;
        if (c7jn != null) {
            C34412GQc c34412GQc = AbstractC33554FrY.A00;
            Context context2 = this.A00;
            C5XE c5xeA02 = c34412GQc.A02(context2, fbUserSession, c7jn);
            String str9 = c7jn.A0I;
            String str10 = str9;
            if (str9 != null) {
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str9);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (GHH.A00(uriA04) && C18N.A1X(C1CO.A03(), 72343875083118834L)) {
                    string = context2.getString(2132023591);
                    str3 = "XMA_OPEN_NATIVE";
                    str4 = str9;
                } else {
                    str3 = null;
                    string = null;
                    str4 = null;
                }
            }
            String strA032 = c34412GQc.A03(context2, (C105094wT) C273418w.A0D(this.A05), threadKey, interfaceC164647mX);
            Uri uri = c7jn.A01;
            String strValueOf = (uri == null && C18N.A1X(C1CO.A03(), 72339915123527234L)) ? String.valueOf(c7jn.A00) : String.valueOf(uri);
            if (!c34412GQc.A04(this.A0B, str9)) {
                str10 = c7jn.A0B;
            }
            if (A00(c7jn)) {
                C24750yX.A0G(str9, 0);
                str5 = !C18O.A1V(str9, AbstractC30267EFv.A01) ? null : c7jn.A0M;
            }
            String str11 = A00(c7jn) ? null : c7jn.A0K;
            C24750yX.A0G(str9, 0);
            Pattern pattern = AbstractC30267EFv.A00;
            SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", str10, null, null, null, strValueOf, str5, str11, str7, (C18O.A1V(str9, pattern) && C18N.A1X(C1CO.A03(), 72343952392464657L)) ? c7jn.A0H : null, null, null, str3, string, str4, str4, null, 0, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS, false);
            CharSequence charSequence2 = c5w2.A02;
            List listA01 = charSequence2 != null ? ((C81H) C273418w.A0D(this.A04)).A01(threadKey, charSequence2) : null;
            String str12 = c7jn.A0G;
            boolean zEquals = str7.equals(str12);
            long jA0x2 = threadKey.A0x();
            Boolean boolValueOf = Boolean.valueOf(zEquals);
            String strA013 = C6EQ.A01(interfaceC164647mX);
            Long lA0c2 = strA013 != null ? C18O.A0c(strA013) : null;
            String str13 = c5w2.A0A;
            A01(null, c5xeA02, sendTamXMAMessageParams, boolValueOf, lA0c2, str13 != null ? AbstractC18180ln.A0g(str13) : null, null, strA032, str, str2, null, null, str12, null, (!A00(c7jn) || (C18O.A1V(str9, pattern) && C18N.A1X(C1CO.A03(), 72343952392464657L))) ? c7jn.A0F : null, c7jn.A0E, listA01, jA0x2);
        }
    }
}
