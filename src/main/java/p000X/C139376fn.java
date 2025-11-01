package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.6fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139376fn {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public InterfaceC165187nV A09;
    public EnumC115975cr A0A;
    public C103414sZ A0B;
    public EnumC139366fm A0C;
    public C131986Jb A0D;
    public Integer A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public final InterfaceC55596RlJ A0O;
    public final InterfaceC165007nB A0P;
    public final Integer A0Q;
    public final String A0R;
    public final String A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;

    public C139376fn(C139376fn c139376fn) {
        this.A0E = C0RG.A00;
        this.A0D = c139376fn.A0D;
        this.A0F = c139376fn.A0F;
        this.A07 = c139376fn.A07;
        this.A02 = c139376fn.A02;
        this.A03 = c139376fn.A03;
        this.A04 = c139376fn.A04;
        this.A00 = c139376fn.A00;
        this.A01 = c139376fn.A01;
        this.A0H = c139376fn.A0H;
        this.A05 = c139376fn.A05;
        this.A0G = c139376fn.A0G;
        this.A0A = c139376fn.A0A;
        this.A0C = c139376fn.A0C;
        this.A0B = c139376fn.A0B;
        this.A0J = c139376fn.A0J;
        this.A0L = c139376fn.A0L;
        this.A0N = c139376fn.A0N;
        this.A08 = c139376fn.A08;
        this.A06 = c139376fn.A06;
        this.A0M = c139376fn.A0M;
        this.A0S = c139376fn.A0S;
        this.A0R = c139376fn.A0R;
        this.A0V = c139376fn.A0V;
        this.A0U = c139376fn.A0U;
        this.A0K = c139376fn.A0K;
        this.A0I = c139376fn.A0I;
        this.A0T = c139376fn.A0T;
        this.A09 = c139376fn.A09;
        this.A0W = c139376fn.A0W;
        this.A0O = c139376fn.A0O;
        this.A0P = c139376fn.A0P;
        this.A0E = c139376fn.A0E;
        this.A0Q = c139376fn.A0Q;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoPrefetchRequest");
        sbA0k.append("\nmCacheKey: ");
        sbA0k.append(this.A0F);
        sbA0k.append("\nmPrefetchOffset: ");
        sbA0k.append(this.A07);
        sbA0k.append("\nmPrefetchBytes: ");
        sbA0k.append(this.A02);
        sbA0k.append("\nmPrefetchSegment: ");
        sbA0k.append(this.A03);
        sbA0k.append("\nmStreamType: ");
        sbA0k.append(this.A04);
        sbA0k.append("\nmQueueBehavior: ");
        sbA0k.append(this.A0C);
        sbA0k.append("\nmAtomSize: ");
        sbA0k.append(this.A00);
        sbA0k.append("\nmBitRate: ");
        sbA0k.append(this.A01);
        sbA0k.append("\nmQualityLabel: ");
        sbA0k.append(this.A0H);
        sbA0k.append("\nmVideoTotalDurationMs: ");
        sbA0k.append(this.A05);
        sbA0k.append("\nmPrefetchSource: ");
        sbA0k.append(this.A0G);
        sbA0k.append("\nmVideoStatus: ");
        sbA0k.append(this.A0A.name());
        AnonymousClass001.A1I(sbA0k, "\nVideoPrefetchRequest.VideoSource");
        AnonymousClass001.A1H(sbA0k, this.A0D);
        sbA0k.append("\nmIsAudioOn: ");
        sbA0k.append(this.A0J);
        sbA0k.append("\nmShouldForceHighPriority: ");
        sbA0k.append(this.A0L);
        sbA0k.append("\nmUserOptedInLowLatency: ");
        sbA0k.append(this.A0N);
        sbA0k.append("\nmStartTimeMs: ");
        sbA0k.append(this.A08);
        sbA0k.append("\nmPrefetchDurationMs: ");
        sbA0k.append(this.A06);
        sbA0k.append("\nmUseHeroBgThread: ");
        sbA0k.append(this.A0M);
        sbA0k.append("\nmTag: ");
        sbA0k.append(this.A0S);
        sbA0k.append("\nmPrefetchingModule: ");
        sbA0k.append(this.A0R);
        sbA0k.append("\nmIsThumbnail: ");
        sbA0k.append(this.A0V);
        sbA0k.append("\nmIsBackgroundPrefetch: ");
        sbA0k.append(this.A0U);
        sbA0k.append("\nmIsFollowUpPrefetch: ");
        sbA0k.append(this.A0K);
        sbA0k.append("\nmDisableFollowUpPrefetch: ");
        sbA0k.append(this.A0I);
        sbA0k.append("\nmEnableForegroundPrefetchQualityExperimentation: ");
        sbA0k.append(this.A0T);
        sbA0k.append("\nmFromNewsFeedStartup: ");
        sbA0k.append(this.A0W);
        sbA0k.append("\nmCustomDataSoruceFactory: ");
        InterfaceC55596RlJ interfaceC55596RlJ = this.A0O;
        String strA0s = StrictModeDI.empty;
        String strA00 = StrictModeDI.empty;
        sbA0k.append(interfaceC55596RlJ != null ? AbstractC93744aC.A0s(interfaceC55596RlJ) : StrictModeDI.empty);
        sbA0k.append("\nmCustomCache: ");
        InterfaceC165007nB interfaceC165007nB = this.A0P;
        if (interfaceC165007nB != null) {
            strA0s = AbstractC93744aC.A0s(interfaceC165007nB);
        }
        sbA0k.append(strA0s);
        sbA0k.append("\nmBytesCalculationOrigin: ");
        Integer num = this.A0E;
        if (num != null) {
            strA00 = C7VA.A00(num);
        }
        sbA0k.append(strA00);
        sbA0k.append("\nmVideoPos: ");
        return AnonymousClass001.A0b(this.A0Q, sbA0k);
    }

    public C139376fn(InterfaceC55596RlJ interfaceC55596RlJ, InterfaceC165187nV interfaceC165187nV, EnumC115975cr enumC115975cr, C103414sZ c103414sZ, EnumC139366fm enumC139366fm, C131986Jb c131986Jb, Integer num, String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, int i4, int i5, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A0D = c131986Jb;
        this.A0F = str;
        this.A07 = j;
        this.A02 = i;
        this.A03 = -1;
        this.A04 = i2;
        this.A00 = i3;
        this.A01 = i4;
        this.A0H = str2;
        this.A05 = i5;
        this.A0G = str3;
        this.A0A = enumC115975cr;
        this.A0C = enumC139366fm;
        this.A0B = c103414sZ;
        this.A0J = true;
        this.A0L = z;
        this.A0N = false;
        this.A08 = j2;
        this.A06 = j3;
        this.A0M = z2;
        this.A0S = str4;
        this.A0R = str5;
        this.A0V = z3;
        this.A0U = z4;
        this.A0K = false;
        this.A0I = z5;
        this.A0T = z6;
        this.A09 = interfaceC165187nV;
        this.A0W = z7;
        this.A0O = interfaceC55596RlJ;
        this.A0P = null;
        this.A0E = num;
        this.A0Q = null;
    }
}
