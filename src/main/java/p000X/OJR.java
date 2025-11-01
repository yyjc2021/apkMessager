package p000X;

import android.database.Cursor;
import libraries.access.src.main.base.common.FXDeviceItem;

/* loaded from: classes9.dex */
public final class OJR implements OYY {
    public EnumC1081956b A00;

    @Override // p000X.OYY
    public C57E DFe(Cursor cursor) {
        C24750yX.A0G(cursor, 0);
        int columnIndex = cursor.getColumnIndex("uid");
        int columnIndex2 = cursor.getColumnIndex("access_token");
        if (columnIndex == -1 || columnIndex2 == -1) {
            throw new OK8("Column not found.");
        }
        String string = cursor.getString(columnIndex);
        String string2 = cursor.getString(columnIndex2);
        if (string == null || string2 == null) {
            return null;
        }
        return new C57E(string2, new C57I(string, null, null));
    }

    @Override // p000X.OYY
    public C57E DFg(Cursor cursor) {
        throw new OK8("LiteProvider not used in Frl");
    }

    @Override // p000X.OYY
    public C57L DFh(Cursor cursor, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        throw new OK8("LiteProvider not used in Frl.");
    }

    @Override // p000X.OYY
    public C57L DFi(Cursor cursor, EnumC1082056c enumC1082056c) {
        C24750yX.A0I(cursor, enumC1082056c);
        int columnIndex = cursor.getColumnIndex("uid");
        int columnIndex2 = cursor.getColumnIndex("access_token");
        if (columnIndex == -1 || columnIndex2 == -1) {
            throw new OK8("Column not found.");
        }
        String string = cursor.getString(columnIndex);
        String string2 = cursor.getString(columnIndex2);
        if (string == null || string2 == null) {
            return null;
        }
        return new C57L(string, string2, "FRL", new LGT(14), this.A00, enumC1082056c);
    }

    @Override // p000X.OYY
    public FXDeviceItem DFk(Cursor cursor, MHI mhi, C56Y c56y) {
        return null;
    }
}
