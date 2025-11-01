package p000X;

import android.app.AlertDialog;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JJf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40564JJf {
    public static AlertDialog A00;
    public static AlertDialog A01;

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0099. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2 A[PHI: r5
      0x00a2: PHI (r5v11 int) = (r5v2 int), (r5v4 int), (r5v12 int) binds: [B:62:0x0110, B:59:0x0105, B:33:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd A[PHI: r5
      0x00fd: PHI (r5v9 int) = (r5v6 int), (r5v12 int) binds: [B:56:0x00fa, B:33:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010c A[PHI: r5
      0x010c: PHI (r5v8 int) = (r5v3 int), (r5v12 int) binds: [B:60:0x0109, B:33:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117 A[PHI: r5
      0x0117: PHI (r5v7 int) = (r5v1 int), (r5v12 int) binds: [B:63:0x0114, B:33:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, View view, TaskViewModel taskViewModel, InterfaceC44194Ksc interfaceC44194Ksc, String str, Function0 function0, Function1 function1) {
        AlertDialog alertDialogCreate;
        int i;
        int i2;
        int iA04 = AbstractC93754aD.A04(interfaceC44194Ksc, taskViewModel, 0);
        KPS kps = new KPS(context);
        Integer num = C0RG.A00;
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        enumC39955Ixc.A00(context);
        C24750yX.A0G(num, 0);
        Number number = (Number) AbstractC165627oS.A0o(kps.A00).CsK(kps.A01);
        int iAGo = kps.AGo(EnumC40033Iyx.A2Q, enumC39955Ixc.A00(context));
        if (interfaceC44194Ksc instanceof KPO) {
            AlertDialog alertDialog = A01;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            A01 = null;
            return;
        }
        if (interfaceC44194Ksc instanceof KPL) {
            AlertDialog alertDialog2 = A01;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            A01 = null;
            if (!str.equals("TaskManagementLauncher") || taskViewModel.A04.A0F) {
                return;
            }
            C39319Imt c39319ImtA01 = C39319Imt.A01(view, 2132026767);
            c39319ImtA01.A0D(new K0A(interfaceC44194Ksc, function1, 90), c39319ImtA01.A06.getText(2132026771));
            c39319ImtA01.A06();
            return;
        }
        if (interfaceC44194Ksc instanceof KPM) {
            AlertDialog alertDialog3 = A01;
            if (alertDialog3 != null) {
                alertDialog3.dismiss();
            }
            alertDialogCreate = null;
            A01 = null;
            AlertDialog alertDialog4 = A00;
            if (alertDialog4 != null) {
                alertDialog4.dismiss();
            }
            C41972Jsm c41972Jsm = ((KPM) interfaceC44194Ksc).A00;
            Integer num2 = c41972Jsm.A00;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                switch (iIntValue) {
                    case 1:
                        i = 2132026737;
                        i2 = 2132026736;
                        break;
                    case 2:
                    case 4:
                        i = 2132026773;
                        switch (iIntValue) {
                            case 1:
                                i2 = 2132026736;
                                break;
                            case 2:
                                i2 = 2132026772;
                                break;
                            case 3:
                            case 6:
                            default:
                                i2 = 2132026725;
                                break;
                            case 4:
                                i2 = 2132026738;
                                break;
                            case 5:
                                i2 = 2132026740;
                                break;
                            case 7:
                                i2 = 2132026774;
                                break;
                        }
                    case 3:
                        i = 2132026730;
                        i2 = 2132026725;
                        break;
                    case 5:
                        i = 2132026742;
                        i2 = 2132026740;
                        break;
                    case 6:
                        i = 2132026727;
                        i2 = 2132026725;
                        break;
                    case 7:
                        i = 2132026774;
                        i2 = 2132026774;
                        break;
                    default:
                        i = 2132026726;
                        switch (iIntValue) {
                        }
                }
                AlertDialog.Builder builder = number != null ? new AlertDialog.Builder(context, number.intValue()) : new AlertDialog.Builder(context);
                boolean z = false;
                int i3 = 2132026743;
                if (num2 == C0RG.A0j) {
                    z = true;
                    i3 = 2132026741;
                }
                builder.setTitle(i);
                String str2 = c41972Jsm.A01;
                if (str2 == null || builder.setMessage(str2) == null) {
                    builder.setMessage(i2);
                }
                builder.setPositiveButton(i3, new DialogInterfaceOnClickListenerC42084JvD(iA04, function0, taskViewModel, c41972Jsm, z));
                if (!z) {
                    builder.setNegativeButton(2132026739, DialogInterfaceOnClickListenerC42095JvO.A00);
                }
                alertDialogCreate = builder.create();
            }
            A00 = alertDialogCreate;
            if (alertDialogCreate == null) {
                return;
            }
        } else {
            if (!(interfaceC44194Ksc instanceof KPN)) {
                return;
            }
            AlertDialog alertDialog5 = A01;
            if (alertDialog5 != null) {
                alertDialog5.dismiss();
            }
            int i4 = ((KPN) interfaceC44194Ksc).A00;
            ProgressBar progressBar = new ProgressBar(context);
            progressBar.setIndeterminate(true);
            progressBar.setPadding(16, 16, 16, 16);
            TextView textView = new TextView(context);
            AbstractC36436HSr.A0z(context, textView, i4);
            textView.setPadding(16, 16, 16, 16);
            textView.setTextColor(iAGo);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setPadding(36, 36, 36, 36);
            linearLayout.addView(progressBar);
            linearLayout.addView(textView);
            AlertDialog.Builder builder2 = number != null ? new AlertDialog.Builder(context, number.intValue()) : new AlertDialog.Builder(context);
            builder2.setView(linearLayout);
            alertDialogCreate = builder2.create();
            C24750yX.A0C(alertDialogCreate);
            A01 = alertDialogCreate;
        }
        alertDialogCreate.show();
    }
}
