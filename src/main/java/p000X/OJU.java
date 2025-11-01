package p000X;

import android.database.Cursor;
import libraries.access.src.main.base.common.FXDeviceItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OJU implements OYY {
    @Override // p000X.OYY
    public C57E DFe(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        int columnIndex = cursor.getColumnIndex("COL_USER_ID");
        int columnIndex2 = cursor.getColumnIndex("COL_USERNAME");
        int columnIndex3 = cursor.getColumnIndex("COL_SESSION_ID");
        int columnIndex4 = cursor.getColumnIndex("COL_UPSELL_HOLDOUT_STATUS");
        int columnIndex5 = cursor.getColumnIndex("COL_SSO_SETTINGS_CACHE");
        if (columnIndex2 == -1 || columnIndex3 == -1) {
            throw new OK8("Column not found.");
        }
        String string = columnIndex != -1 ? cursor.getString(columnIndex) : cursor.getString(columnIndex2);
        String string2 = cursor.getString(columnIndex3);
        if (string == null || string2 == null) {
            throw new NullPointerException();
        }
        C57K c57kA00 = AbstractC156537Vn.A00(C0RG.A00, columnIndex5 != -1 ? cursor.getString(columnIndex5) : "");
        return new C57E(string2, columnIndex4 != -1 ? cursor.getString(columnIndex4) : C58E.A03.toString(), new C57I(string, null, null), c57kA00);
    }

    @Override // p000X.OYY
    public C57E DFg(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        try {
            String string = cursor.getString(1);
            if (string != null) {
                return L6v.A03("userId", C18N.A18(string));
            }
            return null;
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57L DFh(Cursor cursor, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        AbstractC93754aD.A1K(cursor, enumC1082056c);
        try {
            String string = cursor.getString(1);
            if (string == null) {
                return null;
            }
            JSONObject jSONObjectA18 = C18N.A18(string);
            String string2 = jSONObjectA18.has("userId") ? jSONObjectA18.getString("userId") : "";
            C24750yX.A0F(string2);
            String string3 = jSONObjectA18.has("accessToken") ? jSONObjectA18.getString("accessToken") : "";
            C24750yX.A0F(string3);
            return new C57L(string2, string3, "INSTAGRAM", new LGT(jSONObjectA18, 16), EnumC1081956b.A09, enumC1082056c);
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57L DFi(Cursor cursor, EnumC1082056c enumC1082056c) {
        C24750yX.A0I(cursor, enumC1082056c);
        int columnIndex = cursor.getColumnIndex("COL_USER_ID");
        int columnIndex2 = cursor.getColumnIndex("COL_SESSION_ID");
        int columnIndex3 = cursor.getColumnIndex("COL_UPSELL_HOLDOUT_STATUS");
        if (columnIndex == -1 || columnIndex2 == -1) {
            throw new OK8("Column not found.");
        }
        String string = cursor.getString(columnIndex);
        String string2 = cursor.getString(columnIndex2);
        if (string == null || string2 == null) {
            throw new NullPointerException();
        }
        return new C57L(string, string2, "INSTAGRAM", new LGT(cursor, columnIndex3, 17), EnumC1081956b.A09, enumC1082056c);
    }

    @Override // p000X.OYY
    public FXDeviceItem DFk(Cursor cursor, MHI mhi, C56Y c56y) {
        C24750yX.A0G(cursor, 0);
        int columnIndex = cursor.getColumnIndex("id");
        if (columnIndex != -1) {
            return new FXDeviceItem(null, cursor.getString(columnIndex), EnumC1081956b.A09, mhi);
        }
        throw new OK8("Column not found.");
    }
}
