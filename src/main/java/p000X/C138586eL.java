package p000X;

import android.content.Context;
import com.facebook.messaging.threadview.messagelist.item.video.uploadprogress.ThreadViewVideoUploadProgressText;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.6eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138586eL extends AbstractC36482HUz {
    public final ThreadViewVideoUploadProgressText A00;

    public C138586eL(Context context) {
        super(context, null, 0);
        A0D(C01932._name_removed__res_0x7f1e05c9);
        this.A00 = (ThreadViewVideoUploadProgressText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1029);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "ThreadViewVideoUploadProgressTextPlugin";
    }
}
