package p000X;

import android.net.Uri;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3IN */
/* loaded from: classes2.dex */
public final class C3IN {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String[] A04;

    public static final ThreadThemeInfo A00(C3IN c3in, C32279F9e c32279F9e, int i) {
        C56772gW c56772gW = new C56772gW();
        c56772gW.A05(String.valueOf(c32279F9e.mResultSet.getInteger(i, 8)));
        c56772gW.A08 = c32279F9e.mResultSet.getInteger(i, 4);
        c56772gW.A0S = c32279F9e.mResultSet.getLong(i, 7);
        c56772gW.A0T = c32279F9e.mResultSet.getLong(i, 0);
        c56772gW.A07(c3in.A04[c32279F9e.mResultSet.getInteger(i, 2)]);
        Integer nullableInteger = c32279F9e.mResultSet.getNullableInteger(i, 31);
        if (nullableInteger != null) {
            c56772gW.A00 = nullableInteger.intValue();
        }
        Integer nullableInteger2 = c32279F9e.mResultSet.getNullableInteger(i, 28);
        if (nullableInteger2 != null) {
            c56772gW.A01 = nullableInteger2.intValue();
        }
        Integer nullableInteger3 = c32279F9e.mResultSet.getNullableInteger(i, 25);
        if (nullableInteger3 != null) {
            c56772gW.A05 = nullableInteger3.intValue();
        }
        Integer nullableInteger4 = c32279F9e.mResultSet.getNullableInteger(i, 26);
        if (nullableInteger4 != null) {
            c56772gW.A06 = nullableInteger4.intValue();
        }
        Integer nullableInteger5 = c32279F9e.mResultSet.getNullableInteger(i, 21);
        if (nullableInteger5 != null) {
            c56772gW.A0O = nullableInteger5.intValue();
        }
        Integer nullableInteger6 = c32279F9e.mResultSet.getNullableInteger(i, 22);
        if (nullableInteger6 != null) {
            c56772gW.A0P = nullableInteger6.intValue();
        }
        Integer nullableInteger7 = c32279F9e.mResultSet.getNullableInteger(i, 9);
        if (nullableInteger7 != null) {
            c56772gW.A0M = nullableInteger7.intValue();
        }
        Integer nullableInteger8 = c32279F9e.mResultSet.getNullableInteger(i, 42);
        if (nullableInteger8 != null) {
            c56772gW.A0E = nullableInteger8.intValue();
        }
        String string = c32279F9e.mResultSet.getString(i, 6);
        if (string != null) {
            c56772gW.A0f = string;
        }
        String string2 = c32279F9e.mResultSet.getString(i, 12);
        if (string2 != null) {
            c56772gW.A0h = string2;
        }
        String strA04 = ((C0C9) C273418w.A0D(c3in.A03)).A04(c32279F9e.mResultSet.getNullableLong(i, 15), c32279F9e.mResultSet.getString(i, 13), c32279F9e.mResultSet.getString(i, 14), false);
        if (strA04 != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA04);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            c56772gW.A0X = uriA04;
        }
        String strA042 = ((C0C9) C273418w.A0D(c3in.A03)).A04(c32279F9e.mResultSet.getNullableLong(i, 19), c32279F9e.mResultSet.getString(i, 17), c32279F9e.mResultSet.getString(i, 18), false);
        if (strA042 != null) {
            Uri uriA042 = null;
            try {
                uriA042 = C0C4.A04(strA042);
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            c56772gW.A0W = uriA042;
        }
        String string3 = c32279F9e.mResultSet.getString(i, 34);
        if (string3 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (String str : C18N.A1b(new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(string3, 0), 0)) {
                C1C4.A03(builder, Integer.parseInt(str));
            }
            c56772gW.A02(C1C4.A01(builder));
        }
        String strA043 = ((C0C9) C273418w.A0D(c3in.A03)).A04(c32279F9e.mResultSet.getNullableLong(i, 80), c32279F9e.mResultSet.getString(i, 78), c32279F9e.mResultSet.getString(i, 79), false);
        if (strA043 != null) {
            Uri uriA043 = null;
            try {
                uriA043 = C0C4.A04(strA043);
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
            c56772gW.A0Y = uriA043;
        }
        return new ThreadThemeInfo(c56772gW);
    }
}
