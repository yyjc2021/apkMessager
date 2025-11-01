package p000X;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.preference.TwoStatePreference;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JvD */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42084JvD implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2290$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public DialogInterfaceOnClickListenerC42084JvD(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f2290$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = z;
        this.A00 = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f2290$t) {
            case 0:
                TwoStatePreference twoStatePreference = (TwoStatePreference) this.A02;
                boolean z = this.A03;
                boolean z2 = !z;
                twoStatePreference.setChecked(z2);
                NOl nOl = (NOl) this.A00;
                if (nOl.A0A != null) {
                    String key = twoStatePreference.getKey();
                    String strA01 = nOl.A0A.A01();
                    if (key != null ? key.equals(strA01) : strA01 == null) {
                        NOl.A05(nOl, z);
                    }
                }
                C18N.A1I(C18P.A0V(nOl.A05), (C28051Cd) this.A01, z2);
                dialogInterface.dismiss();
                break;
            case 1:
                Context context = (Context) this.A01;
                AbstractC41131Jcg.A01(context);
                ((C41870Jqq) this.A02).A02(this.A03 ? "login_no_username_error_dialog_sign_up_clicked" : "login_no_password_error_dialog_sign_up_clicked", "", C18O.A0x("login_source", "Login"));
                C41968Jsf c41968Jsf = (C41968Jsf) this.A00;
                c41968Jsf.A04(context, "NATIVE_LOGIN_FORM", null, null, HUP.A00(c41968Jsf, context, 27));
                break;
            case 2:
                AlertDialog alertDialog = AbstractC40564JJf.A00;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                AbstractC40564JJf.A00 = null;
                if (!this.A03) {
                    TaskViewModel taskViewModel = (TaskViewModel) this.A02;
                    C41972Jsm c41972Jsm = (C41972Jsm) this.A00;
                    Integer num = c41972Jsm.A00;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue == 0) {
                            taskViewModel.A0C(c41972Jsm.A02, new E52(c41972Jsm, 10));
                            break;
                        } else if (iIntValue == 2) {
                            C43982KoZ c43982KoZA00 = C43982KoZ.A00(c41972Jsm, 15);
                            Function0 function0 = c41972Jsm.A02;
                            TaskViewModel.A06(taskViewModel);
                            AbstractC42681u7.A02(null, null, new C43337Kde(c43982KoZA00, taskViewModel, function0, null, 10), taskViewModel.A00, 3);
                            break;
                        } else if (iIntValue == 1) {
                            TaskViewModel.A09(taskViewModel, c41972Jsm.A03, c41972Jsm.A02);
                            break;
                        }
                    }
                } else {
                    AbstractC22352AkD.A1R(this.A01);
                    break;
                }
                break;
        }
    }
}
