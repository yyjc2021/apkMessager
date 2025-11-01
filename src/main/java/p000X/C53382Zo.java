package p000X;

import android.content.Context;
import android.graphics.Path;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

@Deprecated
/* renamed from: X.2Zo */
/* loaded from: classes2.dex */
public final class C53382Zo extends AbstractC63432tz {
    public static final CallerContext A0J = CallerContext.A0B("MigSingleProfileImageSpec");
    public static final C53292Zf A0K = AbstractC53282Ze.A0A;
    public static final EnumC53342Zk A0L;
    public static final EnumC53342Zk A0M;
    public static final EnumC53392Zp A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45441zC A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC75843di A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53292Zf A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53392Zp A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public UserKey A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PicSquare A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC76023eN A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    static {
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        A0L = enumC53342Zk;
        A0M = enumC53342Zk;
        A0N = EnumC53392Zp.A04;
    }

    public C53382Zo() {
        super("MigSingleProfileImage");
        this.A07 = A0L;
        this.A05 = A0K;
        this.A00 = 0;
        this.A09 = A0N;
        this.A08 = A0M;
    }

    public static C53402Zq A05(C41681s6 c41681s6) {
        return new C53402Zq(c41681s6, new C53382Zo());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        int i;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A01;
        UserKey userKey = this.A0B;
        MigColorScheme migColorScheme = this.A0A;
        String str = this.A0G;
        C53292Zf c53292Zf = this.A05;
        EnumC53342Zk enumC53342Zk = this.A07;
        EnumC53392Zp enumC53392Zp = this.A09;
        int i2 = this.A00;
        InterfaceC75843di interfaceC75843di = this.A04;
        String str2 = this.A0F;
        InterfaceC76023eN interfaceC76023eN = this.A0D;
        C89744Gn c89744Gn = this.A03;
        C45441zC c45441zC = this.A02;
        PicSquare picSquare = this.A0C;
        EnumC53342Zk enumC53342Zk2 = this.A08;
        boolean z2 = this.A0I;
        boolean z3 = this.A0H;
        CharSequence charSequence = this.A0E;
        String strA0O = c41681s6.A0O();
        Object c53422Zs = new Object(this.A05, this.A06, this.A07, this.A08, this.A09, strA0O, this.A00) { // from class: X.2Zs
            public final int A00;
            public final C53292Zf A01;
            public final EnumC53302Zg A02;
            public final EnumC53342Zk A03;
            public final EnumC53342Zk A04;
            public final EnumC53392Zp A05;
            public final String A06;

            public C53422Zs(C53292Zf c53292Zf2, EnumC53302Zg enumC53302Zg, EnumC53342Zk enumC53342Zk3, EnumC53342Zk enumC53342Zk4, EnumC53392Zp enumC53392Zp2, String strA0O2, int i3) {
                this.A06 = strA0O2;
                this.A03 = enumC53342Zk3;
                this.A04 = enumC53342Zk4;
                this.A01 = c53292Zf2;
                this.A05 = enumC53392Zp2;
                this.A00 = i3;
                this.A02 = enumC53302Zg;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    if (obj != null && (obj instanceof C53422Zs)) {
                        C53422Zs c53422Zs2 = (C53422Zs) obj;
                        if (C24750yX.areEqual(this.A06, c53422Zs2.A06)) {
                            EnumC53342Zk enumC53342Zk3 = this.A03;
                            EnumC53342Zk enumC53342Zk4 = c53422Zs2.A03;
                            if (enumC53342Zk3 != null) {
                                if (enumC53342Zk3.equals(enumC53342Zk4)) {
                                }
                            } else if (enumC53342Zk4 != null) {
                                return false;
                            }
                            EnumC53342Zk enumC53342Zk5 = this.A04;
                            EnumC53342Zk enumC53342Zk6 = c53422Zs2.A04;
                            if (enumC53342Zk5 != null) {
                                if (!enumC53342Zk5.equals(enumC53342Zk6)) {
                                    return false;
                                }
                            } else if (enumC53342Zk6 != null) {
                                return false;
                            }
                            C53292Zf c53292Zf2 = this.A01;
                            C53292Zf c53292Zf3 = c53422Zs2.A01;
                            if (c53292Zf2 != null) {
                                if (!c53292Zf2.equals(c53292Zf3)) {
                                    return false;
                                }
                            } else if (c53292Zf3 != null) {
                                return false;
                            }
                            EnumC53392Zp enumC53392Zp2 = this.A05;
                            EnumC53392Zp enumC53392Zp3 = c53422Zs2.A05;
                            if (enumC53392Zp2 != null) {
                                if (!enumC53392Zp2.equals(enumC53392Zp3)) {
                                    return false;
                                }
                            } else if (enumC53392Zp3 != null) {
                                return false;
                            }
                            if (this.A00 == c53422Zs2.A00) {
                                EnumC53302Zg enumC53302Zg = this.A02;
                                EnumC53302Zg enumC53302Zg2 = c53422Zs2.A02;
                                if (enumC53302Zg != null) {
                                    if (!enumC53302Zg.equals(enumC53302Zg2)) {
                                        return false;
                                    }
                                } else if (enumC53302Zg2 != null) {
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
                return Arrays.hashCode(new Object[]{this.A06, this.A03, this.A04, this.A01, this.A05, Integer.valueOf(this.A00), this.A02, getClass()});
            }
        };
        Path pathA01 = (Path) c41681s6.A0N(c53422Zs, strA0O2, 0);
        if (pathA01 == null) {
            pathA01 = AbstractC53432Zt.A01(c41681s6.A0C, this.A05, this.A06, this.A07, this.A08, this.A09, this.A00);
            c41681s6.A0U(c53422Zs, pathA01, strA0O2, 0);
        }
        C53372Zn c53372Zn = (C53372Zn) AbstractC272018e.A05(67736);
        int i3 = c53292Zf.A06;
        float f = i3;
        int i4 = c53292Zf.A05;
        float f2 = i4;
        float f3 = c53292Zf.A01;
        float f4 = c53292Zf.A04;
        if (!enumC53342Zk.showCutoutForBadge) {
            z = enumC53342Zk2.showCutoutForBadge;
        }
        C869842v c869842vA00 = AbstractC53452Zv.A00(fbUserSession, c41681s6, enumC53392Zp, f, f2, f3, f4, i2, z);
        C5GI c5giA2N = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2S(EnumC49622Gn.CENTER);
        c26uA01.A2R(C28u.CENTER);
        c26uA01.A0p(f);
        c26uA01.A0a(f);
        c26uA01.A2P(c869842vA00);
        EnumC53342Zk enumC53342Zk3 = EnumC53342Zk.A0G;
        c26uA01.A2P(enumC53342Zk2 == enumC53342Zk3 ? null : C1GB.A03(fbUserSession, c41681s6, enumC53342Zk2, migColorScheme, i3));
        if (c869842vA00 != null) {
            f = c53292Zf.A03;
        }
        if (interfaceC75843di != null) {
            c1gbA2N = interfaceC75843di.AM9(fbUserSession, new C127155yw(c41681s6, c53292Zf, f));
        } else {
            C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, 0);
            c53482ZyA05.A0p(f);
            c53482ZyA05.A0a(f);
            boolean zEquals = c53292Zf.equals(AbstractC53282Ze.A06);
            C33291be c33291be = new C33291be();
            if (zEquals) {
                c33291be.A00 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_36_dark);
                i = C01892.msgr_ic_placeholder_woman_36;
            } else {
                c33291be.A00 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_56_dark);
                i = C01892.msgr_ic_placeholder_woman_56;
            }
            c33291be.A01 = Integer.valueOf(i);
            c53482ZyA05.A2P(AbstractC53492Zz.A00(userKey, picSquare, interfaceC76023eN, str, ((Number) migColorScheme.CsK(c33291be.A00())).intValue()));
            C53462Zw c53462Zw = c53482ZyA05.A01;
            c53462Zw.A07 = pathA01;
            c53462Zw.A0E = str2;
            Context context = c41681s6.A0C;
            c53462Zw.A05 = C0CS.A00(context, f);
            c53462Zw.A0D = EnumC53562a6.TWO_LETTER;
            c53462Zw.A06 = migColorScheme.BCT();
            c53462Zw.A01 = C0CS.A00(context, c53292Zf.A08);
            c53462Zw.A08 = C2I4.A02.A00(context);
            c53462Zw.A04 = AbstractC53852aZ.A00(migColorScheme, migColorScheme.Aoq());
            c53482ZyA05.A28("android.view.View");
            c53462Zw.A0A = A0J;
            c1gbA2N = c53482ZyA05.A2N();
        }
        c26uA01.A2P(c1gbA2N);
        if (enumC53342Zk != enumC53342Zk3) {
            boolean z4 = c869842vA00 != null;
            C5GJ c5gjA05 = C5GI.A05(c41681s6);
            c5gjA05.A2S(fbUserSession);
            c5gjA05.A2R(i3);
            c5gjA05.A2Q(i4);
            if (!z4) {
                f3 = c53292Zf.A00;
            }
            c5gjA05.A2P(f3);
            c5gjA05.A2T(enumC53342Zk);
            C24750yX.A0G(userKey, 0);
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) c53372Zn.A00.A00.get());
            Long lAvK = defaultPresenceManager.AvK(userKey);
            c5gjA05.A01.A07 = lAvK != null ? defaultPresenceManager.AvL(lAvK) : null;
            c5gjA05.A2U(migColorScheme);
            if (c45441zC != null) {
                c5gjA05.A1V(c45441zC);
            }
            c5giA2N = c5gjA05.A2N();
        }
        c26uA01.A2P(c5giA2N);
        c26uA01.A1a(c89744Gn);
        String strA00 = AbstractC53572a7.A00(c41681s6.A0C, enumC53342Zk, str != null ? ImmutableList.m411of((Object) str) : null, charSequence, z2, z3);
        boolean zIsEmpty = strA00.isEmpty();
        if (!zIsEmpty) {
            c26uA01.A2L(strA00);
        }
        c26uA01.A28(c89744Gn != null ? "android.widget.Button" : !zIsEmpty ? "android.widget.ImageView" : "android.view.View");
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A07, this.A0F, this.A0A, this.A0E, this.A04, this.A0G, Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A01, this.A0C, this.A05, this.A03, this.A06, this.A0D, Integer.valueOf(this.A00), this.A09, this.A08, this.A0B};
    }
}
