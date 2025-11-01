package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6iD */
/* loaded from: classes4.dex */
public final class C140756iD {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public Uri A0B;
    public Uri A0C;
    public EnumC55022cq A0D;
    public MediaResource A0E;
    public ImmutableList A0F;
    public String A0G;
    public Set A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public C140756iD(VideoAttachment videoAttachment) {
        this.A0H = new HashSet();
        this.A00 = videoAttachment.A00;
        this.A01 = videoAttachment.A01;
        this.A07 = videoAttachment.A07;
        this.A08 = videoAttachment.A08;
        this.A09 = videoAttachment.A09;
        this.A02 = videoAttachment.A02;
        this.A03 = videoAttachment.A03;
        this.A0G = videoAttachment.A0G;
        this.A0I = videoAttachment.A0I;
        this.A0J = videoAttachment.A0J;
        this.A0K = videoAttachment.A0K;
        this.A0L = videoAttachment.A0L;
        this.A04 = videoAttachment.A04;
        this.A0B = videoAttachment.A0B;
        this.A05 = videoAttachment.A05;
        this.A0M = videoAttachment.A0M;
        this.A0N = videoAttachment.A0N;
        this.A0D = videoAttachment.A0D;
        this.A0A = videoAttachment.A0A;
        this.A0C = videoAttachment.A0C;
        this.A0E = videoAttachment.A0E;
        this.A0F = videoAttachment.A0F;
        this.A06 = videoAttachment.A06;
        this.A0H = new HashSet(videoAttachment.A0H);
    }

    @NeverInline
    public void A00(ImmutableList immutableList) {
        this.A0F = immutableList;
        if (immutableList == null) {
            C2N6.A07(immutableList, "videoSources");
            throw C0RU.createAndThrow();
        }
        if (this.A0H.contains("videoSources")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0H);
        this.A0H = hashSet;
        hashSet.add("videoSources");
    }

    @NeverInline
    public C140756iD() {
        this.A0H = new HashSet();
        this.A0G = "";
    }
}
