package com.facebook.fdidlite;

import android.content.Context;
import android.database.MatrixCursor;
import android.net.Uri;
import java.util.HashMap;
import p000X.AbstractC23520vF;
import p000X.AbstractC23540vI;
import p000X.AbstractC23550vK;
import p000X.AbstractC253710x;
import p000X.C10N;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class FDIDLiteProvider extends AbstractC23540vI {
    public final AbstractC253710x A00;
    public final AbstractC253710x A01;

    @Override // p000X.AbstractC23530vH
    public MatrixCursor A06(Uri uri, String str) {
        long jLongValue;
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"COL_PHONE_ID", "COL_TIMESTAMP", "COL_ORIGIN"});
        String callingPackage = getCallingPackage();
        Context context = getContext();
        if (context != null && callingPackage != null && AbstractC23520vF.A01(context, callingPackage)) {
            try {
                Context context2 = getContext();
                if (context2 == null) {
                    return new MatrixCursor(new String[]{"COL_PHONE_ID", "COL_TIMESTAMP", "COL_ORIGIN"});
                }
                HashMap mapA00 = AbstractC23550vK.A00(context2);
                if (!mapA00.containsKey("phone_id")) {
                    new MatrixCursor(new String[]{"COL_PHONE_ID", "COL_TIMESTAMP", "COL_ORIGIN"});
                }
                Object obj = mapA00.get("phone_id");
                if (mapA00.get("phone_id_ts") == null) {
                    jLongValue = 0;
                } else {
                    Long l = (Long) mapA00.get("phone_id_ts");
                    C24750yX.A0F(l);
                    jLongValue = l.longValue();
                }
                Object obj2 = mapA00.get("origin");
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"COL_PHONE_ID", "COL_TIMESTAMP", "COL_ORIGIN"});
                matrixCursor2.addRow(new String[]{(String) obj, String.valueOf(jLongValue), (String) obj2});
                return matrixCursor2;
            } catch (Exception unused) {
            }
        }
        return matrixCursor;
    }

    @Override // p000X.AbstractC23540vI
    public final AbstractC253710x A08() {
        return this.A00;
    }

    @Override // p000X.AbstractC23540vI
    public final AbstractC253710x A09() {
        return this.A01;
    }

    public FDIDLiteProvider(int i) {
        C10N c10n = C10N.A00;
        this.A00 = c10n;
        this.A01 = c10n;
    }

    public FDIDLiteProvider() {
        this(0);
    }
}
