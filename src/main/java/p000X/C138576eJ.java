package p000X;

import android.content.Context;
import com.facebook.messaging.threadview.messagelist.item.video.duration.ThreadViewVideoDurationInfoButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.6eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138576eJ extends AbstractC36482HUz {
    public final ThreadViewVideoDurationInfoButton A00;

    public C138576eJ(Context context) {
        super(context, null, 0);
        A0D(C01932._name_removed__res_0x7f1e0590);
        this.A00 = (ThreadViewVideoDurationInfoButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1021);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "ThreadViewVideoInfoButtonPlugin";
    }
}
