package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.inboxfolders.model.FoldersEmptyStateDecorImage;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bvg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25380Bvg extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27599CyL A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25380Bvg() {
        super("FoldersEmptyLayout");
    }

    public static BXS A05(C41681s6 c41681s6) {
        C25380Bvg c25380Bvg = new C25380Bvg();
        BXS bxs = new BXS(c25380Bvg, c41681s6, 0, 0);
        bxs.A03 = new String[]{"colorScheme", "fbUserSession", "foldersEmptyStateConfig"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bxs.A02 = bitSetA1D;
        bxs.A01 = c25380Bvg;
        bxs.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxs;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25457Bwv c25457BwvA2N;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        C27599CyL c27599CyL = this.A01;
        C26T c26t = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        FoldersEmptyStateDecorImage foldersEmptyStateDecorImage = c27599CyL.A03;
        if (foldersEmptyStateDecorImage != null) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            BYE byeA05 = C25450Bwo.A05(c41681s6);
            C25450Bwo c25450Bwo = byeA05.A01;
            c25450Bwo.A04 = fbUserSession;
            BitSet bitSet = byeA05.A02;
            bitSet.set(0);
            c25450Bwo.A02 = foldersEmptyStateDecorImage.A01;
            c25450Bwo.A03 = foldersEmptyStateDecorImage.A00;
            bitSet.set(1);
            byeA05.A0p(180.0f);
            byeA05.A0a(120.0f);
            AbstractC88894Cm.A00(byeA05.A02, byeA05.A03);
            byeA05.A0D();
            c26uA012.A2P(byeA05.A01);
            AbstractC165617oR.A1B(c26uA012, EnumC45451zD.A03);
            c26t = c26uA012.A00;
        }
        c26uA01.A2P(c26t);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA05, c27599CyL.A01);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2U();
        c2heA05.A2X();
        AbstractC165617oR.A1B(c2heA05, EnumC45451zD.A05);
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA052, c27599CyL.A00);
        c2heA052.A2p(migColorScheme);
        c2heA052.A2V();
        c2heA052.A2c();
        c2heA052.A2Q();
        c2heA052.A01.A06 = 1.2f;
        c2heA052.A0p(262.0f);
        AbstractC165607oQ.A1L(c26uA01, c2heA052);
        String str = c27599CyL.A04;
        if (str == null || str.isEmpty()) {
            c25457BwvA2N = null;
        } else {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
            c24067BZoA05.A0q(50.0f);
            AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A06);
            c24067BZoA05.A0G();
            c24067BZoA05.A2Q(c27599CyL.A02);
            c24067BZoA05.A2R(migColorScheme);
            c24067BZoA05.A2T(str);
            c24067BZoA05.A2M(true);
            c25457BwvA2N = c24067BZoA05.A2N();
        }
        c26uA01.A2P(c25457BwvA2N);
        c26uA01.A2U();
        c26uA01.A2V();
        c26uA01.A0K();
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
