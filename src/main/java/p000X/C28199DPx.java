package p000X;

import com.facebook.messaging.rtc.links.blocked.JoiningCallWithBlockedUserDialogFragment;

/* renamed from: X.DPx */
/* loaded from: classes6.dex */
public final class C28199DPx implements E86 {
    public final /* synthetic */ JoiningCallWithBlockedUserDialogFragment A00;

    public C28199DPx(JoiningCallWithBlockedUserDialogFragment joiningCallWithBlockedUserDialogFragment) {
        this.A00 = joiningCallWithBlockedUserDialogFragment;
    }

    @Override // p000X.E86
    public void onCancel() {
        JoiningCallWithBlockedUserDialogFragment joiningCallWithBlockedUserDialogFragment = this.A00;
        joiningCallWithBlockedUserDialogFragment.A0z();
        E86 e86 = joiningCallWithBlockedUserDialogFragment.A02;
        if (e86 != null) {
            e86.onCancel();
        }
    }
}
