package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.AbstractCollection;
import java.util.BitSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BsL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25208BsL extends C1H4 {
    public Drawable A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C89744Gn A03;
    public C57162hE A04;
    public C57162hE A05;
    public C57162hE A06;
    public C125595ve A07;
    public C22697Apx A08;
    public InterfaceC22289Aj9 A09;
    public MigColorScheme A0A;
    public C22423AlN A0B;
    public C22423AlN A0C;
    public C22423AlN A0D;
    public InterfaceC30106E8s A0E;
    public C142446lT A0F;
    public C142486lX A0G;
    public C142456lU A0H;
    public C142476lW A0I;
    public C142466lV A0J;
    public C142496lY A0K;
    public CT3 A0L;
    public InterfaceC30111E8x A0M;
    public EB8 A0N;
    public C142506lZ A0O;
    public String A0P;
    public Function0 A0Q;
    public Function1 A0R;
    public boolean A0S;

    private final boolean A05() {
        AbstractCollection abstractCollectionA0y;
        boolean zA1U = C18O.A1U(Build.VERSION.SDK_INT, 34);
        AbstractCollection abstractCollection = this.A08.A02;
        if (zA1U) {
            abstractCollectionA0y = AbstractC22356AkH.A0y(abstractCollection);
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!C24750yX.areEqual(next, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                    abstractCollectionA0y.add(next);
                }
            }
        } else {
            abstractCollectionA0y = abstractCollection;
        }
        return AbstractC22353AkE.A1a(abstractCollectionA0y);
    }

    public static final boolean A06(C25208BsL c25208BsL) {
        if (c25208BsL.A05()) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 34 && c25208BsL.A08.A01.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x027e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C30389EKx c30389EKx = (C30389EKx) AbstractC165607oQ.A13(c41681s6.A0C, 82152);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        BZH bzhA05 = C22506Amk.A05(c41681s63);
        bzhA05.A01.A04 = this.A02;
        bzhA05.A02.set(2);
        bzhA05.A1m(this.A04);
        bzhA05.A15(AbstractC480329m.A01(c2h4A0V2).A03(C01872._name_removed__res_0x7f180083));
        C89744Gn c89744Gn = this.A03;
        C22506Amk c22506Amk = bzhA05.A01;
        c22506Amk.A05 = c89744Gn;
        c22506Amk.A0G = this.A0M;
        bzhA05.A02.set(0);
        bzhA05.A01.A0O = A06(this);
        bzhA05.A02.set(10);
        bzhA05.A01.A0P = A06(this);
        bzhA05.A02.set(11);
        bzhA05.A1A(C01882._name_removed__res_0x7f19001a);
        C142456lU c142456lU = this.A0H;
        C22506Amk c22506Amk2 = bzhA05.A01;
        c22506Amk2.A0D = c142456lU;
        BitSet bitSet = bzhA05.A02;
        bitSet.set(5);
        c22506Amk2.A06 = this.A0F.A00;
        c22506Amk2.A09 = this.A0G.A00;
        c22506Amk2.A0F = this.A0I;
        bitSet.set(4);
        c22506Amk2.A0E = c142456lU;
        bitSet.set(9);
        MigColorScheme migColorScheme = this.A0A;
        bzhA05.A01.A01 = migColorScheme.B7S();
        bzhA05.A2P(migColorScheme.Aw7());
        bzhA05.A01.A00 = migColorScheme.BCC();
        bzhA05.A2Q(A06(this));
        bzhA05.A01.A0N = true;
        bzhA05.A02.set(3);
        int iB7S = migColorScheme.B7S();
        C22506Amk c22506Amk3 = bzhA05.A01;
        c22506Amk3.A03 = iB7S;
        c22506Amk3.A0C = this.A0E;
        BitSet bitSet2 = bzhA05.A02;
        bitSet2.set(1);
        c22506Amk3.A0J = E4Z.A00;
        bitSet2.set(8);
        c22506Amk3.A0I = this.A0R;
        bitSet2.set(7);
        c22506Amk3.A0M = true;
        c22506Amk3.A0L = true;
        bzhA05.A0T();
        c22506Amk3.A0B = migColorScheme;
        bitSet2.set(6);
        c22506Amk3.A0H = Integer.valueOf(C01882._name_removed__res_0x7f190019);
        c22506Amk3.A0K = true;
        C22506Amk c22506AmkA2N = bzhA05.A2N();
        C24750yX.A0C(c22506AmkA2N);
        c2h4A0V2.A00(c22506AmkA2N);
        InterfaceC22289Aj9 interfaceC22289Aj9 = this.A09;
        MigColorScheme migColorScheme2 = this.A0A;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s63);
        int dimension = (int) resourcesA09.getDimension(C01882._name_removed__res_0x7f19000b);
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        c2ggA05.A2T(c30389EKx.A02(resourcesA09));
        c2ggA05.A19(dimension);
        c2ggA05.A1J(dimension);
        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
        AbstractC22354AkF.A1C(c2ggA05, migColorScheme2);
        c2ggA05.A2E(true);
        AbstractC165617oR.A1L(c2ggA05, new C22819AsD(interfaceC22289Aj9, 13));
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(2132032711);
        c2ggA05.A0R();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        AbstractC22355AkG.A1G(c2ggA05, EnumC45451zD.A07, anonymousClass277);
        c2ggA05.A1Q(AbstractC50172Iv.A03(dimension, 0, migColorScheme2.AbE()));
        AbstractC165617oR.A1J(c2ggA05, EnumC45451zD.A03, anonymousClass277);
        c2ggA05.A1o(c28u);
        c2ggA05.A0K();
        AbstractC22359AkK.A1I(AbstractC165617oR.A0C(c2ggA05), c41681s62, c2h4A0V2, c2h4A0V);
        BZR bzrA05 = C22502Amg.A05(c41681s62);
        bzrA05.A2R(new C28921Diw(this.A0Q));
        bzrA05.A15(AbstractC480329m.A01(c2h4A0V).A03(C01872._name_removed__res_0x7f180083));
        bzrA05.A01.A03 = this.A03;
        bzrA05.A29("media_picker_key");
        bzrA05.A2Q(this.A08);
        bzrA05.A01.A01 = this.A00;
        int iB7S2 = migColorScheme2.B7S();
        C22502Amg c22502Amg = bzrA05.A01;
        c22502Amg.A00 = iB7S2;
        bzrA05.A0T();
        c22502Amg.A04 = new DYd(this);
        C24051BYy c24051BYyA07 = C22501Amf.A07(c41681s62);
        FbUserSession fbUserSession = this.A02;
        C22501Amf c22501Amf = c24051BYyA07.A01;
        c22501Amf.A06 = fbUserSession;
        BitSet bitSet3 = c24051BYyA07.A02;
        bitSet3.set(6);
        c24051BYyA07.A1m(this.A06);
        c22501Amf.A0K = this.A0F;
        bitSet3.set(1);
        EB8 eb8 = this.A0N;
        c22501Amf.A0Q = eb8;
        bitSet3.set(0);
        c22501Amf.A0F = this.A05;
        bitSet3.set(2);
        int iA03 = AbstractC480329m.A01(c2h4A0V).A03(C01872._name_removed__res_0x7f180083);
        C22501Amf c22501Amf2 = c24051BYyA07.A01;
        c22501Amf2.A00 = iA03;
        c22501Amf2.A0O = this.A0M;
        BitSet bitSet4 = c24051BYyA07.A02;
        bitSet4.set(3);
        c22501Amf2.A07 = this.A03;
        c22501Amf2.A0Y = true;
        c22501Amf2.A0S = this.A0O;
        bitSet4.set(8);
        c24051BYyA07.A29("MultipickerGalleryPluginComponentSpec_Key");
        C22423AlN c22423AlN = this.A0C;
        C22501Amf c22501Amf3 = c24051BYyA07.A01;
        c22501Amf3.A0I = c22423AlN;
        c22501Amf3.A0H = this.A0B;
        c22501Amf3.A0J = this.A0D;
        C142456lU c142456lU2 = this.A0H;
        c22501Amf3.A0C = c142456lU2.A01;
        c22501Amf3.A0A = c142456lU2.A00;
        c22501Amf3.A0L = this.A0J;
        BitSet bitSet5 = c24051BYyA07.A02;
        bitSet5.set(11);
        c22501Amf3.A0M = this.A0K;
        bitSet5.set(9);
        c22501Amf3.A0h = false;
        bitSet5.set(12);
        MigColorScheme migColorScheme3 = this.A0A;
        c24051BYyA07.A01.A01 = migColorScheme3.B7S();
        int iBCT = migColorScheme3.BCT();
        C22501Amf c22501Amf4 = c24051BYyA07.A01;
        c22501Amf4.A02 = iBCT;
        c22501Amf4.A0N = this.A07;
        c24051BYyA07.A02.set(5);
        c24051BYyA07.A01.A03 = migColorScheme3.Ac0();
        c24051BYyA07.A02.set(13);
        if (Build.VERSION.SDK_INT < 34 || !this.A08.A01.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            z = false;
        } else {
            z = true;
            if (A05()) {
            }
        }
        C22501Amf c22501Amf5 = c24051BYyA07.A01;
        c22501Amf5.A0f = z;
        c22501Amf5.A0G = migColorScheme3;
        BitSet bitSet6 = c24051BYyA07.A02;
        bitSet6.set(10);
        c22501Amf5.A0U = this.A0P;
        bitSet6.set(7);
        c22501Amf5.A0V = new EGH(this, 42);
        c22501Amf5.A0R = eb8;
        bitSet6.set(4);
        c22501Amf5.A0a = this.A0S;
        c22501Amf5.A0e = true;
        C22501Amf c22501AmfA2N = c24051BYyA07.A2N();
        C24750yX.A0C(c22501AmfA2N);
        bzrA05.A2P(c22501AmfA2N);
        return AbstractC165617oR.A0H(bzrA05.A2N(), c41681s6, c2h4A0V);
    }
}
