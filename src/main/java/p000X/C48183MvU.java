package p000X;

import android.content.Context;
import android.database.Cursor;
import redex.C$StoreFenceHelper;

/* renamed from: X.MvU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48183MvU {
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public static C48183MvU A00(Context context) {
        Cursor cursorA01 = C09J.A01(context.getContentResolver(), AbstractC44813L6s.A05(context.getPackageName()), null, null, null, null, -1630508427);
        if (cursorA01 == null) {
            throw AnonymousClass001.A0P("Failed to fetch settings: null cursor.");
        }
        try {
            if (!cursorA01.moveToFirst()) {
                throw AnonymousClass001.A0P("Failed to fetch settings: empty cursor");
            }
            int columnIndex = cursorA01.getColumnIndex("package_name");
            int columnIndex2 = cursorA01.getColumnIndex("signature");
            int columnIndex3 = cursorA01.getColumnIndex("is_managed");
            int columnIndex4 = cursorA01.getColumnIndex("auto_updates");
            int columnIndex5 = cursorA01.getColumnIndex("notif_update_available");
            int columnIndex6 = cursorA01.getColumnIndex("notif_update_installed");
            int columnIndex7 = cursorA01.getColumnIndex("rollout_token");
            int columnIndex8 = cursorA01.getColumnIndex("terms_of_service_accepted");
            int columnIndex9 = cursorA01.getColumnIndex("show_accept_tos");
            int columnIndex10 = cursorA01.getColumnIndex("show_show_explicit_tos");
            int columnIndex11 = cursorA01.getColumnIndex("is_restricted_mode");
            int columnIndex12 = cursorA01.getColumnIndex("wa_updates_enabled");
            int columnIndex13 = cursorA01.getColumnIndex("updates_over_cellular_enabled");
            int columnIndex14 = cursorA01.getColumnIndex("wa_cross_install_enabled");
            int columnIndex15 = cursorA01.getColumnIndex("tos_accepted_bitmask");
            String string = cursorA01.getString(columnIndex);
            cursorA01.getString(columnIndex2);
            boolean zA1N = AnonymousClass001.A1N(cursorA01.getInt(columnIndex3));
            boolean zA1N2 = AnonymousClass001.A1N(cursorA01.getInt(columnIndex4));
            boolean zA1N3 = AnonymousClass001.A1N(cursorA01.getInt(columnIndex5));
            boolean zA1N4 = AnonymousClass001.A1N(cursorA01.getInt(columnIndex6));
            String string2 = cursorA01.getString(columnIndex7);
            boolean zA1N5 = columnIndex8 >= 0 ? AnonymousClass001.A1N(cursorA01.getInt(columnIndex8)) : false;
            if (columnIndex9 >= 0) {
                cursorA01.getInt(columnIndex9);
            }
            if (columnIndex10 >= 0) {
                cursorA01.getInt(columnIndex10);
            }
            if (columnIndex11 >= 0) {
                cursorA01.getInt(columnIndex11);
            }
            if (columnIndex12 >= 0) {
                cursorA01.getInt(columnIndex12);
            }
            Boolean boolValueOf = columnIndex13 >= 0 ? Boolean.valueOf(AnonymousClass001.A1N(cursorA01.getInt(columnIndex13))) : null;
            if (columnIndex14 >= 0) {
                cursorA01.getInt(columnIndex14);
            }
            if (columnIndex15 >= 0) {
                cursorA01.getInt(columnIndex15);
            }
            C48183MvU c48183MvU = new C48183MvU();
            c48183MvU.A00 = string;
            c48183MvU.A04 = zA1N;
            c48183MvU.A03 = zA1N2;
            c48183MvU.A06 = zA1N3;
            c48183MvU.A07 = zA1N4;
            c48183MvU.A01 = string2;
            c48183MvU.A05 = zA1N5;
            if (boolValueOf != null) {
                c48183MvU.A02 = boolValueOf.booleanValue();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48183MvU;
        } finally {
            cursorA01.close();
        }
    }
}
