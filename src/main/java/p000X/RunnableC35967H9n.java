package p000X;

import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;

/* renamed from: X.H9n, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35967H9n implements Runnable {
    public static final String __redex_internal_original_name = "ThreadNameSettingDialogFragment$afterSaveDetailsError$1";
    public final /* synthetic */ ThreadNameSettingDialogFragment A00;

    public RunnableC35967H9n(ThreadNameSettingDialogFragment threadNameSettingDialogFragment) {
        this.A00 = threadNameSettingDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadNameSettingDialogFragment threadNameSettingDialogFragment = this.A00;
        C125865w9 c125865w9 = threadNameSettingDialogFragment.A03;
        if (c125865w9 == null) {
            C24750yX.A0O("errorDialogs");
            throw C0RU.createAndThrow();
        }
        GD1 gd1 = new GD1(AbstractC93744aC.A05(threadNameSettingDialogFragment));
        gd1.A05 = AbstractC22360AkL.A0q(threadNameSettingDialogFragment.requireContext());
        gd1.A00(2132023187);
        gd1.A02 = GUS.A00(threadNameSettingDialogFragment, 18);
        GRP.A01(gd1, c125865w9);
    }
}
