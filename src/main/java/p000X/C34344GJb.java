package p000X;

import android.content.Context;
import android.view.View;
import java.util.Iterator;

/* renamed from: X.GJb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34344GJb {
    public static final C34344GJb A00 = new C34344GJb();

    public final C35533Gtw A00(Context context, View.OnClickListener onClickListener, C33901cz c33901cz) {
        String string;
        int i;
        int i2;
        Object[] objArrA1a;
        Integer numValueOf;
        int iA0Q = C24750yX.A0Q(0, context, c33901cz);
        long jNow = C18P.A0P().now();
        Object objA02 = c33901cz.A02("event_list", null);
        if (objA02 == null) {
            throw AnonymousClass001.A0O();
        }
        Iterator itA10 = AbstractC22353AkE.A10(objA02);
        int i3 = 0;
        int i4 = 0;
        while (itA10.hasNext()) {
            BQZ bqz = (BQZ) itA10.next();
            long jA0A = AbstractC93754aD.A0A(bqz.A06);
            Long l = bqz.A05;
            long jLongValue = l != null ? l.longValue() : 0L;
            if (jA0A <= jNow && jNow < jLongValue) {
                i3++;
            } else if (jNow < jA0A) {
                i4++;
            }
        }
        if (i3 > 0) {
            if (i4 > 0) {
                i2 = 2132028795;
                objArrA1a = AnonymousClass001.A1a(Integer.valueOf(i3), i4);
                string = context.getString(i2, objArrA1a);
                C24750yX.A0C(string);
            } else if (i3 > iA0Q) {
                i2 = 2132028794;
                objArrA1a = new Object[iA0Q];
                numValueOf = Integer.valueOf(i3);
                objArrA1a[0] = numValueOf;
                string = context.getString(i2, objArrA1a);
                C24750yX.A0C(string);
            } else {
                i = 2132022399;
                string = context.getString(i);
                C24750yX.A0C(string);
            }
        } else if (i4 > iA0Q) {
            i2 = 2132028796;
            objArrA1a = new Object[iA0Q];
            numValueOf = Integer.valueOf(i4);
            objArrA1a[0] = numValueOf;
            string = context.getString(i2, objArrA1a);
            C24750yX.A0C(string);
        } else if (i4 == iA0Q) {
            i = 2132022400;
            string = context.getString(i);
            C24750yX.A0C(string);
        } else {
            string = "";
        }
        GS9 gs9A00 = GS9.A00();
        GS9.A01(context, gs9A00, 2132022401);
        gs9A00.A02 = FND.A11;
        gs9A00.A00 = 706418708L;
        GS9.A02(EnumC34141dR.A0h, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A1T, null, null);
        gs9A00.A0D = string;
        return C35533Gtw.A00(onClickListener, gs9A00);
    }
}
