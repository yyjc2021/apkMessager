package p000X;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.dsp.core.ColorData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jce, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41129Jce {
    public static final void A00(Context context, FrameLayout frameLayout, InterfaceC44077Kqi interfaceC44077Kqi, InterfaceC44385Kvo interfaceC44385Kvo) {
        C24750yX.A0G(context, 0);
        if (context instanceof FragmentActivity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed()) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) ECF.A0B(activity);
            if (viewGroup instanceof FrameLayout) {
                C36859HeU c36859HeU = new C36859HeU(context, interfaceC44077Kqi, interfaceC44385Kvo, new KL6(context));
                if (frameLayout == null) {
                    frameLayout = (FrameLayout) viewGroup;
                }
                c36859HeU.A00(frameLayout, true, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC881248q interfaceC881248q, C41870Jqq c41870Jqq) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean zA0V = C24750yX.A0V(interfaceC881248q, c41870Jqq);
        Activity activityA00 = AbstractC460220k.A00(AbstractC480329m.A00(interfaceC881248q));
        if (activityA00 == null || activityA00.isFinishing() || activityA00.isDestroyed()) {
            return;
        }
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        String strA0P = c41681s6AgU.A0P(2132024898);
        String strA0P2 = c41681s6AgU.A0P(2132024897);
        CharSequence charSequenceA0P = c41681s6AgU.A0P(2132024876);
        DialogInterface.OnClickListener onClickListenerA00 = DialogInterfaceOnClickListenerC42096JvP.A00(c41870Jqq, 47);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(interfaceC881248q);
        EnumC36988Hgc enumC36988HgcA03 = AbstractC41928Jrt.A03(interfaceC44222Kt4A03);
        ColorData colorDataAGp = S27.A00(enumC36988HgcA03).AGp(S2E.A2G);
        if (colorDataAGp != null) {
            i = colorDataAGp.A01;
            i2 = colorDataAGp.A00;
        } else {
            i = -1;
            i2 = -1;
        }
        ColorData colorDataAGp2 = S27.A00(enumC36988HgcA03).AGp(S2E.A0O);
        if (colorDataAGp2 != null) {
            i3 = colorDataAGp2.A01;
            i4 = colorDataAGp2.A00;
        } else {
            i3 = i;
            i4 = i2;
        }
        boolean zBWM = interfaceC44222Kt4A03.BWM();
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        int i5 = R.style.Theme.Material.Light.Dialog.Alert;
        if (zBWM) {
            i5 = R.style.Theme.Material.Dialog.Alert;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(contextA00, i5);
        builder.setCancelable(zA0V);
        String string = strA0P.toString();
        if (string != null) {
            Context context = builder.getContext();
            C24750yX.A0C(context);
            int iApplyDimension = (int) TypedValue.applyDimension(zA0V ? 1 : 0, 24.0f, C18O.A08(context));
            int iApplyDimension2 = (int) TypedValue.applyDimension(zA0V ? 1 : 0, 18.0f, C18O.A08(context));
            TextView textView = new TextView(context, null, R.attr.textAppearanceMedium);
            textView.setText(string);
            textView.setTypeface(AbstractC41133Jci.A00("sans-serif-medium", 0));
            textView.setTextColor(zBWM ? -1 : -14277082);
            textView.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, 0);
            C0AH.A0I(textView, zA0V);
            builder.setCustomTitle(textView);
        }
        CharSequence string2 = strA0P2.toString();
        if (string2 != null) {
            builder.setMessage(string2);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.setPositiveButton(charSequenceA0P, onClickListenerA00);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-1);
        if (button != null) {
            if (i3 == -1 || i4 == -1) {
                "default".equals("cancel");
                "default".equals("destructive");
                if (!zBWM) {
                    i2 = i;
                }
                i3 = i2;
            } else {
                if (zBWM) {
                    i3 = i4;
                }
                if (i3 == -1) {
                }
            }
            button.setTextColor(i3);
        }
    }
}
