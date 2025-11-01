package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.Jza */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42217Jza implements View.OnClickListener {
    public final /* synthetic */ C39143IhH A00;

    public ViewOnClickListenerC42217Jza(C39143IhH c39143IhH) {
        this.A00 = c39143IhH;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VideoDataSource videoDataSource;
        Uri uri;
        int iA05 = C0DX.A05(1858468311);
        C271918d c271918dA00 = C271918d.A00(115537);
        C39143IhH c39143IhH = this.A00;
        VideoPlayerParams videoPlayerParams = ((AbstractC39178Ihz) c39143IhH).A09;
        if (videoPlayerParams == null || (videoDataSource = videoPlayerParams.A0a) == null || (uri = videoDataSource.A07) == null) {
            C18960nH.A0E("VideoSeekBarAndControlsPlugin", "URI was null for full screen video, so can't save video!");
        } else {
            ((C41996JtR) c271918dA00.get()).A04(AbstractC93734aB.A0B(c39143IhH), uri, c39143IhH.A02, videoPlayerParams.A0u, new C36872Heh(c39143IhH, 12), false);
        }
        C0DX.A0B(1533931687, iA05);
    }
}
