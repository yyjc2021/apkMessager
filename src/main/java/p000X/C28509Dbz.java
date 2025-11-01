package p000X;

import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: X.Dbz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28509Dbz implements InterfaceC44363KvR {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ C26968CmW A03;
    public final /* synthetic */ MigColorScheme A04;

    public C28509Dbz(Context context, C26968CmW c26968CmW, MigColorScheme migColorScheme, int i, int i2) {
        this.A02 = context;
        this.A04 = migColorScheme;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c26968CmW;
    }

    @Override // p000X.InterfaceC44363KvR
    public /* bridge */ /* synthetic */ void CLK(Object obj) {
        Number number = (Number) obj;
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (number != null) {
            calendar.setTimeInMillis(number.longValue());
        }
        Context context = this.A02;
        MigColorScheme migColorScheme = this.A04;
        TimePickerDialog timePickerDialog = new TimePickerDialog(context, migColorScheme.Ajy(), new DBM(this.A03, calendar), this.A00, this.A01, DateFormat.is24HourFormat(context));
        C5ET.A00(timePickerDialog);
        timePickerDialog.setButton(-1, context.getString(2132032556), timePickerDialog);
        timePickerDialog.show();
    }
}
