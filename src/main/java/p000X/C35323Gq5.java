package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.Gq5 */
/* loaded from: classes7.dex */
public final class C35323Gq5 implements InterfaceC36393HQs {
    public static final EJV A07 = new EJV(5);
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C32960Fg4 A06;

    public C35323Gq5(FbUserSession fbUserSession, C32960Fg4 c32960Fg4) {
        C24750yX.A0G(fbUserSession, 2);
        this.A06 = c32960Fg4;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(16740);
        this.A02 = C273518x.A00(16745);
        this.A03 = C273318u.A00(49319);
        this.A05 = C273518x.A00(16744);
        this.A04 = C273518x.A00(99218);
    }

    private final void A00(String str, Object... objArr) {
        ((C100454mZ) AbstractC29061Hl.A06(this.A00, 98459)).A00("orca:SearchContactsDataSource", str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // p000X.InterfaceC36393HQs
    public void A5S(HNX hnx) {
    }

    @Override // p000X.InterfaceC36393HQs
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.InterfaceC36393HQs
    public void CoM(HNX hnx) {
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0056  */
    @Override // p000X.InterfaceC36393HQs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ EMV D02(G65 g65, Object obj) {
        int i;
        String str = (String) obj;
        C02M.A05("SearchContactsDataSource.Filtering", -1419423042);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C0M4 c0m4 = this.A04.A00;
        c0m4.get();
        int iA00 = ECG.A00();
        try {
            try {
                GDB gdb = (GDB) c0m4.get();
                FbUserSession fbUserSession = this.A00;
                gdb.A02("orca:SearchContactsDataSource", "searchUsers", iA00);
                if (str != null) {
                    int iA01 = ECH.A01(str);
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= iA01) {
                        int i3 = iA01;
                        if (!z) {
                            i3 = i2;
                        }
                        boolean zA1Z = ECH.A1Z(ECI.A05(str, i3));
                        if (z) {
                            if (!zA1Z) {
                                break;
                            }
                            iA01--;
                        } else if (zA1Z) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    String strA0o = AbstractC93754aD.A0o(iA01, i2, str);
                    if (strA0o == null) {
                        strA0o = "";
                    }
                    if (strA0o.length() != 0 || this.A06.A00) {
                        C473126d c473126dA00 = ((C472926b) C273418w.A0D(this.A01)).A00("SearchContactsDataSource for facebook users");
                        c473126dA00.A03 = strA0o;
                        c473126dA00.A05 = C26W.A05;
                        c473126dA00.A07 = true;
                        c473126dA00.A09 = true;
                        c473126dA00.A0C = true;
                        c473126dA00.A01 = EnumC473326g.A04;
                        c473126dA00.A0I = true;
                        c473126dA00.A00 = 30;
                        C24750yX.A0B(((C26m) C273418w.A0D(this.A02)).A06);
                        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A05);
                        ImmutableList immutableList = C26W.A03;
                        c473126dA00.A05 = immutableList;
                        C1C7.A04(fbUserSession, 99422);
                        A00("QueryString Not Optimized: \"%s\"", "");
                        c0m4A0I.get();
                        c473126dA00.A05 = immutableList;
                        C1C7.A04(fbUserSession, 99421);
                        String string = Arrays.toString((Object[]) null);
                        C24750yX.A0C(string);
                        A00("Query Params Not Optimized: \"%s\"", string);
                        c0m4A0I.get();
                        c473126dA00.A05 = immutableList;
                        C1C7.A04(fbUserSession, 99422);
                        A00("Query String Optimized: \"%s\"", "");
                        c0m4A0I.get();
                        c473126dA00.A05 = immutableList;
                        C1C7.A04(fbUserSession, 99421);
                        String string2 = Arrays.toString((Object[]) null);
                        C24750yX.A0C(string2);
                        A00("Query Params Optimized: \"%s\"", string2);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C56432fa c56432faA02 = ((C473726k) c0m4A0I.get()).A02(fbUserSession, c473126dA00);
                        while (c56432faA02.hasNext()) {
                            try {
                                arrayListA0t.add(c56432faA02.next());
                            } finally {
                            }
                        }
                        A00("getContacts(\"%s\") found %d results", strA0o, ECH.A0s(arrayListA0t));
                        immutableListM410of = AnonymousClass649.A00(fbUserSession, A07, (AnonymousClass649) C273418w.A0D(this.A03), EnumC36231hP.A08, new C36131HFv(arrayListA0t), arrayListA0t).A00;
                    }
                    ((GDB) c0m4.get()).A01(iA00);
                    i = -838431260;
                }
            } catch (RuntimeException e) {
                ((GDB) c0m4.get()).A00(iA00);
                C18960nH.A0J("orca:SearchContactsDataSource", "Exception while filtering", e);
                immutableListM410of = ImmutableList.m410of();
                i = -688587972;
            }
            C02M.A00(i);
            C24750yX.A0F(immutableListM410of);
            return ECG.A0Z(immutableListM410of);
        } catch (Throwable th) {
            C02M.A00(822925565);
            throw th;
        }
    }

    @Override // p000X.InterfaceC36393HQs
    public String getFriendlyName() {
        return "SearchContactsDataSource";
    }
}
