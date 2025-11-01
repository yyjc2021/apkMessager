package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.StaleDataException;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TVm {
    public static final InterfaceC60102U7z A0b = new C58810Td4();
    public static final InterfaceC60102U7z A0c = new C58811Td5();
    public static final Comparator A0d = new C50194OGc(11);
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Context A04;
    public TelephonyManager A05;
    public C57218Sj3 A06;
    public C57233SjK A07;
    public LWC A08;
    public C48329MzO A09;
    public TGX A0A;
    public C58809Td2 A0B;
    public Sl4 A0C;
    public Sl5 A0D;
    public UAW A0E;
    public C57235SjM A0F;
    public SA8 A0G;
    public TCK A0H;
    public SA7 A0I;
    public A1n A0J;
    public String A0K;
    public Queue A0L;
    public Set A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public int A0Q;
    public int A0R;
    public int A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public int A0Y;
    public String A0Z;
    public List A0a;

    public static ListenableFuture A00(FbUserSession fbUserSession, GraphQlCallInput graphQlCallInput, C84803wu c84803wu, C0M4 c0m4) {
        c84803wu.A02(graphQlCallInput, "input");
        c0m4.get();
        return C1O9.A02(fbUserSession).A05(new C99824lL(c84803wu), C1081055s.A01);
    }

    public static void A01(Bundle bundle, TVm tVm) {
        bundle.putBoolean("full_upload", tVm.A0O);
        bundle.putLong("last_upload_success_time", tVm.A0D.A00());
        AbstractC56226RyZ.A18(bundle, tVm);
        bundle.putString("ccu_session_id", tVm.A0K);
        bundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, tVm.A0Z);
    }

    public static void A02(C57195SiR c57195SiR, TVm tVm) {
        C58405TDk c58405TDk = new C58405TDk();
        int i = c57195SiR.A01;
        c58405TDk.A00 = Integer.valueOf(i);
        c58405TDk.A08 = NFO.A00(c57195SiR.A05);
        String str = tVm.A0K;
        if (str != null) {
            c58405TDk.A05 = str;
        } else {
            String strA01 = tVm.A0D.A01();
            c58405TDk.A02 = strA01;
            c58405TDk.A01 = strA01;
            c58405TDk.A07 = tVm.A0Z;
            c58405TDk.A04 = tVm.A07.A00();
            TelephonyManager telephonyManager = tVm.A05;
            c58405TDk.A06 = telephonyManager.getSimCountryIso();
            c58405TDk.A03 = telephonyManager.getNetworkCountryIso();
        }
        int i2 = c57195SiR.A00;
        int i3 = c57195SiR.A04;
        int i4 = c57195SiR.A03;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("full_upload", tVm.A0O);
        bundleA0G.putInt("batch_index", i);
        bundleA0G.putInt("batch_size", tVm.A06.A00);
        bundleA0G.putInt("contacts_upload_count", i2 + i3 + i4);
        bundleA0G.putInt("add_count", i2);
        bundleA0G.putInt("remove_count", i4);
        bundleA0G.putInt("update_count", i3);
        bundleA0G.putInt(AbstractC44809L6o.A00(MapboxConstants.ANIMATION_DURATION_SHORT), c57195SiR.A02);
        AbstractC56226RyZ.A18(bundleA0G, tVm);
        bundleA0G.putInt("num_of_retries", !c57195SiR.A07 ? 1 : 0);
        bundleA0G.putString("ccu_session_id", tVm.A0K);
        bundleA0G.putString("family_device_id", tVm.A07.A00());
        Iterator it = tVm.A0A.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).CLo(bundleA0G);
        }
        A1n a1n = tVm.A0J;
        C58805Tcy c58805Tcy = new C58805Tcy(bundleA0G, c57195SiR, tVm);
        C0M4 c0m4 = a1n.A03;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N((Context) c0m4.get());
        NCE nce = a1n.A00;
        EZI ezi = new EZI(7);
        ezi.A09("batch_index", c58405TDk.A00);
        ezi.A0C("contacts", NCE.A00(nce, c58405TDk.A08));
        String str2 = c58405TDk.A05;
        if (str2 != null) {
            ezi.A0A("session_id", str2);
        } else {
            ezi.A0A("minimal_base_hash", c58405TDk.A02);
            ezi.A0A("extended_base_hash", c58405TDk.A01);
            String str3 = c58405TDk.A07;
            if (str3 == null) {
                str3 = null;
            }
            ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, str3);
            ezi.A0A("phone_id", c58405TDk.A04);
            ezi.A0A("sim_country_code", c58405TDk.A06);
            ezi.A0A("network_country_code", c58405TDk.A03);
            ezi.A0A("contact_upload_session_type", null);
            ezi.A07("need_friendable_contacts", null);
            ezi.A07("need_invitable_contacts", null);
        }
        C1E6.A0D(new C56334S1d(1, fbUserSessionA0N, c58805Tcy, c58405TDk, a1n), A00(fbUserSessionA0N, ezi, new C56525SCi(), c0m4));
    }

    public static void A03(C57195SiR c57195SiR, TVm tVm, Boolean bool) {
        tVm.A0M.remove(Integer.valueOf(c57195SiR.A01));
        if (tVm.A0M.size() >= tVm.A06.A01 || tVm.A0L.isEmpty()) {
            if (tVm.A0N && tVm.A0M.isEmpty() && tVm.A0L.isEmpty()) {
                tVm.A06(bool);
                return;
            }
            return;
        }
        C57195SiR c57195SiR2 = (C57195SiR) tVm.A0L.poll();
        Set set = tVm.A0M;
        AnonymousClass066.A00(c57195SiR2);
        set.add(Integer.valueOf(c57195SiR2.A01));
        A02(c57195SiR2, tVm);
    }

    public static void A04(TVm tVm) {
        int i;
        tVm.A0C.A00(AbstractC44809L6o.A00(568));
        C57218Sj3 c57218Sj3 = tVm.A06;
        tVm.A0M = Collections.synchronizedSet(new HashSet(c57218Sj3.A01));
        tVm.A0L = new ConcurrentLinkedQueue();
        tVm.A0N = false;
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int i2 = c57218Sj3.A00;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                try {
                    SA7 sa7 = tVm.A0I;
                    AnonymousClass066.A00(sa7);
                    if (!sa7.hasNext()) {
                        break;
                    }
                    SA7 sa72 = tVm.A0I;
                    AnonymousClass066.A00(sa72);
                    Sf2 sf2 = (Sf2) sa72.next();
                    AnonymousClass066.A00(sf2);
                    if (tVm.A07(sf2, arrayListA0t, arrayListA0t2) && (i3 = i3 + 1) >= i2) {
                        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
                        List listUnmodifiableList2 = Collections.unmodifiableList(arrayListA0t2);
                        int i5 = tVm.A0Q;
                        int i6 = tVm.A0Y;
                        int i7 = tVm.A0S;
                        int i8 = tVm.A00;
                        C57195SiR c57195SiR = new C57195SiR();
                        c57195SiR.A01 = i4;
                        c57195SiR.A05 = listUnmodifiableList;
                        c57195SiR.A06 = listUnmodifiableList2;
                        c57195SiR.A00 = i5;
                        c57195SiR.A04 = i6;
                        c57195SiR.A03 = i7;
                        c57195SiR.A02 = i8;
                        c57195SiR.A07 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (tVm.A0M.size() < c57218Sj3.A01) {
                            tVm.A0M.add(Integer.valueOf(i4));
                            A02(c57195SiR, tVm);
                        } else {
                            tVm.A0L.add(c57195SiR);
                        }
                        i4++;
                        arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t2 = AnonymousClass001.A0t();
                        tVm.A0T += tVm.A0Q;
                        tVm.A0Q = 0;
                        tVm.A0V += tVm.A0S;
                        tVm.A0S = 0;
                        tVm.A0W += tVm.A0Y;
                        tVm.A0Y = 0;
                        i3 = 0;
                    }
                } catch (StaleDataException | IllegalArgumentException | IllegalStateException | NullPointerException unused) {
                }
            }
            if (i3 > 0) {
                List listUnmodifiableList3 = Collections.unmodifiableList(arrayListA0t);
                List listUnmodifiableList4 = Collections.unmodifiableList(arrayListA0t2);
                int i9 = tVm.A0Q;
                int i10 = tVm.A0Y;
                int i11 = tVm.A0S;
                int i12 = tVm.A00;
                i = i4;
                C57195SiR c57195SiR2 = new C57195SiR();
                c57195SiR2.A01 = i4;
                c57195SiR2.A05 = listUnmodifiableList3;
                c57195SiR2.A06 = listUnmodifiableList4;
                c57195SiR2.A00 = i9;
                c57195SiR2.A04 = i10;
                c57195SiR2.A03 = i11;
                c57195SiR2.A02 = i12;
                c57195SiR2.A07 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (tVm.A0M.size() < c57218Sj3.A01) {
                    tVm.A0M.add(Integer.valueOf(i4));
                    A02(c57195SiR2, tVm);
                } else {
                    tVm.A0L.add(c57195SiR2);
                }
                tVm.A0T += tVm.A0Q;
                tVm.A0V += tVm.A0S;
                tVm.A0W += tVm.A0Y;
                i4++;
            } else {
                i = i4;
            }
            tVm.A0U = i4;
            tVm.A0N = true;
            tVm.A0X = tVm.A0T + tVm.A0V + tVm.A0W;
            Sl5 sl5 = tVm.A0D;
            List list = tVm.A0a;
            Collections.sort(list);
            String strA00 = AbstractC48513N8e.A00(TextUtils.join(":", list));
            C24750yX.A0G(strA00, 0);
            String strA002 = InterfaceC12750aj.A00(sl5.A01);
            if (strA002 != null) {
                C06F c06fAQD = sl5.A00.AQD();
                c06fAQD.A0A(AbstractC10760Rg.A0Z(strA002, "last_upload_client_root_hash"), strA00);
                c06fAQD.A0D();
            }
            if (i3 == 0 && i == 0) {
                tVm.A06(false);
            }
        } finally {
            LWC lwc = tVm.A08;
            AnonymousClass066.A00(lwc);
            lwc.close();
            SA8 sa8 = tVm.A0G;
            AnonymousClass066.A00(sa8);
            sa8.close();
        }
    }

    public static void A05(TVm tVm, C58409TDo c58409TDo, List list, int i) {
        tVm.A0C.A00("open_connection");
        A1n a1n = tVm.A0J;
        C58807Td0 c58807Td0 = new C58807Td0(tVm, c58409TDo, list, i);
        a1n.A07.clear();
        C0M4 c0m4 = a1n.A03;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N((Context) c0m4.get());
        NCE nce = a1n.A00;
        EZI ezi = new EZI(9);
        ezi.A0A("minimal_base_hash", c58409TDo.A04);
        ezi.A0A("extended_base_hash", c58409TDo.A03);
        ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, c58409TDo.A08);
        ezi.A0A("phone_id", c58409TDo.A06);
        ezi.A0A("sim_country_code", c58409TDo.A07);
        ezi.A0A("network_country_code", c58409TDo.A05);
        ezi.A0A("contact_upload_session_type", c58409TDo.A02);
        List list2 = c58409TDo.A09;
        if (list2 != null) {
            ezi.A0C("contacts", NCE.A00(nce, list2));
            ezi.A07("need_friendable_contacts", c58409TDo.A00);
            ezi.A07("need_invitable_contacts", c58409TDo.A01);
        }
        C1E6.A0D(new C56334S1d(0, fbUserSessionA0N, c58807Td0, c58409TDo, a1n), A00(fbUserSessionA0N, ezi, new C56527SCk(), c0m4));
    }

    private void A06(Boolean bool) {
        String strA01 = this.A0D.A01();
        C57233SjK c57233SjK = this.A07;
        String strA00 = c57233SjK.A00() != null ? c57233SjK.A00() : null;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("full_upload", this.A0O);
        bundleA0G.putInt("total_batch_count", this.A0U);
        bundleA0G.putInt("contacts_upload_count", this.A0X);
        bundleA0G.putInt("add_count", this.A0T);
        bundleA0G.putInt("remove_count", this.A0V);
        bundleA0G.putInt("update_count", this.A0W);
        bundleA0G.putInt("phonebook_size", this.A0R);
        C57218Sj3 c57218Sj3 = this.A06;
        bundleA0G.putLong("max_contacts_to_upload", c57218Sj3.A02);
        AbstractC56226RyZ.A18(bundleA0G, this);
        bundleA0G.putInt("num_of_retries", c57218Sj3.A03);
        bundleA0G.putString("ccu_session_id", this.A0K);
        bundleA0G.putString("family_device_id", strA00);
        Iterator it = this.A0A.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).CLp(bundleA0G);
        }
        if (c57233SjK.A00() != null) {
            c57233SjK.A00();
        }
        String str = this.A0K;
        Sl4 sl4 = this.A0C;
        sl4.A01(AbstractC44809L6o.A00(382), String.valueOf(this.A0X));
        sl4.A01("batch_count", String.valueOf(this.A0U));
        sl4.A01("failed_batch_count", String.valueOf(this.A02));
        sl4.A00(C18M.A00(1123));
        A1n a1n = this.A0J;
        C58806Tcz c58806Tcz = new C58806Tcz(this, strA00, 0);
        C0M4 c0m4 = a1n.A03;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N((Context) c0m4.get());
        EZI ezi = new EZI(8);
        ezi.A0A("session_id", str);
        ezi.A0A("current_session_hash", strA01);
        ezi.A07("force_close", bool);
        C59394Tnb.A01(A00(fbUserSessionA0N, ezi, new C56526SCj(), c0m4), c58806Tcz, a1n, 2);
    }

    private boolean A07(Sf2 sf2, List list, List list2) throws NoSuchAlgorithmException, NumberFormatException {
        NFO nfo = (NFO) sf2.A00;
        SgB sgB = (SgB) sf2.A01;
        if (nfo == null) {
            nfo = new NFO(AbstractC10760Rg.A0W("", sgB.A00));
            nfo.A00 = C0RG.A01;
            sgB.A01 = C0RG.A0C;
            this.A0S++;
        } else {
            int i = this.A0R + 1;
            this.A0R = i;
            int i2 = this.A06.A02;
            if (sgB == null) {
                if (i <= i2) {
                    Integer num = C0RG.A00;
                    nfo.A00 = num;
                    long j = Long.parseLong(nfo.A04);
                    String strA00 = AbstractC48513N8e.A00(nfo.toString());
                    AnonymousClass066.A00(strA00);
                    sgB = new SgB();
                    sgB.A00 = j;
                    sgB.A02 = strA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sgB.A01 = num;
                    this.A0Q++;
                }
            } else if (i > i2) {
                nfo = new NFO(AbstractC10760Rg.A0W("", sgB.A00));
                nfo.A00 = C0RG.A01;
                sgB.A01 = C0RG.A0C;
                this.A0S++;
            } else {
                String strA002 = AbstractC48513N8e.A00(nfo.toString());
                AnonymousClass066.A00(strA002);
                if (!strA002.equals(sgB.A02)) {
                    nfo.A00 = C0RG.A0C;
                    long j2 = Long.parseLong(nfo.A04);
                    String strA003 = AbstractC48513N8e.A00(nfo.toString());
                    AnonymousClass066.A00(strA003);
                    sgB = new SgB();
                    sgB.A00 = j2;
                    sgB.A02 = strA003;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sgB.A01 = C0RG.A01;
                    this.A0Y++;
                }
            }
            this.A00++;
        }
        if (!C0RG.A01.equals(nfo.A00)) {
            List list3 = this.A0a;
            String strA004 = AbstractC48513N8e.A00(nfo.toString());
            AnonymousClass066.A00(strA004);
            list3.add(strA004);
        }
        if (nfo.A00 == null) {
            return false;
        }
        list.add(nfo);
        list2.add(sgB);
        return true;
    }

    public void A08() {
        Sl4 sl4 = this.A0C;
        sl4.A00("check_remote_setting");
        sl4.A01("upload_source", "CCU_BACKGROUND_PING");
        String strA00 = this.A07.A00();
        this.A0B.A07("get_remote_settng", null, strA00);
        this.A0J.A02(new C58806Tcz(this, strA00, 1), strA00 == null ? "" : strA00);
    }

    public void A09(long j, String str, int i, String str2) {
        Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1O(this.A04.checkCallingOrSelfPermission(AnonymousClass000.A00(0))));
        String strA00 = this.A07.A00();
        A1n a1n = this.A0J;
        C58808Td1 c58808Td1 = new C58808Td1(this, str2, str, i, j);
        C0M4 c0m4 = a1n.A03;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N((Context) c0m4.get());
        EZI ezi = new EZI(10);
        ezi.A0A("status", str2);
        ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, str);
        ezi.A07("os_permission", boolValueOf);
        ezi.A0A("phone_id", strA00);
        C59394Tnb.A01(A00(fbUserSessionA0N, ezi, new C56528SCl(), c0m4), c58808Td1, a1n, 1);
    }

    public void A0A(String str, String str2) {
        Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1O(this.A04.checkCallingOrSelfPermission(AnonymousClass000.A00(0))));
        String strA00 = this.A07.A00();
        A1n a1n = this.A0J;
        C58804Tcx c58804Tcx = new C58804Tcx(this, str, str2);
        C0M4 c0m4 = a1n.A03;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N((Context) c0m4.get());
        EZI ezi = new EZI(10);
        ezi.A0A("status", str2);
        ezi.A0A(Property.SYMBOL_Z_ORDER_SOURCE, str);
        ezi.A07("os_permission", boolValueOf);
        ezi.A0A("phone_id", strA00);
        C59394Tnb.A01(A00(fbUserSessionA0N, ezi, new C56528SCl(), c0m4), c58804Tcx, a1n, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0B(String str, boolean z) throws IllegalArgumentException {
        LWC lwc;
        SA8 sa8;
        Sl4 sl4 = this.A0C;
        sl4.A00("instantiate_iterators");
        sl4.A01("full_upload", String.valueOf(z));
        sl4.A01("upload_source", str);
        this.A0P = true;
        this.A03 = System.currentTimeMillis();
        this.A0O = z;
        this.A0Z = str;
        SA8 sa82 = null;
        this.A0K = null;
        C57233SjK c57233SjK = this.A07;
        String strA00 = c57233SjK.A00() == null ? c57233SjK.A00() : null;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, str);
        bundleA0G.putBoolean("full_upload", z);
        bundleA0G.putString("family_device_id", strA00);
        TGX tgx = this.A0A;
        Iterator it = tgx.A01.iterator();
        while (it.hasNext()) {
            ((UB2) it.next()).CLq(bundleA0G);
        }
        this.A0a = AnonymousClass001.A0t();
        C48329MzO c48329MzO = this.A09;
        this.A08 = c48329MzO.A00();
        TCK tck = this.A0H;
        try {
            Cursor cursorQuery = tck.A01.AVx().query("contacts_upload_snapshot", TCK.A02, null, null, null, null, "local_contact_id");
            try {
                SA8 sa83 = new SA8();
                sa83.A02 = cursorQuery;
                sa83.A01 = cursorQuery.getColumnIndex("local_contact_id");
                sa83.A00 = cursorQuery.getColumnIndex("contact_hash");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                sa82 = sa83;
            } catch (Exception unused) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                Bundle bundle = new Bundle(1);
                bundle.putString("failure_reason", "snapshot_iterator_cursor_null");
                tck.A00.A02(bundle);
                this.A0G = sa82;
                if (this.A0O) {
                }
                lwc = this.A08;
                int i = 0;
                if (lwc != null) {
                }
                this.A0P = false;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("failure_reason", "create_session_get_iterator_fail");
                bundleA0G2.putString("family_device_id", strA00);
                tgx.A02(bundleA0G2);
                sl4.A02(true, "Cant create iterator, os permission may be off");
                return;
            }
        } catch (Exception unused2) {
        }
        this.A0G = sa82;
        if (this.A0O) {
            this.A0F.A00.AFS();
        }
        lwc = this.A08;
        int i2 = 0;
        if (lwc != null || (sa8 = this.A0G) == null) {
            this.A0P = false;
            Bundle bundleA0G22 = C18N.A0G();
            bundleA0G22.putString("failure_reason", "create_session_get_iterator_fail");
            bundleA0G22.putString("family_device_id", strA00);
            tgx.A02(bundleA0G22);
            sl4.A02(true, "Cant create iterator, os permission may be off");
            return;
        }
        this.A0Q = 0;
        this.A0S = 0;
        this.A0Y = 0;
        this.A0T = 0;
        this.A0V = 0;
        this.A0W = 0;
        this.A0U = 0;
        this.A0X = 0;
        this.A02 = 0;
        this.A0R = 0;
        this.A00 = 0;
        C57218Sj3 c57218Sj3 = this.A06;
        this.A01 = c57218Sj3.A03;
        InterfaceC60102U7z interfaceC60102U7z = A0b;
        InterfaceC60102U7z interfaceC60102U7z2 = A0c;
        Comparator comparator = A0d;
        SA7 sa7 = new SA7();
        sa7.A06 = comparator;
        SkR skR = new SkR();
        skR.A01 = lwc;
        int i3 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sa7.A02 = skR;
        SkR skR2 = new SkR();
        skR2.A01 = sa8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sa7.A03 = skR2;
        sa7.A00 = interfaceC60102U7z;
        sa7.A01 = interfaceC60102U7z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = sa7;
        String strA01 = this.A0D.A01();
        C58409TDo c58409TDo = new C58409TDo();
        c58409TDo.A04 = strA01;
        c58409TDo.A03 = strA01;
        c58409TDo.A08 = this.A0Z;
        c58409TDo.A06 = c57233SjK.A00();
        TelephonyManager telephonyManager = this.A05;
        c58409TDo.A07 = telephonyManager.getSimCountryIso();
        c58409TDo.A05 = telephonyManager.getNetworkCountryIso();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        sl4.A00("read_address_book");
        if (this.A0O) {
            try {
                int i4 = c57218Sj3.A00;
                while (true) {
                    if (!this.A0I.hasNext()) {
                        break;
                    }
                    int i5 = i3 + 1;
                    if (i3 >= i4) {
                        i3 = i5;
                        break;
                    }
                    Sf2 sf2 = (Sf2) this.A0I.next();
                    AnonymousClass066.A00(sf2);
                    A07(sf2, arrayListA0t, arrayListA0t2);
                    i3 = i5;
                }
                c58409TDo.A09 = NFO.A00(Collections.unmodifiableList(arrayListA0t));
                c58409TDo.A02 = "FULL";
                c58409TDo.A00 = true;
                c58409TDo.A01 = true;
                this.A0T = this.A0Q;
                this.A0Q = 0;
            } catch (Exception e) {
                this.A08.close();
                this.A0G.close();
                this.A0P = false;
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putString("failure_reason", "create_session_process_data_fail");
                bundleA0G3.putString("family_device_id", strA00);
                tgx.A02(bundleA0G3);
                sl4.A01("failure_reason", e.getMessage());
                sl4.A02(false, "contact_list_building_failed");
                return;
            }
        } else {
            c58409TDo.A02 = "DELTA";
        }
        LWC lwc2 = this.A08;
        if (lwc2 == null || lwc2.A00.isClosed()) {
            LWC lwcA00 = c48329MzO.A00();
            this.A08 = lwcA00;
            AnonymousClass066.A00(lwcA00);
            Cursor cursor = lwcA00.A00;
            int position = cursor.getPosition();
            cursor.moveToPosition(-1);
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("deleted");
            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(C18M.A00(383));
            long j = -1;
            while (cursor.moveToNext()) {
                if (cursor.getInt(columnIndexOrThrow) == 0) {
                    long j2 = cursor.getLong(columnIndexOrThrow2);
                    if (j2 != j) {
                        i2++;
                        j = j2;
                    }
                }
            }
            cursor.moveToPosition(position);
        }
        sl4.A01("contacts_count", String.valueOf(i2));
        Bundle bundleA0G4 = C18N.A0G();
        bundleA0G4.putBoolean("full_upload", this.A0O);
        bundleA0G4.putString(Property.SYMBOL_Z_ORDER_SOURCE, this.A0Z);
        bundleA0G4.putInt("batch_size", c57218Sj3.A00);
        bundleA0G4.putInt("num_of_retries", this.A01);
        bundleA0G4.putInt("contacts_upload_count", this.A0T);
        AbstractC56226RyZ.A18(bundleA0G4, this);
        bundleA0G4.putInt("phonebook_size", i2);
        bundleA0G4.putString("family_device_id", strA00);
        Iterator it2 = tgx.A01.iterator();
        while (it2.hasNext()) {
            ((UB2) it2.next()).CW9(bundleA0G4);
        }
        A05(this, c58409TDo, Collections.unmodifiableList(arrayListA0t2), i3);
    }
}
