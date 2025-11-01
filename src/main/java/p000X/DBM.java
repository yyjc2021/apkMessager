package p000X;

import android.app.TimePickerDialog;
import android.content.Context;
import android.widget.TimePicker;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DBM implements TimePickerDialog.OnTimeSetListener {
    public final /* synthetic */ C26968CmW A00;
    public final /* synthetic */ Calendar A01;

    public DBM(C26968CmW c26968CmW, Calendar calendar) {
        this.A00 = c26968CmW;
        this.A01 = calendar;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        C26968CmW c26968CmW = this.A00;
        Context contextA0B = AbstractC93734aB.A0B(timePicker);
        Calendar calendar = this.A01;
        int i3 = calendar.get(1);
        int i4 = calendar.get(2);
        int i5 = calendar.get(5);
        ActiveStatusPauseBottomSheetDialog activeStatusPauseBottomSheetDialog = c26968CmW.A00;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C0M4 c0m4 = activeStatusPauseBottomSheetDialog.A06.A00;
        C27523Cwf c27523Cwf = (C27523Cwf) c0m4.get();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(C273418w.A00(c27523Cwf.A00));
        calendar2.set(i3, i4, i5, i, i2);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        C0M4 c0m42 = activeStatusPauseBottomSheetDialog.A04.A00;
        if (timeInMillis < C18P.A0F(c0m42)) {
            timeInMillis = C18P.A0F(c0m42) + 3600000;
            C0M4 c0m43 = activeStatusPauseBottomSheetDialog.A01;
            if (c0m43 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c0m43.get();
            MigColorScheme migColorSchemeA1U = activeStatusPauseBottomSheetDialog.A1U();
            C24750yX.A0I(contextA0B, migColorSchemeA1U);
            C23061AwO c23061AwO = new C23061AwO(contextA0B, migColorSchemeA1U);
            c23061AwO.A0D(null, 2132029939);
            c23061AwO.A05(2132029938);
            AbstractC22355AkG.A17(c23061AwO);
        }
        ActiveStatusPauseBottomSheetDialog.A06(activeStatusPauseBottomSheetDialog, timeInMillis);
        AbstractC272018e.A05(82417);
        FbUserSession fbUserSession = activeStatusPauseBottomSheetDialog.fbUserSession;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = activeStatusPauseBottomSheetDialog.A03;
        if (str == null) {
            C24750yX.A0O("paramValueForPauseOptions");
            throw C0RU.createAndThrow();
        }
        D3F.A00(fbUserSession, Long.valueOf(timeInMillis - C273418w.A00(((C27523Cwf) c0m4.get()).A00)), str, activeStatusPauseBottomSheetDialog.A00);
    }
}
