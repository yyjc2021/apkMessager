package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQX extends C1H4 {
    public int A00;
    public C29X A01;
    public AnonymousClass473 A02;
    public C41854JqZ A03;
    public AbstractC40253J6q A04;
    public ImageAspectRatio A05;
    public Integer A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public static final void A05(InterfaceC881248q interfaceC881248q, InterfaceC44260Kth interfaceC44260Kth, IQX iqx, ImagineGeneratedMedia imagineGeneratedMedia, C41744Jmp c41744Jmp, Function0 function0, Function1 function1, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3) {
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewStateA00 = JH7.A00(imagineGeneratedMedia, iqx.A05.value);
        C43753Kkb c43753KkbA00 = C43753Kkb.A00(imagineGeneratedMedia, function1, 4);
        if (!z) {
            c43753KkbA00 = null;
        }
        C43753Kkb c43753KkbA002 = C43753Kkb.A00(imagineGeneratedMedia, function1, 5);
        if (!z2) {
            c43753KkbA002 = null;
        }
        AbstractC36487HVf.A00(interfaceC881248q.AgU(), c41744Jmp, null, null, null, C43753Kkb.A00(imagineGeneratedMedia, function1, 3), C43764Kkm.A00(function1, feedbackSuggestionPreviewStateA00, imagineGeneratedMedia, 9), z3 ? new C43389Keb(interfaceC44260Kth, function1, imagineGeneratedMedia, i4, i5, 1) : null, c43753KkbA00, c43753KkbA002, null, function0, 0.0f, i2, i3, i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IQT iqt;
        C24750yX.A0G(c479229a, 0);
        KAA kaaA01 = AbstractC41084Jbt.A01(c479229a, "android.permission.WRITE_EXTERNAL_STORAGE", null);
        boolean z = true;
        AbstractC40253J6q abstractC40253J6q = this.A04;
        C2S1.A01(c479229a, C43914KnO.A00, new Object[]{abstractC40253J6q});
        C2S1.A01(c479229a, C43915KnP.A00, new Object[]{abstractC40253J6q});
        C2S1.A01(c479229a, C43916KnQ.A00, new Object[]{abstractC40253J6q});
        Integer num = this.A06;
        Integer num2 = C0RG.A01;
        boolean zA1W = C18O.A1W(num, num2);
        C29X c29x = this.A01;
        Integer num3 = C0RG.A00;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num3, 100.0f, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0M = AbstractC22361AkM.A0M(c29x, c61672qwA0q, num2, 100.0f, 0);
        if (abstractC40253J6q instanceof C39508IqB) {
            if (num == num2) {
                C39508IqB c39508IqB = (C39508IqB) abstractC40253J6q;
                Function1 function1 = this.A09;
                C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c479229a.A06, c29xA0M, EnumC51922Rv.GLOBAL, "suggestions_visibility"), num3, C43992Kon.A01(this, 38));
                C24750yX.A0H(c39508IqB, 1, function1);
                C38442ILn c38442ILn = new C38442ILn();
                c38442ILn.A01 = c39508IqB;
                c38442ILn.A02 = function1;
                c38442ILn.A00 = c29xA0Y;
                iqt = c38442ILn;
            } else {
                AnonymousClass473 anonymousClass473 = this.A02;
                C39508IqB c39508IqB2 = (C39508IqB) abstractC40253J6q;
                ImageAspectRatio imageAspectRatio = this.A05;
                Function1 function12 = this.A09;
                boolean z2 = this.A0C;
                C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC165627oS.A0X(c479229a.A06, c29xA0M, EnumC51922Rv.GLOBAL, "suggestions_visibility"), num3, C43992Kon.A01(this, 39));
                AbstractC93764aE.A0k(2, c39508IqB2, imageAspectRatio, function12);
                C38544IPl c38544IPl = new C38544IPl();
                c38544IPl.A01 = anonymousClass473;
                c38544IPl.A02 = c39508IqB2;
                c38544IPl.A03 = imageAspectRatio;
                c38544IPl.A04 = function12;
                c38544IPl.A05 = z2;
                c38544IPl.A00 = c29xA0Y2;
                iqt = c38544IPl;
            }
        } else if (abstractC40253J6q instanceof C39512IqF) {
            C39512IqF c39512IqF = (C39512IqF) abstractC40253J6q;
            C43992Kon c43992KonA01 = C43992Kon.A01(this, 40);
            C29X c29xA0X = AbstractC165627oS.A0X(c479229a.A06, c29xA0M, EnumC51922Rv.GLOBAL, "suggestions_search_visibility");
            C24750yX.A0G(c39512IqF, 1);
            C38441ILm c38441ILm = new C38441ILm();
            c38441ILm.A01 = c39512IqF;
            c38441ILm.A02 = c43992KonA01;
            c38441ILm.A00 = c29xA0X;
            iqt = c38441ILm;
        } else if (abstractC40253J6q instanceof C39510IqD) {
            C39510IqD c39510IqD = (C39510IqD) abstractC40253J6q;
            List list = c39510IqD.A02;
            C41754Jmz c41754Jmz = (C41754Jmz) AbstractC12100Xa.A0V(list);
            ImagineGeneratedMedia imagineGeneratedMedia = c41754Jmz != null ? c41754Jmz.A01 : null;
            if (!this.A0A || imagineGeneratedMedia == null || !AbstractC22353AkE.A1Z(imagineGeneratedMedia.A08) || (imagineGeneratedMedia.A01.A00() && !AbstractC165627oS.A1a(this.A07))) {
                z = false;
            }
            String str = c39510IqD.A01;
            String str2 = c39510IqD.A00;
            ImageAspectRatio imageAspectRatio2 = this.A05;
            C29X c29xA0Y3 = AbstractC165627oS.A0Y(c29xA0M, num3, C43992Kon.A01(this, 41));
            boolean z3 = c39510IqD.A03;
            C43995Koq c43995Koq = new C43995Koq(2, this, z);
            C44057Kpu c44057Kpu = new C44057Kpu(1, c479229a, this, kaaA01, zA1W);
            C43750KkY c43750KkYA00 = C43750KkY.A00(this, 45);
            C36628Had c36628HadA00 = C36628Had.A00(this, 27);
            C43750KkY c43750KkYA002 = C43750KkY.A00(this, 46);
            C24750yX.A0G(str, 1);
            AbstractC93764aE.A0k(2, str2, imageAspectRatio2, list);
            C38497INq c38497INq = new C38497INq();
            c38497INq.A03 = str;
            c38497INq.A02 = str2;
            c38497INq.A01 = imageAspectRatio2;
            c38497INq.A04 = list;
            c38497INq.A07 = c43995Koq;
            c38497INq.A09 = c44057Kpu;
            c38497INq.A0A = z3;
            c38497INq.A06 = c43750KkYA00;
            c38497INq.A08 = c36628HadA00;
            c38497INq.A05 = c43750KkYA002;
            c38497INq.A00 = c29xA0Y3;
            iqt = c38497INq;
        } else {
            if (!(abstractC40253J6q instanceof C39509IqC)) {
                return AbstractC22352AkD.A0P();
            }
            C39509IqC c39509IqC = (C39509IqC) abstractC40253J6q;
            boolean z4 = this.A0A;
            boolean z5 = this.A0B;
            ImageAspectRatio imageAspectRatio3 = this.A05;
            Integer num4 = C0RG.A0C;
            C44051Kpn c44051Kpn = new C44051Kpn(c479229a, kaaA01, this, zA1W);
            C44057Kpu c44057Kpu2 = new C44057Kpu(0, c479229a, this, kaaA01, zA1W);
            Function1 function13 = this.A09;
            Function0 function0 = this.A08;
            int i = this.A00;
            C29X c29xA00 = AbstractC165627oS.A0Y(null, num3, C43992Kon.A01(this, 37)).A00(AbstractC165627oS.A0X(c479229a.A06, c29xA0M, EnumC51922Rv.GLOBAL, "results_visibility"));
            AbstractC22361AkM.A0y(1, c39509IqC, imageAspectRatio3, num4);
            AbstractC165637oT.A1O(function13, function0);
            C24750yX.A0G(num, 10);
            IQT iqt2 = new IQT();
            iqt2.A02 = c39509IqC;
            iqt2.A0A = z4;
            iqt2.A0B = z5;
            iqt2.A03 = imageAspectRatio3;
            iqt2.A05 = num4;
            iqt2.A08 = c44051Kpn;
            iqt2.A09 = c44057Kpu2;
            iqt2.A07 = function13;
            iqt2.A06 = function0;
            iqt2.A04 = num;
            iqt2.A00 = i;
            iqt2.A01 = c29xA00;
            iqt = iqt2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iqt;
    }
}
