package p000X;

import android.R;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195719Ks extends C1H4 {
    public FbUserSession A00;
    public C21054A0g A01;
    public C27288Cs2 A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        int iA04;
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C21054A0g c21054A0g = this.A01;
        int iOrdinal = c21054A0g.A00.ordinal();
        if (iOrdinal == 0) {
            i = 2132035370;
            iA04 = C01892.voip_bluetooth_speakerphone_black;
        } else if (iOrdinal != 1) {
            i = 2132035369;
            iA04 = C01892.voip_bluetooth_bluetooth_black;
            if (iOrdinal != 2) {
                i = 2132035371;
                iA04 = C01892.voip_bluetooth_headphones_black;
            }
        } else {
            i = 2132035372;
            iA04 = c45761zkA0O.A04(EnumC34131dQ.A0q);
        }
        C199949co c199949co = new C199949co();
        c199949co.A01 = i;
        c199949co.A00 = iA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0J(C61692qy.A01(null, C0RG.A00, AbstractC480029j.A06(c479229a, R.attr.selectableItemBackground), 2), 48.0d, 0), C0RG.A1G, new C22819AsD(this, 35), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22819AsD c22819AsD = new C22819AsD(c199949co, 36);
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        c2ggA05.A0p(30.0f);
        c2ggA05.A0a(30.0f);
        c2ggA05.A2P(this.A03.B7P());
        c2h4A0V.A00(AbstractC165617oR.A0C((C2GG) c22819AsD.invoke(c2ggA05)));
        CharSequence charSequenceA0K = c41681s62.A0K(c199949co.A01);
        int iB7S = this.A03.B7S();
        C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A06, 0, AbstractC165627oS.A0B());
        long jA0A = AbstractC165637oT.A0A(14.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, charSequenceA0K, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, false);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA00, c2imA0Y);
        if (c21054A0g.A01) {
            C22819AsD c22819AsD2 = new C22819AsD(c45761zkA0O, 37);
            C2GG c2ggA052 = C2GF.A05(c41681s62);
            c2ggA052.A0p(30.0f);
            c2ggA052.A0a(30.0f);
            c2ggA052.A2P(this.A03.B7P());
            c2h4A0V.A00(AbstractC165617oR.A0C((C2GG) c22819AsD2.invoke(c2ggA052)));
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA01);
    }
}
