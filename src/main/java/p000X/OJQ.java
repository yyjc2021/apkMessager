package p000X;

import android.database.Cursor;
import libraries.access.src.main.base.common.FXDeviceItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OJQ implements OYY {
    public EnumC1081956b A00;

    @Override // p000X.OYY
    public C57E DFe(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        try {
            String string = cursor.getString(1);
            if (string != null) {
                return L6v.A02(string);
            }
            return null;
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57E DFg(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        try {
            String string = cursor.getString(1);
            if (string != null) {
                return L6v.A03("user_id", C18N.A18(string));
            }
            return null;
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57L DFh(Cursor cursor, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) throws JSONException {
        try {
            String string = cursor.getString(AbstractC22361AkM.A1a(cursor, enumC1081956b, enumC1082056c) ? 1 : 0);
            if (string == null) {
                return null;
            }
            JSONObject jSONObjectA18 = C18N.A18(string);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            c03gA0x.element = "";
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            c03gA0x2.element = "";
            String string2 = jSONObjectA18.has("userId") ? jSONObjectA18.getString("userId") : jSONObjectA18.optString("user_id");
            if (jSONObjectA18.has("name")) {
                c03gA0x.element = jSONObjectA18.optString("name");
            }
            if (jSONObjectA18.has("profilePicUrl")) {
                c03gA0x2.element = jSONObjectA18.optString("profilePicUrl");
            }
            String string3 = jSONObjectA18.has("accessToken") ? jSONObjectA18.getString("accessToken") : jSONObjectA18.optString("auth_token");
            if (jSONObjectA18.has("profile")) {
                JSONObject jSONObjectA13 = AbstractC44810L6p.A13("profile", jSONObjectA18);
                if (jSONObjectA13.has("userId")) {
                    string2 = jSONObjectA13.getString("userId");
                }
                if (jSONObjectA13.has("name")) {
                    c03gA0x.element = jSONObjectA13.optString("name");
                }
                if (jSONObjectA13.has("profilePictureUri")) {
                    c03gA0x2.element = jSONObjectA13.optString("profilePictureUri");
                }
            }
            return new C57L(string2, string3, "FACEBOOK", new LGT(c03gA0x, c03gA0x2), enumC1081956b, enumC1082056c);
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57L DFi(Cursor cursor, EnumC1082056c enumC1082056c) {
        try {
            String string = cursor.getString(C24750yX.A0V(cursor, enumC1082056c) ? 1 : 0);
            if (string == null) {
                return null;
            }
            JSONObject jSONObjectA18 = C18N.A18(string);
            return new C57L(AbstractC44810L6p.A0r("uid", jSONObjectA18.getJSONObject("profile")), AbstractC44810L6p.A0r("access_token", jSONObjectA18), "FACEBOOK", new LGT(13), this.A00, enumC1082056c);
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public FXDeviceItem DFk(Cursor cursor, MHI mhi, C56Y c56y) {
        String string;
        String string2;
        C24750yX.A0I(cursor, c56y);
        int columnIndex = cursor.getColumnIndex("id");
        Long lA0c = null;
        if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null || string.equals("")) {
            return null;
        }
        int columnIndex2 = cursor.getColumnIndex("timestamp");
        if (columnIndex2 != -1 && (string2 = cursor.getString(columnIndex2)) != null) {
            lA0c = C18O.A0c(string2);
        }
        return new FXDeviceItem(lA0c, string, c56y == C56Y.A0A ? EnumC1081956b.A0B : EnumC1081956b.A03, mhi);
    }
}
