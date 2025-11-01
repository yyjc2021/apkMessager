package p000X;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;

/* renamed from: X.Imo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39315Imo extends AbstractC42133JyE {
    public Runnable A00;
    public final CalendarConstraints A01;
    public final TextInputLayout A02;
    public final Runnable A03;
    public final String A04;
    public final DateFormat A05;
    public final /* synthetic */ AbstractC40278J7x A06;
    public final /* synthetic */ SingleDateSelector A07;

    public C39315Imo(CalendarConstraints calendarConstraints, AbstractC40278J7x abstractC40278J7x, SingleDateSelector singleDateSelector, TextInputLayout textInputLayout, String str, DateFormat dateFormat) {
        this.A07 = singleDateSelector;
        this.A06 = abstractC40278J7x;
        this.A05 = dateFormat;
        this.A02 = textInputLayout;
        this.A01 = calendarConstraints;
        this.A04 = textInputLayout.getContext().getString(2132028759);
        this.A03 = new KVZ(this, str);
    }
}
