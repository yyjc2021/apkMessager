package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IYQ extends AbstractC37596HtV {
    public final ImageView A00;
    public final FbUserSession A01;
    public final /* synthetic */ C42528KBa A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IYQ(ImageView imageView, FbUserSession fbUserSession, C42528KBa c42528KBa) {
        super(imageView);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = c42528KBa;
        this.A01 = fbUserSession;
        this.A00 = imageView;
    }
}
