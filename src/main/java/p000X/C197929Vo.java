package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FacebookProgressCircleView;
import java.util.concurrent.Future;

/* renamed from: X.9Vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197929Vo extends CustomFrameLayout {
    public C4EB A00;
    public C273418w A01;
    public C273418w A02;
    public MediaResource A03;
    public FacebookProgressCircleView A04;
    public Future A05;

    public static final boolean A00(Intent intent, C197929Vo c197929Vo) {
        MediaResource mediaResource;
        MediaResource mediaResource2;
        Uri uri;
        MediaResource mediaResource3 = (MediaResource) intent.getParcelableExtra("resource");
        return (mediaResource3 == null || (mediaResource = mediaResource3.A0S) == null || (mediaResource2 = c197929Vo.A03) == null || (uri = mediaResource2.A0G) == null || !C24750yX.areEqual(mediaResource.A0G, uri)) ? false : true;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(843424270);
        super.onAttachedToWindow();
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.Cm1();
        }
        C0DX.A0C(896278954, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(105367765);
        super.onDetachedFromWindow();
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0DX.A0C(-610927115, iA06);
    }
}
