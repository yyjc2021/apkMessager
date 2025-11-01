package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.CompositeDateValidator;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.DateValidatorPointForward;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jrz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41933Jrz {
    public static final long A00(Date date) {
        C24750yX.A0G(date, 0);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar2.clear();
        calendar2.set(calendar.get(1), calendar.get(2), calendar.get(5));
        return calendar2.getTimeInMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C37434Hqa A01(C0X0 c0x0, MigColorScheme migColorScheme, InterfaceC44363KvR interfaceC44363KvR, CharSequence charSequence, Date date, Date date2, long j) {
        int i;
        Calendar calendarA02;
        C24750yX.A0H(c0x0, 0, migColorScheme);
        SingleDateSelector singleDateSelector = new SingleDateSelector();
        CharSequence charSequence2 = null;
        Long lValueOf = Long.valueOf(j);
        long jA00 = AbstractC41554JjW.A01;
        long jA002 = AbstractC41554JjW.A00;
        DateValidatorPointForward dateValidatorPointForward = new DateValidatorPointForward();
        dateValidatorPointForward.A00 = Long.MIN_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (date != null) {
            jA00 = A00(date);
            DateValidatorPointForward dateValidatorPointForward2 = new DateValidatorPointForward();
            dateValidatorPointForward2.A00 = jA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(dateValidatorPointForward2);
        }
        if (date2 != null) {
            jA002 = A00(date2);
            DateValidatorPointBackward dateValidatorPointBackward = new DateValidatorPointBackward();
            dateValidatorPointBackward.A00 = jA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(dateValidatorPointBackward);
        }
        DateValidatorPointForward dateValidatorPointForward3 = dateValidatorPointForward;
        if (!arrayListA0t.isEmpty()) {
            InterfaceC44478KxK interfaceC44478KxK = CompositeDateValidator.A02;
            CompositeDateValidator compositeDateValidator = new CompositeDateValidator();
            compositeDateValidator.A01 = arrayListA0t;
            compositeDateValidator.A00 = interfaceC44478KxK;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            dateValidatorPointForward3 = compositeDateValidator;
        }
        CalendarConstraints calendarConstraintsA00 = AbstractC41554JjW.A00(dateValidatorPointForward3, lValueOf, jA002, jA00);
        C272118f.A01(148050);
        boolean zA1X = C18N.A1X(C1CO.A0B(C1BN.A02(), 0), 36322263544646426L);
        C33291be c33291be = new C33291be();
        if (zA1X) {
            c33291be.A01 = Integer.valueOf(C01942._name_removed__res_0x7f1f027d);
            i = C01942._name_removed__res_0x7f1f0272;
        } else {
            c33291be.A01 = Integer.valueOf(C01942._name_removed__res_0x7f1f027c);
            i = C01942._name_removed__res_0x7f1f0271;
        }
        int iA03 = AbstractC22362AkN.A03(c33291be, migColorScheme, i);
        int i2 = 2132028753;
        if (charSequence != null) {
            charSequence2 = charSequence;
            i2 = 0;
        }
        c0x0.A1I(new C23073Awe(interfaceC44363KvR, 11), false);
        if (i2 == 0) {
            i2 = 2132028751;
        }
        if (lValueOf != null) {
            singleDateSelector.A00 = Long.valueOf(AbstractC36440HSv.A0D(lValueOf.longValue()));
        }
        if (calendarConstraintsA00.A00 == null) {
            long j2 = calendarConstraintsA00.A05.A05;
            long j3 = calendarConstraintsA00.A04.A05;
            if (!AbstractC36440HSv.A0l(singleDateSelector).isEmpty()) {
                long jA07 = ECI.A07(AbstractC36440HSv.A0l(singleDateSelector).iterator());
                if (jA07 < j2 || jA07 > j3) {
                    long j4 = new Month(AbstractC41945JsE.A00()).A05;
                    if (j2 <= j4 && j4 <= j3) {
                        j2 = j4;
                    }
                    calendarA02 = AbstractC41945JsE.A02(null);
                    calendarA02.setTimeInMillis(j2);
                } else {
                    calendarA02 = AbstractC41945JsE.A02(null);
                    calendarA02.setTimeInMillis(jA07);
                }
                calendarConstraintsA00.A00 = new Month(calendarA02);
            }
        }
        C37434Hqa c37434Hqa = new C37434Hqa();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("OVERRIDE_THEME_RES_ID", iA03);
        bundleA0G.putParcelable("DATE_SELECTOR_KEY", singleDateSelector);
        bundleA0G.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraintsA00);
        bundleA0G.putInt("TITLE_TEXT_RES_ID_KEY", i2);
        bundleA0G.putCharSequence("TITLE_TEXT_KEY", charSequence2);
        bundleA0G.putInt("INPUT_MODE_KEY", 0);
        c37434Hqa.setArguments(bundleA0G);
        return c37434Hqa;
    }

    public static final void A02(Context context, C37434Hqa c37434Hqa) {
        View view = c37434Hqa.mView;
        TextView textViewA0D = view != null ? ECF.A0D(view, R.id._name_removed__res_0x7f0b03de) : null;
        String strA0t = C18N.A0t(context, 2132028747);
        if (textViewA0D != null) {
            textViewA0D.setText(AbstractC79683n4.A00(context, strA0t));
        }
        View view2 = c37434Hqa.mView;
        TextView textView = view2 != null ? (TextView) view2.findViewById(R.id._name_removed__res_0x7f0b054e) : null;
        String strA0t2 = C18N.A0t(context, 2132028748);
        if (textView != null) {
            textView.setText(AbstractC79683n4.A00(context, strA0t2));
        }
    }

    public static final void A03(Context context, C37434Hqa c37434Hqa) {
        View viewFindViewById;
        View viewFindViewById2;
        View view = c37434Hqa.mView;
        if (view != null && (viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b0f15)) != null) {
            int iA00 = C0CS.A00(context, 28.0f);
            C06D.A00(iA00);
            ((TextView) viewFindViewById2).setFirstBaselineToTopHeight(iA00);
        }
        View view2 = c37434Hqa.mView;
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b0f11)) == null) {
            return;
        }
        int iA002 = C0CS.A00(context, 100.0f);
        C06D.A00(iA002);
        ((TextView) viewFindViewById).setFirstBaselineToTopHeight(iA002);
    }
}
