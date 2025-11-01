package p000X;

import android.content.res.Resources;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.IhO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39148IhO extends AbstractC36482HUz {
    public FbTextView A00;
    public C36480HUx A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) throws Resources.NotFoundException {
        String strA00;
        C24750yX.A0G(c6j9, 0);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (videoPlayerParams != null) {
            int i = videoPlayerParams.A0O;
            int i2 = videoPlayerParams.A0A - videoPlayerParams.A0M;
            if (i2 > 0) {
                i = i2;
            } else if (i <= 0) {
                strA00 = "";
            }
            strA00 = this.A01.A00(i);
        }
        this.A02 = strA00;
        this.A00.setText(strA00);
    }
}
