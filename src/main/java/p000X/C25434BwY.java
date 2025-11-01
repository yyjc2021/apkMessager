package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;

/* renamed from: X.BwY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25434BwY extends AbstractC63432tz {
    public static final DecelerateInterpolator A04 = new DecelerateInterpolator();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G9X A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MontageCard A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25434BwY() {
        super("MontageArchiveThumbnailComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Object[] objArr;
        boolean zValueOf;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C25434BwY c25434BwY = (C25434BwY) c89744Gn.A00.A01;
            MontageCard montageCard = c25434BwY.A02;
            G9X g9x = c25434BwY.A01;
            C18P.A1I(montageCard, g9x);
            MontageArchiveFragment montageArchiveFragment = g9x.A01;
            if (!montageArchiveFragment.A0D) {
                montageArchiveFragment.A0D = true;
                C34365GKb c34365GKbA02 = ((C145666r4) C273418w.A0D(montageArchiveFragment.A0G)).A02(g9x.A00, EnumC143056mU.A0H);
                c34365GKbA02.A06 = montageCard;
                AbstractC30342EIz f1u = montageArchiveFragment.A09;
                if (f1u == null) {
                    f1u = new F1U(montageArchiveFragment, 1);
                    montageArchiveFragment.A09 = f1u;
                }
                c34365GKbA02.A09 = f1u;
                c34365GKbA02.A02(montageArchiveFragment.getChildFragmentManager());
                return null;
            }
        } else {
            if (i == -1336101728) {
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                MotionEvent motionEvent = ((C112665Pu) obj).A00;
                int iA0Q = C24750yX.A0Q(0, c41681s6, motionEvent);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == iA0Q || action == 3) && c41681s6.A02 != null) {
                        objArr = new Object[iA0Q];
                        zValueOf = false;
                        objArr[0] = zValueOf;
                        c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageArchiveThumbnailComponent.updatePressedState");
                    }
                } else if (c41681s6.A02 != null) {
                    objArr = new Object[iA0Q];
                    zValueOf = Boolean.valueOf((boolean) iA0Q);
                    objArr[0] = zValueOf;
                    c41681s6.A0S(AbstractC22352AkD.A0U(objArr, 0), "updateState:MontageArchiveThumbnailComponent.updatePressedState");
                }
                return false;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25588Bz2 c25588Bz2 = (C25588Bz2) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MontageCard montageCard = this.A02;
        boolean z = c25588Bz2.A00;
        int iA04 = AbstractC93754aD.A04(fbUserSession, montageCard, 1);
        HTD htd = (HTD) C272118f.A01(67301);
        C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
        Context context = c41681s6.A0C;
        int iA07 = ((int) (htd.A07() - (2.0f * context.getResources().getDimension(C01882._name_removed__res_0x7f190008)))) / 3;
        String strA0y = AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0K, montageCard.A05);
        C127185yz c127185yz = new C127185yz();
        c127185yz.A00(0.0f);
        int[] iArr = new int[iA04];
        // fill-array-data instruction
        iArr[0] = 0;
        iArr[1] = 855638016;
        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C127175yy c127175yy = new C127175yy(c41681s6, new C127165yx());
        C127165yx c127165yx = c127175yy.A01;
        c127165yx.A00 = fbUserSession;
        BitSet bitSet = c127175yy.A02;
        bitSet.set(0);
        c127165yx.A02 = montageCard;
        bitSet.set(1);
        c127165yx.A03 = false;
        c127175yy.A1J(iA07);
        c127175yy.A19((int) (1.7777778f * iA07));
        c127165yx.A01 = c127185yz;
        c26uA01.A2P(c127175yy.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1J(iA07);
        Resources resources = context.getResources();
        c26uA012.A19((int) resources.getDimension(C01882._name_removed__res_0x7f19000f));
        c26uA012.A0R();
        c26uA012.A22(AnonymousClass277.BOTTOM, 0);
        c26uA012.A1Q(c62o);
        C2IM c2imA05 = C2IK.A05(c41681s6, C01942._name_removed__res_0x7f1f024e);
        c2imA05.A0R();
        c2imA05.A34(strA0y);
        c2imA05.A1J(iA07);
        c2imA05.A19((int) resources.getDimension(C01882._name_removed__res_0x7f19000f));
        c2imA05.A1r(AnonymousClass277.ALL);
        c2imA05.A31(EnumC49722Gy.A02);
        c26uA012.A2O(c2imA05);
        c26uA01.A2O(c26uA012);
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C25434BwY.class, "MontageArchiveThumbnailComponent");
        c26uA01.A1i(c41681s6.A0E(C25434BwY.class, "MontageArchiveThumbnailComponent", -1336101728));
        c26uA01.A0k(z ? 0.9f : 1.0f);
        c26uA01.A2C("press");
        c26uA01.A0S();
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25588Bz2();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A03, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
