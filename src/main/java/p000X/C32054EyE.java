package p000X;

import android.content.Context;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.plugins.directadd.omnipickersubtitle.DirectAddOmnipickerSubtitle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyE */
/* loaded from: classes7.dex */
public final class C32054EyE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Pj8 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2BJ A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C44811xz A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34441GSb A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CommunityMessagingFbGroupType A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FSY A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadSummary A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fx2 A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fx3 A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30117E9d A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30118E9e A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAF A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36398HQy A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45J A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82763se A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2B8 A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36305HNg A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C35454GsY A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36311HNm A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public UBW A0O;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Predicate A0Q;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0R;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0S;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0T;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0U;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0W;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0X;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Runnable A0Y;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0Z;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0a;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0b;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0c;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0d;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0e;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0f;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0g;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0h;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0i;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0j;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0k;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0l;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0m;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0n;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0o;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0p;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0q;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Set A0r;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0s;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0t;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0u;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0v;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0w;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0x;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A10;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A11;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A12;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A13;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A14;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A15;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A16;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A17;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A18;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A19;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A1G;
    public static final Set A1I = AnonymousClass001.A0x();
    public static final Pj8 A1H = Pj8.A0u;

    public C32054EyE() {
        super("OmnipickerGroupCentricLayout");
        this.A0r = A1I;
        this.A03 = A1H;
        this.A15 = true;
        this.A0n = "";
    }

    public static Ev0 A05(C41681s6 c41681s6) {
        C32054EyE c32054EyE = new C32054EyE();
        Ev0 ev0 = new Ev0(c32054EyE, c41681s6, 0, 0);
        ev0.A03 = new String[]{"colorScheme", "dummySearchBarListener", "fbUserSession", "headerButtonText", "headerListener", "headerTitleText", "initialSearchText", "isConnectedToInternet", "isFinalResult", "isFinishButtonEnabled", "isSearchNullState", "isSearching", "isServerFailed", "listOnScrollListener", "listener", "onTileClickListener", "scrollController", "searchBarListener", "searchSurface", "sections", "selectedUsers", "shouldShowFooterNux"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(22);
        ev0.A02 = bitSetA1D;
        ev0.A01 = c32054EyE;
        ev0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ev0;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02("transition_key_for_suggestion_list");
        c51932RwA02.A03(C2IU.A08);
        C51932Rw c51932RwA022 = AbstractC51872Rq.A02("transition_key_for_horizontal_list");
        c51932RwA022.A03(C2IU.A00);
        c51932RwA022.A01(0.0f);
        c51932RwA022.A02(0.0f);
        return new C123295rH(c51932RwA02, c51932RwA022);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1472104933) {
            C4AQ c4aq = c89744Gn.A00.A01;
            String str = ((C27484Cvt) obj).A01;
            Fx3 fx3 = ((C32054EyE) c4aq).A0D;
            if (fx3 != null) {
                fx3.A00.A0R = str;
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1803022739) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C32072EyW c32072EyW = (C32072EyW) AbstractC165617oR.A0K(c41681s6);
                Runnable runnable = ((C32054EyE) c4aq2).A0Y;
                if (!c32072EyW.A00) {
                    if (c41681s6.A02 != null) {
                        c41681s6.A0T(new C52122Sr(new Object[0], 0), "updateState:OmnipickerGroupCentricLayout.onMarkHasBeenVisibleAtLeastOnce");
                    }
                    if (runnable != null) {
                        runnable.run();
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ee A[Catch: Exception -> 0x041c, all -> 0x0422, TryCatch #2 {Exception -> 0x041c, blocks: (B:196:0x0399, B:198:0x039d, B:200:0x03a3, B:208:0x03bf, B:210:0x03c8, B:212:0x03cf, B:214:0x03d3, B:215:0x03d5, B:216:0x03d9, B:226:0x03f1, B:228:0x0403, B:229:0x0419, B:224:0x03ed, B:219:0x03e2, B:225:0x03ee, B:201:0x03a8, B:203:0x03ae, B:205:0x03b2, B:206:0x03b7), top: B:314:0x0399, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0438 A[Catch: all -> 0x063a, TRY_LEAVE, TryCatch #3 {all -> 0x063a, blocks: (B:193:0x0385, B:195:0x0389, B:237:0x042f, B:234:0x0423, B:249:0x045f, B:250:0x0462, B:238:0x0432, B:240:0x0438, B:242:0x044d, B:246:0x0454, B:196:0x0399, B:198:0x039d, B:200:0x03a3, B:208:0x03bf, B:210:0x03c8, B:212:0x03cf, B:214:0x03d3, B:215:0x03d5, B:216:0x03d9, B:226:0x03f1, B:228:0x0403, B:229:0x0419, B:224:0x03ed, B:219:0x03e2, B:225:0x03ee, B:201:0x03a8, B:203:0x03ae, B:205:0x03b2, B:206:0x03b7, B:231:0x041d, B:232:0x0421, B:241:0x0442, B:244:0x0452), top: B:316:0x0385, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0516 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x052b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0547 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0555 A[PHI: r0
      0x0555: PHI (r0v147 boolean) = (r0v146 boolean), (r0v148 boolean) binds: [B:291:0x054d, B:293:0x0551] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0639 A[RETURN] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C25465Bx3 c25465Bx3A2N;
        ExH exH;
        C2H9 c2h9A2N;
        C32052EyC c32052EyC;
        C22723AqT c22723AqTA2N;
        C29h c29hA2N;
        C2H9 c2h9A2N2;
        C2H9 c2h9A2N3;
        Ev7 ev7;
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Long lA0j;
        Boolean boolBZU;
        FbUserSession fbUserSession = this.A04;
        ImmutableList immutableList = this.A0S;
        ImmutableList immutableList2 = this.A0U;
        boolean z = this.A12;
        boolean z2 = this.A1A;
        boolean z3 = this.A1G;
        InterfaceC36398HQy interfaceC36398HQy = this.A0H;
        InterfaceC30117E9d interfaceC30117E9d = this.A0E;
        EAF eaf = this.A0G;
        InterfaceC30118E9e interfaceC30118E9e = this.A0F;
        C45J c45j = this.A0I;
        AbstractC89334Eq abstractC89334Eq = this.A02;
        C52082Sn c52082Sn = this.A05;
        String str = this.A0i;
        boolean z4 = this.A13;
        boolean z5 = this.A18;
        boolean z6 = this.A17;
        boolean z7 = this.A11;
        boolean z8 = this.A19;
        C2B8 c2b8 = this.A0K;
        CharSequence charSequence = this.A0X;
        CharSequence charSequence2 = this.A0V;
        MigColorScheme migColorScheme = this.A0P;
        C2BJ c2bj = this.A06;
        C34441GSb c34441GSb = this.A08;
        String str2 = this.A0c;
        UBW ubw = this.A0O;
        boolean z9 = this.A10;
        String str3 = this.A0e;
        String str4 = this.A0Z;
        String str5 = this.A0g;
        String str6 = this.A0f;
        String str7 = this.A0n;
        C44811xz c44811xz = this.A07;
        boolean z10 = this.A16;
        String str8 = this.A0k;
        String str9 = this.A0p;
        String str10 = this.A0l;
        Fx2 fx2 = this.A0C;
        InterfaceC36305HNg interfaceC36305HNg = this.A0L;
        int i2 = this.A01;
        Set set = this.A0r;
        boolean z11 = this.A1F;
        boolean z12 = this.A1C;
        boolean z13 = this.A1B;
        boolean z14 = this.A0w;
        boolean z15 = this.A0x;
        boolean z16 = this.A0v;
        boolean z17 = this.A0z;
        String str11 = this.A0d;
        String str12 = this.A0o;
        boolean z18 = this.A1D;
        int i3 = this.A00;
        boolean z19 = this.A0u;
        boolean z20 = this.A0t;
        List list = this.A0q;
        ImmutableList immutableList3 = this.A0R;
        Predicate predicate = this.A0Q;
        boolean z21 = this.A15;
        boolean z22 = this.A1E;
        ImmutableList immutableList4 = this.A0T;
        ThreadSummary threadSummary = this.A0B;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = this.A09;
        boolean z23 = this.A0s;
        boolean z24 = this.A0y;
        boolean z25 = this.A14;
        String str13 = this.A0h;
        C35454GsY c35454GsY = this.A0M;
        InterfaceC36311HNm interfaceC36311HNm = this.A0N;
        String str14 = this.A0m;
        String str15 = this.A0a;
        String str16 = this.A0b;
        FSY fsy = this.A0A;
        Pj8 pj8 = this.A03;
        AbstractC272018e.A05(147916);
        AbstractC22352AkD.A1I(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2A("suggestions_list");
        c2SdA05.A2a(true);
        c2SdA05.A2R(abstractC89334Eq);
        C32123EzN c32123EzN = new C32123EzN();
        c32123EzN.A00 = fbUserSession;
        c32123EzN.A0D = immutableList;
        c32123EzN.A0e = !z;
        c32123EzN.A0X = z2;
        c32123EzN.A0c = z3;
        c32123EzN.A0S = z7;
        c32123EzN.A0W = z8;
        c32123EzN.A06 = interfaceC36398HQy;
        c32123EzN.A09 = ubw;
        c32123EzN.A07 = c2b8;
        c32123EzN.A0V = z5;
        c32123EzN.A0d = !z24;
        c32123EzN.A08 = interfaceC36305HNg;
        c32123EzN.A01 = c2bj;
        c32123EzN.A03 = c34441GSb;
        c32123EzN.A0H = str2;
        c32123EzN.A0f = (z5 || immutableList2.isEmpty()) ? false : true;
        c32123EzN.A0F = immutableList2;
        c32123EzN.A0C = immutableList3;
        c32123EzN.A0B = predicate;
        c32123EzN.A0U = z21;
        c32123EzN.A0a = z22;
        c32123EzN.A0E = immutableList4;
        c32123EzN.A0K = str7;
        c32123EzN.A0N = set;
        c32123EzN.A0b = z11;
        c32123EzN.A0Z = z12;
        c32123EzN.A0Y = z13;
        c32123EzN.A0P = z14;
        c32123EzN.A0Q = z15;
        c32123EzN.A0O = z16;
        c32123EzN.A0R = z17;
        c32123EzN.A0G = z9 ? str4 : null;
        c32123EzN.A02 = c44811xz;
        c32123EzN.A0A = migColorScheme;
        c32123EzN.A0M = list;
        c32123EzN.A0T = z25;
        c32123EzN.A0I = str11;
        c32123EzN.A0L = str12;
        c32123EzN.A05 = threadSummary;
        c32123EzN.A04 = communityMessagingFbGroupType;
        c2SdA05.A2W(c32123EzN);
        c2SdA05.A0K();
        c2SdA05.A2C("transition_key_for_suggestion_list");
        if (z10) {
            c2SdA05.A1F(i2);
        }
        C169037vG c169037vGA2O = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C25453Bwr c25453Bwr = null;
        c26uA01.A1l(c41681s6.A0C(C32054EyE.class, "OmnipickerGroupCentricLayout"));
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        if (!z5 || z23) {
            C24044BYr c24044BYrA05 = C25465Bx3.A05(c41681s6);
            C25465Bx3 c25465Bx3 = c24044BYrA05.A01;
            c25465Bx3.A00 = fbUserSession;
            BitSet bitSet = c24044BYrA05.A02;
            bitSet.set(2);
            c25465Bx3.A01 = interfaceC30118E9e;
            bitSet.set(4);
            c25465Bx3.A07 = z4;
            bitSet.set(3);
            c25465Bx3.A05 = charSequence;
            bitSet.set(5);
            c25465Bx3.A04 = charSequence2;
            bitSet.set(0);
            c25465Bx3.A02 = migColorScheme;
            bitSet.set(1);
            c25465Bx3.A06 = "omnipicker_next_flow";
            c25465Bx3.A08 = true;
            c25465Bx3A2N = c24044BYrA05.A2N();
        } else {
            C24750yX.A0G(fbUserSession, 1);
            C31919Evl c31919Evl = new C31919Evl();
            c31919Evl.A00 = fbUserSession;
            c31919Evl.A01 = eaf;
            c31919Evl.A03 = str;
            c31919Evl.A04 = !z6;
            c31919Evl.A02 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25465Bx3A2N = c31919Evl;
        }
        c26uA01.A2P(c25465Bx3A2N);
        C24989Bog c24989Bog = null;
        if (!z10 || z5) {
            exH = null;
        } else {
            ExH exH2 = new ExH();
            C31811Etm c31811Etm = new C31811Etm(exH2, c41681s6, 0, 0);
            String[] strArr = {"fbUserSession", "listener", "locationText", "message", "timeText"};
            c31811Etm.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c31811Etm.A02 = bitSetA1D;
            c31811Etm.A01 = exH2;
            c31811Etm.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            exH2.A00 = fbUserSession;
            bitSetA1D.set(0);
            exH2.A03 = str8;
            bitSetA1D.set(3);
            exH2.A04 = str9;
            bitSetA1D.set(4);
            exH2.A02 = str10;
            bitSetA1D.set(2);
            exH2.A01 = fx2;
            AbstractC93744aC.A1G(c31811Etm, bitSetA1D, strArr, 1, 5);
            exH = c31811Etm.A01;
        }
        c26uA01.A2P(exH);
        if (!z5 && z18) {
            C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
            c169057vIA05.A2Y(str3);
            c169057vIA05.A01.A0h = true;
            c169057vIA05.A2M(true);
            c169057vIA05.A2R(1);
            c169057vIA05.A2Q(2132029520);
            C1282762f c1282762f = new C1282762f();
            c1282762f.A01(migColorScheme.B7S());
            c1282762f.A00.put(-16842910, migColorScheme.Ak8());
            c169057vIA05.A2T(c1282762f.A00());
            C1282762f c1282762f2 = new C1282762f();
            c1282762f2.A01(migColorScheme.BCT());
            c1282762f2.A00.put(-16842910, migColorScheme.Ak8());
            c169057vIA05.A2S(c1282762f2.A00());
            c169057vIA05.A15(0);
            AbstractC93744aC.A1D(c169057vIA05, EnumC45451zD.A03);
            AbstractC165617oR.A1C(c169057vIA05, EnumC45451zD.A05);
            c169057vIA05.A2A("omnipicker_name_your_new_chat_input_box");
            c169057vIA05.A2Z(i3 > 0 ? Arrays.asList(new InputFilter.LengthFilter(i3)) : Collections.emptyList());
            c169057vIA05.A2W(c41681s6.A0E(C32054EyE.class, "OmnipickerGroupCentricLayout", -1472104933));
            c169037vGA2O = c169057vIA05.A2O();
        }
        c26uA01.A2P(c169037vGA2O);
        C33663FtR c33663FtR = (C33663FtR) C1Y5.A00("com_facebook_messaging_omnipicker_plugins_interfaces_subtitle_OmnipickerSubtitleInterfaceSpec", "All", new Object[]{fbUserSession, c41681s6.A0C, threadSummary});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C32790Fbt c32790Fbt = c33663FtR.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32790Fbt.A05;
        c1ye.A05("messaging.omnipicker.subtitle.OmnipickerSubtitleInterfaceSpec", "getSubtitle");
        try {
            if (c32790Fbt.A06 == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = c32790Fbt.A05;
                String strA00 = AbstractC165597oP.A00(163);
                c1ye2.A02("messaging.communitymessaging.directadd.omnipickersubtitle.DirectAddOmnipickerSubtitle");
                try {
                    try {
                        C4H2 c4h2 = c32790Fbt.A02;
                        if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                            int i4 = C1Y5.A00;
                            zA00 = (AbstractC33573Frr.A00 != i4 || (bool = AbstractC33573Frr.A01) == null) ? AbstractC33573Frr.A00(c1ye2, atomicIntegerA15, i4) : bool.booleanValue();
                        } else {
                            zA00 = boolBZU.booleanValue();
                        }
                        if (zA00) {
                            ThreadSummary threadSummary2 = c32790Fbt.A04;
                            FbUserSession fbUserSession2 = c32790Fbt.A01;
                            C24750yX.A0G(fbUserSession2, 1);
                            if (threadSummary2 == null) {
                                obj = C1Y5.A03;
                                c32790Fbt.A06 = obj;
                                C18P.A17(c1ye2);
                                if (c32790Fbt.A06 != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.directadd.omnipickersubtitle.DirectAddOmnipickerSubtitle", "getSubtitle");
                                    try {
                                        try {
                                            String strA0t = C18N.A0t(c32790Fbt.A03.A00, 2132021658);
                                            C18P.A18(c1ye);
                                            c1ye.A00();
                                            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                                            AbstractC22358AkJ.A1P(c2heA0n, strA0t);
                                            AbstractC165617oR.A1C(c2heA0n, EnumC45451zD.A04);
                                            AbstractC93744aC.A1D(c2heA0n, EnumC45451zD.A06);
                                            c2h9A2N = c2heA0n.A2N();
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                } else {
                                    c1ye.A00();
                                    c2h9A2N = null;
                                }
                                c26uA01.A2P(c2h9A2N);
                                AnonymousClass271 anonymousClass271 = null;
                                if (c35454GsY != null) {
                                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A01.A2V();
                                    EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                                    AbstractC165617oR.A1H(anonymousClass273A01, enumC45451zD);
                                    AbstractC165617oR.A1F(anonymousClass273A01, enumC45451zD);
                                    C31861Eue c31861EueA05 = C32044Ey4.A05(c41681s6);
                                    C32044Ey4 c32044Ey4 = c31861EueA05.A01;
                                    c32044Ey4.A00 = fbUserSession;
                                    BitSet bitSet2 = c31861EueA05.A02;
                                    bitSet2.set(1);
                                    c32044Ey4.A01 = c35454GsY;
                                    bitSet2.set(2);
                                    c32044Ey4.A02 = migColorScheme;
                                    bitSet2.set(0);
                                    anonymousClass273A01.A2O(c31861EueA05);
                                    anonymousClass271 = anonymousClass273A01.A00;
                                }
                                c26uA01.A2P(anonymousClass271);
                                if (c35454GsY == null || interfaceC36311HNm == null) {
                                    c32052EyC = null;
                                } else {
                                    C31857Eua c31857EuaA05 = C32052EyC.A05(c41681s6);
                                    C32052EyC c32052EyC2 = c31857EuaA05.A01;
                                    c32052EyC2.A00 = fbUserSession;
                                    BitSet bitSet3 = c31857EuaA05.A02;
                                    bitSet3.set(1);
                                    c32052EyC2.A01 = interfaceC36311HNm;
                                    bitSet3.set(0);
                                    if (str16 == null) {
                                        str16 = "";
                                    }
                                    c32052EyC2.A04 = str16;
                                    bitSet3.set(2);
                                    c32052EyC2.A03 = str15;
                                    c32052EyC2.A02 = migColorScheme;
                                    c32052EyC2.A06 = true;
                                    AbstractC88894Cm.A03(bitSet3, c31857EuaA05.A03);
                                    c31857EuaA05.A0D();
                                    c32052EyC = c31857EuaA05.A01;
                                }
                                c26uA01.A2P(c32052EyC);
                                if (c35454GsY != null) {
                                    C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s6);
                                    c22722AqSA05.A2P(migColorScheme);
                                    c22723AqTA2N = c22722AqSA05.A2N();
                                } else {
                                    c22723AqTA2N = null;
                                }
                                c26uA01.A2P(c22723AqTA2N);
                                if (z19) {
                                    c29hA2N = null;
                                } else if (z5) {
                                    c29hA2N = null;
                                } else {
                                    C480129k c480129kA05 = C29h.A05(c41681s6);
                                    c480129kA05.A2P(fbUserSession);
                                    c480129kA05.A2A(AbstractC22351AkC.A00(671));
                                    c480129kA05.A2Q(c45j);
                                    C29h c29h = c480129kA05.A01;
                                    c29h.A05 = null;
                                    AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
                                    c480129kA05.A0L();
                                    AbstractC165617oR.A1D(c480129kA05, EnumC45451zD.A04);
                                    c29h.A0A = str13;
                                    c29hA2N = c480129kA05.A2N();
                                }
                                c26uA01.A2P(c29hA2N);
                                if (str5 == null) {
                                    c2h9A2N2 = null;
                                } else {
                                    C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str5, 0);
                                    c2heA0h.A2X();
                                    c2heA0h.A2U();
                                    AbstractC93744aC.A1D(c2heA0h, EnumC45451zD.A06);
                                    c2h9A2N2 = c2heA0h.A2N();
                                }
                                c26uA01.A2P(c2h9A2N2);
                                if (str6 == null) {
                                    c2h9A2N3 = null;
                                } else {
                                    C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                                    AbstractC22358AkJ.A1P(c2heA0n2, str6);
                                    AbstractC165617oR.A1C(c2heA0n2, EnumC45451zD.A05);
                                    AbstractC93744aC.A1D(c2heA0n2, EnumC45451zD.A06);
                                    c2h9A2N3 = c2heA0n2.A2N();
                                }
                                c26uA01.A2P(c2h9A2N3);
                                ev7 = null;
                                if (z10 && !z5) {
                                    C24750yX.A0G(fbUserSession, 1);
                                    ev7 = new Ev7();
                                    ev7.A00 = fbUserSession;
                                    ev7.A01 = migColorScheme;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                c26uA01.A2P(ev7);
                                if (!z20 && !z5) {
                                    boolean zIsEmpty = immutableList2.isEmpty();
                                    if (immutableList4 != null ? !zIsEmpty : !zIsEmpty || !immutableList4.isEmpty()) {
                                        C24008BXh c24008BXhA05 = C25453Bwr.A05(c41681s6);
                                        C25453Bwr c25453Bwr2 = c24008BXhA05.A01;
                                        c25453Bwr2.A00 = fbUserSession;
                                        BitSet bitSet4 = c24008BXhA05.A02;
                                        bitSet4.set(1);
                                        c25453Bwr2.A05 = immutableList2;
                                        bitSet4.set(4);
                                        c25453Bwr2.A04 = immutableList4;
                                        c25453Bwr2.A02 = interfaceC30117E9d;
                                        bitSet4.set(2);
                                        c24008BXhA05.A2C("transition_key_for_horizontal_list");
                                        c24008BXhA05.A0S();
                                        c25453Bwr2.A01 = c52082Sn;
                                        bitSet4.set(3);
                                        c25453Bwr2.A03 = migColorScheme;
                                        bitSet4.set(0);
                                        c24008BXhA05.A0L();
                                        AbstractC88894Cm.A04(bitSet4, c24008BXhA05.A03);
                                        c24008BXhA05.A0D();
                                        c25453Bwr = c24008BXhA05.A01;
                                    }
                                }
                                c26uA01.A2P(c25453Bwr);
                                c26uA01.A2O(c2SdA05);
                                if (fsy != null && !z5) {
                                    boolean zIsEmpty2 = immutableList2.isEmpty();
                                    if (immutableList4 == null) {
                                        if (zIsEmpty2) {
                                            c24989Bog = new C24989Bog(pj8, fbUserSession, fsy, threadSummary, str14);
                                        }
                                    } else if (zIsEmpty2) {
                                        zIsEmpty2 = immutableList4.isEmpty();
                                        if (zIsEmpty2) {
                                        }
                                    }
                                }
                                c26uA01.A2P(c24989Bog);
                                c26uA01.A0S();
                                C26T c26t = c26uA01.A00;
                                if (!z10) {
                                    return c26t;
                                }
                                C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                                c22826AsKA05.A2R(c26t);
                                c22826AsKA05.A2S(true);
                                return c22826AsKA05.A2N();
                            }
                            EnumC28011By enumC28011By = threadSummary2.A0c;
                            if (enumC28011By == null || enumC28011By != EnumC28011By.A0E) {
                                threadKey = threadSummary2.A0g;
                                if (threadKey == null) {
                                    lA0j = null;
                                }
                                if (!C1289065j.A01(lA0j, threadSummary2.A06)) {
                                    C272118f.A01(67843);
                                    if (C18N.A1X(C1CO.A03(), 72341006044895528L)) {
                                        Context context = c32790Fbt.A00;
                                        C24750yX.A0G(context, 2);
                                        DirectAddOmnipickerSubtitle directAddOmnipickerSubtitle = new DirectAddOmnipickerSubtitle();
                                        directAddOmnipickerSubtitle.A01 = fbUserSession2;
                                        directAddOmnipickerSubtitle.A00 = context;
                                        directAddOmnipickerSubtitle.A02 = threadSummary2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c32790Fbt.A03 = directAddOmnipickerSubtitle;
                                        obj = C1Y5.A02;
                                    }
                                    c32790Fbt.A06 = obj;
                                    C18P.A17(c1ye2);
                                    if (c32790Fbt.A06 != C1Y5.A03) {
                                    }
                                    c26uA01.A2P(c2h9A2N);
                                    AnonymousClass271 anonymousClass2712 = null;
                                    if (c35454GsY != null) {
                                    }
                                    c26uA01.A2P(anonymousClass2712);
                                    if (c35454GsY == null) {
                                        c32052EyC = null;
                                    }
                                    c26uA01.A2P(c32052EyC);
                                    if (c35454GsY != null) {
                                    }
                                    c26uA01.A2P(c22723AqTA2N);
                                    if (z19) {
                                    }
                                    c26uA01.A2P(c29hA2N);
                                    if (str5 == null) {
                                    }
                                    c26uA01.A2P(c2h9A2N2);
                                    if (str6 == null) {
                                    }
                                    c26uA01.A2P(c2h9A2N3);
                                    ev7 = null;
                                    if (z10) {
                                        C24750yX.A0G(fbUserSession, 1);
                                        ev7 = new Ev7();
                                        ev7.A00 = fbUserSession;
                                        ev7.A01 = migColorScheme;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    c26uA01.A2P(ev7);
                                    if (!z20) {
                                        boolean zIsEmpty3 = immutableList2.isEmpty();
                                        if (immutableList4 != null) {
                                            C24008BXh c24008BXhA052 = C25453Bwr.A05(c41681s6);
                                            C25453Bwr c25453Bwr22 = c24008BXhA052.A01;
                                            c25453Bwr22.A00 = fbUserSession;
                                            BitSet bitSet42 = c24008BXhA052.A02;
                                            bitSet42.set(1);
                                            c25453Bwr22.A05 = immutableList2;
                                            bitSet42.set(4);
                                            c25453Bwr22.A04 = immutableList4;
                                            c25453Bwr22.A02 = interfaceC30117E9d;
                                            bitSet42.set(2);
                                            c24008BXhA052.A2C("transition_key_for_horizontal_list");
                                            c24008BXhA052.A0S();
                                            c25453Bwr22.A01 = c52082Sn;
                                            bitSet42.set(3);
                                            c25453Bwr22.A03 = migColorScheme;
                                            bitSet42.set(0);
                                            c24008BXhA052.A0L();
                                            AbstractC88894Cm.A04(bitSet42, c24008BXhA052.A03);
                                            c24008BXhA052.A0D();
                                            c25453Bwr = c24008BXhA052.A01;
                                        } else {
                                            C24008BXh c24008BXhA0522 = C25453Bwr.A05(c41681s6);
                                            C25453Bwr c25453Bwr222 = c24008BXhA0522.A01;
                                            c25453Bwr222.A00 = fbUserSession;
                                            BitSet bitSet422 = c24008BXhA0522.A02;
                                            bitSet422.set(1);
                                            c25453Bwr222.A05 = immutableList2;
                                            bitSet422.set(4);
                                            c25453Bwr222.A04 = immutableList4;
                                            c25453Bwr222.A02 = interfaceC30117E9d;
                                            bitSet422.set(2);
                                            c24008BXhA0522.A2C("transition_key_for_horizontal_list");
                                            c24008BXhA0522.A0S();
                                            c25453Bwr222.A01 = c52082Sn;
                                            bitSet422.set(3);
                                            c25453Bwr222.A03 = migColorScheme;
                                            bitSet422.set(0);
                                            c24008BXhA0522.A0L();
                                            AbstractC88894Cm.A04(bitSet422, c24008BXhA0522.A03);
                                            c24008BXhA0522.A0D();
                                            c25453Bwr = c24008BXhA0522.A01;
                                        }
                                    }
                                    c26uA01.A2P(c25453Bwr);
                                    c26uA01.A2O(c2SdA05);
                                    if (fsy != null) {
                                        boolean zIsEmpty22 = immutableList2.isEmpty();
                                        if (immutableList4 == null) {
                                        }
                                    }
                                    c26uA01.A2P(c24989Bog);
                                    c26uA01.A0S();
                                    C26T c26t2 = c26uA01.A00;
                                    if (!z10) {
                                    }
                                }
                            } else {
                                threadKey = threadSummary2.A0i;
                            }
                            lA0j = AbstractC165617oR.A0j(threadKey);
                            if (!C1289065j.A01(lA0j, threadSummary2.A06)) {
                            }
                        }
                    } catch (Exception e2) {
                        c32790Fbt.A06 = C1Y5.A03;
                        throw e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else {
                if (c32790Fbt.A06 != C1Y5.A03) {
                }
                c26uA01.A2P(c2h9A2N);
                AnonymousClass271 anonymousClass27122 = null;
                if (c35454GsY != null) {
                }
                c26uA01.A2P(anonymousClass27122);
                if (c35454GsY == null) {
                }
                c26uA01.A2P(c32052EyC);
                if (c35454GsY != null) {
                }
                c26uA01.A2P(c22723AqTA2N);
                if (z19) {
                }
                c26uA01.A2P(c29hA2N);
                if (str5 == null) {
                }
                c26uA01.A2P(c2h9A2N2);
                if (str6 == null) {
                }
                c26uA01.A2P(c2h9A2N3);
                ev7 = null;
                if (z10) {
                }
                c26uA01.A2P(ev7);
                if (!z20) {
                }
                c26uA01.A2P(c25453Bwr);
                c26uA01.A2O(c2SdA05);
                if (fsy != null) {
                }
                c26uA01.A2P(c24989Bog);
                c26uA01.A0S();
                C26T c26t22 = c26uA01.A00;
                if (!z10) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th3) {
            c1ye.A00();
            throw th3;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32072EyW();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[80];
        System.arraycopy(new Object[]{this.A0Z, this.A0r, this.A0N, this.A0P, this.A08, this.A0a, this.A0b, this.A03, this.A0c, Boolean.valueOf(this.A0s), Boolean.valueOf(this.A0t), Boolean.valueOf(this.A0u), this.A0R, this.A0Q, this.A0I, this.A0J, this.A0A, this.A09, this.A04, this.A0O, this.A0d, this.A0e, this.A0D, Integer.valueOf(this.A00), Boolean.valueOf(this.A0v), Boolean.valueOf(this.A0w), Boolean.valueOf(this.A0x)}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A0V, this.A0F, this.A0W, this.A0f, this.A0g, this.A0X, Boolean.valueOf(this.A0y), this.A0h, this.A07, this.A0i, this.A0j, Boolean.valueOf(this.A0z), Boolean.valueOf(this.A10), Boolean.valueOf(this.A11), Boolean.valueOf(this.A12), Boolean.valueOf(this.A13), Boolean.valueOf(this.A14), Boolean.valueOf(this.A15), Boolean.valueOf(this.A16), Boolean.valueOf(this.A17), Boolean.valueOf(this.A18), Boolean.valueOf(this.A19), Boolean.valueOf(this.A1A), this.A0M, this.A02, this.A0H, this.A0C}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{this.A0k, this.A0l, this.A06, this.A0Y, this.A0E, this.A0m, Boolean.valueOf(this.A1B), Boolean.valueOf(this.A1C), Integer.valueOf(this.A01), this.A05, this.A0G, this.A0K, this.A0q, this.A0S, this.A0T, this.A0U, this.A0n, false, Boolean.valueOf(this.A1D), Boolean.valueOf(this.A1E), Boolean.valueOf(this.A1F), Boolean.valueOf(this.A1G), this.A0o, this.A0B, this.A0p, this.A0L}, 0, objArr, 54, 26);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
