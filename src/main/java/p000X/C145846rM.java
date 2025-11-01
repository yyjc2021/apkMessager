package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.surfaceoptions.model.CustomUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.MigUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.titlebar.TitleBarOnCreateLayoutStart;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.6rM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145846rM extends AbstractC63432tz {
    public static final C29T A0f = C29T.A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC168457uG A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MontageBucketInfo A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public UpButtonConfig A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22000Adx A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4H5 A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HeterogeneousMap A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EA0 A0K;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0O;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0P;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0Q;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0e;

    public C145846rM() {
        super("TitleBarComponent");
        this.A0S = true;
        this.A0Z = true;
        this.A0b = true;
        this.A0c = true;
        this.A0d = false;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(EnumC51922Rv.LOCAL, "transition_title_bar");
        c51932RwA00.A03(C2IU.A00);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        return c51932RwA00;
    }

    /* JADX WARN: Type inference failed for: r36v1, types: [X.6sB] */
    /* JADX WARN: Type inference failed for: r37v1, types: [X.6s8] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.6s8] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(final C41681s6 c41681s6) throws Resources.NotFoundException {
        C146276sI c146276sI;
        C1GB c138006dI;
        boolean z;
        Integer numValueOf;
        EnumC34121dP enumC34121dP;
        FbUserSession fbUserSession = this.A04;
        InterfaceC78183kB interfaceC78183kB = this.A0G;
        InterfaceC36401HRb interfaceC36401HRb = this.A0F;
        MigColorScheme migColorScheme = this.A0D;
        UpButtonConfig upButtonConfig = this.A0B;
        ThreadKey threadKey = this.A09;
        int iAjM = this.A01;
        InterfaceC22000Adx interfaceC22000Adx = this.A0C;
        MontageBucketInfo montageBucketInfo = this.A0A;
        View.OnClickListener onClickListener = this.A02;
        C194999Ho c194999Ho = null;
        byte b = 0;
        byte b2 = 0;
        int iBHB = this.A00;
        CharSequence charSequence = this.A0N;
        CharSequence charSequence2 = this.A0M;
        EnumC34131dQ enumC34131dQ = this.A05;
        boolean z2 = this.A0c;
        boolean z3 = this.A0S;
        boolean z4 = this.A0Z;
        boolean z5 = this.A0b;
        boolean z6 = this.A0Y;
        boolean z7 = this.A0d;
        boolean z8 = this.A0a;
        boolean z9 = this.A0W;
        InterfaceC36401HRb interfaceC36401HRb2 = this.A0E;
        String str = this.A0O;
        C1GB c1gb = this.A07;
        C1GB c1gb2 = this.A06;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A04;
        final EA0 ea0 = this.A0K;
        final Capabilities capabilities = this.A0H;
        final MigColorScheme migColorScheme2 = this.A0D;
        final String str2 = this.A0P;
        final String str3 = this.A0Q;
        final ThreadKey threadKey2 = this.A09;
        final ImmutableList immutableList = this.A0L;
        final HeterogeneousMap heterogeneousMap = this.A0J;
        final C0X0 c0x0 = this.A03;
        final String str4 = this.A0R;
        final boolean z10 = this.A0X;
        final boolean z11 = this.A0V;
        final boolean z12 = this.A0U;
        final boolean z13 = this.A0T;
        final boolean z14 = this.A0e;
        final C4H5 c4h5 = this.A0I;
        final EnumC168457uG enumC168457uG = this.A08;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        final C142926mH c142926mH = ((C146006rg) anonymousClass260A0I.A00()).A00;
        AnonymousClass260 anonymousClass260A0I2 = c41681s6.A05;
        if (anonymousClass260A0I2 == null) {
            anonymousClass260A0I2 = c41681s6.A0I();
        }
        final boolean z15 = ((C146006rg) anonymousClass260A0I2.A00()).A01;
        Object obj = new Object(c0x0, fbUserSession2, enumC168457uG, threadKey2, c142926mH, migColorScheme2, capabilities, c4h5, heterogeneousMap, ea0, immutableList, strA0O, str2, str3, str4, z10, z11, z12, z13, z14, z15) { // from class: X.6rh
            public final C0X0 A00;
            public final FbUserSession A01;
            public final EnumC168457uG A02;
            public final ThreadKey A03;
            public final C142926mH A04;
            public final MigColorScheme A05;
            public final Capabilities A06;
            public final C4H5 A07;
            public final HeterogeneousMap A08;
            public final EA0 A09;
            public final ImmutableList A0A;
            public final String A0B;
            public final String A0C;
            public final String A0D;
            public final String A0E;
            public final boolean A0F;
            public final boolean A0G;
            public final boolean A0H;
            public final boolean A0I;
            public final boolean A0J;
            public final boolean A0K;

            {
                this.A0B = strA0O;
                this.A01 = fbUserSession2;
                this.A09 = ea0;
                this.A06 = capabilities;
                this.A05 = migColorScheme2;
                this.A0C = str2;
                this.A0D = str3;
                this.A03 = threadKey2;
                this.A0A = immutableList;
                this.A08 = heterogeneousMap;
                this.A00 = c0x0;
                this.A0E = str4;
                this.A0J = z10;
                this.A0H = z11;
                this.A0G = z12;
                this.A0F = z13;
                this.A0K = z14;
                this.A07 = c4h5;
                this.A02 = enumC168457uG;
                this.A04 = c142926mH;
                this.A0I = z15;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C146016rh)) {
                        C146016rh c146016rh = (C146016rh) obj2;
                        if (C24750yX.areEqual(this.A0B, c146016rh.A0B)) {
                            FbUserSession fbUserSession3 = this.A01;
                            FbUserSession fbUserSession4 = c146016rh.A01;
                            if (fbUserSession3 != null) {
                                if (fbUserSession3.equals(fbUserSession4)) {
                                }
                            } else if (fbUserSession4 != null) {
                                return false;
                            }
                            EA0 ea02 = this.A09;
                            EA0 ea03 = c146016rh.A09;
                            if (ea02 != null) {
                                if (!ea02.equals(ea03)) {
                                    return false;
                                }
                            } else if (ea03 != null) {
                                return false;
                            }
                            Capabilities capabilities2 = this.A06;
                            Capabilities capabilities3 = c146016rh.A06;
                            if (capabilities2 != null) {
                                if (!capabilities2.equals(capabilities3)) {
                                    return false;
                                }
                            } else if (capabilities3 != null) {
                                return false;
                            }
                            MigColorScheme migColorScheme3 = this.A05;
                            MigColorScheme migColorScheme4 = c146016rh.A05;
                            if (migColorScheme3 != null) {
                                if (!migColorScheme3.equals(migColorScheme4)) {
                                    return false;
                                }
                            } else if (migColorScheme4 != null) {
                                return false;
                            }
                            String str5 = this.A0C;
                            String str6 = c146016rh.A0C;
                            if (str5 != null) {
                                if (!str5.equals(str6)) {
                                    return false;
                                }
                            } else if (str6 != null) {
                                return false;
                            }
                            String str7 = this.A0D;
                            String str8 = c146016rh.A0D;
                            if (str7 != null) {
                                if (!str7.equals(str8)) {
                                    return false;
                                }
                            } else if (str8 != null) {
                                return false;
                            }
                            ThreadKey threadKey3 = this.A03;
                            ThreadKey threadKey4 = c146016rh.A03;
                            if (threadKey3 != null) {
                                if (!threadKey3.equals(threadKey4)) {
                                    return false;
                                }
                            } else if (threadKey4 != null) {
                                return false;
                            }
                            ImmutableList immutableList2 = this.A0A;
                            ImmutableList immutableList3 = c146016rh.A0A;
                            if (immutableList2 != null) {
                                if (!immutableList2.equals(immutableList3)) {
                                    return false;
                                }
                            } else if (immutableList3 != null) {
                                return false;
                            }
                            HeterogeneousMap heterogeneousMap2 = this.A08;
                            HeterogeneousMap heterogeneousMap3 = c146016rh.A08;
                            if (heterogeneousMap2 != null) {
                                if (!heterogeneousMap2.equals(heterogeneousMap3)) {
                                    return false;
                                }
                            } else if (heterogeneousMap3 != null) {
                                return false;
                            }
                            C0X0 c0x02 = this.A00;
                            C0X0 c0x03 = c146016rh.A00;
                            if (c0x02 != null) {
                                if (!c0x02.equals(c0x03)) {
                                    return false;
                                }
                            } else if (c0x03 != null) {
                                return false;
                            }
                            String str9 = this.A0E;
                            String str10 = c146016rh.A0E;
                            if (str9 != null) {
                                if (!str9.equals(str10)) {
                                    return false;
                                }
                            } else if (str10 != null) {
                                return false;
                            }
                            if (this.A0J == c146016rh.A0J && this.A0H == c146016rh.A0H && this.A0G == c146016rh.A0G && this.A0F == c146016rh.A0F && this.A0K == c146016rh.A0K) {
                                C4H5 c4h52 = this.A07;
                                C4H5 c4h53 = c146016rh.A07;
                                if (c4h52 != null) {
                                    if (!c4h52.equals(c4h53)) {
                                        return false;
                                    }
                                } else if (c4h53 != null) {
                                    return false;
                                }
                                EnumC168457uG enumC168457uG2 = this.A02;
                                EnumC168457uG enumC168457uG3 = c146016rh.A02;
                                if (enumC168457uG2 != null) {
                                    if (!enumC168457uG2.equals(enumC168457uG3)) {
                                        return false;
                                    }
                                } else if (enumC168457uG3 != null) {
                                    return false;
                                }
                                C142926mH c142926mH2 = this.A04;
                                C142926mH c142926mH3 = c146016rh.A04;
                                if (c142926mH2 != null) {
                                    if (!c142926mH2.equals(c142926mH3)) {
                                        return false;
                                    }
                                } else if (c142926mH3 != null) {
                                    return false;
                                }
                                if (this.A0I != c146016rh.A0I) {
                                    return false;
                                }
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A0B, this.A01, this.A09, this.A06, this.A05, this.A0C, this.A0D, this.A03, this.A0A, this.A08, this.A00, this.A0E, Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0K), this.A07, this.A02, this.A04, Boolean.valueOf(this.A0I), getClass()});
            }
        };
        boolean z16 = false;
        List listA01 = (List) c41681s6.A0N(obj, strA0O, 0);
        if (listA01 == null) {
            FbUserSession fbUserSession3 = this.A04;
            EA0 ea02 = this.A0K;
            Capabilities capabilities2 = this.A0H;
            MigColorScheme migColorScheme3 = this.A0D;
            String str5 = this.A0Q;
            ThreadKey threadKey3 = this.A09;
            ImmutableList immutableList2 = this.A0L;
            HeterogeneousMap heterogeneousMap2 = this.A0J;
            C0X0 c0x02 = this.A03;
            String str6 = this.A0R;
            boolean z17 = this.A0X;
            boolean z18 = this.A0V;
            boolean z19 = this.A0U;
            boolean z20 = this.A0T;
            boolean z21 = this.A0e;
            C4H5 c4h52 = this.A0I;
            EnumC168457uG enumC168457uG2 = this.A08;
            AnonymousClass260 anonymousClass260A0I3 = c41681s6.A05;
            if (anonymousClass260A0I3 == null) {
                anonymousClass260A0I3 = c41681s6.A0I();
            }
            C142926mH c142926mH2 = ((C146006rg) anonymousClass260A0I3.A00()).A00;
            AnonymousClass260 anonymousClass260A0I4 = c41681s6.A05;
            if (anonymousClass260A0I4 == null) {
                anonymousClass260A0I4 = c41681s6.A0I();
            }
            boolean z22 = ((C146006rg) anonymousClass260A0I4.A00()).A01;
            C24750yX.A0G(fbUserSession3, 1);
            C24750yX.A0G(capabilities2, 3);
            C24750yX.A0G(migColorScheme3, 4);
            C24750yX.A0G(threadKey3, 7);
            C24750yX.A0G(immutableList2, 8);
            C24750yX.A0G(heterogeneousMap2, 9);
            C24750yX.A0G(c0x02, 10);
            C24750yX.A0G(c4h52, 17);
            C24750yX.A0G(c142926mH2, 19);
            if (ea02 == null) {
                listA01 = null;
            } else {
                Context context = c41681s6.A0C;
                C24750yX.A0C(context);
                listA01 = c142926mH2.A01(context, c0x02, fbUserSession3, enumC168457uG2, threadKey3, new E81() { // from class: X.6ri
                    @Override // p000X.E81
                    public void BoH(boolean z23) {
                        C41681s6 c41681s62 = c41681s6;
                        Boolean boolValueOf = Boolean.valueOf(z23);
                        if (c41681s62.A02 != null) {
                            c41681s62.A0S(new C52122Sr(new Object[]{boolValueOf}, 0), "updateState:TitleBarComponent.updateFriendshipStatusButtonEnabledState");
                        }
                    }
                }, migColorScheme3, capabilities2, c4h52, heterogeneousMap2, ea02, immutableList2, str5, str6, z17, z18, z19, z20, z21, z22);
            }
            c41681s6.A0U(obj, listA01, strA0O, 0);
        }
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC78183kB, 2);
        C24750yX.A0G(interfaceC36401HRb, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(upButtonConfig, 5);
        C24750yX.A0G(threadKey, 6);
        C25W.A01(null, new TitleBarOnCreateLayoutStart(threadKey.A0z().hashCode()));
        if (iAjM == 0) {
            iAjM = migColorScheme.AjM();
        }
        if (iBHB == 0) {
            iBHB = migColorScheme.BHB();
        }
        if (z9) {
            c146276sI = new C146276sI(null, fbUserSession, null, null, new C1H4(fbUserSession, c194999Ho, b2 == true ? 1 : 0, b == true ? 1 : 0, C29V.A09, migColorScheme, c41681s6.A0P(2132019505), z16) { // from class: X.6s8
                public final FbUserSession A00;
                public final C194999Ho A01;
                public final C194999Ho A02;
                public final C1GB A03;
                public final C29V A04;
                public final MigColorScheme A05;
                public final CharSequence A06;
                public final boolean A07;

                {
                    this.A00 = fbUserSession;
                    this.A05 = migColorScheme;
                    this.A06 = charSequence;
                    this.A04 = c29v;
                    this.A01 = c194999Ho;
                    this.A02 = c194999Ho;
                    this.A07 = z16;
                    this.A03 = c1gb;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    C49302Fg c49302FgA2N;
                    C2H1 c2h1;
                    C24750yX.A0G(c479229a, 0);
                    C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                    EnumC49622Gn enumC49622Gn = this.A07 ? EnumC49622Gn.CENTER : null;
                    C41681s6 c41681s62 = c479229a.A06;
                    C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                    C1GB c1gbA2N = this.A03;
                    if (c1gbA2N == null) {
                        C194999Ho c194999Ho2 = this.A01;
                        if (c194999Ho2 != null) {
                            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4.A00, 0);
                            c49312FhA05.A2S(c45761zk.A0A((EnumC34131dQ) c194999Ho2.A02, c194999Ho2.A00));
                            c49312FhA05.A0a(20.0f);
                            c49312FhA05.A0p(20.0f);
                            c49312FhA05.A28("android.view.View");
                            c49302FgA2N = c49312FhA05.A2N();
                        } else {
                            c49302FgA2N = null;
                        }
                        c2h4.A00(c49302FgA2N);
                        CharSequence charSequence3 = this.A06;
                        if (charSequence3 != null) {
                            C29T c29t = C29T.A0C;
                            C29V c29v = this.A04;
                            if (c29v == null) {
                                c29v = C29V.A09;
                            }
                            MigColorScheme migColorScheme4 = this.A05;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            C29Y c29y = C29X.A02;
                            C194999Ho c194999Ho3 = this.A02;
                            CharSequence charSequence4 = c194999Ho2 != null ? (CharSequence) c194999Ho2.A01 : null;
                            CharSequence charSequence5 = c194999Ho3 != null ? (CharSequence) c194999Ho3.A01 : null;
                            StringBuilder sb = new StringBuilder();
                            AbstractC49542Gf.A08(charSequence4, sb, true);
                            AbstractC49542Gf.A08(charSequence3, sb, true);
                            AbstractC49542Gf.A08(charSequence5, sb, false);
                            String string = sb.toString();
                            C24750yX.A0C(string);
                            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0N, string, 0)), new C61692qy(C0RG.A00, true, 0)), new C61692qy(C0RG.A08, true, 0)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme4, null, charSequence3, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                        } else {
                            c2h1 = null;
                        }
                        c2h4.A00(c2h1);
                        C194999Ho c194999Ho4 = this.A02;
                        if (c194999Ho4 != null) {
                            C49312Fh c49312FhA052 = C49302Fg.A05(c2h4.A00, 0);
                            c49312FhA052.A2S(c45761zk.A0A((EnumC34131dQ) c194999Ho4.A02, c194999Ho4.A00));
                            c49312FhA052.A0a(20.0f);
                            c49312FhA052.A0p(20.0f);
                            c49312FhA052.A0w(1.0f);
                            c49312FhA052.A0s(1.0f);
                            c49312FhA052.A28("android.view.View");
                            c1gbA2N = c49312FhA052.A2N();
                        } else {
                            c1gbA2N = null;
                        }
                    }
                    c2h4.A00(c1gbA2N);
                    return C2H5.A0g(c41681s62, c2h4, null, null, null, null, enumC49622Gn, null, false);
                }
            }, migColorScheme, EnumC34121dP.A02, interfaceC36401HRb2, null, null, null, null, null, null, iAjM, iBHB, false, true, true, true, false);
        } else {
            if (!z5) {
                c138006dI = null;
            } else if (montageBucketInfo != null || (str != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341693239664110L))) {
                boolean zA00 = AbstractC879047q.A00(c41681s6.A0C);
                C79893nP c79893nPA00 = AbstractC79883nO.A00();
                c79893nPA00.A01(AnonymousClass277.END, EnumC45451zD.A04.A00());
                c138006dI = new C138006dI(fbUserSession, null, c79893nPA00.A00, montageBucketInfo, interfaceC22000Adx, null, migColorScheme, interfaceC78183kB, str, zA00, false);
            } else {
                C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
                c53332ZjA05.A2P(fbUserSession);
                c53332ZjA05.A2Q(AbstractC53282Ze.A06);
                c53332ZjA05.A2S(interfaceC78183kB);
                c53332ZjA05.A2R(migColorScheme);
                c53332ZjA05.A0Z(0.0f);
                c53332ZjA05.A1s(AnonymousClass277.END, EnumC45451zD.A04.A00());
                c53332ZjA05.A2A("titlebar_profile_image");
                c138006dI = c53332ZjA05.A2N();
            }
            C273418w c273418wA00 = C273518x.A00(66287);
            Context context2 = c41681s6.A0C;
            ?? r37 = new C1H4(fbUserSession, z8 ? new C194999Ho(EnumC34131dQ.A3u, iAjM) : null, z7 ? new C194999Ho(EnumC34131dQ.A0x, migColorScheme.BMz()) : null, c1gb, C29V.A09, migColorScheme, charSequence != null ? ((InterfaceC77103i2) c273418wA00.A00.get()).BjF(context2.getResources().getDimensionPixelSize(AbstractC49822Hj.A03(A0f).textSizeResId), charSequence) : null, z6) { // from class: X.6s8
                public final FbUserSession A00;
                public final C194999Ho A01;
                public final C194999Ho A02;
                public final C1GB A03;
                public final C29V A04;
                public final MigColorScheme A05;
                public final CharSequence A06;
                public final boolean A07;

                {
                    this.A00 = fbUserSession;
                    this.A05 = migColorScheme;
                    this.A06 = charSequence;
                    this.A04 = c29v;
                    this.A01 = c194999Ho;
                    this.A02 = c194999Ho;
                    this.A07 = z6;
                    this.A03 = c1gb;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    C49302Fg c49302FgA2N;
                    C2H1 c2h1;
                    C24750yX.A0G(c479229a, 0);
                    C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                    EnumC49622Gn enumC49622Gn = this.A07 ? EnumC49622Gn.CENTER : null;
                    C41681s6 c41681s62 = c479229a.A06;
                    C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                    C1GB c1gbA2N = this.A03;
                    if (c1gbA2N == null) {
                        C194999Ho c194999Ho2 = this.A01;
                        if (c194999Ho2 != null) {
                            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4.A00, 0);
                            c49312FhA05.A2S(c45761zk.A0A((EnumC34131dQ) c194999Ho2.A02, c194999Ho2.A00));
                            c49312FhA05.A0a(20.0f);
                            c49312FhA05.A0p(20.0f);
                            c49312FhA05.A28("android.view.View");
                            c49302FgA2N = c49312FhA05.A2N();
                        } else {
                            c49302FgA2N = null;
                        }
                        c2h4.A00(c49302FgA2N);
                        CharSequence charSequence3 = this.A06;
                        if (charSequence3 != null) {
                            C29T c29t = C29T.A0C;
                            C29V c29v = this.A04;
                            if (c29v == null) {
                                c29v = C29V.A09;
                            }
                            MigColorScheme migColorScheme4 = this.A05;
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            C29Y c29y = C29X.A02;
                            C194999Ho c194999Ho3 = this.A02;
                            CharSequence charSequence4 = c194999Ho2 != null ? (CharSequence) c194999Ho2.A01 : null;
                            CharSequence charSequence5 = c194999Ho3 != null ? (CharSequence) c194999Ho3.A01 : null;
                            StringBuilder sb = new StringBuilder();
                            AbstractC49542Gf.A08(charSequence4, sb, true);
                            AbstractC49542Gf.A08(charSequence3, sb, true);
                            AbstractC49542Gf.A08(charSequence5, sb, false);
                            String string = sb.toString();
                            C24750yX.A0C(string);
                            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, AbstractC43861wL.A03, null, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0N, string, 0)), new C61692qy(C0RG.A00, true, 0)), new C61692qy(C0RG.A08, true, 0)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme4, null, charSequence3, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                        } else {
                            c2h1 = null;
                        }
                        c2h4.A00(c2h1);
                        C194999Ho c194999Ho4 = this.A02;
                        if (c194999Ho4 != null) {
                            C49312Fh c49312FhA052 = C49302Fg.A05(c2h4.A00, 0);
                            c49312FhA052.A2S(c45761zk.A0A((EnumC34131dQ) c194999Ho4.A02, c194999Ho4.A00));
                            c49312FhA052.A0a(20.0f);
                            c49312FhA052.A0p(20.0f);
                            c49312FhA052.A0w(1.0f);
                            c49312FhA052.A0s(1.0f);
                            c49312FhA052.A28("android.view.View");
                            c1gbA2N = c49312FhA052.A2N();
                        } else {
                            c1gbA2N = null;
                        }
                    }
                    c2h4.A00(c1gbA2N);
                    return C2H5.A0g(c41681s62, c2h4, null, null, null, null, enumC49622Gn, null, false);
                }
            };
            AbstractC272018e.A05(67372);
            int iCsG = migColorScheme.CsG(C29V.A0B);
            ?? r36 = new C1H4(fbUserSession, enumC34131dQ != null ? new C194999Ho(enumC34131dQ, null, null, iCsG, 4, 2) : (threadKey.A15() && z4) ? new C194999Ho(EnumC34131dQ.A4n, null, null, iCsG, 4, 2) : null, c1gb2, migColorScheme, ((charSequence2 == null || charSequence2.length() == 0) && threadKey.A15() && z4) ? c41681s6.A0P(2132022288) : charSequence2, iCsG, z6) { // from class: X.6sB
                public final int A00;
                public final FbUserSession A01;
                public final C194999Ho A02;
                public final C1GB A03;
                public final MigColorScheme A04;
                public final CharSequence A05;
                public final boolean A06;

                {
                    this.A01 = fbUserSession;
                    this.A04 = migColorScheme;
                    this.A00 = iCsG;
                    this.A05 = charSequence;
                    this.A02 = c194999Ho;
                    this.A03 = c1gb2;
                    this.A06 = z6;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a) {
                    String string;
                    C24750yX.A0G(c479229a, 0);
                    C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                    C29Y c29y = C29X.A02;
                    C2H1 c2h1 = null;
                    C29X c29x = new C29X(null, new C61672qw(C0RG.A0C, 1.0f, 1));
                    C41681s6 c41681s62 = c479229a.A06;
                    C1GB c1gb3 = this.A03;
                    if (c1gb3 != null) {
                        string = "subtitle-transition-key";
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("subtitle-transition-key-");
                        sb.append((Object) this.A05);
                        string = sb.toString();
                    }
                    C29X c29x2 = new C29X(c29x, new C123305rI(c41681s62, EnumC51922Rv.LOCAL, string));
                    EnumC49622Gn enumC49622Gn = this.A06 ? EnumC49622Gn.CENTER : null;
                    C2GF c2gf = null;
                    C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                    if (c1gb3 != null) {
                        c2h4.A00(c1gb3);
                    } else {
                        C194999Ho c194999Ho2 = this.A02;
                        if (c194999Ho2 != null) {
                            C2GG c2ggA05 = C2GF.A05(c2h4.A00);
                            EnumC34131dQ enumC34131dQ2 = (EnumC34131dQ) c194999Ho2.A02;
                            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_16;
                            int i = c194999Ho2.A00;
                            c2ggA05.A2T(c45761zk.A0B(enumC34131dQ2, enumC45771zl, i));
                            c2ggA05.A2P(i);
                            c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                            c2ggA05.A0p(16.0f);
                            c2ggA05.A0a(16.0f);
                            C18O.A13(c2ggA05, EnumC45451zD.A07, AnonymousClass277.END);
                            c2ggA05.A28("android.view.View");
                            c2ggA05.A0D();
                            c2gf = c2ggA05.A00;
                        }
                        c2h4.A00(c2gf);
                        CharSequence charSequence3 = this.A05;
                        if (charSequence3 != null) {
                            C29T c29t = C29T.A04;
                            int i2 = this.A00;
                            C2O6 c2o6 = new C2O6(i2, i2);
                            MigColorScheme migColorScheme4 = this.A04;
                            CharSequence charSequence4 = c194999Ho2 != null ? (CharSequence) c194999Ho2.A01 : null;
                            StringBuilder sb2 = new StringBuilder();
                            AbstractC49542Gf.A08(charSequence4, sb2, true);
                            AbstractC49542Gf.A08(charSequence3, sb2, true);
                            String string2 = sb2.toString();
                            C24750yX.A0C(string2);
                            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0N, string2, 0)), new C61692qy(C0RG.A00, true, 0)), new C61692qy(C0RG.A08, true, 0)), null, EnumC49722Gy.A04, c2o6, null, c29t, migColorScheme4, null, charSequence3, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                        }
                        c2h4.A00(c2h1);
                    }
                    return C2H5.A0g(c41681s62, c2h4, c29x2, null, null, null, enumC49622Gn, null, false);
                }
            };
            CustomUpButtonConfig customUpButtonConfig = upButtonConfig.A00;
            String strA0P = customUpButtonConfig != null ? c41681s6.A0P(customUpButtonConfig.A00) : null;
            if (customUpButtonConfig != null) {
                z = true;
                numValueOf = Integer.valueOf(customUpButtonConfig.A01);
            } else {
                z = false;
                numValueOf = null;
            }
            boolean z23 = onClickListener != null;
            StringBuilder sb = new StringBuilder();
            AbstractC49542Gf.A08(charSequence, sb, false);
            AbstractC49542Gf.A08(charSequence2, sb, true);
            if (z23) {
                AbstractC49542Gf.A08(context2.getString(2132034149), sb, true);
            }
            String string = sb.toString();
            C24750yX.A0C(string);
            String str7 = onClickListener != null ? "android.widget.Button" : null;
            MigUpButtonConfig migUpButtonConfig = upButtonConfig.A01;
            if (migUpButtonConfig == null || (enumC34121dP = migUpButtonConfig.A00) == null) {
                enumC34121dP = EnumC34121dP.A06;
            }
            c146276sI = new C146276sI(onClickListener, fbUserSession, c138006dI, r36, r37, migColorScheme, enumC34121dP, interfaceC36401HRb, strA0P, string, numValueOf, str7, z3 ? "with_elevation" : "without_elevation", listA01, iAjM, iBHB, z, z2, z3, z6, true);
        }
        C25W.A01(null, new TitleBarOnCreateLayoutEnd(threadKey.A0z().hashCode()));
        return c146276sI;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C146006rg();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C146006rg c146006rg = (C146006rg) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        Object objA07 = AbstractC272018e.A07(context, 82159);
        if (objA07 != null) {
            c146006rg.A00 = (C142926mH) objA07;
        }
        c146006rg.A01 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[43];
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0d), Boolean.valueOf(this.A0e), this.A0M, this.A05, this.A08, this.A09, this.A02, null, this.A0N, this.A0G, this.A0R, Integer.valueOf(this.A01), this.A0K, null, this.A0B, this.A0F}, C18O.A1X(new Object[]{this.A0I, this.A0H, this.A0D, this.A0O, Integer.valueOf(this.A00), this.A06, this.A07, Boolean.valueOf(this.A0S), Boolean.valueOf(this.A0T), this.A04, this.A03, Boolean.valueOf(this.A0U), Boolean.valueOf(this.A0V), Boolean.valueOf(this.A0W), Boolean.valueOf(this.A0X), this.A0J, this.A0A, this.A0C, this.A0E, this.A0L, this.A0P, this.A0Q, Boolean.valueOf(this.A0Y), Boolean.valueOf(this.A0Z), Boolean.valueOf(this.A0a), Boolean.valueOf(this.A0b), Boolean.valueOf(this.A0c)}, objArr) ? 1 : 0, objArr, 27, 16);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C145846rM c145846rM = (C145846rM) super.makeShallowCopy();
        C1GB c1gb = c145846rM.A06;
        c145846rM.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c145846rM.A07;
        c145846rM.A07 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        return c145846rM;
    }
}
