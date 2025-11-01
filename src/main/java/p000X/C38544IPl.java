package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPl */
/* loaded from: classes8.dex */
public final class C38544IPl extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public C39508IqB A02;
    public ImageAspectRatio A03;
    public Function1 A04;
    public boolean A05;

    public static final List A05(InterfaceC881248q interfaceC881248q, C38544IPl c38544IPl, InterfaceC44182KsQ interfaceC44182KsQ, boolean z) {
        C09H c09hA1O = AbstractC16950jO.A1O();
        int i = 0;
        if (interfaceC44182KsQ instanceof C42853KNy) {
            if (z) {
                c09hA1O.add(new C39500Iq3(0, true));
            }
            if (c38544IPl.A05) {
                c09hA1O.add(new C39501Iq4(1, true));
            }
            C42853KNy c42853KNy = (C42853KNy) interfaceC44182KsQ;
            List list = c42853KNy.A00.A00;
            if (!list.isEmpty()) {
                C39502Iq5 c39502Iq5 = new C39502Iq5(2, true);
                c39502Iq5.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c09hA1O.add(c39502Iq5);
            }
            List<ImagineSuggestion> list2 = c42853KNy.A01;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
            for (ImagineSuggestion imagineSuggestion : list2) {
                int size = c09hA1O.size();
                String str = imagineSuggestion.A05;
                CreatorAttribution creatorAttribution = imagineSuggestion.A02;
                EnumC39849Ivu enumC39849Ivu = imagineSuggestion.A03;
                boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
                String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132026497);
                C24750yX.A0G(str, 1);
                C38484INd c38484INd = new C38484INd();
                c38484INd.A02 = str;
                c38484INd.A00 = creatorAttribution;
                c38484INd.A06 = zA1W;
                c38484INd.A05 = true;
                c38484INd.A07 = false;
                c38484INd.A03 = strA08;
                c38484INd.A04 = null;
                c38484INd.A01 = enumC39849Ivu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1R.add(Boolean.valueOf(c09hA1O.add(new C39505Iq8(c38484INd, imagineSuggestion, size))));
            }
        } else if (interfaceC44182KsQ instanceof KO0) {
            do {
                c09hA1O.add(new C39505Iq8(null, null, c09hA1O.size()));
                i++;
            } while (i < 6);
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC44182KsQ interfaceC44182KsQ = this.A02.A00;
        if (interfaceC44182KsQ instanceof C42854KNz) {
            return new IOX(this.A00, C43743KkR.A00(this, 25));
        }
        List list = (List) C2J4.A00(c479229a, new C36642Har(10, c479229a, interfaceC44182KsQ, this, false), AbstractC36436HSr.A1b(interfaceC44182KsQ, false));
        AnonymousClass473 anonymousClass473 = this.A01;
        ImageAspectRatio imageAspectRatio = this.A03;
        Integer num = C0RG.A01;
        C29X c29x = this.A00;
        C43990Kol c43990KolA01 = C43990Kol.A01(this, 8);
        C43990Kol c43990KolA012 = C43990Kol.A01(this, 9);
        HT6 ht6 = new HT6(this, 42);
        C36628Had c36628HadA00 = C36628Had.A00(this, 31);
        return new IRN(c29x, anonymousClass473, imageAspectRatio, num, null, list, C43743KkR.A00(this, 26), C43743KkR.A00(this, 27), C43590Khv.A00, C43743KkR.A00(this, 28), C43743KkR.A00(this, 29), C43743KkR.A00(this, 24), c43990KolA01, c43990KolA012, null, c36628HadA00, ht6, null, 0, true, true, true);
    }
}
