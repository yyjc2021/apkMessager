package p000X;

import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EDU implements InterfaceC36414HRo {
    public static volatile C31743Eri A0E;
    public static volatile C31744Erj A0F;
    public static volatile EnumC32435FKc A0G;
    public static volatile EDW A0H;
    public static volatile BRW A0I;
    public static volatile HighlightsTabFeedLoaderState A0J;
    public static volatile EDS A0K;
    public static volatile AnonymousClass644 A0L;
    public static volatile C23916BQt A0M;
    public static volatile EE0 A0N;
    public static volatile C31766EsG A0O;
    public static volatile ImmutableList A0P;
    public static volatile List A0Q;
    public final C31743Eri A00;
    public final C31744Erj A01;
    public final EnumC32435FKc A02;
    public final EDW A03;
    public final BRW A04;
    public final HighlightsTabFeedLoaderState A05;
    public final EDS A06;
    public final AnonymousClass644 A07;
    public final C23916BQt A08;
    public final EE0 A09;
    public final C31766EsG A0A;
    public final ImmutableList A0B;
    public final List A0C;
    public final Set A0D;

    public EDU(EDV edv) {
        this.A02 = edv.A02;
        this.A06 = edv.A06;
        this.A0B = edv.A0B;
        this.A05 = edv.A05;
        this.A04 = edv.A04;
        this.A09 = edv.A09;
        this.A0A = edv.A0A;
        this.A07 = edv.A07;
        this.A03 = edv.A03;
        this.A0C = edv.A0C;
        this.A08 = edv.A08;
        this.A00 = edv.A00;
        this.A01 = edv.A01;
        this.A0D = Collections.unmodifiableSet(edv.A0D);
    }

    public static EDU A00(EDV edv, String str) {
        EDV.A00(edv, str);
        return new EDU(edv);
    }

    public static void A01(C30222EDt c30222EDt, EDV edv, String str) {
        EDV.A00(edv, str);
        C30222EDt.A01(c30222EDt, new EDU(edv));
    }

    @Override // p000X.InterfaceC36414HRo
    public EnumC32435FKc AXO() {
        if (this.A0D.contains("activeNowLoaderState")) {
            return this.A02;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = EnumC32435FKc.A03;
                }
            }
        }
        return A0G;
    }

    @Override // p000X.InterfaceC36414HRo
    public EDS AiC() {
        if (this.A0D.contains("currentlyAndRecentlyActiveEntities")) {
            return this.A06;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    EDS eds = EDS.A03;
                    C24750yX.A0D(eds);
                    A0K = eds;
                }
            }
        }
        return A0K;
    }

    @Override // p000X.InterfaceC36414HRo
    public ImmutableList Ari() {
        if (this.A0D.contains("highlightsPymkResult")) {
            return this.A0B;
        }
        if (A0P == null) {
            synchronized (this) {
                if (A0P == null) {
                    A0P = C18N.A0c();
                }
            }
        }
        return A0P;
    }

    @Override // p000X.InterfaceC36414HRo
    public HighlightsTabFeedLoaderState Arj() {
        if (this.A0D.contains("highlightsTabFeedLoaderState")) {
            return this.A05;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = new HighlightsTabFeedLoaderState(C18N.A0g(), C0RG.A00);
                }
            }
        }
        return A0J;
    }

    @Override // p000X.InterfaceC36414HRo
    public BRW Ark() {
        if (this.A0D.contains("highlightsTabFeedResult")) {
            return this.A04;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = BRW.A01;
                }
            }
        }
        return A0I;
    }

    @Override // p000X.InterfaceC36414HRo
    public EE0 Aw2() {
        if (this.A0D.contains("lifeEventsLoaderState")) {
            return this.A09;
        }
        if (A0N == null) {
            synchronized (this) {
                if (A0N == null) {
                    A0N = EE0.A04;
                }
            }
        }
        return A0N;
    }

    @Override // p000X.InterfaceC36414HRo
    public C31766EsG Aw3() {
        if (this.A0D.contains("lifeEventsResult")) {
            return this.A0A;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = C31766EsG.A02;
                }
            }
        }
        return A0O;
    }

    @Override // p000X.InterfaceC36414HRo
    public AnonymousClass644 B13() {
        if (this.A0D.contains("montageListResult")) {
            return this.A07;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = AnonymousClass644.A02;
                }
            }
        }
        return A0L;
    }

    @Override // p000X.InterfaceC36414HRo
    public EDW B14() {
        if (this.A0D.contains("montageLoaderState")) {
            return this.A03;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = EDW.A04;
                }
            }
        }
        return A0H;
    }

    @Override // p000X.InterfaceC36414HRo
    public List B2R() {
        if (this.A0D.contains("notes")) {
            return this.A0C;
        }
        if (A0Q == null) {
            synchronized (this) {
                if (A0Q == null) {
                    A0Q = C17700kr.A00;
                }
            }
        }
        return A0Q;
    }

    @Override // p000X.InterfaceC36414HRo
    public C23916BQt B92() {
        if (this.A0D.contains("recommendedPublicChannelsResult")) {
            return this.A08;
        }
        if (A0M == null) {
            synchronized (this) {
                if (A0M == null) {
                    A0M = C23916BQt.A01;
                }
            }
        }
        return A0M;
    }

    @Override // p000X.InterfaceC36414HRo
    public C31743Eri BL4() {
        if (this.A0D.contains("trendingChannelsResult")) {
            return this.A00;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = C31743Eri.A01;
                }
            }
        }
        return A0E;
    }

    @Override // p000X.InterfaceC36414HRo
    public C31744Erj BL5() {
        if (this.A0D.contains("trendingCommunitiesResult")) {
            return this.A01;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C31744Erj.A01;
                }
            }
        }
        return A0F;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EDU) {
                EDU edu = (EDU) obj;
                if (AXO() != edu.AXO() || !C24750yX.areEqual(AiC(), edu.AiC()) || !C24750yX.areEqual(Ari(), edu.Ari()) || !C24750yX.areEqual(Arj(), edu.Arj()) || !C24750yX.areEqual(Ark(), edu.Ark()) || Aw2() != edu.Aw2() || !C24750yX.areEqual(Aw3(), edu.Aw3()) || !C24750yX.areEqual(B13(), edu.B13()) || B14() != edu.B14() || !C24750yX.areEqual(B2R(), edu.B2R()) || !C24750yX.areEqual(B92(), edu.B92()) || !C24750yX.areEqual(BL4(), edu.BL4()) || !C24750yX.areEqual(BL5(), edu.BL5())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BL5(), C2N6.A04(BL4(), C2N6.A04(B92(), C2N6.A04(B2R(), (C2N6.A04(B13(), C2N6.A04(Aw3(), (C2N6.A04(Ark(), C2N6.A04(Arj(), C2N6.A04(Ari(), C2N6.A04(AiC(), AbstractC165647oU.A08(AXO()) + 31)))) * 31) + AbstractC165647oU.A08(Aw2()))) * 31) + ECJ.A01(B14())))));
    }
}
