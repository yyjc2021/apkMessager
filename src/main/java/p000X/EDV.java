package p000X;

import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class EDV {
    public C31743Eri A00;
    public C31744Erj A01;
    public EnumC32435FKc A02;
    public EDW A03;
    public BRW A04;
    public HighlightsTabFeedLoaderState A05;
    public EDS A06;
    public AnonymousClass644 A07;
    public C23916BQt A08;
    public EE0 A09;
    public C31766EsG A0A;
    public ImmutableList A0B;
    public List A0C;
    public Set A0D;

    public EDV(InterfaceC36414HRo interfaceC36414HRo) {
        this.A0D = AnonymousClass001.A0x();
        C2N6.A06(interfaceC36414HRo);
        if (interfaceC36414HRo instanceof EDU) {
            EDU edu = (EDU) interfaceC36414HRo;
            this.A02 = edu.A02;
            this.A06 = edu.A06;
            this.A0B = edu.A0B;
            this.A05 = edu.A05;
            this.A04 = edu.A04;
            this.A09 = edu.A09;
            this.A0A = edu.A0A;
            this.A07 = edu.A07;
            this.A03 = edu.A03;
            this.A0C = edu.A0C;
            this.A08 = edu.A08;
            this.A00 = edu.A00;
            this.A01 = edu.A01;
            this.A0D = C18N.A0y(edu.A0D);
            return;
        }
        this.A02 = interfaceC36414HRo.AXO();
        A00(this, "activeNowLoaderState");
        this.A06 = interfaceC36414HRo.AiC();
        A00(this, "currentlyAndRecentlyActiveEntities");
        ImmutableList immutableListAri = interfaceC36414HRo.Ari();
        this.A0B = immutableListAri;
        C2N6.A07(immutableListAri, "highlightsPymkResult");
        A00(this, "highlightsPymkResult");
        HighlightsTabFeedLoaderState highlightsTabFeedLoaderStateArj = interfaceC36414HRo.Arj();
        this.A05 = highlightsTabFeedLoaderStateArj;
        C2N6.A07(highlightsTabFeedLoaderStateArj, "highlightsTabFeedLoaderState");
        A00(this, "highlightsTabFeedLoaderState");
        BRW brwArk = interfaceC36414HRo.Ark();
        this.A04 = brwArk;
        C2N6.A07(brwArk, "highlightsTabFeedResult");
        A00(this, "highlightsTabFeedResult");
        this.A09 = interfaceC36414HRo.Aw2();
        A00(this, "lifeEventsLoaderState");
        A02(interfaceC36414HRo.Aw3());
        this.A07 = interfaceC36414HRo.B13();
        A00(this, "montageListResult");
        this.A03 = interfaceC36414HRo.B14();
        A00(this, "montageLoaderState");
        this.A0C = interfaceC36414HRo.B2R();
        A00(this, "notes");
        C23916BQt c23916BQtB92 = interfaceC36414HRo.B92();
        this.A08 = c23916BQtB92;
        String str = "recommendedPublicChannelsResult";
        C23916BQt c23916BQt = c23916BQtB92;
        if (c23916BQtB92 != null) {
            A00(this, "recommendedPublicChannelsResult");
            C31743Eri c31743EriBL4 = interfaceC36414HRo.BL4();
            this.A00 = c31743EriBL4;
            str = "trendingChannelsResult";
            c23916BQt = c31743EriBL4;
            if (c31743EriBL4 != null) {
                A00(this, "trendingChannelsResult");
                A01(interfaceC36414HRo.BL5());
                return;
            }
        }
        C2N6.A07(c23916BQt, str);
        throw C0RU.createAndThrow();
    }

    public static void A00(EDV edv, String str) {
        if (edv.A0D.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(edv.A0D);
        edv.A0D = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(C31744Erj c31744Erj) {
        this.A01 = c31744Erj;
        if (c31744Erj != null) {
            A00(this, "trendingCommunitiesResult");
        } else {
            C2N6.A07(c31744Erj, "trendingCommunitiesResult");
            throw C0RU.createAndThrow();
        }
    }

    public void A02(C31766EsG c31766EsG) {
        this.A0A = c31766EsG;
        if (c31766EsG != null) {
            A00(this, "lifeEventsResult");
        } else {
            C2N6.A07(c31766EsG, "lifeEventsResult");
            throw C0RU.createAndThrow();
        }
    }

    public EDV() {
        this.A0D = AnonymousClass001.A0x();
    }
}
