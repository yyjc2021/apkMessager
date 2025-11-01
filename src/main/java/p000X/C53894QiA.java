package p000X;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiA */
/* loaded from: classes10.dex */
public final class C53894QiA {
    public static final ImmutableSet A04;
    public final C0NH A00;
    public final QEW A01;
    public final C53886Qi0 A02;
    public final C53968Qk4 A03;

    static {
        ImmutableSet immutableSetA05 = ImmutableSet.A05("audio/3gpp", "audio/amr-wb", "audio/mp4a-latm", "audio/vorbis");
        C24750yX.A0C(immutableSetA05);
        A04 = immutableSetA05;
    }

    public C53894QiA() {
        C53968Qk4 c53968Qk4 = (C53968Qk4) C272118f.A01(148400);
        C0NH c0nhA0O = C18P.A0O();
        C53886Qi0 c53886Qi0 = (C53886Qi0) AbstractC272018e.A05(148404);
        QEW qew = (QEW) AbstractC272018e.A05(148402);
        this.A03 = c53968Qk4;
        this.A00 = c0nhA0O;
        this.A02 = c53886Qi0;
        this.A01 = qew;
    }

    public static final String A00(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C52542PpB) it.next()).A02);
        }
        return AbstractC10760Rg.A0E(list.size(), " tracks: ", new Joiner(", ").join(arrayListA0t));
    }

    public final C52542PpB A01(MediaExtractor mediaExtractor) throws FFN, FFO {
        Object next;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            C24750yX.A0C(trackFormat);
            String strA0q = AbstractC50863Ofy.A0q(trackFormat);
            if (strA0q == null) {
                throw AnonymousClass001.A0O();
            }
            if (C24750yX.A0W("video/", 1, strA0q)) {
                C52542PpB c52542PpB = new C52542PpB();
                c52542PpB.A02 = strA0q;
                c52542PpB.A01 = trackFormat;
                c52542PpB.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52542PpB);
            }
        }
        if (arrayListA0t.isEmpty()) {
            throw new FFO();
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C53968Qk4.A01(((C52542PpB) next).A02)) {
                break;
            }
        }
        C52542PpB c52542PpB2 = (C52542PpB) next;
        if (c52542PpB2 == null) {
            throw new FFN(AbstractC50864Ofz.A16("Unsupported video codec. Contained ", A00(arrayListA0t)));
        }
        if (arrayListA0t.size() > 1) {
            this.A00.DBI("VideoTrackExtractor_multiple_video_tracks", A00(arrayListA0t));
        }
        return c52542PpB2;
    }
}
