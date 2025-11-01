package p000X;

import android.content.Context;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes8.dex */
public final class KVZ implements Runnable {
    public static final String __redex_internal_original_name = "DateFormatTextWatcher$1";
    public final /* synthetic */ C39315Imo A00;
    public final /* synthetic */ String A01;

    public KVZ(C39315Imo c39315Imo, String str) {
        this.A00 = c39315Imo;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        C39315Imo c39315Imo = this.A00;
        TextInputLayout textInputLayout = c39315Imo.A02;
        DateFormat dateFormat = c39315Imo.A05;
        Context context = textInputLayout.getContext();
        textInputLayout.A0Y(AbstractC10760Rg.A12(context.getString(2132028755), "\n", String.format(context.getString(2132028757), this.A01), "\n", String.format(context.getString(2132028756), dateFormat.format(new Date(AbstractC41945JsE.A00().getTimeInMillis())))));
        c39315Imo.A06.A00();
    }
}
