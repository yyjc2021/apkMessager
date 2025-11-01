package p000X;

import android.text.InputFilter;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputConnection;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25443Bwh extends AbstractC63432tz {
    public static final List A0C = AbstractC16250gj.A1D(new DEQ(), new InputFilter.AllCaps());

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C52052Sj A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C25443Bwh() {
        super("EbSetupRecoveryCodeTextInputComponent");
        this.A0B = true;
        this.A0A = A0C;
        this.A00 = 4097;
        this.A01 = 5;
        this.A02 = 4;
        this.A03 = 2;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        int i = c89744Gn.A01;
        if (i != -1755229903) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i != 744738225) {
                return null;
            }
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
            InputConnection inputConnection = ((C80A) obj).A01;
            List list = ((C25566Byg) AbstractC165617oR.A0K(c41681s6)).A00;
            C24750yX.A0J(inputConnection, list);
            C23048Aw3 c23048Aw3 = new C23048Aw3(inputConnection, true);
            c23048Aw3.A01 = c41681s6;
            c23048Aw3.A00 = iA01;
            c23048Aw3.A02 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23048Aw3;
        }
        C41681s6 c41681s62 = c89744Gn.A00.A00;
        Object[] objArr = c89744Gn.A03;
        int iA012 = AnonymousClass001.A01(objArr[0]);
        List list2 = (List) objArr[1];
        C24750yX.A0H(c41681s62, 0, list2);
        int i2 = iA012;
        while (i2 >= 0) {
            CharSequence charSequenceA06 = C25508Bxk.A06(c41681s62, (C57162hE) list2.get(i2));
            if (charSequenceA06 != null && charSequenceA06.length() != 0) {
                break;
            }
            i2--;
        }
        int i3 = i2 + 1;
        if (i3 >= list2.size() || i3 < 0 || iA012 == i3 || i3 <= 0) {
            z = false;
        } else {
            AbstractC22357AkI.A1I(c41681s62, list2, i3);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e8  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C2H9 c2h9A2N;
        boolean z;
        boolean z2;
        C25566Byg c25566Byg = (C25566Byg) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A07;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = this.A00;
        String str = this.A09;
        boolean z3 = this.A0B;
        List list = this.A0A;
        List list2 = c25566Byg.A00;
        List list3 = c25566Byg.A01;
        AtomicBoolean atomicBoolean = c25566Byg.A02;
        C18P.A1I(fbUserSession, migColorScheme);
        AbstractC165617oR.A1W(list2, 11, list3);
        C24750yX.A0G(atomicBoolean, 13);
        DisplayMetrics displayMetricsA0J = AbstractC22358AkJ.A0J(c41681s6);
        float f = displayMetricsA0J.scaledDensity / displayMetricsA0J.density;
        C41731sB c41731sB = c41681s6.A0E;
        int iA02 = c41731sB.A02(9.0f);
        int iA022 = c41731sB.A02(f * 0.25f);
        C27132CpO c27132CpO = new C27132CpO(c41681s6, list2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2L(str);
        if (str == null || str.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A27("EncryptedBackupsRecoveryCodeLayout-tapToCopy-title");
            c2heA05.A2p(migColorScheme);
            c2heA05.A2q(str);
            c2heA05.A0G();
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A0r(10.0f);
            c2h9A2N = c2heA05.A2N();
        }
        c26uA01.A2P(c2h9A2N);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A1o(c28u);
        for (int i5 = 0; i5 < i; i5++) {
            boolean zA1P = AnonymousClass001.A1P(i5, i - 1);
            int i6 = i5 * i2 * i3;
            C2GK c2gkA05 = C2GI.A05(c41681s6);
            c2gkA05.A2O(9.0f);
            int i7 = 0;
            while (i7 < i2) {
                if (zA1P) {
                    z = i7 == i2 + (-1);
                }
                int i8 = i6 + (i7 * i3);
                int i9 = 0;
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2R(c28u);
                while (i9 < i3) {
                    if (z) {
                        z2 = i9 == i3 + (-1);
                    }
                    int i10 = i8 + i9;
                    C57162hE c57162hE = (C57162hE) list2.get(i10);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("recoverycode_idx_%d", Integer.valueOf(i10));
                    if (z3) {
                        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
                        c24060BZhA05.A2Q(fbUserSession);
                        c24060BZhA05.A1m(c57162hE);
                        c24060BZhA05.A27(strLocaleSafe);
                        c24060BZhA05.A01.A0R = (CharSequence) list3.get(i10);
                        c24060BZhA05.A1o(c28u);
                        c24060BZhA05.A1y(AnonymousClass277.HORIZONTAL, iA022);
                        c24060BZhA05.A1J(iA02);
                        c24060BZhA05.A2R(migColorScheme);
                        C25508Bxk c25508Bxk = c24060BZhA05.A01;
                        c25508Bxk.A01 = 17;
                        c25508Bxk.A04 = i4;
                        c25508Bxk.A00 = AbstractC22352AkD.A01(c24060BZhA05, 0.0f);
                        C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
                        c25508Bxk2.A0S = "\u23af";
                        c25508Bxk2.A0Z = true;
                        c24060BZhA05.A2S(list);
                        c24060BZhA05.A01.A02 = z2 ? 0 : 5;
                        Integer numValueOf = Integer.valueOf(i10);
                        c24060BZhA05.A01.A0C = c41681s6.A0G(C25443Bwh.class, "EbSetupRecoveryCodeTextInputComponent", new Object[]{numValueOf}, 744738225);
                        c24060BZhA05.A1i(c41681s6.A0G(C25443Bwh.class, "EbSetupRecoveryCodeTextInputComponent", new Object[]{numValueOf, list2}, -1755229903));
                        int size = list2.size();
                        DEZ dez = new DEZ();
                        dez.A02 = c27132CpO;
                        dez.A00 = i10;
                        dez.A01 = size;
                        dez.A03 = atomicBoolean;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c24060BZhA05.A2P(dez);
                        anonymousClass273A01.A2O(c24060BZhA05);
                    } else {
                        CharSequence charSequence = (CharSequence) list3.get(i10);
                        C29V c29v = C29V.A07;
                        C29Y c29y = C29X.A02;
                        anonymousClass273A01.A2P(new C33P(fbUserSession, AbstractC165637oT.A0S(AbstractC165637oT.A0T(null, C0RG.A0D, strLocaleSafe), C0RG.A00, c28u), c29v, migColorScheme, charSequence, 16.0f, 0.0f, 1.0f));
                    }
                    i9++;
                }
                c2gkA05.A2P(anonymousClass273A01.A00);
                i7++;
            }
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0T();
            anonymousClass273A012.A0s(8.0f);
            anonymousClass273A012.A2V();
            anonymousClass273A012.A2O(c2gkA05);
            AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
        }
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25566Byg();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i != -712287114) {
            if (i == -535912147) {
                C41681s6 c41681s6 = c52052Sj.A00;
                List list = ((C25566Byg) AbstractC165617oR.A0K(c41681s6)).A00;
                AbstractC22357AkI.A1I(c41681s6, list, AbstractC93744aC.A1W(list) ? 1 : 0);
            }
            return null;
        }
        C41681s6 c41681s62 = c52052Sj.A00;
        CharSequence charSequence = ((AnonymousClass815) obj).A00;
        List list2 = ((C25566Byg) AbstractC165617oR.A0K(c41681s62)).A00;
        int length = 0;
        C24750yX.A0H(charSequence, 1, list2);
        String strA0u = AbstractC22356AkH.A0u(charSequence, 0, Math.min(list2.size(), charSequence.length()));
        if (strA0u != null) {
            length = strA0u.length();
            for (int i2 = 0; i2 < length; i2++) {
                C25508Bxk.A0A(c41681s62, (C57162hE) list2.get(i2), Character.toString((char) strA0u.codePointAt(i2)));
            }
        }
        C25508Bxk.A09(c41681s62, (C57162hE) list2.get(length - 1), 1, 1);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A05, this, c44501xT);
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25566Byg c25566Byg = (C25566Byg) abstractC64162vT;
        boolean z = this.A0B;
        String str = this.A08;
        int i = this.A03;
        int i2 = this.A01;
        int i3 = this.A02;
        if (i3 < 1) {
            throw AnonymousClass001.A0P("block number should be greater than and equal to 1");
        }
        if (i < 1) {
            throw AnonymousClass001.A0P("row number should be greater than and equal to 1");
        }
        if (i2 < 1) {
            throw AnonymousClass001.A0P("column number should be greater than and equal to 1");
        }
        if (!z && (str == null || str.length() != i * i2 * i3)) {
            throw C18N.A0k();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i4 = 0;
        do {
            int i5 = 0;
            do {
                int i6 = 0;
                do {
                    arrayListA0t.add(AbstractC22352AkD.A0Q());
                    int i7 = (i4 * i3 * i2) + (i5 * i3) + i6;
                    arrayListA0t2.add((str == null || i7 >= str.length()) ? "" : String.valueOf(str.charAt(i7)));
                    i6++;
                } while (i6 < i3);
                i5++;
            } while (i5 < i2);
            i4++;
        } while (i4 < i);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        c25566Byg.A00 = arrayListA0t;
        c25566Byg.A01 = arrayListA0t2;
        c25566Byg.A02 = atomicBoolean;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, Boolean.valueOf(this.A0B), this.A04, AbstractC93734aB.A10(), this.A08, this.A0A, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
