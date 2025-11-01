package p000X;

import android.database.CursorWindow;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;

/* renamed from: X.M8f */
/* loaded from: classes9.dex */
public final class C46491M8f extends AbstractC49887O2o implements C4JL {
    public Status A00;
    public ArrayList A01;
    public boolean A02;

    public static final void A00(C46491M8f c46491M8f) {
        synchronized (c46491M8f) {
            if (!c46491M8f.A02) {
                DataHolder dataHolder = ((AbstractC49887O2o) c46491M8f).A00;
                C1ZW.A02(dataHolder);
                int i = dataHolder.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                c46491M8f.A01 = arrayListA0t;
                if (i > 0) {
                    AnonymousClass001.A1J(arrayListA0t, 0);
                    int iA01 = dataHolder.A01(0);
                    DataHolder.A00(dataHolder, "path", 0);
                    CursorWindow[] cursorWindowArr = dataHolder.A07;
                    String string = cursorWindowArr[iA01].getString(0, dataHolder.A01.getInt("path"));
                    for (int i2 = 1; i2 < i; i2++) {
                        int iA012 = dataHolder.A01(i2);
                        DataHolder.A00(dataHolder, "path", i2);
                        String string2 = cursorWindowArr[iA012].getString(i2, dataHolder.A01.getInt("path"));
                        if (string2 == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Missing value for markerColumn: ");
                            sbA0k.append("path");
                            sbA0k.append(", at row: ");
                            sbA0k.append(i2);
                            sbA0k.append(", for window: ");
                            throw AnonymousClass001.A0R(AbstractC93734aB.A1A(sbA0k, iA012));
                        }
                        if (!string2.equals(string)) {
                            AnonymousClass001.A1J(c46491M8f.A01, i2);
                            string = string2;
                        }
                    }
                }
                c46491M8f.A02 = true;
            }
        }
    }

    @Override // p000X.C4JL
    public Status BFZ() {
        return this.A00;
    }
}
