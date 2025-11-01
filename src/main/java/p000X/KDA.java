package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.p116ui.media.attachments.model.AnimatedMediaPreprocessData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KDA implements InterfaceC44621Kzf, InterfaceC44556Kyc, InterfaceC44557Kyd, InterfaceC36407HRh, InterfaceC44288Ku9, InterfaceC44289KuA, InterfaceC44525Ky7, InterfaceC44444Kwm, InterfaceC44446Kwo, InterfaceC44292KuD, InterfaceC44445Kwn, InterfaceC44290KuB, InterfaceC44293KuE, InterfaceC44104KrA {
    public long A00;
    public long A01;
    public FbUserSession A02;
    public C273418w A03;
    public C42577KCx A04;
    public C7Rx A05;
    public C42578KCy A06;
    public C42579KCz A07;
    public C7P9 A08;
    public C7ZC A09;
    public C155787Qj A0A;
    public C7Sr A0B;
    public J6P A0C;
    public J2C A0D;
    public KD0 A0E;
    public KD1 A0F;
    public KD2 A0G;
    public KD3 A0H;
    public C158807cb A0I;
    public KD4 A0J;
    public KD5 A0K;
    public J4O A0L;
    public C7PA A0M;
    public C7PB A0N;
    public CU1 A0O;
    public KD6 A0P;
    public KD9 A0Q;
    public JXK A0R;
    public C41701Jm3 A0S;
    public KDC A0T;
    public C41702Jm5 A0U;
    public J2D A0V;
    public JQF A0W;
    public MusicData A0X;

    public static InterfaceC44619Kzd A00(KDA kda) {
        return kda.A0Q.A0L.A0V();
    }

    public void A01() {
        CU1 cu1 = this.A0O;
        C2M9 c2m9 = cu1.A01;
        if (c2m9 != null) {
            ((C131586Hi) C273418w.A0D(cu1.A00)).A02(c2m9, C0RG.A0Y, C0RG.A0C, JEY.A00(cu1.A02), cu1.A03);
        }
    }

    public void A02() {
        KD5 kd5 = this.A0K;
        EffectItem effectItem = kd5.A0E;
        if (effectItem != null) {
            FbUserSession fbUserSession = kd5.A03;
            long jA01 = effectItem.A01();
            EnumC44898LAw enumC44898LAw = effectItem.A0G;
            C24750yX.A0C(enumC44898LAw);
            if (enumC44898LAw.ordinal() != 0) {
                throw C18N.A16();
            }
            kd5.A09.A00(null, null, 0);
            KD5.A05(fbUserSession, kd5, jA01);
        }
    }

    public void A03() {
        int iB5O;
        J6P j6p = this.A0C;
        C40903JXg c40903JXg = j6p.A04;
        C6HZ c6hzA00 = c40903JXg.A00();
        C6HZ c6hz = C6HZ.A02;
        if (c6hzA00 != c6hz || (iB5O = j6p.A06.B5O()) == 1 || iB5O == 2) {
            return;
        }
        C40903JXg c40903JXg2 = j6p.A04;
        if (c40903JXg2.A00() == c6hz) {
            switch (c40903JXg2.A01().ordinal()) {
                case 1:
                case 2:
                case 3:
                case 8:
                case 12:
                case 13:
                case 14:
                case 26:
                case 29:
                case 30:
                case 31:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case 69:
                    break;
                default:
                    if (!C6HW.A03(c40903JXg2.A01())) {
                        return;
                    }
                    C273418w.A0G(j6p.A02);
                    if (!C18N.A1X(AbstractC93734aB.A0o(j6p.A00, 0), 72341328169081630L)) {
                        return;
                    }
                    break;
            }
            if (j6p.A04.A00.A1f) {
                j6p.A07.D9g();
                j6p.A08.BNr().post(new KS3(j6p));
            }
            ((C41883Jr4) C273418w.A0D(j6p.A01)).A02(c40903JXg.A00.A1b);
        }
    }

    public void A04() {
        KD9 kd9 = this.A0Q;
        if (!kd9.BYn()) {
            throw C18N.A0k();
        }
        CanvasEditorView canvasEditorView = kd9.A0L;
        if (canvasEditorView.A0W() != null) {
            AbstractC36439HSu.A1A(canvasEditorView);
            canvasEditorView.A0W().DDD();
        }
    }

    public void A05(Uri uri, C22891AtO c22891AtO, C5VV c5vv, int i, int i2, int i3) {
        C7Sr c7Sr = this.A0B;
        InterfaceC44621Kzf interfaceC44621Kzf = c7Sr.A0E;
        C40903JXg c40903JXg = c7Sr.A08;
        C42349K4c c42349K4c = c40903JXg.A00;
        CallerContext callerContext = C42349K4c.A1j;
        int iA00 = AbstractC165627oS.A00(c42349K4c.A16.A01() ? 1 : 0);
        EnumC131556Ha enumC131556HaAhb = c7Sr.A0A.Ahb();
        C40820JTw c40820JTw = new C40820JTw();
        c40820JTw.A02 = uri;
        interfaceC44621Kzf.D67(uri, c22891AtO, new C40821JTx(c40820JTw), enumC131556HaAhb, c5vv, i, i2, i3, iA00);
        AbstractC186918qp.A00(c7Sr.A03).markerEnd(5505197, (short) 2);
        c7Sr.A0C.D9g();
        c7Sr.A0D.DHw();
        c7Sr.A07.A00();
        if (c40903JXg.A00.A1D.A1N() && ((C81463qK) C273418w.A0D(c7Sr.A04)).A06()) {
            c7Sr.A02.A04();
        }
    }

    public void A06(FbUserSession fbUserSession) {
        EnumC39851Ivw enumC39851Ivw;
        C24750yX.A0G(fbUserSession, 0);
        KD4 kd4 = this.A0J;
        JZM jzmAl3 = kd4.A0E.Al3();
        C81463qK c81463qK = (C81463qK) C273418w.A0D(kd4.A06);
        C40903JXg c40903JXg = kd4.A0B;
        if (c81463qK.A0C(c40903JXg.A01())) {
            C42349K4c c42349K4c = c40903JXg.A00;
            CallerContext callerContext = C42349K4c.A1j;
            if (c42349K4c.A1D.A1S().contains(EnumC84593wU.A0F)) {
                return;
            }
            if ((kd4.A0H.B15() == C0RG.A0C && kd4.A0B.A00.A1D.A1S().contains(EnumC84593wU.A0X)) || (enumC39851Ivw = EnumC39851Ivw.A0I) != jzmAl3.A01 || EnumC39799Iv6.A05 != jzmAl3.A00 || c40903JXg.A01() == C6HV.A0C || kd4.A0H.B15() == C0RG.A00 || ((J7G) C273418w.A0D(kd4.A03)).A00(fbUserSession, c40903JXg.A01())) {
                return;
            }
            C42041JuR c42041JuR = kd4.A0A;
            EnumC39851Ivw enumC39851Ivw2 = c42041JuR.A0s;
            EnumC39851Ivw enumC39851Ivw3 = EnumC39851Ivw.A0Q;
            if (enumC39851Ivw2 == enumC39851Ivw3) {
                C42041JuR.A0H(c42041JuR, enumC39851Ivw);
            } else {
                C42041JuR.A0G(c42041JuR, enumC39851Ivw3);
            }
        }
    }

    public void A07(FbUserSession fbUserSession, MediaResource mediaResource, int i, boolean z) {
        C6HV c6hvA01;
        ListenableFuture listenableFutureA00;
        C24750yX.A0G(fbUserSession, 0);
        KD4 kd4 = this.A0J;
        GDL gdl = (GDL) C273418w.A0D(kd4.A07);
        C40903JXg c40903JXg = kd4.A0B;
        gdl.A01(fbUserSession, c40903JXg.A01(), mediaResource);
        ListenableFuture listenableFutureA002 = KD4.A00(mediaResource.A0G, fbUserSession, kd4);
        if (listenableFutureA002 != null) {
            C40820JTw c40820JTw = new C40820JTw();
            Uri uri = mediaResource.A0F;
            if (uri == null || (!((c6hvA01 = c40903JXg.A01()) == C6HV.A05 || c6hvA01 == C6HV.A0x) || (listenableFutureA00 = KD4.A00(uri, fbUserSession, kd4)) == null)) {
                C1E6.A0E(new KJQ(fbUserSession, new C40821JTx(c40820JTw), kd4, mediaResource, i, z), listenableFutureA002, kd4.A0J);
            } else {
                C1E6.A0E(new KJR(fbUserSession, c40820JTw, kd4, mediaResource, listenableFutureA002, i, z), listenableFutureA00, kd4.A0J);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(C2D2 c2d2, C22891AtO c22891AtO, C5VV c5vv, int i) {
        C24750yX.A0G(c5vv, 1);
        C7ZC c7zc = this.A09;
        InterfaceC44556Kyc interfaceC44556Kyc = c7zc.A08;
        int iB5O = interfaceC44556Kyc.B5O();
        interfaceC44556Kyc.D2l(0);
        if (iB5O == 1 || iB5O == 2) {
            AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(c7zc.A03);
            FbUserSession fbUserSession = c7zc.A01;
            abstractC186918qp.A00.markerStart(5505192);
            EnumC131556Ha enumC131556HaAhb = c7zc.A07.Ahb();
            InterfaceC44621Kzf interfaceC44621Kzf = c7zc.A0B;
            C42349K4c c42349K4c = c7zc.A06.A00;
            CallerContext callerContext = C42349K4c.A1j;
            interfaceC44621Kzf.D2m(c2d2, c22891AtO, enumC131556HaAhb, c5vv, AbstractC165627oS.A00(c42349K4c.A16.A01() ? 1 : 0), i);
            C7ZC.A00(c7zc);
            C40903JXg c40903JXg = c7zc.A06;
            if (c40903JXg.A00.A1D.A1N()) {
                C6HV c6hvA01 = c40903JXg.A01();
                if (((C81463qK) C273418w.A0D(c7zc.A04)).A06()) {
                    if (C6HW.A03(c6hvA01)) {
                        AbstractC165617oR.A19(c7zc.A04, fbUserSession, 0);
                        if (!C18N.A1X(C1CO.A03(), 72341328167901970L)) {
                            c7zc.A02.A04();
                        }
                    }
                }
            }
            InterfaceC44292KuD interfaceC44292KuD = c7zc.A0C;
            if (interfaceC44292KuD.B6h() != null) {
                C53779Qay c53779QayB6h = interfaceC44292KuD.B6h();
                if (c53779QayB6h == null) {
                    throw AnonymousClass001.A0O();
                }
                if (C18N.A1X(C81463qK.A00((C81463qK) C273418w.A0D(c7zc.A04)), 2342157112320467047L) && !c7zc.A06.A00.A1D.A1S().contains(EnumC84593wU.A03)) {
                    C273418w.A0G(c7zc.A04);
                }
                c53779QayB6h.A05(c2d2, false);
            }
        }
    }

    public void A09(boolean z, boolean z2) {
        JQF jqf = this.A0W;
        if (!jqf.A00) {
            jqf.A00 = z2;
        }
        jqf.A01 = z;
    }

    @Override // p000X.InterfaceC36407HRh
    public void A95(CompositionInfo compositionInfo, EffectItem effectItem, int i, boolean z) {
        C24750yX.A0I(compositionInfo, effectItem);
        this.A0K.A95(compositionInfo, effectItem, i, z);
    }

    @Override // p000X.InterfaceC44445Kwn
    public void AE4() {
        this.A07.AE4();
    }

    @Override // p000X.InterfaceC44621Kzf
    public void AFO() {
        this.A0Q.AFO();
    }

    @Override // p000X.InterfaceC44444Kwm
    public AnimatedMediaPreprocessData AL1() {
        return this.A04.AL1();
    }

    @Override // p000X.InterfaceC44444Kwm
    public Uri AMA() {
        return this.A04.AMA();
    }

    @Override // p000X.InterfaceC36407HRh
    public Map AZY() {
        return this.A0K.AZY();
    }

    @Override // p000X.InterfaceC44621Kzf
    public MontageBackgroundColor Aaq() {
        return this.A0Q.A0O;
    }

    @Override // p000X.InterfaceC44288Ku9
    public EnumC131556Ha Ahb() {
        return this.A06.A05;
    }

    @Override // p000X.InterfaceC44290KuB
    public JZM Al3() {
        return this.A0G.Al3();
    }

    @Override // p000X.InterfaceC36407HRh
    public ImmutableList Al7() {
        return this.A0K.Al7();
    }

    @Override // p000X.InterfaceC44446Kwo
    public MediaResource AvY() {
        return this.A0J.A0I;
    }

    @Override // p000X.InterfaceC44621Kzf
    public C5VV AyL() {
        return this.A0Q.A0P;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int Ayf() {
        return this.A0Q.A00;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Integer B15() {
        return this.A0Q.A0S;
    }

    @Override // p000X.InterfaceC44525Ky7
    public Set B1E() {
        return this.A0P.A0C;
    }

    @Override // p000X.InterfaceC44556Kyc
    public int B5O() {
        return this.A0E.A00.A00;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Uri B5V() {
        return this.A0Q.A06;
    }

    @Override // p000X.InterfaceC44292KuD
    public C53779Qay B6h() {
        return ((KDB) C273418w.A0D(this.A03)).A00;
    }

    @Override // p000X.InterfaceC44556Kyc
    public Integer BN9() {
        return this.A0E.A01.A00;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNH() {
        return this.A0Q.A02;
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNe() {
        return this.A0Q.A03;
    }

    @Override // p000X.InterfaceC44621Kzf
    public Uri BNj() {
        return this.A0Q.BNj();
    }

    @Override // p000X.InterfaceC44621Kzf
    public int BNn() {
        return this.A0Q.A04;
    }

    @Override // p000X.InterfaceC44621Kzf
    public CanvasEditorView BNr() {
        return this.A0Q.A0L;
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean BRE() {
        return this.A0Q.BRE();
    }

    @Override // p000X.InterfaceC44557Kyd
    public void BSP() {
        this.A0H.BSP();
    }

    @Override // p000X.InterfaceC36407HRh
    public boolean BWd() {
        return this.A0K.BWd();
    }

    @Override // p000X.InterfaceC44293KuE
    public boolean BYH() {
        return this.A0T.BYH();
    }

    @Override // p000X.InterfaceC44289KuA
    public boolean BYg() {
        return this.A0F.BYg();
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean BYn() {
        return this.A0Q.BYn();
    }

    @Override // p000X.InterfaceC44525Ky7
    public boolean BZO() {
        return this.A0P.A0D;
    }

    @Override // p000X.InterfaceC36407HRh
    public boolean Ba8() {
        return this.A0K.Ba8();
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean Bca() {
        return this.A0Q.A0Y;
    }

    @Override // p000X.InterfaceC44445Kwn
    public void BeQ() {
        this.A07.BeQ();
    }

    @Override // p000X.InterfaceC44621Kzf
    public void Cs6() {
        this.A0Q.Cs6();
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2k(Uri uri, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, String str, int i) {
        AbstractC22360AkL.A1O(c5vv, enumC131556Ha);
        this.A0Q.D2k(uri, c40821JTx, enumC131556Ha, c5vv, str, i);
    }

    @Override // p000X.InterfaceC44556Kyc
    public void D2l(int i) {
        this.A0E.D2l(i);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2m(C2D2 c2d2, C22891AtO c22891AtO, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2) {
        C24750yX.A0G(enumC131556Ha, 3);
        this.A0Q.D2m(c2d2, c22891AtO, enumC131556Ha, c5vv, i, i2);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2o(Uri uri, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, Integer num, String str, String str2, int i) {
        C18P.A1K(c5vv, enumC131556Ha);
        C24750yX.A0G(num, 6);
        this.A0Q.D2o(uri, c40821JTx, enumC131556Ha, c5vv, num, str, str2, i);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D2p(Uri uri, C22891AtO c22891AtO, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2) {
        C24750yX.A0G(enumC131556Ha, 3);
        this.A0Q.D2p(uri, c22891AtO, enumC131556Ha, c5vv, i, i2);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void D67(Uri uri, C22891AtO c22891AtO, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, C5VV c5vv, int i, int i2, int i3, int i4) throws IllegalArgumentException {
        C18O.A1O(uri, 0, enumC131556Ha);
        this.A0Q.D67(uri, c22891AtO, c40821JTx, enumC131556Ha, c5vv, i, i2, i3, i4);
    }

    @Override // p000X.InterfaceC44556Kyc
    public void D6B(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0E.D6B(num);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void D9g() {
        this.A0H.D9i(true);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void D9i(boolean z) {
        this.A0H.D9i(false);
    }

    @Override // p000X.InterfaceC44557Kyd
    public void DAl(FbUserSession fbUserSession, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, MediaResource mediaResource, int i) {
        C24750yX.A0G(enumC131556Ha, 3);
        this.A0H.DAl(fbUserSession, c40821JTx, enumC131556Ha, mediaResource, i);
    }

    @Override // p000X.InterfaceC44621Kzf
    public void DCP(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        this.A0Q.DCP(fbUserSession);
    }

    @Override // p000X.InterfaceC44446Kwo
    public void DHw() {
        this.A0J.DHw();
    }

    @Override // p000X.InterfaceC44525Ky7
    public void DKK(FbUserSession fbUserSession, C40821JTx c40821JTx, EnumC131556Ha enumC131556Ha, MediaResource mediaResource, int i, boolean z) {
        C24750yX.A0G(enumC131556Ha, 2);
        this.A0P.DKK(fbUserSession, c40821JTx, enumC131556Ha, mediaResource, i, z);
    }

    @Override // p000X.InterfaceC44621Kzf
    public boolean isVisible() {
        return this.A0Q.isVisible();
    }
}
