package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.Editable;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quickpromotion.debug.SeguePreviewSettingsActivity;

/* loaded from: classes9.dex */
public final class NQZ implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2797$t;
    public final Object A00;
    public final Object A01;

    public NQZ(Object obj, Object obj2, int i) {
        this.f2797$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0090  */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        C48275MyS c48275MyS;
        switch (this.f2797$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyPA0B = ((HTZ) this.A00).A0B();
                if (interfaceC44543KyPA0B == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC44810L6p.A1H(C44871L9k.A01, interfaceC44543KyPA0B, this.A01);
                return;
            case 1:
                dialogInterface.dismiss();
                C48639NDr c48639NDr = (C48639NDr) this.A00;
                C48702NLo c48702NLoA00 = C48639NDr.A00(c48639NDr);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                c48702NLoA00.A02(C0RG.A0Y);
                C1E6.A0C(c48639NDr.A06, L9u.A00(fbUserSession, c48639NDr, 22), NN4.A00((NN4) C28231Dh.A01(c48639NDr.A00, 132472)));
                return;
            case 2:
                CalendarExportUpsellActivity calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                boolean zIsChecked = ((CompoundButton) this.A01).isChecked();
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, true);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                FbUserSession fbUserSession2 = calendarExportUpsellActivity.A00;
                AnonymousClass066.A00(fbUserSession2);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, ((FbUserSessionImpl) fbUserSession2).A02, "actor_id");
                C06T.A00(c06tA0Q, calendarExportUpsellActivity.A07, TraceFieldType.RequestID);
                C06T.A00(c06tA0Q, Boolean.valueOf(zIsChecked), "is_continuous_sync");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C5LB c5lbA0b = AbstractC36439HSu.A0b(calendarExportUpsellActivity.A0G);
                FbUserSession fbUserSession3 = calendarExportUpsellActivity.A00;
                AnonymousClass066.A00(fbUserSession3);
                C1OB c1obA02 = C1O9.A02(fbUserSession3);
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(I5V.class, "ServicesCalendarAppointmentSaveMutation", null, "input", "fbandroid", 331158896, 384, 1396351690L, 1396351690L, false, true));
                AbstractC93734aB.A1N(c99824lLA02, 740420216588428L);
                c5lbA0b.A04(new C37819Hy1(calendarExportUpsellActivity, 5), c1obA02.A04(c99824lLA02), "save_server_calendar_event");
                return;
            case 3:
                MjL.A00.post(new RunnableC50075OBn((C36624HaZ) this.A00, (InterfaceC44543KyP) this.A01));
                return;
            case 4:
                NOl.A03((FbUserSession) this.A01, (NOl) this.A00, false);
                return;
            case 5:
                NOl nOl = (NOl) this.A00;
                NOl.A02((FbUserSession) this.A01, nOl, nOl.A0D, false);
                C46455M2k c46455M2k = nOl.A0D;
                if (c46455M2k != null) {
                    c46455M2k.setChecked(false);
                    return;
                }
                return;
            case 6:
                C46350Lxg c46350Lxg = (C46350Lxg) this.A00;
                if (i <= ECF.A06(c46350Lxg.A0B) || (c48275MyS = c46350Lxg.A06) == null) {
                    C46350Lxg.A03((FbUserSession) this.A01, c46350Lxg, (PaymentMethod) c46350Lxg.A0B.get(i));
                    return;
                } else {
                    c48275MyS.A00(C18N.A0w(c46350Lxg.A09, i - c46350Lxg.A0B.size()));
                    return;
                }
            case 7:
                C45193LWo c45193LWo = (C45193LWo) this.A00;
                Nw9.A00((FbUserSession) c45193LWo.A03, (Nw9) c45193LWo.A00, (AddPaymentCardResult) this.A01, (C48200Mvp) c45193LWo.A01, (CardFormParams) c45193LWo.A02);
                return;
            case 8:
                dialogInterface.dismiss();
                ((C48108Mts) this.A00).A02.A00((NuxFollowUpAction) this.A01);
                return;
            case 9:
                LTG ltg = (LTG) this.A00;
                String[] strArr = (String[]) this.A01;
                PaymentFormEditTextView paymentFormEditTextView = ltg.A0I;
                if (paymentFormEditTextView != null) {
                    paymentFormEditTextView.A0l(strArr[i]);
                }
                LTG.A03(ltg, ltg.A0A.A1Z());
                return;
            case 10:
                N3N n3n = (N3N) this.A00;
                if (n3n.A04.isShowing()) {
                    Context context = n3n.A01;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            n3n.A04.dismiss();
                        }
                    }
                }
                n3n.A0E = false;
                if (n3n.A01() != null) {
                    n3n.A03((FbUserSession) this.A01);
                    return;
                }
                return;
            case 11:
                Editable text = ((EditText) this.A00).getText();
                if (text != null) {
                    SeguePreviewSettingsActivity seguePreviewSettingsActivity = (SeguePreviewSettingsActivity) this.A01;
                    GSD gsd = (GSD) C273418w.A0D(seguePreviewSettingsActivity.A03);
                    String string = text.toString();
                    if (string == null) {
                        string = "";
                    }
                    C24750yX.A0C(string);
                    gsd.A05(seguePreviewSettingsActivity, string);
                    return;
                }
                return;
            case 12:
                ((C125325v6) this.A01).A00();
                return;
            case 13:
            case 14:
            default:
                return;
            case 15:
                dialogInterface.cancel();
                return;
            case 16:
                dialogInterface.dismiss();
                DialogInterface.OnClickListener onClickListener = ((MYx) this.A01).A04;
                if (onClickListener != null) {
                    onClickListener.onClick(dialogInterface, -1);
                    return;
                }
                return;
            case 17:
                Context context2 = (Context) this.A01;
                Intent intentA08 = AnonymousClass001.A08("android.settings.FINGERPRINT_ENROLL");
                PackageManager packageManager = context2.getPackageManager();
                if (packageManager == null || intentA08.resolveActivity(packageManager) == null) {
                    return;
                }
                AbstractC44811L6q.A0M().A0B(context2, intentA08);
                return;
        }
    }
}
