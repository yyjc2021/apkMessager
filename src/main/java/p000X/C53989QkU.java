package p000X;

import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.inspiration.model.ClipZoomCropParamsBackup;
import com.facebook.inspiration.model.InspirationFbShortsGallerySelectedMediasModel;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.facebook.inspiration.model.InspirationVideoTemplate;
import com.facebook.inspiration.model.SoundSyncState;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QkU */
/* loaded from: classes10.dex */
public final class C53989QkU {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public InspirationRemixData A07;
    public ClipZoomCropParamsBackup A08;
    public EnumC52171Peb A09;
    public InspirationFbShortsGallerySelectedMediasModel A0A;
    public InspirationVideoSegment A0B;
    public InspirationVideoTemplate A0C;
    public SoundSyncState A0D;
    public MediaData A0E;
    public MusicTrackParams A0F;
    public ImmutableList A0G;
    public ImmutableList A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public String A0K;
    public Set A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;

    public C53989QkU(InterfaceC56078RvS interfaceC56078RvS) {
        this.A0L = AnonymousClass001.A0x();
        C2N6.A06(interfaceC56078RvS);
        if (interfaceC56078RvS instanceof InspirationMultiCaptureState) {
            InspirationMultiCaptureState inspirationMultiCaptureState = (InspirationMultiCaptureState) interfaceC56078RvS;
            this.A0G = inspirationMultiCaptureState.A0G;
            this.A0B = inspirationMultiCaptureState.A0B;
            this.A09 = inspirationMultiCaptureState.A09;
            this.A08 = inspirationMultiCaptureState.A08;
            this.A0F = inspirationMultiCaptureState.A0F;
            this.A0C = inspirationMultiCaptureState.A0C;
            this.A0A = inspirationMultiCaptureState.A0A;
            this.A0M = inspirationMultiCaptureState.A0M;
            this.A00 = inspirationMultiCaptureState.A00;
            this.A0N = inspirationMultiCaptureState.A0N;
            this.A0O = inspirationMultiCaptureState.A0O;
            this.A0H = inspirationMultiCaptureState.A0H;
            A00(this, inspirationMultiCaptureState);
            this.A07 = inspirationMultiCaptureState.A07;
            A01(this, inspirationMultiCaptureState);
            this.A0J = inspirationMultiCaptureState.A0J;
            this.A0L = C18N.A0y(inspirationMultiCaptureState.A0L);
            return;
        }
        InspirationMultiCaptureState inspirationMultiCaptureState2 = (InspirationMultiCaptureState) interfaceC56078RvS;
        this.A0G = inspirationMultiCaptureState2.A0G;
        this.A0B = inspirationMultiCaptureState2.A0B;
        EnumC52171Peb enumC52171PebAaL = interfaceC56078RvS.AaL();
        this.A09 = enumC52171PebAaL;
        C2N6.A07(enumC52171PebAaL, "autoAddMusicPillState");
        if (!this.A0L.contains("autoAddMusicPillState")) {
            HashSet hashSetA0y = C18N.A0y(this.A0L);
            this.A0L = hashSetA0y;
            hashSetA0y.add("autoAddMusicPillState");
        }
        this.A08 = inspirationMultiCaptureState2.A08;
        this.A0F = inspirationMultiCaptureState2.A0F;
        this.A0C = inspirationMultiCaptureState2.A0C;
        this.A0A = inspirationMultiCaptureState2.A0A;
        this.A0M = inspirationMultiCaptureState2.A0M;
        this.A00 = inspirationMultiCaptureState2.A00;
        this.A0N = inspirationMultiCaptureState2.A0N;
        this.A0O = inspirationMultiCaptureState2.A0O;
        ImmutableList immutableList = inspirationMultiCaptureState2.A0H;
        this.A0H = immutableList;
        C2N6.A07(immutableList, "igluEffects");
        A00(this, inspirationMultiCaptureState2);
        A02(interfaceC56078RvS.B9S());
        A01(this, inspirationMultiCaptureState2);
        A03(inspirationMultiCaptureState2.A0J);
    }

    public static void A00(C53989QkU c53989QkU, InspirationMultiCaptureState inspirationMultiCaptureState) {
        c53989QkU.A0P = inspirationMultiCaptureState.A0P;
        c53989QkU.A0Q = inspirationMultiCaptureState.A0Q;
        c53989QkU.A0R = inspirationMultiCaptureState.A0R;
        c53989QkU.A0S = inspirationMultiCaptureState.A0S;
        c53989QkU.A0T = inspirationMultiCaptureState.A0T;
        c53989QkU.A0U = inspirationMultiCaptureState.A0U;
        c53989QkU.A0V = inspirationMultiCaptureState.A0V;
        c53989QkU.A0W = inspirationMultiCaptureState.A0W;
        c53989QkU.A0X = inspirationMultiCaptureState.A0X;
        c53989QkU.A0K = inspirationMultiCaptureState.A0K;
    }

    public static void A01(C53989QkU c53989QkU, InspirationMultiCaptureState inspirationMultiCaptureState) {
        c53989QkU.A01 = inspirationMultiCaptureState.A01;
        c53989QkU.A02 = inspirationMultiCaptureState.A02;
        c53989QkU.A03 = inspirationMultiCaptureState.A03;
        c53989QkU.A0Y = inspirationMultiCaptureState.A0Y;
        c53989QkU.A04 = inspirationMultiCaptureState.A04;
        c53989QkU.A0D = inspirationMultiCaptureState.A0D;
        c53989QkU.A0E = inspirationMultiCaptureState.A0E;
        c53989QkU.A05 = inspirationMultiCaptureState.A05;
        c53989QkU.A06 = inspirationMultiCaptureState.A06;
        c53989QkU.A0I = inspirationMultiCaptureState.A0I;
    }

    public void A02(InspirationRemixData inspirationRemixData) {
        this.A07 = inspirationRemixData;
        C2N6.A07(inspirationRemixData, "remixData");
        if (this.A0L.contains("remixData")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0L);
        this.A0L = hashSetA0y;
        hashSetA0y.add("remixData");
    }

    public void A03(ImmutableList immutableList) {
        this.A0J = immutableList;
        C2N6.A07(immutableList, "videoSegments");
    }

    public C53989QkU() {
        this.A0L = AnonymousClass001.A0x();
        this.A0H = ImmutableList.m410of();
        this.A01 = -1;
        this.A02 = -1;
        this.A03 = -1;
        this.A05 = 0;
        this.A0J = ImmutableList.m410of();
    }
}
