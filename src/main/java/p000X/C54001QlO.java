package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.crossposting.contentcompatibility.model.CrossPostingMetadata;
import com.facebook.inspiration.model.InspirationState;
import com.facebook.inspiration.model.InspirationTTSVoiceType;
import com.facebook.inspiration.model.InspirationTimelineEditorBackupData;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QlO */
/* loaded from: classes10.dex */
public final class C54001QlO {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public CrossPostingMetadata A07;
    public PhY A08;
    public Pdj A09;
    public EnumC52189Peu A0A;
    public PfA A0B;
    public InspirationTTSVoiceType A0C;
    public InspirationTimelineEditorBackupData A0D;
    public InspirationVideoEditingData A0E;
    public EnumC52160Pdn A0F;
    public VideoTrimParams A0G;
    public AudioTrackParams A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public ImmutableList A0K;
    public ImmutableList A0L;
    public ImmutableMap A0M;
    public ImmutableMap A0N;
    public ImmutableMap A0O;
    public Boolean A0P;
    public Integer A0Q;
    public Integer A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public Set A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;

    public C54001QlO(InterfaceC56089Rve interfaceC56089Rve) {
        this.A0d = AnonymousClass001.A0x();
        C2N6.A06(interfaceC56089Rve);
        if (interfaceC56089Rve instanceof InspirationState) {
            InspirationState inspirationState = (InspirationState) interfaceC56089Rve;
            this.A0S = inspirationState.A0S;
            this.A0M = inspirationState.A0M;
            this.A0H = inspirationState.A0H;
            this.A0G = inspirationState.A0G;
            this.A0I = inspirationState.A0I;
            this.A0J = inspirationState.A0J;
            this.A01 = inspirationState.A01;
            this.A02 = inspirationState.A02;
            this.A09 = inspirationState.A09;
            this.A0T = inspirationState.A0T;
            this.A0U = inspirationState.A0U;
            this.A08 = inspirationState.A08;
            this.A0e = inspirationState.A0e;
            this.A0f = inspirationState.A0f;
            A00(this, inspirationState, inspirationState.A0Q);
            this.A0V = inspirationState.A0V;
            this.A0A = inspirationState.A0A;
            this.A03 = inspirationState.A03;
            this.A0K = inspirationState.A0K;
            this.A00 = inspirationState.A00;
            this.A04 = inspirationState.A04;
            this.A11 = inspirationState.A11;
            this.A12 = inspirationState.A12;
            this.A13 = inspirationState.A13;
            this.A14 = inspirationState.A14;
            this.A05 = inspirationState.A05;
            this.A0W = inspirationState.A0W;
            this.A0L = inspirationState.A0L;
            this.A0X = inspirationState.A0X;
            this.A0F = inspirationState.A0F;
            this.A0Y = inspirationState.A0Y;
            this.A0Z = inspirationState.A0Z;
            this.A0a = inspirationState.A0a;
            this.A0D = inspirationState.A0D;
            this.A06 = inspirationState.A06;
            this.A0C = inspirationState.A0C;
            this.A0b = inspirationState.A0b;
            this.A0c = inspirationState.A0c;
            this.A0E = inspirationState.A0E;
            this.A0B = inspirationState.A0B;
            this.A07 = inspirationState.A07;
            this.A0d = C18N.A0y(inspirationState.A0d);
            return;
        }
        InspirationState inspirationState2 = (InspirationState) interfaceC56089Rve;
        this.A0S = inspirationState2.A0S;
        this.A0M = inspirationState2.A0M;
        this.A0H = inspirationState2.A0H;
        this.A0G = inspirationState2.A0G;
        ImmutableList immutableList = inspirationState2.A0I;
        this.A0I = immutableList;
        C2N6.A07(immutableList, "cameraAddYoursTemplateOverlayParams");
        A07(inspirationState2.A0J);
        this.A01 = inspirationState2.A01;
        this.A02 = inspirationState2.A02;
        this.A09 = inspirationState2.A09;
        this.A0T = inspirationState2.A0T;
        A09(inspirationState2.A0U);
        A03(interfaceC56089Rve.ApY());
        this.A0e = inspirationState2.A0e;
        this.A0f = inspirationState2.A0f;
        A00(this, inspirationState2, inspirationState2.A0Q);
        A0A(inspirationState2.A0V);
        A04(interfaceC56089Rve.B1K());
        this.A03 = inspirationState2.A03;
        ImmutableList immutableList2 = inspirationState2.A0K;
        this.A0K = immutableList2;
        C2N6.A07(immutableList2, "musicSuggestionList");
        this.A00 = inspirationState2.A00;
        this.A04 = inspirationState2.A04;
        this.A11 = inspirationState2.A11;
        this.A12 = inspirationState2.A12;
        this.A13 = inspirationState2.A13;
        this.A14 = inspirationState2.A14;
        this.A05 = inspirationState2.A05;
        this.A0W = inspirationState2.A0W;
        A08(inspirationState2.A0L);
        this.A0X = inspirationState2.A0X;
        this.A0F = inspirationState2.A0F;
        this.A0Y = inspirationState2.A0Y;
        this.A0Z = inspirationState2.A0Z;
        this.A0a = inspirationState2.A0a;
        this.A0D = inspirationState2.A0D;
        this.A06 = inspirationState2.A06;
        A06(interfaceC56089Rve.BLK());
        this.A0b = inspirationState2.A0b;
        this.A0c = inspirationState2.A0c;
        this.A0E = inspirationState2.A0E;
        A05(interfaceC56089Rve.BNL());
        this.A07 = inspirationState2.A07;
    }

    public static void A00(C54001QlO c54001QlO, InspirationState inspirationState, Integer num) {
        c54001QlO.A0Q = num;
        c54001QlO.A0R = inspirationState.A0R;
        c54001QlO.A0N = inspirationState.A0N;
        c54001QlO.A0O = inspirationState.A0O;
        c54001QlO.A0g = inspirationState.A0g;
        c54001QlO.A0h = inspirationState.A0h;
        c54001QlO.A0i = inspirationState.A0i;
        c54001QlO.A0j = inspirationState.A0j;
        c54001QlO.A0k = inspirationState.A0k;
        c54001QlO.A0l = inspirationState.A0l;
        c54001QlO.A0m = inspirationState.A0m;
        c54001QlO.A0n = inspirationState.A0n;
        c54001QlO.A0o = inspirationState.A0o;
        c54001QlO.A0p = inspirationState.A0p;
        c54001QlO.A0q = inspirationState.A0q;
        c54001QlO.A0r = inspirationState.A0r;
        c54001QlO.A0s = inspirationState.A0s;
        c54001QlO.A0t = inspirationState.A0t;
        c54001QlO.A0u = inspirationState.A0u;
        c54001QlO.A0v = inspirationState.A0v;
        c54001QlO.A0w = inspirationState.A0w;
        c54001QlO.A0x = inspirationState.A0x;
        c54001QlO.A0y = inspirationState.A0y;
        c54001QlO.A0z = inspirationState.A0z;
        c54001QlO.A10 = inspirationState.A10;
        c54001QlO.A0P = inspirationState.A0P;
    }

    public static void A01(C54001QlO c54001QlO, String str) {
        if (c54001QlO.A0d.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(c54001QlO.A0d);
        c54001QlO.A0d = hashSetA0y;
        hashSetA0y.add(str);
    }

    public final void A02() {
        A03(PhY.A0e);
    }

    public void A03(PhY phY) {
        this.A08 = phY;
        C2N6.A07(phY, "formatMode");
        A01(this, "formatMode");
    }

    public void A04(EnumC52189Peu enumC52189Peu) {
        this.A0A = enumC52189Peu;
        C2N6.A07(enumC52189Peu, "musicSource");
        A01(this, "musicSource");
    }

    public void A05(PfA pfA) {
        this.A0B = pfA;
        C2N6.A07(pfA, "videoLengthState");
        A01(this, "videoLengthState");
    }

    public void A06(InspirationTTSVoiceType inspirationTTSVoiceType) {
        this.A0C = inspirationTTSVoiceType;
        C2N6.A07(inspirationTTSVoiceType, "ttsVoiceType");
        A01(this, "ttsVoiceType");
    }

    public void A07(ImmutableList immutableList) {
        this.A0J = immutableList;
        C2N6.A07(immutableList, "cameraMovableOverlayParams");
    }

    public void A08(ImmutableList immutableList) {
        this.A0L = immutableList;
        C2N6.A07(immutableList, "taggedPeopleBackup");
    }

    public void A09(String str) {
        this.A0U = str;
        C2N6.A07(str, "formatChangeReason");
    }

    public void A0A(String str) {
        this.A0V = str;
        C2N6.A07(str, "musicEditingEntry");
    }

    public C54001QlO() {
        this.A0d = AnonymousClass001.A0x();
        this.A0I = ImmutableList.m410of();
        this.A0J = ImmutableList.m410of();
        this.A02 = 0;
        this.A0U = XplatRemoteAsset.UNKNOWN;
        this.A0V = XplatRemoteAsset.UNKNOWN;
        this.A0K = ImmutableList.m410of();
        this.A00 = 1.0f;
        this.A0L = ImmutableList.m410of();
        this.A06 = 0;
    }
}
