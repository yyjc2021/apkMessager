package p000X;

import com.facebook.composer.camera.logging.InspirationLoggingInfo;
import com.facebook.composer.focuspoint.model.ComposerFocusPoint;
import com.facebook.composer.media.AiComposerMediaAttachmentData;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.media.ComposerMediaLinkedReelMetaData;
import com.facebook.composer.media.ComposerMediaMetaAiImagineMetaData;
import com.facebook.composer.media.ComposerMediaOverlayData;
import com.facebook.composer.mediaeffect.model.CreativeFactoryEditingData;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.analytics.mediaaccuracy.model.MediaAccuracyMediaTranscodeParams;
import com.facebook.inspiration.model.InspirationGenAIMediaUploadInfo;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.ipc.composer.model.ComposerAffiliateLinksData;
import com.facebook.ipc.composer.model.ComposerCreatorStorefrontData;
import com.facebook.ipc.composer.model.ComposerExternalAudioUsageData;
import com.facebook.ipc.composer.model.ComposerVideoPollData;
import com.facebook.ipc.inspiration.model.InspirationEditingData;
import com.facebook.ipc.inspiration.model.InspirationMediaState;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.video.creativeediting.model.VideoCreativeEditingData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QjA */
/* loaded from: classes10.dex */
public final class C53931QjA {
    public int A00;
    public InspirationLoggingInfo A01;
    public ComposerFocusPoint A02;
    public AiComposerMediaAttachmentData A03;
    public ComposerMediaLinkedReelMetaData A04;
    public ComposerMediaMetaAiImagineMetaData A05;
    public ComposerMediaOverlayData A06;
    public CreativeFactoryEditingData A07;
    public GraphQLTextWithEntities A08;
    public MediaAccuracyMediaTranscodeParams A09;
    public Pg8 A0A;
    public InspirationGenAIMediaUploadInfo A0B;
    public InspirationMultiCaptureState A0C;
    public ComposerAffiliateLinksData A0D;
    public ComposerCreatorStorefrontData A0E;
    public ComposerExternalAudioUsageData A0F;
    public ComposerVideoPollData A0G;
    public InspirationEditingData A0H;
    public InspirationMediaState A0I;
    public MediaData A0J;
    public CreativeEditingData A0K;
    public SDY A0L;
    public VideoCreativeEditingData A0M;
    public ImmutableList A0N;
    public ImmutableList A0O;
    public ImmutableList A0P;
    public ImmutableList A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public ImmutableList A0T;
    public ImmutableMap A0U;
    public Boolean A0V;
    public Boolean A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public String A0g;
    public String A0h;
    public String A0i;
    public Set A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;

    public C53931QjA(ComposerMedia composerMedia) {
        this.A0j = AnonymousClass001.A0x();
        C2N6.A06(composerMedia);
        this.A0X = composerMedia.A0X;
        this.A0D = composerMedia.A0D;
        this.A03 = composerMedia.A03;
        this.A0Y = composerMedia.A0Y;
        this.A0V = composerMedia.A0V;
        this.A0Z = composerMedia.A0Z;
        this.A0a = composerMedia.A0a;
        this.A08 = composerMedia.A08;
        this.A0W = composerMedia.A0W;
        this.A0N = composerMedia.A0N;
        this.A0K = composerMedia.A0K;
        this.A07 = composerMedia.A07;
        this.A0E = composerMedia.A0E;
        this.A0b = composerMedia.A0b;
        this.A0U = composerMedia.A0U;
        this.A0O = composerMedia.A0O;
        this.A0k = composerMedia.A0k;
        this.A0l = composerMedia.A0l;
        this.A0F = composerMedia.A0F;
        this.A02 = composerMedia.A02;
        this.A0B = composerMedia.A0B;
        this.A0c = composerMedia.A0c;
        this.A00 = composerMedia.A00;
        this.A05 = composerMedia.A05;
        this.A0H = composerMedia.A0H;
        this.A01 = composerMedia.A01;
        this.A0I = composerMedia.A0I;
        this.A0C = composerMedia.A0C;
        this.A0m = composerMedia.A0m;
        this.A0n = composerMedia.A0n;
        this.A0o = composerMedia.A0o;
        this.A0A = composerMedia.A0A;
        this.A04 = composerMedia.A04;
        this.A0d = composerMedia.A0d;
        this.A09 = composerMedia.A09;
        this.A0J = composerMedia.A0J;
        this.A0e = composerMedia.A0e;
        this.A06 = composerMedia.A06;
        this.A0f = composerMedia.A0f;
        this.A0P = composerMedia.A0P;
        this.A0g = composerMedia.A0g;
        this.A0L = composerMedia.A0L;
        this.A0Q = composerMedia.A0Q;
        this.A0h = composerMedia.A0h;
        this.A0R = composerMedia.A0R;
        this.A0S = composerMedia.A0S;
        this.A0M = composerMedia.A0M;
        this.A0T = composerMedia.A0T;
        this.A0G = composerMedia.A0G;
        this.A0i = composerMedia.A0i;
        this.A0j = C18N.A0y(composerMedia.A0j);
    }

    public static ComposerMedia A00(C53931QjA c53931QjA, C53925Qj2 c53925Qj2) {
        c53931QjA.A0H = new InspirationEditingData(c53925Qj2);
        return new ComposerMedia(c53931QjA);
    }

    public void A01(GraphQLTextWithEntities graphQLTextWithEntities) {
        this.A08 = graphQLTextWithEntities;
        C2N6.A07(graphQLTextWithEntities, "caption");
        if (this.A0j.contains("caption")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0j);
        this.A0j = hashSetA0y;
        hashSetA0y.add("caption");
    }

    public void A02(MediaData mediaData) {
        this.A0J = mediaData;
        C2N6.A07(mediaData, "mediaData");
        if (this.A0j.contains("mediaData")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0j);
        this.A0j = hashSetA0y;
        hashSetA0y.add("mediaData");
    }

    public void A03(ImmutableList immutableList) {
        this.A0P = immutableList;
        C2N6.A07(immutableList, "redoStack");
    }

    public void A04(ImmutableList immutableList) {
        this.A0R = immutableList;
        C2N6.A07(immutableList, "undoStack");
    }

    public C53931QjA() {
        this.A0j = AnonymousClass001.A0x();
        this.A0N = ImmutableList.m410of();
        this.A0U = RegularImmutableMap.A03;
        this.A0O = ImmutableList.m410of();
        this.A0P = ImmutableList.m410of();
        this.A0Q = ImmutableList.m410of();
        this.A0R = ImmutableList.m410of();
        this.A0S = ImmutableList.m410of();
        this.A0T = ImmutableList.m410of();
        this.A0i = "standard";
    }
}
