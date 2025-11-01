package p000X;

import android.app.ActivityManager;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7u9 */
/* loaded from: classes5.dex */
public final class C168387u9 extends AbstractC63432tz {
    public static final CallerContext A0q = CallerContext.A0B("ThreadViewComponentSpec");
    public static final C6BA A0r = C6BA.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4JF A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4FK A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A09;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0A;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0B;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0C;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0D;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0E;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0F;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0G;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0H;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0I;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78173k9 A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC118555i8 A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6Z1 A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22138AgO A0P;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22147AgX A0Q;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C143636nW A0R;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22249AiT A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C168337u4 A0T;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C147666uc A0U;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C144736pJ A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0W;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0X;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "onScrollListener")
    public List A0Y;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0Z;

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

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0f;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0g;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0h;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0i;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0j;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0k;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0l;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0m;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0n;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0o;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0p;

    public C168387u9() {
        super("ThreadViewComponent");
        this.A0a = true;
        this.A0c = false;
        this.A00 = -1;
        this.A01 = 0;
        this.A0Y = Collections.emptyList();
        this.A0X = "default_id";
        this.A0j = false;
        this.A0k = false;
        this.A0N = A0r;
    }

    public static final C51982Sb A05(C41681s6 c41681s6, @Prop FbUserSession fbUserSession, @Prop(optional = true) boolean z, @Prop(optional = true) boolean z2, @Prop(optional = true) boolean z3, @Prop(optional = true) boolean z4, @Prop(optional = true) boolean z5, @Prop(optional = true) boolean z6, @Prop(optional = true) boolean z7, @Prop(optional = true) int i, @Prop(optional = true) boolean z8, @Prop(optional = true) boolean z9, @Prop(optional = true) C77983jn c77983jn, @Prop(optional = true) InterfaceC78173k9 interfaceC78173k9) {
        C24750yX.A0G(fbUserSession, 1);
        C2SW c2sw = new C2SW();
        c2sw.A08 = true;
        c2sw.A01 = 1;
        c2sw.A09 = z3;
        if (z7) {
            C54415R4w c54415R4w = new C54415R4w();
            c54415R4w.A01 = z4;
            c54415R4w.A02 = z5;
            c54415R4w.A00 = i;
            c54415R4w.A03 = z6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2sw.A06 = c54415R4w;
        }
        c2sw.A07 = new C2SY(new C44241wy(AnonymousClass050.A00(null, c41681s6.A03.A01, null, null, z8 ? C49382Fo.A00 : AnonymousClass050.defaultInstance.A04, null, null, null, null, null, null, -268435529, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, z9 ? true : AnonymousClass050.defaultInstance.A0P, false, false, false, false, false, false, false, false, false), interfaceC78173k9, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, AnonymousClass001.A1N(z ? 1 : 0), false);
        return c2sw.ACS();
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03b4  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C49312Fh c49312FhA0g;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C168407uB c168407uB = (C168407uB) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A07;
        InterfaceC22249AiT interfaceC22249AiT = this.A0S;
        InterfaceC22147AgX interfaceC22147AgX = this.A0Q;
        boolean z = this.A0a;
        boolean z2 = this.A0h;
        C6BA c6ba = this.A0N;
        C168337u4 c168337u4 = this.A0T;
        C1GB c1gb = this.A09;
        boolean z3 = this.A0d;
        C143636nW c143636nW = this.A0R;
        Collection collection = this.A0Y;
        C89744Gn c89744Gn = this.A0F;
        C89744Gn c89744Gn2 = this.A0H;
        C89744Gn c89744Gn3 = this.A0G;
        C89744Gn c89744Gn4 = this.A0E;
        InterfaceC118555i8 interfaceC118555i8 = this.A0M;
        C52082Sn c52082Sn = this.A0K;
        C4JF c4jf = this.A05;
        C89744Gn c89744Gn5 = this.A0J;
        C89744Gn c89744Gn6 = this.A0B;
        C89744Gn c89744Gn7 = this.A0C;
        C89744Gn c89744Gn8 = this.A0I;
        C89744Gn c89744Gn9 = this.A0D;
        C1GB c1gb2 = this.A0A;
        boolean z4 = this.A0f;
        C1GB c1gb3 = this.A08;
        String str = this.A0W;
        C144736pJ c144736pJ = this.A0V;
        InterfaceC22138AgO interfaceC22138AgO = this.A0P;
        C6Z1 c6z1 = this.A0O;
        Uri uri = this.A04;
        Drawable drawable = this.A02;
        Uri uri2 = this.A03;
        boolean z5 = this.A0g;
        boolean z6 = this.A0i;
        C147666uc c147666uc = this.A0U;
        boolean z7 = this.A0p;
        boolean z8 = this.A0o;
        String str2 = this.A0X;
        List list = c168407uB.A00;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A07;
        final boolean z9 = this.A0n;
        final boolean z10 = this.A0m;
        final boolean z11 = this.A0j;
        final boolean z12 = this.A0k;
        final boolean z13 = this.A0l;
        final boolean z14 = this.A0c;
        final int i = this.A01;
        final boolean z15 = this.A0b;
        final boolean z16 = this.A0e;
        final InterfaceC78173k9 interfaceC78173k9 = this.A0L;
        Object obj = new Object(fbUserSession2, interfaceC78173k9, strA0O, i, z9, z10, z11, z12, z13, z14, z15, z16) { // from class: X.7uC
            public final int A00;
            public final FbUserSession A01;
            public final InterfaceC78173k9 A02;
            public final String A03;
            public final boolean A04;
            public final boolean A05;
            public final boolean A06;
            public final boolean A07;
            public final boolean A08;
            public final boolean A09;
            public final boolean A0A;
            public final boolean A0B;

            {
                this.A03 = strA0O;
                this.A01 = fbUserSession2;
                this.A0B = z9;
                this.A0A = z10;
                this.A07 = z11;
                this.A08 = z12;
                this.A09 = z13;
                this.A05 = z14;
                this.A00 = i;
                this.A04 = z15;
                this.A06 = z16;
                this.A02 = interfaceC78173k9;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C168417uC)) {
                        C168417uC c168417uC = (C168417uC) obj2;
                        if (C24750yX.areEqual(this.A03, c168417uC.A03)) {
                            FbUserSession fbUserSession3 = this.A01;
                            FbUserSession fbUserSession4 = c168417uC.A01;
                            if (fbUserSession3 != null) {
                                if (fbUserSession3.equals(fbUserSession4)) {
                                }
                            } else if (fbUserSession4 != null) {
                                return false;
                            }
                            if (this.A0B == c168417uC.A0B && this.A0A == c168417uC.A0A && this.A07 == c168417uC.A07 && this.A08 == c168417uC.A08 && this.A09 == c168417uC.A09 && this.A05 == c168417uC.A05 && this.A00 == c168417uC.A00 && this.A04 == c168417uC.A04 && this.A06 == c168417uC.A06) {
                                InterfaceC78173k9 interfaceC78173k92 = this.A02;
                                InterfaceC78173k9 interfaceC78173k93 = c168417uC.A02;
                                if (interfaceC78173k92 != null) {
                                    if (!interfaceC78173k92.equals(interfaceC78173k93)) {
                                        return false;
                                    }
                                } else if (interfaceC78173k93 != null) {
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
                return Arrays.hashCode(new Object[]{this.A03, this.A01, Boolean.valueOf(this.A0B), true, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), Boolean.valueOf(this.A05), Integer.valueOf(this.A00), Boolean.valueOf(this.A04), Boolean.valueOf(this.A06), null, this.A02, getClass()});
            }
        };
        InterfaceC44603KzN interfaceC44603KzNA05 = (InterfaceC44603KzN) c41681s6.A0N(obj, strA0O, 0);
        if (interfaceC44603KzNA05 == null) {
            interfaceC44603KzNA05 = A05(c41681s6, this.A07, this.A0n, true, this.A0m, this.A0j, this.A0k, this.A0l, this.A0c, this.A01, this.A0b, this.A0e, null, this.A0L);
            c41681s6.A0U(obj, interfaceC44603KzNA05, strA0O, 0);
        }
        final String strA0O2 = c41681s6.A0O();
        final C4FK c4fk = this.A06;
        Object obj2 = new Object(c4fk, strA0O2) { // from class: X.7uD
            public final C4FK A00;
            public final String A01;

            {
                this.A01 = strA0O2;
                this.A00 = c4fk;
            }

            public boolean equals(Object obj3) {
                if (this != obj3) {
                    if (obj3 != null && (obj3 instanceof C168427uD)) {
                        C168427uD c168427uD = (C168427uD) obj3;
                        if (C24750yX.areEqual(this.A01, c168427uD.A01)) {
                            C4FK c4fk2 = this.A00;
                            C4FK c4fk3 = c168427uD.A00;
                            if (c4fk2 != null) {
                                if (!c4fk2.equals(c4fk3)) {
                                }
                            } else if (c4fk3 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A01, this.A00, getClass()});
            }
        };
        C4FK c1520479l = (C4FK) c41681s6.A0N(obj2, strA0O2, 1);
        if (c1520479l == null) {
            c1520479l = this.A06;
            if (c1520479l == null) {
                c1520479l = new C1520479l();
            }
            c41681s6.A0U(obj2, c1520479l, strA0O2, 1);
        }
        final String strA0O3 = c41681s6.A0O();
        Object obj3 = new Object(strA0O3) { // from class: X.7uE
            public final String A00;

            {
                this.A00 = strA0O3;
            }

            public boolean equals(Object obj4) {
                return this == obj4 || (obj4 != null && (obj4 instanceof C168437uE) && C24750yX.areEqual(this.A00, ((C168437uE) obj4).A00));
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A00, getClass()});
            }
        };
        C53F c53f = (C53F) c41681s6.A0N(obj3, strA0O3, 2);
        if (c53f == null) {
            C53G c53gA00 = C53T.A00(C53F.A0P);
            Resources resources = c41681s6.A0C.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900e7);
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            C24750yX.A0C(displayMetrics);
            ((HTF) c53gA00).A01 = new C6VI(displayMetrics, dimensionPixelSize);
            c53f = new C53F(c53gA00);
            c41681s6.A0U(obj3, c53f, strA0O3, 2);
        }
        final String strA0O4 = c41681s6.A0O();
        Object obj4 = new Object(strA0O4) { // from class: X.7uF
            public final String A00;

            {
                this.A00 = strA0O4;
            }

            public boolean equals(Object obj5) {
                return this == obj5 || (obj5 != null && (obj5 instanceof C168447uF) && C24750yX.areEqual(this.A00, ((C168447uF) obj5).A00));
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A00, getClass()});
            }
        };
        Number numberValueOf = (Number) c41681s6.A0N(obj4, strA0O4, 3);
        if (numberValueOf == null) {
            int i2 = c41681s6.A0C.getResources().getDisplayMetrics().heightPixels;
            numberValueOf = Double.valueOf(i2 > 0 ? r2.getDisplayMetrics().widthPixels / i2 : 1.0d);
            c41681s6.A0U(obj4, numberValueOf, strA0O4, 3);
        }
        double dDoubleValue = numberValueOf.doubleValue();
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC22249AiT, 2);
        C24750yX.A0G(c6ba, 6);
        C24750yX.A0G(str2, 48);
        C24750yX.A0G(list, 49);
        C24750yX.A0G(c1520479l, 51);
        if (c168337u4 == null) {
            throw AnonymousClass001.A0L("Must provide RenderingConfiguration in ProcessedMessagesStream");
        }
        if (uri != null && drawable != null) {
            throw AnonymousClass001.A0L("Can only render a background image or a background drawable but both are supplied");
        }
        ArrayList arrayList = new ArrayList();
        if (collection == null) {
            collection = C17700kr.A00;
        }
        arrayList.addAll(collection);
        arrayList.add(c144736pJ);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0V = z;
        c2SdA05.A2a(true);
        c2sv.A08 = c4jf;
        c2SdA05.A0Y(1.0f);
        c2SdA05.A2P(c1520479l);
        if (c2sv.A0S.isEmpty()) {
            c2sv.A0S = list;
        } else {
            c2sv.A0S.addAll(list);
        }
        c2sv.A0A = c6z1 != null ? c6z1.A08 : null;
        c2SdA05.A2V(c89744Gn4);
        c2SdA05.A2Y(interfaceC44603KzNA05);
        c2SdA05.A2Z(AbstractC12100Xa.A0j(arrayList));
        c2SdA05.A2X(c52082Sn);
        c2sv.A0J = null;
        c2sv.A0O = interfaceC118555i8;
        new C44101wk(c41681s6);
        C168607uV c168607uV = new C168607uV();
        c168607uV.A02 = fbUserSession;
        c168607uV.A0O = z;
        c168607uV.A0N = true;
        c168607uV.A0H = c143636nW;
        c168607uV.A0I = interfaceC22249AiT;
        c168607uV.A0Q = z4;
        c168607uV.A0G = interfaceC22147AgX;
        c168607uV.A01 = 1;
        c168607uV.A0R = z2;
        c168607uV.A04 = c1gb == null ? null : c1gb.makeShallowCopy();
        c168607uV.A0E = c6ba;
        c168607uV.A0J = c168337u4;
        c168607uV.A09 = c89744Gn;
        c168607uV.A0B = c89744Gn2;
        c168607uV.A0A = c89744Gn3;
        c168607uV.A0D = c89744Gn5;
        c168607uV.A06 = c89744Gn6;
        c168607uV.A07 = c89744Gn7;
        c168607uV.A0C = c89744Gn8;
        c168607uV.A08 = c89744Gn9;
        c168607uV.A05 = c1gb2 == null ? null : c1gb2.makeShallowCopy();
        c168607uV.A0P = z3;
        c168607uV.A03 = c1gb3 == null ? null : c1gb3.makeShallowCopy();
        c168607uV.A0M = str;
        c168607uV.A0L = c144736pJ;
        c168607uV.A0F = interfaceC22138AgO;
        c168607uV.A00 = 0;
        c168607uV.A0S = z6;
        c168607uV.A0K = c147666uc;
        c168607uV.A0U = z7;
        c168607uV.A0T = z8;
        c2SdA05.A2W(c168607uV);
        c2sv.A0e = z5;
        c2sv.A0U = false;
        c2SdA05.A0q(100.0f);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68023);
        if (uri2 != null) {
            if (C18N.A1X(((C147606uW) c29931Lm.get()).A01, 72342281651036718L)) {
                ActivityManager activityManagerA0C = AbstractC165637oT.A0C(c41681s6.A0C.getApplicationContext());
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManagerA0C.getMemoryInfo(memoryInfo);
                if (memoryInfo.lowMemory || memoryInfo.availMem <= C18N.A0B(((C147606uW) c29931Lm.get()).A01, 72623756628526564L)) {
                }
            }
            RectF rectF = VideoDataSource.A0D;
            C45V c45v = new C45V();
            c45v.A03 = uri2;
            c45v.A04 = C4DM.A05;
            VideoDataSource videoDataSource = new VideoDataSource(c45v);
            C6J1 c6j1 = new C6J1();
            c6j1.A0Z = videoDataSource;
            c6j1.A0s = str2;
            c6j1.A0v = true;
            c6j1.A27 = true;
            C6J8 c6j8 = new C6J8(fbUserSession);
            c6j8.A02 = new VideoPlayerParams(c6j1);
            c6j8.A00 = dDoubleValue;
            C6J9 c6j9A01 = c6j8.A01();
            C9V3 c9v3 = new C9V3();
            c9v3.A03(EnumC105054wK.A09, true);
            C88Z c88zA05 = C88Y.A05(c41681s6);
            c88zA05.A2Q(fbUserSession);
            c88zA05.A2T(c9v3);
            c88zA05.A2W(true);
            C88Y c88y = c88zA05.A01;
            c88y.A0W = true;
            c88zA05.A2S(PlayerOrigin.A03);
            c88zA05.A2R(C6I3.A03);
            c88zA05.A2P((float) dDoubleValue);
            c88zA05.A2U(c6j9A01);
            c88y.A0T = true;
            c88y.A03 = -AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f1900e7);
            c49312FhA0g = c88zA05;
        } else if (uri != null) {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P(uri);
            c53eA06.A2T(A0q);
            c53eA06.A2R(c53f);
            c49312FhA0g = c53eA06;
        } else {
            if (drawable == null) {
                return c2SdA05.A2N();
            }
            c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c49312FhA0g.A0b(100.0f);
        c49312FhA0g.A0q(100.0f);
        c26uA01.A2P(c49312FhA0g.A2N());
        c2SdA05.A25(C2GD.ABSOLUTE);
        c2SdA05.A1v(AnonymousClass277.ALL, 0.0f);
        c26uA01.A2P(c2SdA05.A2N());
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C168407uB();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) throws Resources.NotFoundException {
        C6Z2 c6z2;
        C168407uB c168407uB = (C168407uB) abstractC64162vT;
        Iterable iterable = this.A0Z;
        C6Z1 c6z1 = this.A0O;
        int dimensionPixelSize = this.A00;
        C24750yX.A0G(c41681s6, 0);
        Resources resources = c41681s6.A0C.getResources();
        C24750yX.A0C(resources);
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new C2S7(dimensionPixelSize, 0, true, 1));
        if (c6z1 != null && (c6z2 = c6z1.A0A) != null) {
            builder.add((Object) c6z2);
        }
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        builder.addAll(iterable);
        c168407uB.A00 = builder.build();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[64];
        Uri uri = this.A03;
        Drawable drawable = this.A02;
        Uri uri2 = this.A04;
        C143636nW c143636nW = this.A0R;
        Boolean boolValueOf = Boolean.valueOf(this.A0a);
        C4FK c4fk = this.A06;
        Boolean boolValueOf2 = Boolean.valueOf(this.A0b);
        Boolean boolValueOf3 = Boolean.valueOf(this.A0c);
        Integer numA10 = AbstractC93734aB.A10();
        System.arraycopy(new Object[]{uri, false, true, drawable, uri2, c143636nW, boolValueOf, c4fk, boolValueOf2, boolValueOf3, numA10, this.A07, this.A08, this.A0W, Boolean.valueOf(this.A0d), this.A0V, this.A09, Integer.valueOf(this.A00), Boolean.valueOf(this.A0e), this.A0B, this.A0L, null, this.A0A, Integer.valueOf(this.A01), this.A0P, this.A0C, this.A0D}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A0Q, this.A0S, numA10, this.A0Y, this.A0X, null, null, this.A05, this.A0K, this.A0Z, this.A0E, this.A0F, this.A0T, Boolean.valueOf(this.A0f), 1, Boolean.valueOf(this.A0g), Boolean.valueOf(this.A0h), Boolean.valueOf(this.A0i), Boolean.valueOf(this.A0j), Boolean.valueOf(this.A0k), true, Boolean.valueOf(this.A0l), Boolean.valueOf(this.A0m), Boolean.valueOf(this.A0n), Boolean.valueOf(this.A0o), Boolean.valueOf(this.A0p), null}, 0, objArr, 27, 27);
        System.arraycopy(new Object[]{this.A0O, null, this.A0U, null, this.A0G, this.A0H, this.A0I, this.A0M, this.A0J, this.A0N}, 0, objArr, 54, 10);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C168387u9 c168387u9 = (C168387u9) super.makeShallowCopy();
        C1GB c1gb = c168387u9.A08;
        c168387u9.A08 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c168387u9.A09;
        c168387u9.A09 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c168387u9.A0A;
        c168387u9.A0A = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        return c168387u9;
    }
}
