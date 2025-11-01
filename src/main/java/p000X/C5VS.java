package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaSourceAttributionData;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.model.ProgressiveJpegResult;
import com.facebook.p116ui.media.attachments.model.VideoTranscodeParams;
import com.facebook.p116ui.media.attachments.model.music.MusicMetaData;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.spherical.photo.metadata.SphericalPhotoMetadata;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.5VS */
/* loaded from: classes4.dex */
public final class C5VS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public RectF A0C;
    public Uri A0D;
    public Uri A0E;
    public Uri A0F;
    public Uri A0G;
    public ExifOrientation A0H;
    public MemoryShareMetadata A0I;
    public ContentAppAttribution A0J;
    public ThreadKey A0K;
    public MusicData A0L;
    public SphericalPhotoMetadata A0M;
    public AnimatedMediaPreprocessData A0N;
    public C5VV A0O;
    public C5VT A0P;
    public EnumC113715Vc A0Q;
    public C5VO A0R;
    public MediaResource A0S;
    public MediaSourceAttributionData A0T;
    public MediaUploadResult A0U;
    public ProgressiveJpegResult A0V;
    public VideoTranscodeParams A0W;
    public MusicMetaData A0X;
    public MediaResourceCameraPosition A0Y;
    public MediaResourceSendSource A0Z;
    public WaveformData A0a;
    public HighlightsTabMetadata A0b;
    public WearablesAttributionMessageMetadata A0c;
    public Float A0d;
    public Integer A0e;
    public Integer A0f;
    public Integer A0g;
    public String A0h;
    public String A0i;
    public String A0j;
    public String A0k;
    public String A0l;
    public String A0m;
    public String A0n;
    public String A0o;
    public String A0p;
    public String A0q;
    public String A0r;
    public String A0s;
    public String A0t;
    public String A0u;
    public String A0v;
    public String A0w;
    public String A0x;
    public String A0y;
    public String A0z;
    public String A10;
    public String A11;
    public String A12;
    public Map A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;
    public boolean A1D;
    public boolean A1E;
    public boolean A1F;

    public C5VS() {
        Uri uri = Uri.EMPTY;
        C24750yX.A0D(uri);
        this.A0G = uri;
        this.A0P = C5VT.A0S;
        this.A0O = C5VV.A04;
        this.A0H = ExifOrientation.A0A;
        this.A0C = MediaResource.A1G;
        this.A02 = -1;
        this.A01 = -2;
        this.A06 = -1L;
        this.A05 = -1L;
        this.A0l = "";
        this.A0Z = MediaResourceSendSource.A03;
        this.A0Y = MediaResourceCameraPosition.A01;
        this.A0Q = EnumC113715Vc.A03;
        this.A0A = LocationComponentOptions.STALE_STATE_DELAY_MS;
    }

    @NeverInline
    public static C5VS A00() {
        Comparator comparator = MediaResource.A1H;
        return new C5VS();
    }

    public static C5VS A01(MediaResource mediaResource) {
        C5VS c5vs = new C5VS();
        c5vs.A08(mediaResource);
        return c5vs;
    }

    public final void A02() {
        A07(C5VO.A0G);
    }

    public final void A03(Uri uri) {
        C24750yX.A0G(uri, 0);
        this.A0G = uri;
    }

    public final void A04(ExifOrientation exifOrientation) {
        C24750yX.A0G(exifOrientation, 0);
        this.A0H = exifOrientation;
    }

    public final void A05(C5VV c5vv) {
        C24750yX.A0G(c5vv, 0);
        this.A0O = c5vv;
    }

    @Deprecated(message = " prefer using [sendSource] and [setSendSource(MediaResourceSendSource)]")
    public final void A06(C5VT c5vt) {
        C24750yX.A0G(c5vt, 0);
        this.A0P = c5vt;
    }

    @NeverInline
    public final void A07(C5VO c5vo) {
        C24750yX.A0G(c5vo, 0);
        this.A0R = c5vo;
    }

    public final void A08(MediaResource mediaResource) {
        C24750yX.A0G(mediaResource, 0);
        this.A09 = mediaResource.A09;
        A07(mediaResource.A0R);
        A03(mediaResource.A0G);
        this.A0S = mediaResource.A0S;
        this.A08 = mediaResource.A08;
        this.A04 = mediaResource.A04;
        this.A00 = mediaResource.A00;
        this.A03 = mediaResource.A03;
        A06(mediaResource.A0P);
        this.A0f = mediaResource.A0g;
        this.A0v = mediaResource.A0w;
        this.A0u = mediaResource.A0v;
        this.A0i = mediaResource.A0j;
        this.A0t = mediaResource.A0u;
        A05(mediaResource.A0O);
        A04(mediaResource.A0H);
        this.A17 = mediaResource.A17;
        this.A0E = mediaResource.A0E;
        this.A0g = mediaResource.A0h;
        this.A0z = mediaResource.A10;
        this.A0y = mediaResource.A0z;
        this.A0K = mediaResource.A0K;
        this.A0x = mediaResource.A0y;
        this.A07 = mediaResource.A07;
        this.A0r = mediaResource.A0s;
        this.A0F = mediaResource.A0F;
        this.A0V = mediaResource.A0V;
        this.A0C = mediaResource.A0C;
        this.A1C = mediaResource.A18;
        this.A1F = mediaResource.A1F;
        this.A02 = mediaResource.A02;
        this.A01 = mediaResource.A01;
        this.A0U = mediaResource.A0U;
        this.A15 = mediaResource.A14;
        ImmutableMap immutableMap = mediaResource.A0d;
        Map map = this.A13;
        if (map != null) {
            map.clear();
        }
        if (immutableMap != null && !immutableMap.isEmpty()) {
            Map map2 = this.A13;
            if (map2 == null) {
                map2 = new HashMap();
                this.A13 = map2;
            }
            map2.putAll(immutableMap);
        }
        this.A0J = mediaResource.A0J;
        this.A0D = mediaResource.A0D;
        this.A1A = mediaResource.A1A;
        this.A06 = mediaResource.A06;
        this.A05 = mediaResource.A05;
        this.A18 = mediaResource.A1C;
        this.A1B = mediaResource.A1B;
        String str = mediaResource.A0m;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0l = str;
        this.A0o = mediaResource.A0p;
        A09(mediaResource.A0Z);
        MediaResourceCameraPosition mediaResourceCameraPosition = mediaResource.A0Y;
        C24750yX.A0G(mediaResourceCameraPosition, 0);
        this.A0Y = mediaResourceCameraPosition;
        this.A0m = mediaResource.A0n;
        EnumC113715Vc enumC113715Vc = mediaResource.A0Q;
        C24750yX.A0G(enumC113715Vc, 0);
        this.A0Q = enumC113715Vc;
        this.A0M = mediaResource.A0M;
        this.A1E = mediaResource.A1E;
        this.A10 = mediaResource.A11;
        this.A0k = mediaResource.A0l;
        this.A0w = mediaResource.A0x;
        this.A0N = mediaResource.A0N;
        this.A0L = mediaResource.A0L;
        this.A0B = mediaResource.A0B;
        this.A0A = mediaResource.A0A;
        this.A0X = mediaResource.A0X;
        this.A0a = mediaResource.A0a;
        this.A0e = mediaResource.A0f;
        this.A12 = mediaResource.A13;
        this.A0h = mediaResource.A0i;
        this.A0s = mediaResource.A0t;
        this.A16 = mediaResource.A16;
        this.A19 = mediaResource.A19;
        this.A1D = mediaResource.A1D;
        this.A0I = mediaResource.A0I;
        this.A0n = mediaResource.A0o;
        this.A0T = mediaResource.A0T;
        this.A14 = mediaResource.A15;
        this.A0W = mediaResource.A0W;
        this.A11 = mediaResource.A12;
    }

    public final void A09(MediaResourceSendSource mediaResourceSendSource) {
        C24750yX.A0G(mediaResourceSendSource, 0);
        this.A0Z = mediaResourceSendSource;
    }

    public final void A0A(String str, String str2) {
        C24750yX.A0G(str2, 1);
        Map mapA0w = this.A13;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
            this.A13 = mapA0w;
        }
        mapA0w.put(str, str2);
    }
}
