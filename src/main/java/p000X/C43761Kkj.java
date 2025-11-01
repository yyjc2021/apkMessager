package p000X;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkj */
/* loaded from: classes8.dex */
public final class C43761Kkj extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2577$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43761Kkj(Object obj, int i) {
        super(0);
        this.f2577$t = i;
        this.A00 = obj;
    }

    public static C39643IsX A00(C43761Kkj c43761Kkj) {
        return (C39643IsX) ((AbstractC39621IsB) c43761Kkj.A00).A03.getValue();
    }

    public static C0K4 A01(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43761Kkj(obj, i));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:163:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01a1  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        C0K4 c0k4;
        C39568IrI c39568IrI;
        switch (this.f2577$t) {
            case 0:
                C479229a c479229a = (C479229a) this.A00;
                return AbstractC16250gj.A1H(AbstractC480029j.A08(c479229a, 2132026474), AbstractC480029j.A08(c479229a, 2132026476), AbstractC480029j.A08(c479229a, 2132026475));
            case 1:
                IQZ iqz = (IQZ) this.A00;
                long j = IQZ.A0E;
                Iterator it = iqz.A04.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        C40331JAa c40331JAa = (C40331JAa) it.next();
                        if (c40331JAa.A02 != iqz.A01 || !C24750yX.areEqual(c40331JAa.A03, iqz.A02)) {
                            i++;
                        }
                    } else {
                        i = -1;
                    }
                }
                return Integer.valueOf(i);
            case 2:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0L));
            case 3:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0V));
            case 4:
                ((C38558IPz) this.A00).A02.invoke(KMP.A00);
                return C0Es.A00;
            case 5:
                C479229a c479229a2 = (C479229a) this.A00;
                return Integer.valueOf(AbstractC36439HSu.A09(c479229a2) - AbstractC165637oT.A05(c479229a2, 24.0d));
            case 6:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A0B));
            case 7:
                ((C37453Hqx) this.A00).A08(KN2.A00);
                return C0Es.A00;
            case 8:
                ((C37451Hqs) this.A00).A01(KMQ.A00);
                return C0Es.A00;
            case 9:
                return C42023Ju0.A00(null, null, AbstractC36437HSs.A0u((AbstractC37436Hqc) this.A00), new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375), EnumC40033Iyx.A1i, null, null, 16775871, 0L, false, false, true, false);
            case 10:
            case 17:
            case 18:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (!C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    throw AbstractC36439HSu.A0m(threadCurrentThread);
                }
                return AbstractC22353AkE.A0t(this.A00);
            case 11:
                return this.A00;
            case 12:
                return AbstractC22353AkE.A0t(this.A00);
            case 13:
                return AbstractC22360AkL.A0I(this.A00);
            case 14:
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                Application applicationA0N = AbstractC36438HSt.A0N(abstractC37436Hqc);
                AnonymousClass473 anonymousClass473A0r = AbstractC36437HSs.A0r(abstractC37436Hqc);
                Fragment fragment = abstractC37436Hqc.mParentFragment;
                if (!(fragment instanceof C39568IrI) || (c39568IrI = (C39568IrI) fragment) == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be EditLauncherFragment");
                }
                FeedbackBadResultParams feedbackBadResultParams = (FeedbackBadResultParams) c39568IrI.A03.getValue();
                Fragment fragment2 = abstractC37436Hqc.mParentFragment;
                if (!(fragment2 instanceof C39568IrI) || fragment2 == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be EditLauncherFragment");
                }
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(fragment2, 17);
                C43344Kdo c43344KdoA1M2 = AbstractC36435HSq.A1M(fragment2, 18);
                C24750yX.A0J(anonymousClass473A0r, feedbackBadResultParams);
                C37466HrH c37466HrH = new C37466HrH(applicationA0N);
                c37466HrH.A00 = applicationA0N;
                c37466HrH.A01 = anonymousClass473A0r;
                c37466HrH.A02 = feedbackBadResultParams;
                c37466HrH.A04 = c43344KdoA1M;
                c37466HrH.A03 = c43344KdoA1M2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37466HrH;
            case 15:
                FeedbackBadResultParams feedbackBadResultParams2 = (FeedbackBadResultParams) ((C39568IrI) this.A00).A03.getValue();
                C24750yX.A0G(feedbackBadResultParams2, 0);
                z = feedbackBadResultParams2.A03;
                return !z ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
            case 16:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC36435HSq.A17(this.A00);
            case 19:
                c0k4 = A00(this).A02;
                return c0k4.getValue();
            case 20:
                c0k4 = A00(this).A05;
                return c0k4.getValue();
            case 21:
                c0k4 = A00(this).A07;
                return c0k4.getValue();
            case 22:
                Fragment fragment3 = ((Fragment) this.A00).mParentFragment;
                if (!(fragment3 instanceof C39643IsX) || fragment3 == null) {
                    throw AnonymousClass001.A0P("Parent fragment must be MEmuLauncherFragment");
                }
                return fragment3;
            case 23:
                c0k4 = A00(this).A09;
                return c0k4.getValue();
            case 24:
                c0k4 = A00(this).A0A;
                return c0k4.getValue();
            case 32:
                c0k4 = A00(this).A0B;
                return c0k4.getValue();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC33121bL.A05((String) C18N.A0q(((C39643IsX) this.A00).A03)).A02;
            case 34:
                z = AbstractC36439HSu.A0l(((C39643IsX) this.A00).A0A).A0D;
                if (!z) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((AbstractC37438Hqe) this.A00).A09();
                return Boolean.valueOf(AbstractC33121bL.A0P());
            case 36:
                ((AbstractC37438Hqe) this.A00).A09();
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C39643IsX c39643IsX = (C39643IsX) this.A00;
                AnonymousClass473 anonymousClass473A09 = c39643IsX.A09();
                C0K4 c0k42 = c39643IsX.A0A;
                String str = AbstractC36439HSu.A0l(c0k42).A07;
                String strA0i = AbstractC36439HSu.A0l(c0k42).A04;
                if (strA0i == null) {
                    strA0i = C18P.A0i();
                }
                String strA0i2 = C18P.A0i();
                Map map = AbstractC36439HSu.A0l(c0k42).A0B;
                EnumC56830SXs enumC56830SXs = AbstractC36439HSu.A0l(c0k42).A00;
                String str2 = AbstractC36439HSu.A0l(c0k42).A05;
                String str3 = AbstractC36439HSu.A0l(c0k42).A08;
                EnumC56836SXz enumC56836SXz = AbstractC36439HSu.A0l(c0k42).A01;
                String str4 = AbstractC36439HSu.A0l(c0k42).A06;
                C41916Jrg c41916Jrg = new C41916Jrg();
                c41916Jrg.A03 = anonymousClass473A09;
                c41916Jrg.A08 = str;
                c41916Jrg.A04 = strA0i;
                c41916Jrg.A06 = strA0i2;
                c41916Jrg.A0A = map;
                c41916Jrg.A01 = enumC56830SXs;
                c41916Jrg.A05 = str2;
                c41916Jrg.A09 = str3;
                c41916Jrg.A02 = enumC56836SXz;
                c41916Jrg.A07 = str4;
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                c41916Jrg.A00 = interfaceC12540aG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41916Jrg;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C39643IsX c39643IsX2 = (C39643IsX) this.A00;
                Context contextRequireContext = c39643IsX2.requireContext();
                C41916Jrg c41916Jrg2 = (C41916Jrg) c39643IsX2.A07.getValue();
                C43989Kok c43989KokA01 = C43989Kok.A01(c39643IsX2, 9);
                C24750yX.A0G(c41916Jrg2, 2);
                C40202J4q c40202J4q = new C40202J4q();
                c40202J4q.A00 = contextRequireContext;
                c40202J4q.A01 = c41916Jrg2;
                c40202J4q.A02 = c43989KokA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40202J4q;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC33121bL.A05((String) C18N.A0q(((C39643IsX) this.A00).A03)).A00;
        }
    }
}
