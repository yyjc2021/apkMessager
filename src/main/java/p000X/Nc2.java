package p000X;

import android.view.KeyEvent;
import android.widget.TextView;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SwitchSavedAccountDialogFragment;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;

/* loaded from: classes9.dex */
public final class Nc2 implements TextView.OnEditorActionListener {

    /* renamed from: $t */
    public final int f2846$t;
    public final Object A00;

    public Nc2(Object obj, int i) {
        this.f2846$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        BaseLoadingActionDialogFragment baseLoadingActionDialogFragment;
        if (this.f2846$t != 0) {
            if (i != 2) {
                return false;
            }
            SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) this.A00;
            NPK npkA0b = AbstractC44812L6r.A0b(switchSavedAccountDialogFragment.A0D);
            EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3b;
            MessengerAccountInfo messengerAccountInfo = switchSavedAccountDialogFragment.A03;
            if (messengerAccountInfo == null) {
                throw AnonymousClass001.A0O();
            }
            npkA0b.A0H(enumC46611MHt, messengerAccountInfo.A0A);
            baseLoadingActionDialogFragment = switchSavedAccountDialogFragment;
        } else {
            if (i != 2) {
                return false;
            }
            baseLoadingActionDialogFragment = (BaseLoadingActionDialogFragment) this.A00;
        }
        baseLoadingActionDialogFragment.A1T();
        return true;
    }
}
