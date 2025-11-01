package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class JFR {
    public static ImmutableList A00(List list) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            C5VS c5vs = new C5VS();
            c5vs.A0h = sticker.A0E;
            Uri uri = sticker.A08;
            c5vs.A0D = uri;
            c5vs.A03(uri);
            c5vs.A0x = EnumC118355hZ.A05.value;
            c5vs.A02();
            c5vs.A00 = 152;
            c5vs.A04 = 152;
            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
            builderA0x.add((Object) new ExternalMediaGraphQLResult(sticker, null, EnumC39774Iuh.A04, ImmutableList.m411of((Object) mediaResourceA0p), C9YS.A03.value, sticker.A0D));
        }
        return builderA0x.build();
    }
}
