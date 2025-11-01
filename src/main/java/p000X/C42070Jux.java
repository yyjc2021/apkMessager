package p000X;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Calendar;

/* renamed from: X.Jux, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42070Jux implements DatePickerDialog.OnDateSetListener {
    public final /* synthetic */ AbstractC41993JtO A00;
    public final /* synthetic */ C38860IbS A01;
    public final /* synthetic */ Calendar A02;

    public C42070Jux(AbstractC41993JtO abstractC41993JtO, C38860IbS c38860IbS, Calendar calendar) {
        this.A01 = c38860IbS;
        this.A02 = calendar;
        this.A00 = abstractC41993JtO;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        this.A02.set(i, i2, i3);
        C38860IbS c38860IbS = this.A01;
        J2G j2gA0X = AbstractC22363AkO.A0X(c38860IbS.A00, (C118825ig) ((AbstractC41993JtO) c38860IbS).A00.get());
        j2gA0X.A00[1] = StringFormatUtil.formatStrLocaleSafe("%d-%d-%d", Integer.valueOf(i), Integer.valueOf(i2 + 1), Integer.valueOf(i3));
        AbstractC41993JtO abstractC41993JtO = this.A00;
        if (abstractC41993JtO != null) {
            abstractC41993JtO.A06();
        }
    }
}
