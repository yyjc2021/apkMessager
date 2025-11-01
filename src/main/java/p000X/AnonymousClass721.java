package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.721, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass721 extends C71A {
    public FbUserSession A00;
    public C23947BRy A01;
    public C41681s6 A02;
    public LithoView A03;
    public C34781ei A04;
    public ThreadKey A05;
    public InterfaceC22212Ahp A06;
    public C146726t2 A07;
    public C146716t1 A08;
    public C6BA A09;
    public MigColorScheme A0A;
    public InterfaceC30163EAx A0B;
    public InterfaceC164877mu A0C;
    public InterfaceC162977jh A0D;
    public C146356sR A0E;
    public Integer A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A00(AnonymousClass721 anonymousClass721, InterfaceC1518978u interfaceC1518978u) {
        boolean z;
        if (((C70N) interfaceC1518978u.AW9(C70N.class)).A01 != null) {
            z = C18N.A1X(C1CO.A0A(anonymousClass721.A00), 36321052366160977L);
        }
        C23947BRy c23947BRy = ((BWG) interfaceC1518978u.AW9(BWG.class)).A00;
        if (anonymousClass721.A04.A1T(C18O.A0g(anonymousClass721.A05))) {
            FbUserSession fbUserSession = anonymousClass721.A00;
            C24750yX.A0G(fbUserSession, 0);
            if ((C34781ei.A04(fbUserSession) instanceof C5X2) && !c23947BRy.A03) {
                return C0RG.A0C;
            }
        }
        return z ? C0RG.A01 : anonymousClass721.A0N ? C0RG.A0N : C0RG.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0131  */
    @Override // p000X.C71A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A01(FbUserSession fbUserSession, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs) {
        C1GB c1gbA01;
        boolean z;
        List list;
        C142566lf c142566lf;
        Integer numA00 = A00(this, interfaceC1518978u);
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            c1gbA01 = super.A01(fbUserSession, capabilities, interfaceC1518978u, c137236bs);
        } else if (iIntValue == 3) {
            FbUserSession fbUserSession2 = this.A00;
            C24750yX.A0G(fbUserSession2, 0);
            if (C5TP.A01(capabilities)) {
                boolean z2 = C18N.A1X(C1CO.A08(), 36323766783070832L);
                C41681s6 c41681s6 = this.A02;
                C9Q4 c9q4 = new C9Q4();
                C154547Jr c154547Jr = new C154547Jr(c9q4, c41681s6, 0, 0);
                c154547Jr.A03 = new String[]{"aboveComposerBannerLayout", "audioEventTrigger", "audioLayout", "belowComposerSpaceHandler", "capabilities", "colorSchemeLayout", "composerContext", "composerReplacementLayout", "drawerLayout", "externalSharePreviewLayout", "fbUserSession", "galleryLayout", "hotLikeLayout", "isBizVoiceAgent", "leftButtons", "mentionsLayout", "messageReplySummaryLayout", "softInputLayout", "textInputProxy", "textLayout", "threadKey", "updateTimerTrigger", "updateVolumeTrigger", "vaultContext"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(24);
                c154547Jr.A02 = bitSetA1D;
                c154547Jr.A01 = c9q4;
                c154547Jr.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9q4.A0I = c137236bs;
                bitSetA1D.set(6);
                c9q4.A07 = this.A09;
                bitSetA1D.set(23);
                c154547Jr.A0T();
                ThreadKey threadKey = this.A05;
                c9q4.A05 = threadKey;
                bitSetA1D.set(20);
                InterfaceC164877mu interfaceC164877mu = this.A0C;
                c9q4.A02 = interfaceC164877mu.Aa0();
                bitSetA1D.set(1);
                c9q4.A03 = interfaceC164877mu.BM6();
                bitSetA1D.set(21);
                c9q4.A04 = interfaceC164877mu.BM7();
                bitSetA1D.set(22);
                c9q4.A0U = this.A0E;
                bitSetA1D.set(18);
                c9q4.A0d = z2;
                c154547Jr.A01.A0K = (C72A) super.A08.getValue();
                C70O c70o = (C70O) interfaceC1518978u.AW9(C70O.class);
                C9Q4 c9q42 = c154547Jr.A01;
                c9q42.A0A = c70o;
                c154547Jr.A02.set(0);
                c9q42.A08 = this.A0B;
                c154547Jr.A01.A0F = (C70K) interfaceC1518978u.AW9(C70K.class);
                c154547Jr.A02.set(2);
                c154547Jr.A01.A0V = InterfaceC1518978u.A01(interfaceC1518978u);
                c154547Jr.A02.set(5);
                c154547Jr.A01.A0R = (C70N) interfaceC1518978u.AW9(C70N.class);
                c154547Jr.A02.set(7);
                c154547Jr.A01.A0J = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                c154547Jr.A02.set(8);
                c154547Jr.A01.A0M = (C70F) interfaceC1518978u.AW9(C70F.class);
                c154547Jr.A02.set(11);
                c154547Jr.A01.A0O = (C70M) interfaceC1518978u.AW9(C70M.class);
                c154547Jr.A02.set(15);
                c154547Jr.A01.A0P = (C1509170k) interfaceC1518978u.AW9(C1509170k.class);
                c154547Jr.A02.set(16);
                c154547Jr.A01.A0L = (C1509470n) interfaceC1518978u.AW9(C1509470n.class);
                c154547Jr.A02.set(9);
                c154547Jr.A01.A0S = (C70B) interfaceC1518978u.AW9(C70B.class);
                c154547Jr.A02.set(17);
                c154547Jr.A01.A0T = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                c154547Jr.A02.set(19);
                c154547Jr.A01.A0E = (C70x) interfaceC1518978u.AWb(C70x.class);
                c154547Jr.A01.A0B = (C70q) interfaceC1518978u.AWb(C70q.class);
                c154547Jr.A01.A06 = (AnonymousClass714) interfaceC1518978u.AWb(AnonymousClass714.class);
                c154547Jr.A01.A0W = (C72B) interfaceC1518978u.AWb(C72B.class);
                c154547Jr.A01.A0C = (C72C) interfaceC1518978u.AWb(C72C.class);
                c154547Jr.A01.A0D = (AnonymousClass722) interfaceC1518978u.AWb(AnonymousClass722.class);
                C70C c70c = (C70C) interfaceC1518978u.AW9(C70C.class);
                C9Q4 c9q43 = c154547Jr.A01;
                c9q43.A0N = c70c;
                c154547Jr.A02.set(12);
                c9q43.A0G = interfaceC164877mu;
                List listCjW = this.A0D.CjW(capabilities, interfaceC1518978u);
                C9Q4 c9q44 = c154547Jr.A01;
                c9q44.A0Y = listCjW;
                BitSet bitSet = c154547Jr.A02;
                bitSet.set(14);
                c9q44.A0c = this.A0J;
                bitSet.set(13);
                c9q44.A01 = fbUserSession2;
                bitSet.set(10);
                c9q44.A09 = capabilities;
                bitSet.set(4);
                c9q44.A0Z = this.A0G;
                c9q44.A0a = this.A0H;
                c9q44.A0H = super.A05;
                bitSet.set(3);
                c9q44.A0b = this.A0I;
                c9q44.A00 = super.A00;
                c9q44.A0X = super.A07;
                boolean z3 = false;
                c154547Jr.A1p(C2H0.LTR);
                C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
                boolean zA1T = c34781ei.A1T(C18O.A0g(threadKey));
                boolean zA1T2 = AnonymousClass001.A1T(interfaceC1518978u.AWb(AnonymousClass722.class));
                AnonymousClass722 anonymousClass722 = (AnonymousClass722) interfaceC1518978u.AWb(AnonymousClass722.class);
                if (anonymousClass722 != null && anonymousClass722.A04) {
                    z3 = true;
                }
                if (threadKey.A16() && (zA1T || zA1T2 || z3 || c34781ei.A1F(fbUserSession2))) {
                    c154547Jr.A01.A0Q = (AnonymousClass716) interfaceC1518978u.AW9(AnonymousClass716.class);
                }
                AbstractC88894Cm.A05(c154547Jr.A02, c154547Jr.A03, 24);
                c154547Jr.A0D();
                C9Q4 c9q45 = c154547Jr.A01;
                C24750yX.A0C(c9q45);
                if ((interfaceC1518978u.AWb(AnonymousClass722.class) == null || ((C70N) interfaceC1518978u.AW9(C70N.class)).A00 != 5) && !((c142566lf = ((C70N) interfaceC1518978u.AW9(C70N.class)).A01) == null && (c142566lf = ((C70O) interfaceC1518978u.AW9(C70O.class)).A00) == null)) {
                    int i = c142566lf.A01;
                    HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                    C24750yX.A0C(heterogeneousMapA00);
                    c1gbA01 = new C24951Bo4(c9q45, this.A06, heterogeneousMapA00, i);
                } else {
                    c1gbA01 = c9q45;
                }
            }
        } else if (iIntValue != 1) {
            CharSequence charSequence = (CharSequence) ((BWG) interfaceC1518978u.AW9(BWG.class)).A00.A00;
            C147186tn c147186tnA01 = InterfaceC1518978u.A01(interfaceC1518978u);
            InterfaceC22548AnS interfaceC22548AnS = c147186tnA01.A03;
            C24750yX.A0C(interfaceC22548AnS);
            Integer num = c147186tnA01.A04;
            int iIntValue2 = num != null ? num.intValue() : interfaceC22548AnS.CsH(C0RG.A0u);
            FbUserSession fbUserSession3 = this.A00;
            MigColorScheme migColorScheme = this.A0A;
            C22398Aky c22398Aky = new C22398Aky(13, c137236bs, this);
            C22398Aky c22398Aky2 = new C22398Aky(14, c137236bs, this);
            C24750yX.A0G(fbUserSession3, 1);
            C24750yX.A0G(charSequence, 2);
            C24750yX.A0G(migColorScheme, 3);
            C24620Bij c24620Bij = new C24620Bij();
            c24620Bij.A01 = fbUserSession3;
            c24620Bij.A03 = charSequence;
            c24620Bij.A02 = migColorScheme;
            c24620Bij.A00 = iIntValue2;
            c24620Bij.A05 = c22398Aky;
            c24620Bij.A04 = c22398Aky2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA01 = c24620Bij;
        } else {
            C70N c70n = (C70N) interfaceC1518978u.AW9(C70N.class);
            C49332Fj c49332Fj = new C49332Fj(new C29973E3o(new C29973E3o(c137236bs, 9), 8));
            C147186tn c147186tnA012 = InterfaceC1518978u.A01(interfaceC1518978u);
            InterfaceC22548AnS interfaceC22548AnS2 = c147186tnA012.A03;
            C24750yX.A0C(interfaceC22548AnS2);
            C142566lf c142566lf2 = c70n.A01;
            if (c142566lf2 != null) {
                C195339Jg c195339JgA06 = C9Q5.A06(this.A02);
                c195339JgA06.A2Q(this.A00);
                c195339JgA06.A01.A02 = c49332Fj;
                c195339JgA06.A2P(c70n.A00);
                c195339JgA06.A2T(c147186tnA012);
                c195339JgA06.A2R((C5NW) interfaceC22548AnS2);
                c195339JgA06.A2S(c142566lf2);
                C9Q5 c9q5A2N = c195339JgA06.A2N();
                C24750yX.A0F(c9q5A2N);
                c1gbA01 = c9q5A2N;
            } else {
                c1gbA01 = new C479929i();
            }
        }
        this.A0F = numA00;
        this.A01 = ((BWG) interfaceC1518978u.AW9(BWG.class)).A00;
        this.A0M = !((C70x) interfaceC1518978u.AW9(C70x.class)).A01.isEmpty();
        C186398pv c186398pv = ((AnonymousClass716) interfaceC1518978u.AW9(AnonymousClass716.class)).A00;
        if (c186398pv == null || (list = (List) c186398pv.A00) == null) {
            z = false;
        } else {
            boolean zIsEmpty = list.isEmpty();
            z = true;
            if (zIsEmpty) {
            }
        }
        this.A0L = z;
        this.A0K = ((C70F) interfaceC1518978u.AW9(C70F.class)).A06;
        return c1gbA01;
    }
}
