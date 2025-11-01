package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceConfiguration;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4R implements InterfaceC21938Acx {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:123:0x0219  */
    @Override // p000X.InterfaceC21938Acx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53710QYr BDH(FbUserSession fbUserSession, QYq qYq, C51701OyT c51701OyT, C174498Ct c174498Ct, R3L r3l, EffectItem effectItem, Integer num, boolean z) {
        int iAxU;
        R3K r3k;
        boolean z2;
        boolean z3;
        int height = 0;
        int width = 0;
        int height2 = 0;
        int width2 = 0;
        C18O.A1M(fbUserSession, 0, num);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        G7O g7o = (G7O) AbstractC272018e.A09(interfaceC76673fl, 98659);
        N2M n2m = (N2M) C1C7.A03(interfaceC76673fl, fbUserSession, 131774);
        C48619NCr c48619NCr = C51702OyU.A05;
        C28051Cd c28051CdA00 = g7o.A00();
        String str = ((BaseItem) effectItem).A09;
        C24750yX.A0F(str);
        C51711Oyf c51711Oyf = new C51711Oyf(C273418w.A0B(this.A05), C18O.A0K(c28051CdA00, str));
        C51710Oye c51710Oye = new C51710Oye();
        C51710Oye c51710Oye2 = new C51710Oye();
        C24750yX.A0F(str);
        qYq.A00(c48619NCr, new C51702OyU(c51711Oyf, c51710Oye, c51710Oye2, new R3Q(str, n2m.A01(), n2m.A02(), (AndroidAsyncExecutorFactory) C273418w.A0D(this.A04)), new C51710Oye()));
        if (effectItem.A04()) {
            C273418w.A0G(this.A01);
            iAxU = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A0A, 36595376220867333L);
        } else {
            C273418w.A0G(this.A02);
            iAxU = 0;
        }
        C273418w.A0G(this.A02);
        AbstractC29061Hl.A05(this.A00.A00.A00, fbUserSession, 66475);
        if (C273418w.A0B(this.A05).Ac7(AbstractC114915ar.A01, false) || !effectItem.A04()) {
            z = true;
        }
        qYq.A04 = new ProductFeatureConfig(iAxU > 0 ? iAxU : 0, z ? false : !z, false, false, false, false);
        qYq.A00(C51695OyN.A01, new C51695OyN((InterfaceC55903Rs5) AbstractC93754aD.A0m(this.A00, fbUserSession, 69367)));
        C273418w.A0G(this.A02);
        C48619NCr c48619NCr2 = C51684OyB.A01;
        if (c174498Ct != null) {
            C273418w.A0G(this.A02);
            C8Cs c8Cs = c174498Ct.A00;
            C201209gf c201209gf = c8Cs.A03;
            if (c201209gf != null) {
                ScaledTextureView scaledTextureView = c201209gf.A07;
                Preconditions.checkNotNull(scaledTextureView);
                width2 = scaledTextureView.getWidth();
                height2 = scaledTextureView.getHeight();
                z2 = true;
            } else {
                z2 = false;
            }
            C201209gf c201209gf2 = c8Cs.A03;
            if (c201209gf2 != null) {
                ScaledTextureView scaledTextureView2 = c201209gf2.A07;
                Preconditions.checkNotNull(scaledTextureView2);
                width = scaledTextureView2.getWidth();
                height = scaledTextureView2.getHeight();
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2 && height2 > 0 && z3) {
                float f = width2 / height2;
                float f2 = height;
                float f3 = width;
                float f4 = f2 / f3;
                int i = height;
                int i2 = width;
                if (f < f4) {
                    i = (int) (f3 * f);
                } else if (f > f4) {
                    i2 = (int) (f2 / f);
                }
                int i3 = (width - i2) / 2;
                int i4 = (height - i) / 2;
                r3k = new R3K(i3, i4, i3, i4);
            } else {
                r3k = new R3K(0, 0, 0, 0);
            }
        }
        C51684OyB c51684OyB = new C51684OyB();
        c51684OyB.A00 = r3k;
        qYq.A00(c48619NCr2, c51684OyB);
        qYq.A00(AbstractC51709Oyc.A02, (AbstractC53982QkK) C273418w.A0D(this.A03));
        AbstractC53982QkK.A02(qYq);
        Integer num2 = C0RG.A01;
        if (num == num2 || num == C0RG.A0C) {
            qYq.A00(C51693OyL.A01, new C51693OyL(C24750yX.A03(AnonymousClass001.A15().put("mode", num == num2 ? "HEAD" : "HALF"))));
        }
        if (effectItem.A0i) {
            C48619NCr c48619NCr3 = GalleryPickerServiceConfiguration.A01;
            GalleryPickerServiceConfiguration galleryPickerServiceConfiguration = new GalleryPickerServiceConfiguration();
            galleryPickerServiceConfiguration.A00 = r3l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qYq.A00(c48619NCr3, galleryPickerServiceConfiguration);
        }
        if (effectItem.A06()) {
            C201189gd c201189gd = (C201189gd) AbstractC93754aD.A0m(this.A00, fbUserSession, 66878);
            C48619NCr c48619NCr4 = C51688OyF.A01;
            C21136A9s c21136A9s = new C21136A9s(c201189gd);
            c201189gd.A01 = c21136A9s;
            C51688OyF c51688OyF = new C51688OyF();
            c51688OyF.A00 = c21136A9s;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qYq.A00(c48619NCr4, c51688OyF);
        }
        if (effectItem.A0k) {
            C208059uE c208059uE = (C208059uE) AbstractC93754aD.A0m(this.A00, fbUserSession, 66768);
            C48619NCr c48619NCr5 = C51689OyG.A01;
            C21137A9t c21137A9t = new C21137A9t(c208059uE);
            c208059uE.A01 = c21137A9t;
            C51689OyG c51689OyG = new C51689OyG();
            c51689OyG.A00 = c21137A9t;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qYq.A00(c48619NCr5, c51689OyG);
        }
        if (c51701OyT != null) {
            qYq.A00(C51701OyT.A05, c51701OyT);
        }
        if (effectItem.A0t) {
            C207289sd c207289sd = (C207289sd) AbstractC93754aD.A0m(this.A00, fbUserSession, 67314);
            C48619NCr c48619NCr6 = C51698OyQ.A02;
            C51698OyQ c51698OyQ = new C51698OyQ(c207289sd.A01, new QN8());
            c207289sd.A00 = c51698OyQ;
            qYq.A00(c48619NCr6, c51698OyQ);
        }
        return new C53710QYr(qYq);
    }
}
