package p000X;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.contacts.data.FbContactsContentProvider;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18820ms extends AbstractC34183GBg {
    public final /* synthetic */ FbContactsContentProvider.Impl A00;

    @Override // p000X.AbstractC34183GBg
    public Cursor A04(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        FbContactsContentProvider.Impl impl = this.A00;
        String strA01 = A01(((C26m) impl.A07.get()).A04.A00(uri));
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        String strA07 = FbContactsContentProvider.Impl.A07(impl, str2);
        String strA08 = FbContactsContentProvider.Impl.A08(str, strA07);
        sQLiteQueryBuilder.setTables(impl.A0h(AbstractC10760Rg.A0k("(", strA01, ")"), strA08, strA07, strArr));
        sQLiteQueryBuilder.setProjectionMap(impl.A01());
        C02M.A05("FbContactsContentProvider.doSearchQuery", -278051456);
        try {
            Cursor cursorQuery = sQLiteQueryBuilder.query(((C103974tc) impl.A06.get()).get(), strArr, strA08, strArr2, null, null, str2, null);
            C02M.A02(-215282658);
            return cursorQuery;
        } catch (Throwable th) {
            C02M.A02(-1258645591);
            throw th;
        }
    }

    public static final Iterable A00(Iterable iterable) {
        return AbstractC53412Zr.A01(new Function() { // from class: X.0ly
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                String string;
                if (obj == null || (string = obj.toString()) == null) {
                    string = StrictModeDI.empty;
                }
                return DatabaseUtils.sqlEscapeString(string);
            }
        }, iterable);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String A01(C69783Hh c69783Hh) {
        String string;
        StringBuilder sbA0k;
        String str = c69783Hh.A01;
        if (AbstractC29281Ij.A09(str)) {
            return "contacts";
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableSet immutableSet = c69783Hh.A00;
        if (immutableSet.contains("NAME")) {
            FbContactsContentProvider.Impl impl = this.A00;
            ImmutableList immutableListA01 = ((A1e) impl.A05.get()).A01(str);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (immutableListA01.size() > 1) {
                Iterator<E> it = immutableListA01.iterator();
                while (it.hasNext()) {
                    String strA00 = ((C176578Mj) impl.A08.get()).A00(AnonymousClass001.A0h(it));
                    if (!AbstractC29281Ij.A0A(strA00)) {
                        arrayListA0t2.add(strA00);
                    }
                }
            }
            if (arrayListA0t2.size() <= 1 || arrayListA0t2.size() > 4) {
                String strA002 = ((C176578Mj) impl.A08.get()).A00(str);
                if (!AbstractC29281Ij.A0A(strA002)) {
                    sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1F("SELECT contact_internal_id FROM contacts_indexed_data WHERE type = 'name' AND indexed_data GLOB '", strA002, "*' ", sbA0k);
                }
            } else {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SELECT t0.contact_internal_id FROM ");
                for (int i = 0; i < arrayListA0t2.size(); i++) {
                    if (i > 0) {
                        sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    }
                    sbA0k.append(StringFormatUtil.formatStrLocaleSafe("contacts_indexed_data t%d", AnonymousClass001.A1Z(i)));
                }
                sbA0k.append(" WHERE ");
                for (int i2 = 0; i2 < arrayListA0t2.size(); i2++) {
                    if (i2 > 0) {
                        sbA0k.append(" AND ");
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    sbA0k.append(StringFormatUtil.formatStrLocaleSafe("(t%d.type = 'name' AND ", numValueOf));
                    sbA0k.append(StringFormatUtil.formatStrLocaleSafe("t%d.indexed_data GLOB '%s*')", numValueOf, arrayListA0t2.get(i2)));
                }
                for (int i3 = 1; i3 < arrayListA0t2.size(); i3++) {
                    sbA0k.append(" AND (t0.contact_internal_id = ");
                    sbA0k.append(StringFormatUtil.formatStrLocaleSafe("t%d.contact_internal_id)", AnonymousClass001.A1Z(i3)));
                }
            }
            arrayListA0t.add(sbA0k.toString());
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        C4GG it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            Object obj = this.A00.A02().get(it2.next());
            if (obj != null) {
                arrayListA0t3.add(obj);
            }
        }
        if (!arrayListA0t3.isEmpty()) {
            String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
            if (!strNormalize.isEmpty()) {
                char cCharAt = strNormalize.charAt(0);
                if (Character.isDigit(cCharAt) || cCharAt == '+') {
                    StringBuilder sbA0l = AnonymousClass001.A0l(16);
                    for (int i4 = 0; i4 < strNormalize.length(); i4++) {
                        char cCharAt2 = strNormalize.charAt(i4);
                        if (Character.isDigit(cCharAt2) || cCharAt2 == '+') {
                            sbA0l.append(cCharAt2);
                        }
                    }
                    string = sbA0l.toString();
                } else {
                    string = "";
                }
                if (string.length() > 0) {
                    arrayListA0t.add(AbstractC10760Rg.A12("SELECT contact_internal_id FROM contacts_indexed_data WHERE type IN ", A02(arrayListA0t3), " AND indexed_data GLOB '", string, "*' "));
                }
            }
        }
        return AbstractC10760Rg.A12("SELECT * FROM ", "contacts", " WHERE internal_id IN ( ", Joiner.m406on(" UNION ALL ").join(arrayListA0t), ")");
    }

    public static final String A02(Iterable iterable) {
        return AbstractC10760Rg.A0O(Joiner.m405on(',').join(A00(iterable)), '(', ')');
    }

    public C18820ms(FbContactsContentProvider.Impl impl) {
        this.A00 = impl;
    }
}
