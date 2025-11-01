package p000X;

import com.facebook.proxygen.TraceFieldType;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes7.dex */
public final class HLD extends C0RQ implements Function1 {
    public static final HLD A00 = new HLD();

    public HLD() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C51137Okl c51137Okl = (C51137Okl) obj;
        C24750yX.A0G(c51137Okl, 0);
        C17700kr c17700kr = C17700kr.A00;
        C5IY c5iy = C5IY.A01;
        SerialDescriptor serialDescriptor = C5IY.A00;
        c51137Okl.A00("id", c17700kr, serialDescriptor);
        C5IV c5iv = C5IV.A01;
        SerialDescriptor serialDescriptor2 = C5IV.A00;
        c51137Okl.A00("songTitle", c17700kr, serialDescriptor2);
        c51137Okl.A00("songArtist", c17700kr, serialDescriptor2);
        c51137Okl.A00("coverArtworkUrl", c17700kr, serialDescriptor2);
        c51137Okl.A00("coverArtworkLargeUrl", c17700kr, AbstractC53297QAy.A00(c5iv).getDescriptor());
        c51137Okl.A00("downloadUrl", c17700kr, serialDescriptor2);
        c51137Okl.A00("highlightTimeMs1", c17700kr, AbstractC53297QAy.A00(c5iy).getDescriptor());
        c51137Okl.A00("highlightTimeMs2", c17700kr, AbstractC53297QAy.A00(c5iy).getDescriptor());
        c51137Okl.A00("highlightTimeMs3", c17700kr, AbstractC53297QAy.A00(c5iy).getDescriptor());
        c51137Okl.A00(TraceFieldType.Duration, c17700kr, serialDescriptor);
        c51137Okl.A00("browseSessionId", c17700kr, serialDescriptor2);
        SerialDescriptor serialDescriptor3 = C55081RZu.A00;
        c51137Okl.A00("songIsExplicit", c17700kr, serialDescriptor3);
        c51137Okl.A00("songHasLyrics", c17700kr, serialDescriptor3);
        c51137Okl.A00("alacornSessionId", c17700kr, AbstractC53297QAy.A00(c5iv).getDescriptor());
        c51137Okl.A00("songIsFromSearch", c17700kr, serialDescriptor3);
        return C0Es.A00;
    }
}
