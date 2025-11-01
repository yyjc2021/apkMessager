package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.SearchView;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.UnsupportedEncodingException;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.SRc */
/* loaded from: classes11.dex */
public final class C56673SRc extends TVA implements InterfaceC60134U9y {
    public static DecimalFormat A03;
    public Uri A00;
    public TRs A01;
    public String A02;

    public static AbstractC58556TRv A00(C58539TMk c58539TMk, Object obj) {
        return (AbstractC58556TRv) c58539TMk.A08.get(obj);
    }

    public static String A01(String str, int i) {
        if (i <= 0) {
            AbstractC57720Stu.A00("index out of range for prefix", str);
            return "";
        }
        StringBuilder sbA0l = AnonymousClass001.A0l(C18O.A04(str) + 11);
        sbA0l.append(str);
        return AbstractC93734aB.A1A(sbA0l, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:262:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0018 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HashMap A02(C58539TMk c58539TMk) {
        String strValueOf;
        HashMap mapA0w = AnonymousClass001.A0w();
        SRL srl = (SRL) A00(c58539TMk, SRL.class);
        if (srl != null) {
            Iterator itA12 = AnonymousClass001.A12(Collections.unmodifiableMap(srl.A00));
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object value = entryA13.getValue();
                if (value != null) {
                    if (value instanceof String) {
                        strValueOf = (String) value;
                        if (!TextUtils.isEmpty(strValueOf)) {
                            if (strValueOf != null) {
                                mapA0w.put(entryA13.getKey(), strValueOf);
                            }
                        }
                    } else if (value instanceof Double) {
                        double dA01 = AbstractC50863Ofy.A01(value);
                        if (dA01 != 0.0d) {
                            DecimalFormat decimalFormat = A03;
                            if (decimalFormat == null) {
                                decimalFormat = new DecimalFormat("0.######");
                                A03 = decimalFormat;
                            }
                            strValueOf = decimalFormat.format(dA01);
                            if (strValueOf != null) {
                            }
                        }
                    } else if (!(value instanceof Boolean)) {
                        strValueOf = String.valueOf(value);
                        if (strValueOf != null) {
                        }
                    } else if (value != Boolean.FALSE) {
                        strValueOf = ConstantsKt.CAMERA_ID_BACK;
                        mapA0w.put(entryA13.getKey(), strValueOf);
                    }
                }
            }
        }
        SRT srt = (SRT) A00(c58539TMk, SRT.class);
        if (srt != null) {
            A04(mapA0w, "t", srt.A01);
            A04(mapA0w, "cid", srt.A02);
            A04(mapA0w, "uid", srt.A03);
            A04(mapA0w, "sc", srt.A05);
            A03("sf", mapA0w, srt.A00);
            if (srt.A07) {
                mapA0w.put("ni", ConstantsKt.CAMERA_ID_BACK);
            }
            A04(mapA0w, "adid", srt.A04);
            if (srt.A06) {
                mapA0w.put("ate", ConstantsKt.CAMERA_ID_BACK);
            }
        }
        SRS srs = (SRS) A00(c58539TMk, SRS.class);
        if (srs != null) {
            A04(mapA0w, "cd", srs.A02);
            A03("a", mapA0w, srs.A00);
            A04(mapA0w, "dr", srs.A04);
        }
        SRQ srq = (SRQ) A00(c58539TMk, SRQ.class);
        if (srq != null) {
            A04(mapA0w, "ec", srq.A01);
            A04(mapA0w, "ea", srq.A03);
            A04(mapA0w, "el", srq.A02);
            A03("ev", mapA0w, srq.A00);
        }
        SRU sru = (SRU) A00(c58539TMk, SRU.class);
        if (sru != null) {
            A04(mapA0w, "cn", sru.A00);
            A04(mapA0w, "cs", sru.A02);
            A04(mapA0w, "cm", sru.A03);
            A04(mapA0w, "ck", sru.A04);
            A04(mapA0w, "cc", sru.A05);
            A04(mapA0w, "ci", sru.A01);
            A04(mapA0w, "anid", sru.A06);
            A04(mapA0w, "gclid", sru.A07);
            A04(mapA0w, "dclid", sru.A08);
            A04(mapA0w, "aclid", sru.A09);
        }
        SRM srm = (SRM) A00(c58539TMk, SRM.class);
        if (srm != null) {
            A04(mapA0w, "exd", srm.A00);
            if (srm.A01) {
                mapA0w.put("exf", ConstantsKt.CAMERA_ID_BACK);
            }
        }
        SRN srn = (SRN) A00(c58539TMk, SRN.class);
        if (srn != null) {
            A04(mapA0w, "sn", srn.A00);
            A04(mapA0w, "sa", srn.A01);
            A04(mapA0w, "st", srn.A02);
        }
        SRP srp = (SRP) A00(c58539TMk, SRP.class);
        if (srp != null) {
            A04(mapA0w, "utv", srp.A02);
            A03("utt", mapA0w, srp.A00);
            A04(mapA0w, "utc", srp.A01);
            A04(mapA0w, "utl", srp.A03);
        }
        SRJ srj = (SRJ) A00(c58539TMk, SRJ.class);
        if (srj != null) {
            Iterator itA122 = AnonymousClass001.A12(Collections.unmodifiableMap(srj.A00));
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                String strA01 = A01("cd", AnonymousClass001.A01(entryA132.getKey()));
                if (!TextUtils.isEmpty(strA01)) {
                    mapA0w.put(strA01, entryA132.getValue());
                }
            }
        }
        SRK srk = (SRK) A00(c58539TMk, SRK.class);
        if (srk != null) {
            Iterator itA123 = AnonymousClass001.A12(Collections.unmodifiableMap(srk.A00));
            while (itA123.hasNext()) {
                Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                String strA012 = A01("cm", AnonymousClass001.A01(entryA133.getKey()));
                if (!TextUtils.isEmpty(strA012)) {
                    double dA012 = AbstractC50863Ofy.A01(entryA133.getValue());
                    DecimalFormat decimalFormat2 = A03;
                    if (decimalFormat2 == null) {
                        decimalFormat2 = new DecimalFormat("0.######");
                        A03 = decimalFormat2;
                    }
                    mapA0w.put(strA012, decimalFormat2.format(dA012));
                }
            }
        }
        SRO sro = (SRO) A00(c58539TMk, SRO.class);
        if (sro != null) {
            Iterator it = Collections.unmodifiableList(sro.A00).iterator();
            if (it.hasNext()) {
                it.next();
                A01("promo", 1);
                throw AnonymousClass001.A0R("zzn");
            }
            Iterator it2 = Collections.unmodifiableList(sro.A01).iterator();
            if (it2.hasNext()) {
                it2.next();
                A01("pr", 1);
                throw AnonymousClass001.A0R("zzn");
            }
            Iterator itA124 = AnonymousClass001.A12(sro.A02);
            int i = 1;
            while (itA124.hasNext()) {
                Map.Entry entryA134 = AnonymousClass001.A13(itA124);
                List list = (List) entryA134.getValue();
                String strA013 = A01("il", i);
                Iterator it3 = list.iterator();
                if (it3.hasNext()) {
                    it3.next();
                    String.valueOf(strA013);
                    String.valueOf(A01("pi", 1));
                    throw AnonymousClass001.A0R("zzn");
                }
                if (!TextUtils.isEmpty((CharSequence) entryA134.getKey())) {
                    mapA0w.put(String.valueOf(strA013).concat(SearchView.IME_OPTION_NO_MICROPHONE), entryA134.getKey());
                }
                i++;
            }
        }
        SRR srr = (SRR) A00(c58539TMk, SRR.class);
        if (srr != null) {
            A04(mapA0w, "ul", srr.A05);
            A03("sd", mapA0w, srr.A00);
            int i2 = srr.A01;
            int i3 = srr.A02;
            if (i2 > 0 && i3 > 0) {
                StringBuilder sbA0l = AnonymousClass001.A0l(23);
                sbA0l.append(i2);
                sbA0l.append("x");
                mapA0w.put("sr", AbstractC93734aB.A1A(sbA0l, i3));
            }
            int i4 = srr.A03;
            int i5 = srr.A04;
            if (i4 > 0 && i5 > 0) {
                StringBuilder sbA0l2 = AnonymousClass001.A0l(23);
                sbA0l2.append(i4);
                sbA0l2.append("x");
                mapA0w.put("vp", AbstractC93734aB.A1A(sbA0l2, i5));
            }
        }
        SRV srv = (SRV) A00(c58539TMk, SRV.class);
        if (srv == null) {
            return mapA0w;
        }
        A04(mapA0w, "an", srv.A00);
        A04(mapA0w, "aid", srv.A02);
        A04(mapA0w, "aiid", srv.A03);
        A04(mapA0w, "av", srv.A01);
        return mapA0w;
    }

    public static void A03(String str, Map map, double d) {
        if (d != 0.0d) {
            DecimalFormat decimalFormat = A03;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.######");
                A03 = decimalFormat;
            }
            map.put(str, decimalFormat.format(d));
        }
    }

    public static void A04(Map map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    @Override // p000X.InterfaceC60134U9y
    public final Uri DNg() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60134U9y
    public final void DNn(C58539TMk c58539TMk) throws UnsupportedEncodingException {
        long jA01;
        int i;
        C56681SRk c56681SRkA0B;
        HashMap mapA02;
        String str;
        C1ZW.A02(c58539TMk);
        C1ZW.A08(c58539TMk.A09, "Can't deliver not submitted measurement");
        C1ZW.A05("deliver should be called on worker thread");
        C58539TMk c58539TMk2 = new C58539TMk(c58539TMk);
        SRT srt = (SRT) c58539TMk2.A01(SRT.class);
        if (TextUtils.isEmpty(srt.A01)) {
            c56681SRkA0B = TVA.A0B(this);
            mapA02 = A02(c58539TMk2);
            str = "Ignoring measurement without type";
        } else {
            if (!TextUtils.isEmpty(srt.A02)) {
                TRs tRs = this.A01;
                SRI sri = tRs.A02;
                C1ZW.A02(sri);
                C1ZW.A08(AnonymousClass001.A1N(sri.A01 ? 1 : 0), "Analytics instance not initialized");
                double d = srt.A00;
                String str2 = srt.A02;
                if (d > 0.0d && d < 100.0d) {
                    if (TextUtils.isEmpty(str2)) {
                        i = 1;
                    } else {
                        i = 0;
                        for (int length = str2.length() - 1; length >= 0; length--) {
                            char cCharAt = str2.charAt(length);
                            i = ((i << 6) & 268435455) + cCharAt + (cCharAt << 14);
                            int i2 = 266338304 & i;
                            if (i2 != 0) {
                                i ^= i2 >> 21;
                            }
                        }
                    }
                    if (i % HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS >= d * 100.0d) {
                        A0I("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(d));
                        return;
                    }
                }
                HashMap mapA022 = A02(c58539TMk2);
                mapA022.put("v", ConstantsKt.CAMERA_ID_BACK);
                mapA022.put("_v", T97.A01);
                String str3 = this.A02;
                mapA022.put("tid", str3);
                SRI sri2 = tRs.A02;
                C1ZW.A02(sri2);
                C1ZW.A08(AnonymousClass001.A1N(sri2.A01 ? 1 : 0), "Analytics instance not initialized");
                if (sri2.A02) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    Iterator itA10 = AnonymousClass001.A10(mapA022);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        if (sbA0k.length() != 0) {
                            AnonymousClass001.A1G(sbA0k);
                        }
                        sbA0k.append(AnonymousClass001.A0j(entryA13));
                        sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                        sbA0k.append(AnonymousClass001.A0i(entryA13));
                    }
                    TVA.A0E(this, sbA0k.toString(), null, null, "Dry run is enabled. GoogleAnalytics would have sent", 4);
                    return;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                TNw.A02(mapA0w, "uid", srt.A03);
                SRV srv = (SRV) A00(c58539TMk, SRV.class);
                if (srv != null) {
                    TNw.A02(mapA0w, "an", srv.A00);
                    TNw.A02(mapA0w, "aid", srv.A02);
                    TNw.A02(mapA0w, "av", srv.A01);
                    TNw.A02(mapA0w, "aiid", srv.A03);
                }
                String str4 = srt.A02;
                boolean z = !TextUtils.isEmpty(srt.A04);
                C57173Shv c57173Shv = new C57173Shv();
                C1ZW.A04(str4);
                C1ZW.A04(str3);
                c57173Shv.A01 = str4;
                c57173Shv.A02 = str3;
                c57173Shv.A04 = z;
                c57173Shv.A00 = 0L;
                c57173Shv.A03 = AbstractC50863Ofy.A12(mapA0w);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C56675SRe c56675SRe = super.A00.A06;
                TRs.A01(c56675SRe);
                c56675SRe.A0N();
                C58400TDc.A00();
                C56685SRo c56685SRo = c56675SRe.A00;
                c56685SRo.A0N();
                C58400TDc.A00();
                try {
                    try {
                        C56686SRp c56686SRp = c56685SRo.A02;
                        c56686SRp.A0N();
                        AbstractC058503g.A01(c56686SRp.A0O(), -1896096357);
                        String str5 = c57173Shv.A01;
                        C1ZW.A04(str5);
                        c56686SRp.A0N();
                        C58400TDc.A00();
                        SQLiteDatabase sQLiteDatabaseA0O = c56686SRp.A0O();
                        String strValueOf = String.valueOf(0L);
                        int iDelete = sQLiteDatabaseA0O.delete("properties", "app_uid=? AND cid<>?", new String[]{strValueOf, str5});
                        if (iDelete > 0) {
                            c56686SRp.A0H("Deleted property records", Integer.valueOf(iDelete));
                        }
                        String str6 = c57173Shv.A02;
                        C1ZW.A04(str5);
                        C1ZW.A04(str6);
                        c56686SRp.A0N();
                        C58400TDc.A00();
                        jA01 = C56686SRp.A01(c56686SRp, "SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{strValueOf, str5, str6});
                        c57173Shv.A00 = 1 + jA01;
                        c56686SRp.A0N();
                        C58400TDc.A00();
                        SQLiteDatabase sQLiteDatabaseA0O2 = c56686SRp.A0O();
                        Map map = c57173Shv.A03;
                        C1ZW.A02(map);
                        Uri.Builder builder = new Uri.Builder();
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                            builder.appendQueryParameter(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
                        }
                        String encodedQuery = builder.build().getEncodedQuery();
                        if (encodedQuery == null) {
                            encodedQuery = "";
                        }
                        ContentValues contentValues = new ContentValues();
                        AbstractC93744aC.A15(contentValues, "app_uid", 0L);
                        contentValues.put("cid", str5);
                        contentValues.put("tid", str6);
                        C18N.A1B(contentValues, "adid", c57173Shv.A04 ? 1 : 0);
                        AbstractC93744aC.A15(contentValues, "hits_count", c57173Shv.A00);
                        contentValues.put("params", encodedQuery);
                        try {
                            AbstractC058503g.A00(-1992842745);
                            long jInsertWithOnConflict = sQLiteDatabaseA0O2.insertWithOnConflict("properties", null, contentValues, 5);
                            AbstractC058503g.A00(-1447504665);
                            if (jInsertWithOnConflict == -1) {
                                TVA.A0F(c56686SRp, "Failed to insert/update a property (got -1)", 6);
                            }
                        } catch (SQLiteException e) {
                            c56686SRp.A0K("Error storing a property", e);
                        }
                        c56686SRp.A0N();
                        c56686SRp.A0O().setTransactionSuccessful();
                        try {
                            c56686SRp.A0Q();
                        } catch (SQLiteException e2) {
                            c56685SRo.A0K("Failed to end transaction", e2);
                        }
                        if (jA01 == 0) {
                            C58400TDc.A00();
                            c56685SRo.A0I("Sending first hit to property", c57173Shv.A02);
                            C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
                            TRs.A01(c56678SRh);
                            U75 u75 = ((TVA) c56678SRh).A00.A04;
                            long jA0O = c56678SRh.A0O();
                            C58422TEq c58422TEq = new C58422TEq();
                            C1ZW.A02(u75);
                            c58422TEq.A01 = u75;
                            c58422TEq.A00 = jA0O;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (!c58422TEq.A00(AnonymousClass001.A07(AbstractC58317T9i.A04.A00))) {
                                C56678SRh c56678SRh2 = ((TVA) c56685SRo).A00.A0D;
                                TRs.A01(c56678SRh2);
                                C58400TDc.A00();
                                c56678SRh2.A0N();
                                String string = c56678SRh2.A01.getString("installation_campaign", null);
                                if (TextUtils.isEmpty(string)) {
                                    string = null;
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    SRU sruA00 = TNw.A00(TVA.A0B(c56685SRo), string);
                                    c56685SRo.A0I("Found relevant installation campaign", sruA00);
                                    C56685SRo.A03(c57173Shv, c56685SRo, sruA00);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            c56685SRo.A02.A0Q();
                            throw th;
                        } catch (SQLiteException e3) {
                            c56685SRo.A0K("Failed to end transaction", e3);
                            throw th;
                        }
                    }
                } catch (SQLiteException e4) {
                    c56685SRo.A0K("Failed to update Analytics property", e4);
                    try {
                        c56685SRo.A02.A0Q();
                    } catch (SQLiteException e5) {
                        c56685SRo.A0K("Failed to end transaction", e5);
                    }
                    jA01 = -1;
                }
                mapA022.put("_s", String.valueOf(jA01));
                TMI tmi = new TMI(TVA.A0B(this), null, mapA022, 0, c58539TMk.A00, 0L, true);
                C56675SRe c56675SRe2 = super.A00.A06;
                TRs.A01(c56675SRe2);
                c56675SRe2.A0N();
                c56675SRe2.A0I("Hit delivery requested", tmi);
                TVA.A0A(c56675SRe2).A02.submit(new TvL(c56675SRe2, tmi));
                return;
            }
            c56681SRkA0B = TVA.A0B(this);
            mapA02 = A02(c58539TMk2);
            str = "Ignoring measurement without client id";
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        Iterator itA102 = AnonymousClass001.A10(mapA02);
        while (itA102.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA102);
            if (sbA0k2.length() > 0) {
                sbA0k2.append(',');
            }
            sbA0k2.append(AnonymousClass001.A0j(entryA133));
            sbA0k2.append('=');
            sbA0k2.append(AnonymousClass001.A0i(entryA133));
        }
        String string2 = sbA0k2.toString();
        String strValueOf2 = String.valueOf(str);
        c56681SRkA0B.A0J(AbstractC44812L6r.A10(strValueOf2.length(), "Discarding hit. ", strValueOf2), string2);
    }
}
