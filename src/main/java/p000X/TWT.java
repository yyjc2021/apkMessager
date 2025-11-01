package p000X;

import android.content.DialogInterface;
import android.widget.EditText;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes11.dex */
public final class TWT implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f3333$t;
    public final Object A00;

    public TWT(SetNicknameDialogFragment setNicknameDialogFragment, int i) {
        this.f3333$t = i;
        this.A00 = setNicknameDialogFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f3333$t;
        SetNicknameDialogFragment setNicknameDialogFragment = (SetNicknameDialogFragment) this.A00;
        if (i2 != 0) {
            EditText editText = setNicknameDialogFragment.A00;
            C24750yX.A0F(editText);
            String string = editText.getText().toString();
            TAx tAx = setNicknameDialogFragment.A03;
            if (tAx == null) {
                return;
            }
            ThreadSummary threadSummary = setNicknameDialogFragment.A02;
            C24750yX.A0F(threadSummary);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            String str = setNicknameDialogFragment.A04;
            if (str != null) {
                C24750yX.A0G(string, 2);
                C6UM c6um = tAx.A00;
                C6UM.A00(threadKey, c6um, str, string, c6um.A01);
                return;
            }
        } else {
            TAx tAx2 = setNicknameDialogFragment.A03;
            if (tAx2 == null) {
                return;
            }
            ThreadSummary threadSummary2 = setNicknameDialogFragment.A02;
            C24750yX.A0F(threadSummary2);
            ThreadKey threadKey2 = threadSummary2.A0i;
            C24750yX.A0C(threadKey2);
            String str2 = setNicknameDialogFragment.A04;
            if (str2 != null) {
                C6UM c6um2 = tAx2.A00;
                C6UM.A00(threadKey2, c6um2, str2, null, c6um2.A01);
                return;
            }
        }
        C24750yX.A0O("participantId");
        throw C0RU.createAndThrow();
    }
}
