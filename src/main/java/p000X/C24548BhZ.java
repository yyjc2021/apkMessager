package p000X;

import android.graphics.Typeface;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24548BhZ extends C1H4 {
    public Parcelable A00;
    public FbUserSession A01;
    public C26999CnB A02;
    public SharedAlbumsViewState A03;
    public MigColorScheme A04;

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        Collection collection;
        C24750yX.A0G(c479229a, 0);
        List listA00 = AbstractC210049yz.A00(AbstractC480329m.A00(c479229a), this.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29473DtC.A00);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22449Alp(13, c2jgA00, this));
        SharedAlbumsViewState sharedAlbumsViewState = this.A03;
        Integer num = sharedAlbumsViewState != null ? sharedAlbumsViewState.A00 : null;
        Integer num2 = C0RG.A00;
        boolean zA1W = C18O.A1W(num, num2);
        if (sharedAlbumsViewState != null) {
            Collection collection2 = sharedAlbumsViewState.A01;
            collection = collection2;
            if (collection2 == null) {
                collection = C17700kr.A00;
            }
        }
        C29Y c29y = C29X.A02;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(9.0d);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, 0, jDoubleToRawLongBits);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num3, 0.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61672qw.A00(c29xA002, num4, 1.0f, 1), num2, C22540AnK.A01(this, 23));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132018005);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(17.0d);
        long jA0D = AbstractC165627oS.A0D();
        MigColorScheme migColorScheme = this.A04;
        int iB7S = migColorScheme.B7S();
        C29X c29xA003 = C61682qx.A00(C61672qw.A00(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num2, C28u.CENTER, 1), num3, 1.0f, 1), num4, 0.0f, 1), C0RG.A0H, 0, jDoubleToRawLongBits);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 1, jDoubleToRawLongBits2);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, false);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A01.A03 = AbstractC22358AkJ.A01(c2h4A0V, jA0D);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, false);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA003, c2imA0Y);
        C195529Jz c195529Jz = new C195529Jz();
        c195529Jz.A01 = listA00;
        c195529Jz.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c195529Jz);
        long jA06 = AbstractC165617oR.A06();
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA004 = C61682qx.A00(AbstractC22362AkN.A0Q(null, 14.0d, 0), C0RG.A0A, 0, jA06);
        Integer num5 = C0RG.A0D;
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61682qx.A00(c29xA004, num5, 0, jA05), num3, num4, 0.0f, 1);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132022421);
        long jA03 = AbstractC22363AkO.A03();
        MigColorScheme migColorScheme2 = this.A04;
        int iBCT = migColorScheme2.BCT();
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s63, strA082, 0, iBCT);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 1, jA03);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y2, jA04);
        AbstractC165637oT.A1G(c2imA0Y2, null, false);
        c2imA0Y2.A2T();
        c2imA0Y2.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA04);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y2);
        String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132018007);
        int iB7L = migColorScheme2.B7L();
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(null, num5, "new-album-button", 2), C22540AnK.A01(this, 22), 2);
        C2IM c2imA0Y3 = AbstractC165637oT.A0Y(c41681s63, strA083, 0, iB7L);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y3, 1, jA03);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y3, jA04);
        AbstractC165637oT.A1G(c2imA0Y3, null, false);
        c2imA0Y3.A2T();
        c2imA0Y3.A33(null);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y3, jA04);
        c2imA0Y3.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y3, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA0W, c2imA0Y3);
        c2h4A0V.A00(C2H5.A0b(c41681s62, c2h4A0V2, c29xA0Q));
        C22964Aub c22964Aub = new C22964Aub(2, this, zA1W);
        C29X c29xA005 = C61672qw.A00(null, num4, 1.0f, 1);
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        AnonymousClass655.A02(anonymousClass655A0Y, collection, E1O.A00, new E49(16, c2jgA00, function2A02, this, collection));
        if (zA1W) {
            AnonymousClass655.A00(new C24870Bml(), anonymousClass655A0Y, "album_list_tail", false);
        }
        return AbstractC165607oQ.A0Y(new C120995n2(c4fk, null, null, c22964Aub, null, c29xA005, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V, c29xA0Y);
    }
}
