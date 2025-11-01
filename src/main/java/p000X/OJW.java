package p000X;

import android.database.Cursor;
import libraries.access.src.main.base.common.FXDeviceItem;

/* loaded from: classes9.dex */
public final class OJW implements OYY {
    @Override // p000X.OYY
    public C57E DFe(Cursor cursor) {
        throw AnonymousClass001.A0q("Not implemented");
    }

    @Override // p000X.OYY
    public C57E DFg(Cursor cursor) {
        throw AnonymousClass001.A0q("Not implemented");
    }

    @Override // p000X.OYY
    public C57L DFh(Cursor cursor, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        throw AnonymousClass001.A0q("Not implemented");
    }

    @Override // p000X.OYY
    public C57L DFi(Cursor cursor, EnumC1082056c enumC1082056c) {
        throw AnonymousClass001.A0q("Not implemented");
    }

    @Override // p000X.OYY
    public FXDeviceItem DFk(Cursor cursor, MHI mhi, C56Y c56y) {
        String string;
        C24750yX.A0I(cursor, c56y);
        int columnIndex = cursor.getColumnIndex("id");
        if (columnIndex == -1) {
            throw new OK8("Column not found.");
        }
        String string2 = cursor.getString(columnIndex);
        Long lA0c = null;
        if (string2 == null || string2.length() == 0) {
            return null;
        }
        int columnIndex2 = cursor.getColumnIndex("timestamp");
        if (columnIndex2 != -1 && (string = cursor.getString(columnIndex2)) != null) {
            lA0c = C18O.A0c(string);
        }
        return new FXDeviceItem(lA0c, string2, c56y == C56Y.A0A ? EnumC1081956b.A0B : EnumC1081956b.A03, mhi);
    }
}
