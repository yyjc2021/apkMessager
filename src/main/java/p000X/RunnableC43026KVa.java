package p000X;

import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: X.KVa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43026KVa implements Runnable {
    public static final String __redex_internal_original_name = "DateFormatTextWatcher$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C39315Imo A01;

    public RunnableC43026KVa(C39315Imo c39315Imo, long j) {
        this.A01 = c39315Imo;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        C39315Imo c39315Imo = this.A01;
        TextInputLayout textInputLayout = c39315Imo.A02;
        String str = c39315Imo.A04;
        long j = this.A00;
        Calendar calendarA00 = AbstractC41945JsE.A00();
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        calendarA02.setTimeInMillis(j);
        int i = calendarA00.get(1);
        int i2 = calendarA02.get(1);
        textInputLayout.A0Y(String.format(str, AbstractC36441HSw.A0F(i == i2 ? "MMMd" : "yMMMd", Locale.getDefault(), j)));
        c39315Imo.A06.A00();
    }
}
