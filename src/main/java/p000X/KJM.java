package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;

/* loaded from: classes8.dex */
public final class KJM implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C7Sw A01;
    public final /* synthetic */ C137236bs A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public KJM(FbUserSession fbUserSession, C7Sw c7Sw, C137236bs c137236bs, String str, String str2) {
        this.A01 = c7Sw;
        this.A00 = fbUserSession;
        this.A02 = c137236bs;
        this.A03 = str;
        this.A04 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        MediaResource mediaResource;
        C09370Kj c09370KjA00;
        List list = (List) obj;
        if (list == null || (mediaResource = (MediaResource) C18N.A0p(list)) == null || (c09370KjA00 = this.A01.A00(mediaResource)) == null) {
            return;
        }
        AbstractC40410JDb.A00(c09370KjA00, mediaResource, this.A02, this.A03, this.A04);
    }
}
