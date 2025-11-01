package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.JDb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40410JDb {
    public static final void A00(C09370Kj c09370Kj, MediaResource mediaResource, C137236bs c137236bs, String str, String str2) {
        Uri uriFromFile = Uri.fromFile(c09370Kj);
        C24750yX.A0G(uriFromFile, 0);
        C39288IlM c39288IlM = new C39288IlM();
        c39288IlM.A00 = uriFromFile;
        c39288IlM.A02 = c09370Kj.getName();
        c39288IlM.A01 = mediaResource.A0y;
        c39288IlM.A0A = str2;
        c39288IlM.A09 = str;
        AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c39288IlM, AbstractC147366u7.A00(C0RG.A00), null));
    }
}
