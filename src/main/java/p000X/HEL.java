package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.p070ui.name.ThreadNameView;

/* loaded from: classes7.dex */
public final class HEL implements Runnable {
    public static final String __redex_internal_original_name = "ThreadTitleView$setThreadNameViewData$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FFS A01;
    public final /* synthetic */ C5TN A02;

    public HEL(FbUserSession fbUserSession, FFS ffs, C5TN c5tn) {
        this.A01 = ffs;
        this.A02 = c5tn;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ParticipantInfo participantInfo;
        FFS ffs = this.A01;
        ThreadNameView threadNameView = ffs.A04;
        C24750yX.A0F(threadNameView);
        C5TN c5tn = this.A02;
        threadNameView.A09(c5tn);
        C136096Zp c136096Zp = ffs.A06;
        if (c136096Zp != null) {
            c136096Zp.A06(this.A00, c5tn);
        }
        ffs.A0A = (c5tn == null || (participantInfo = c5tn.A01) == null) ? null : participantInfo.A0G;
        FFS.A00(this.A00, ffs);
        ThreadNameView threadNameView2 = ffs.A04;
        C24750yX.A0F(threadNameView2);
        CharSequence contentDescription = threadNameView2.getContentDescription();
        TextView textView = ffs.A00;
        if (textView != null) {
            contentDescription = AbstractC165617oR.A0t(ffs.getResources(), contentDescription, textView.getText(), 2132022548);
        }
        C24750yX.A0F(contentDescription);
        ffs.setContentDescription(contentDescription);
    }
}
