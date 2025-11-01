package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;

/* renamed from: X.8s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187578s3 implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f508$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C187578s3(int i, Object obj, Object obj2, Object obj3) {
        this.f508$t = i;
        this.A02 = obj;
        this.A00 = obj3;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() throws Resources.NotFoundException {
        int iA00;
        int iA002;
        switch (this.f508$t) {
            case 0:
                C6BA c6ba = (C6BA) this.A02;
                C5W0 c5w0 = ((C170097x2) this.A00).A00;
                String strAMf = c6ba.AMf(c5w0.A07);
                C24750yX.A0C(strAMf);
                String strAMf2 = c6ba.AMf(c5w0.A06);
                C24750yX.A0C(strAMf2);
                String strAMf3 = c6ba.AMf(c5w0.A09);
                C24750yX.A0C(strAMf3);
                UserKey userKey = c5w0.A03;
                EnumC51172Oe enumC51172Oe = (EnumC51172Oe) this.A01;
                HashSet hashSet = new HashSet();
                ImmutableList.m410of();
                ImmutableList.m410of();
                if (!hashSet.contains("tileBadge")) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    hashSet = hashSet2;
                    hashSet2.add("tileBadge");
                }
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) strAMf);
                if (immutableListM411of != null) {
                    ImmutableList immutableListM410of = userKey == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) userKey);
                    if (immutableListM410of != null) {
                        try {
                            Uri uriA04 = C0C4.A04(strAMf3);
                            if (uriA04 != null) {
                                return new C145916rT(new C145886rQ(new C145876rP(ImmutableMap.m424of((Object) strAMf2, (Object) uriA04)), enumC51172Oe, immutableListM411of, immutableListM410of, strAMf, hashSet, 1, false), C145896rR.A00);
                            }
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        throw AnonymousClass001.A0O();
                    }
                    C2N6.A07(immutableListM410of, "usersForTiles");
                } else {
                    C2N6.A07(immutableListM411of, "displayNames");
                }
                throw C0RU.createAndThrow();
            case 1:
                C6B2 c6b2 = (C6B2) this.A02;
                C130856Dp c130856Dp = (C130856Dp) this.A00;
                String strAMf4 = ((C6BA) this.A01).AMf(c130856Dp.A02);
                C24750yX.A0C(strAMf4);
                C130946Dy c130946Dy = C130946Dy.A00;
                C130956Dz c130956Dz = (C130956Dz) c130856Dp.B09(c130946Dy);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c130956Dz != null ? c130956Dz.A00 : Spannable.Factory.getInstance().newSpannable(AbstractC18130li.A0A(strAMf4).toString()));
                if (!((InterfaceC77103i2) c6b2.A00.A00.get()).A7c(spannableStringBuilder, ((Resources) c6b2.A01.A00.get()).getDimensionPixelSize(C01882._name_removed__res_0x7f190034))) {
                    return c130856Dp;
                }
                C6FR c6fr = new C6FR(c130856Dp);
                c6fr.A01(c130946Dy, new C130956Dz(spannableStringBuilder));
                return new C130856Dp(c6fr);
            default:
                C6BA c6ba2 = (C6BA) this.A01;
                C5W2 c5w2 = (C5W2) this.A00;
                String strAMf5 = c6ba2.AMf(c5w2.A03);
                C24750yX.A0C(strAMf5);
                C6BG c6bg = (C6BG) this.A02;
                C0M4 c0m4 = c6bg.A01.A00;
                boolean zBbp = ((InterfaceC77103i2) c0m4.get()).Bbp(strAMf5);
                boolean zBcV = ((InterfaceC77103i2) c0m4.get()).BcV(strAMf5);
                C130946Dy c130946Dy2 = C130946Dy.A00;
                C130956Dz c130956Dz2 = (C130956Dz) c5w2.B09(c130946Dy2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c130956Dz2 != null ? c130956Dz2.A00 : Spannable.Factory.getInstance().newSpannable(AbstractC18130li.A0A(strAMf5).toString()));
                try {
                    iA00 = ((Resources) c6bg.A02.A00.get()).getDimensionPixelSize(C01882._name_removed__res_0x7f19005e);
                } catch (Resources.NotFoundException unused2) {
                    iA00 = ((C6DU) C273418w.A0D(c6bg.A00)).A00(EnumC1283562n.A04);
                }
                if (!c6bg.A03.A5p(spannableStringBuilder2, (InterfaceC77103i2) c0m4.get(), iA00, zBbp)) {
                    return c5w2;
                }
                if (zBcV) {
                    iA002 = c5w2.A00;
                    if (iA002 == 0) {
                        iA002 = ((C6DU) c6bg.A00.A00.get()).A00(EnumC1283562n.A04);
                    }
                } else {
                    iA002 = 0;
                }
                C113905Vz c113905Vz = new C113905Vz(c5w2);
                c113905Vz.A03 = zBbp;
                c113905Vz.A00 = iA002;
                c113905Vz.A01(c130946Dy2, new C130956Dz(spannableStringBuilder2));
                c113905Vz.A01(C131186Fe.A00, (c5w2.A00 == 0 || !zBcV) ? null : C139766gR.A00);
                return new C5W2(c113905Vz);
        }
    }
}
