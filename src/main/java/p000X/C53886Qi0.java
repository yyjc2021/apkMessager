package p000X;

import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.facebook.ffmpeg.FFMpegMediaFormat;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qi0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53886Qi0 {
    public static final ImmutableSet A01;
    public static final ImmutableSet A02;
    public final C273418w A00 = AbstractC165607oQ.A0O();

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03("video/avc", "video/mp4");
        C24750yX.A0C(immutableSetA03);
        A02 = immutableSetA03;
        ImmutableSet immutableSetA05 = ImmutableSet.A05("audio/3gpp", "audio/amr-wb", "audio/mp4a", "audio/vorbis");
        C24750yX.A0C(immutableSetA05);
        A01 = immutableSetA05;
    }

    public static final String A00(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C52543PpC) it.next()).A02);
        }
        return AbstractC10760Rg.A0E(list.size(), " tracks: ", new Joiner(", ").join(arrayListA0t));
    }

    public final C52543PpC A01(FFMpegMediaDemuxer fFMpegMediaDemuxer) throws C79443ma {
        Object next;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int trackCount = fFMpegMediaDemuxer.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            FFMpegMediaFormat trackFormat = fFMpegMediaDemuxer.getTrackFormat(i);
            String strA0c = AnonymousClass001.A0c("mime", trackFormat.mMap);
            if (strA0c != null && C24750yX.A0W("audio/", 1, strA0c)) {
                C52543PpC c52543PpC = new C52543PpC();
                c52543PpC.A02 = strA0c;
                c52543PpC.A01 = trackFormat;
                c52543PpC.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52543PpC);
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (A01.contains(((C52543PpC) next).A02)) {
                break;
            }
        }
        C52543PpC c52543PpC2 = (C52543PpC) next;
        if (c52543PpC2 == null) {
            throw new C79443ma(AbstractC10760Rg.A0Z("Unsupported audio codec. Contained ", A00(arrayListA0t)));
        }
        if (arrayListA0t.size() > 1) {
            C273418w.A06(this.A00).DBI("FFMpegBasedVideoTrackExtractor_multiple_audio_tracks", A00(arrayListA0t));
        }
        return c52543PpC2;
    }
}
