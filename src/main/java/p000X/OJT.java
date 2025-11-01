package p000X;

import android.database.Cursor;
import libraries.access.src.main.base.common.FXDeviceItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OJT implements OYY {
    @Override // p000X.OYY
    public C57E DFe(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        try {
            String string = cursor.getString(1);
            if (string == null || string.length() == 0) {
                return null;
            }
            return L6v.A02(string);
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public C57E DFg(Cursor cursor) {
        throw new OK8("LiteProvider not used in Instagram Lite.");
    }

    @Override // p000X.OYY
    public C57L DFh(Cursor cursor, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        throw new OK8("LiteProvider not used in Instagram Lite.");
    }

    @Override // p000X.OYY
    public C57L DFi(Cursor cursor, EnumC1082056c enumC1082056c) {
        try {
            String string = cursor.getString(C24750yX.A0V(cursor, enumC1082056c) ? 1 : 0);
            if (string == null || string.length() == 0) {
                return null;
            }
            JSONObject jSONObjectA18 = C18N.A18(string);
            return new C57L(AbstractC44810L6p.A0r("uid", jSONObjectA18.getJSONObject("profile")), AbstractC44810L6p.A0r("access_token", jSONObjectA18), "INSTAGRAM", new LGT(15), EnumC1081956b.A08, enumC1082056c);
        } catch (JSONException e) {
            throw new OK8(e);
        }
    }

    @Override // p000X.OYY
    public FXDeviceItem DFk(Cursor cursor, MHI mhi, C56Y c56y) {
        C24750yX.A0G(cursor, 0);
        String strA0T = AbstractC44811L6q.A0T(cursor, "id");
        String strA0T2 = AbstractC44811L6q.A0T(cursor, "timestamp");
        return new FXDeviceItem(strA0T2 != null ? C18O.A0c(strA0T2) : null, strA0T, EnumC1081956b.A08, MHI.A02);
    }
}
