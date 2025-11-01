package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import com.facebook.common.callercontext.CallerContext;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jkk */
/* loaded from: classes8.dex */
public final class C41629Jkk {
    public Uri A00;
    public CallerContext A01;
    public C1Ae A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public String[] A06;
    public String[] A07;

    public static final void A00(JU5 ju5, C41629Jkk c41629Jkk, C40207J4v c40207J4v, Function0 function0) {
        String lastPathSegment;
        boolean zA08 = ((L77) C273418w.A0D(((C40220J5j) C273418w.A0D(c41629Jkk.A03)).A05)).A08(AnonymousClass000.A00(18));
        J44 j44 = (J44) C273418w.A0D(c41629Jkk.A05);
        if (!zA08) {
            Intent intent = new Intent(AbstractC22351AkC.A00(444));
            intent.setType(AbstractC22351AkC.A00(199));
            Intent intentPutExtra = intent.putExtra(AnonymousClass000.A00(116), ju5.A01).putExtra("endTime", ju5.A00).putExtra("allDay", false).putExtra("title", ju5.A05);
            String str = ju5.A06;
            String str2 = str;
            if (str == null) {
                str2 = "";
            }
            String strA14 = AbstractC165627oS.A14((Context) C273418w.A0D(j44.A01), str2, 2132022438);
            String str3 = ju5.A03;
            if (str3 != null) {
                strA14 = AbstractC10760Rg.A0k(strA14, j44.A02, str3);
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra("description", strA14);
            TimeZone timeZone = ju5.A07;
            intentPutExtra2.putExtra("eventTimezone", timeZone != null ? timeZone.getID() : null);
            String str4 = ju5.A04;
            if (str4 != null) {
                intent.putExtra("eventLocation", str4);
            }
            if (str != null) {
                intent.putExtra("customAppUri", str);
            }
            intent.putExtra("calendar_id", c40207J4v.A01);
            intent.putExtra("calendar_displayName", c40207J4v.A03);
            intent.putExtra("calendar_color", c40207J4v.A00);
            intent.putExtra(C18M.A00(153), c40207J4v.A02);
            if (c41629Jkk.A01(ju5)) {
                return;
            }
            C09a.A00().A09().A0A(C0A0.A00((Context) C273418w.A0D(c41629Jkk.A04)), intent, 508);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("dtstart", Long.valueOf(ju5.A01));
        contentValues.put("dtend", Long.valueOf(ju5.A00));
        contentValues.put("allDay", (Integer) 0);
        contentValues.put("title", ju5.A05);
        String str5 = ju5.A06;
        String str6 = str5;
        if (str5 == null) {
            str6 = "";
        }
        String strA142 = AbstractC165627oS.A14((Context) C273418w.A0D(j44.A01), str6, 2132022438);
        String str7 = ju5.A03;
        if (str7 != null) {
            strA142 = AbstractC10760Rg.A0k(strA142, j44.A02, str7);
        }
        contentValues.put("description", strA142);
        TimeZone timeZone2 = ju5.A07;
        contentValues.put("eventTimezone", timeZone2 != null ? timeZone2.getID() : null);
        String str8 = ju5.A04;
        if (str8 != null) {
            contentValues.put("eventLocation", str8);
        }
        if (str5 != null) {
            contentValues.put("customAppUri", str5);
        }
        contentValues.put("calendar_id", Long.valueOf(c40207J4v.A01));
        if (c41629Jkk.A01(ju5)) {
            return;
        }
        try {
            Uri uriInsert = ((Context) C273418w.A0D(c41629Jkk.A04)).getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
            if (uriInsert != null && (lastPathSegment = uriInsert.getLastPathSegment()) != null && AbstractC18180ln.A0e(lastPathSegment) != null) {
                Iterator it = ju5.A02.iterator();
                if (it.hasNext()) {
                    it.next();
                    C273418w.A0G(c41629Jkk.A05);
                    throw AnonymousClass001.A0R("getMinutes");
                }
            }
            function0.invoke();
        } catch (Exception e) {
            AbstractC19000nL.A04("EventExportUtil", "Failed to write event to calendar", e);
        }
    }

    private final boolean A01(JU5 ju5) {
        String str;
        Cursor cursorQuery;
        boolean z;
        if (((L77) C273418w.A0D(((C40220J5j) C273418w.A0D(this.A03)).A05)).A08(AnonymousClass000.A00(39)) && (cursorQuery = CalendarContract.Instances.query(((Context) C273418w.A0D(this.A04)).getContentResolver(), this.A07, ju5.A01, ju5.A00, (str = ju5.A05))) != null) {
            while (true) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        z = false;
                        break;
                    }
                    if (C24750yX.areEqual(str, cursorQuery.getString(0))) {
                        z = true;
                        break;
                    }
                } finally {
                }
            }
            cursorQuery.close();
            if (z) {
                return true;
            }
        }
        return false;
    }
}
