package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.7VL */
/* loaded from: classes4.dex */
public abstract class C7VL {
    public static final ImmutableList A00(FbUserSession fbUserSession, List list, boolean z) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it);
            C24750yX.A0G(mediaResourceA0q, 2);
            C5VO c5vo = mediaResourceA0q.A0R;
            String strA03 = C24750yX.A03(mediaResourceA0q.A0G);
            Uri uri = mediaResourceA0q.A0F;
            if (z) {
                ConcurrentHashMap concurrentHashMap = ((C200089dB) C1C7.A05(fbUserSession, 69573)).A01;
                if (c5vo == C5VO.A0I && (uri = (Uri) concurrentHashMap.get(strA03)) != null) {
                    long size = concurrentHashMap.size();
                    C1BN.A0A();
                    if (size > C18N.A0B(C1CO.A08(), 36598885213213404L)) {
                        concurrentHashMap.remove(strA03);
                    }
                }
            }
            ExifOrientation exifOrientation = mediaResourceA0q.A0H;
            if (exifOrientation == ExifOrientation.A0A) {
                exifOrientation = ExifOrientation.A04;
            }
            C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
            c5vsA01.A0F = uri;
            c5vsA01.A04(exifOrientation);
            builder.add((Object) AbstractC93734aB.A0p(c5vsA01));
        }
        return C1C4.A01(builder);
    }
}
