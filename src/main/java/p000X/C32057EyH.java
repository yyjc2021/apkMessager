package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.EyH */
/* loaded from: classes7.dex */
public final class C32057EyH extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HOG A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public FKY A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A07;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;
    public static final int A0C = AbstractC22353AkE.A00();
    public static final int A0E = AbstractC22353AkE.A02();
    public static final int A0D = AbstractC22353AkE.A01();
    public static final FKY A0F = FKY.A03;

    public C32057EyH() {
        super("LegacyMigSegmentedControl");
        this.A0A = true;
        this.A02 = -1;
        this.A05 = A0F;
    }

    public static final int A05(int[] iArr, int i, int i2) {
        int length = iArr.length;
        if (length == 0) {
            return i2;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        do {
            int i6 = iArr[i3];
            if (i6 > i2) {
                i5++;
                i4 += i6;
            }
            i3++;
        } while (i3 < length);
        int i7 = (i - i4) / (length - i5);
        return i7 != i2 ? A05(iArr, i, i7) : i2;
    }

    public static C31882Euz A06(C41681s6 c41681s6) {
        C32057EyH c32057EyH = new C32057EyH();
        C31882Euz c31882Euz = new C31882Euz(c32057EyH, c41681s6, 0, 0);
        c31882Euz.A03 = new String[]{"colorScheme", "fbUserSession", "titles"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c31882Euz.A02 = bitSetA1D;
        c31882Euz.A01 = c32057EyH;
        c31882Euz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31882Euz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        int[] iArr;
        C32083Eyh c32083Eyh = (C32083Eyh) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        List list = this.A09;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A0A;
        List list2 = this.A08;
        List list3 = this.A07;
        int i3 = this.A00;
        int i4 = this.A01;
        HOG hog = this.A04;
        FKY fky = this.A05;
        int i5 = this.A02;
        boolean z2 = this.A0B;
        int i6 = c32083Eyh.A00;
        AbstractC22361AkM.A0y(3, fbUserSession, list, migColorScheme);
        C24750yX.A0G(fky, 12);
        if (i5 != -1) {
            i6 = i5;
        }
        JLD jld = new JLD();
        int size = View.MeasureSpec.getSize(i);
        int size2 = list.size();
        Context contextA00 = C41681s6.A00(c41681s6);
        float f = C32026Exm.A0E;
        int iA00 = size - (C0CS.A00(contextA00, f) * 2);
        FKY fky2 = FKY.A02;
        if (fky == fky2) {
            iA00 -= (size2 - 1) * C0CS.A00(contextA00, A0C);
        }
        int size3 = list.size();
        int[] iArr2 = new int[size3];
        C44301x5 c44301x5 = new C44301x5();
        int size4 = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size4; i8++) {
            C34669GdN.A00(c41681s6, migColorScheme, (CharSequence) list.get(i8), Integer.valueOf(i3), Integer.valueOf(i4), list2, list3, 0, fky == FKY.A03 ? A0E : A0D, i8, true, true).measure(c41681s6, 0, 0, c44301x5);
            iArr2[i8] = c44301x5.A01;
        }
        for (int i9 = 0; i9 < size3; i9++) {
            i7 += iArr2[i9];
        }
        Integer num = i7 > iA00 ? C0RG.A01 : fky == fky2 ? C0RG.A0C : C0RG.A00;
        if (num == C0RG.A00) {
            int iA05 = A05(iArr2, iA00, iA00 / Math.max(1, size3));
            iArr = new int[size3];
            for (int i10 = 0; i10 < size3; i10++) {
                iArr[i10] = Math.max(iArr2[i10], iA05);
            }
        } else {
            iArr = null;
        }
        C32026Exm c32026Exm = new C32026Exm();
        C31880Eux c31880Eux = new C31880Eux(c32026Exm, c41681s6, 0, 0);
        c31880Eux.A03 = new String[]{"colorScheme", "fbUserSession", "segmentedTabSelectedListener", "selectedTab", "titles"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c31880Eux.A02 = bitSetA1D;
        c31880Eux.A01 = c32026Exm;
        c31880Eux.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32026Exm.A03 = fbUserSession;
        bitSetA1D.set(1);
        c32026Exm.A0A = list;
        bitSetA1D.set(4);
        c32026Exm.A09 = list2;
        c32026Exm.A08 = list3;
        c32026Exm.A06 = Integer.valueOf(i3);
        c32026Exm.A07 = Integer.valueOf(i4);
        c32026Exm.A00 = i6;
        bitSetA1D.set(3);
        FKY fky3 = FKY.A03;
        c32026Exm.A02 = fky == fky3 ? A0E : A0D;
        c32026Exm.A0D = iArr;
        c32026Exm.A05 = migColorScheme;
        bitSetA1D.set(0);
        c32026Exm.A01 = fky == fky2 ? A0C : 0;
        c31880Eux.A2M(z);
        c31880Eux.A01.A04 = new G4G(c41681s6, jld, hog, size, z2);
        c31880Eux.A02.set(2);
        C31880Eux c31880Eux2 = c31880Eux;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c31880Eux.A0T();
        } else if (iIntValue != 1) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A0T();
            anonymousClass273A00.A2V();
            AbstractC88894Cm.A05(c31880Eux.A02, c31880Eux.A03, 5);
            c31880Eux.A0D();
            anonymousClass273A00.A2P(c31880Eux.A01);
            c31880Eux2 = anonymousClass273A00;
        } else {
            c31880Eux.A0T();
            int iA002 = C0CS.A00(contextA00, f);
            for (int i11 = 0; i11 < i6; i11++) {
                iA002 += iArr2[i11];
            }
            int i12 = (i6 < 0 || i6 >= size3) ? iArr2[0] : iArr2[i6];
            int i13 = 0;
            if (z2) {
                int i14 = iA002 + (i12 / 2);
                int i15 = size / 2;
                if (i14 > i15) {
                    i13 = i14 - i15;
                }
            } else if (i12 + iA002 >= size) {
                i13 = iA002 - 64;
            }
            BZA bzaA05 = C25406Bw6.A05(c41681s6);
            AbstractC88894Cm.A05(c31880Eux.A02, c31880Eux.A03, 5);
            c31880Eux.A0D();
            bzaA05.A2Q(c31880Eux.A01);
            C25406Bw6 c25406Bw6 = bzaA05.A01;
            c25406Bw6.A02 = jld;
            c25406Bw6.A00 = i13;
            c31880Eux2 = bzaA05;
        }
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A002.A0a(fky == fky3 ? 48 : 56);
        anonymousClass273A002.A2U();
        anonymousClass273A002.A2P(c31880Eux2.A2N());
        return anonymousClass273A002.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32083Eyh();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, Boolean.valueOf(this.A0A), this.A03, this.A07, Integer.valueOf(this.A00), this.A08, Integer.valueOf(this.A01), Boolean.valueOf(this.A0B), Integer.valueOf(this.A02), this.A04, this.A09, this.A05};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
