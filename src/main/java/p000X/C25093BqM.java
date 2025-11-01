package p000X;

import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqM */
/* loaded from: classes6.dex */
public final class C25093BqM extends C1H4 {
    public static final CallerContext A09 = CallerContext.A0C("M4SharedContentItemSpec", "M4SharedContentItem");
    public static final CallerContext A0A = CallerContext.A0E("M4SharedContentItemSpecVideo", "M4SharedContentItem", EnumC36520HWx.VIDEO.toString());
    public FbUserSession A00;
    public C127185yz A01;
    public C29X A02;
    public SharedMedia A03;
    public InterfaceC36324HNz A04;
    public C1727985d A05;
    public AbstractC188088tg A06;
    public Boolean A07;
    public List A08;

    /* JADX WARN: Removed duplicated region for block: B:120:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0076  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        int i;
        Uri uri;
        C4BA c4baA0F;
        C1727985d c1727985d;
        C24750yX.A0G(c479229a, 0);
        SharedMedia sharedMedia = this.A03;
        C1282862g c1282862g = (C1282862g) C2J4.A00(c479229a, new C22371AkX(22, c479229a, this), new Object[]{sharedMedia, this.A06});
        C2A6 c2a6 = (C2A6) C272118f.A01(16758);
        MediaResource mediaResource = sharedMedia.A03;
        C5VO c5vo = mediaResource.A0R;
        boolean zA1W = C18O.A1W(c5vo, C5VO.A0I);
        int iOrdinal = c5vo.ordinal();
        CallerContext callerContextA00 = iOrdinal == 1 ? A0A : A09;
        String strA02 = mediaResource.A02();
        if (strA02 != null) {
            C24750yX.A0F(callerContextA00);
            callerContextA00 = AbstractC40434JEd.A00(callerContextA00, strA02);
        }
        AbstractC36457HTv abstractC36457HTv = null;
        if (sharedMedia.BDY() == null) {
            z = true;
        } else {
            UserKey userKeyBDY = sharedMedia.BDY();
            z = false;
            if (Objects.equal(userKeyBDY != null ? userKeyBDY.f3830id : null, AbstractC22355AkG.A0q(c479229a, 66270))) {
            }
        }
        Integer num = C0RG.A00;
        if (!z) {
            z2 = c2a6.A03(num);
        }
        FbUserSession fbUserSession = this.A00;
        C36485HVc c36485HVc = new C36485HVc(AbstractC480329m.A00(c479229a), C0RG.A01);
        if (iOrdinal != 1) {
            i = 2132017784;
            if (iOrdinal != 0) {
                i = 2132035555;
            }
        } else {
            i = 2132017804;
        }
        if (c1282862g != null && (c1727985d = this.A05) != null) {
            abstractC36457HTv = (AbstractC36457HTv) c1727985d.A00.getValue();
        }
        C53F c53f = C53F.A0P;
        C53G c53gA00 = C53T.A00(c53f);
        c53gA00.A0J = true;
        c53gA00.A01(InterfaceC84623wX.A0B);
        c53gA00.A03(251658240);
        C127185yz c127185yz = this.A01;
        ((HTF) c53gA00).A05 = AbstractC1282962h.A01(c127185yz, false);
        ((HTF) c53gA00).A04 = AbstractC1282962h.A00(c127185yz);
        ((HTF) c53gA00).A0A = abstractC36457HTv;
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C41681s6 c41681s6 = c479229a.A06;
        if (z2) {
            C23989BWo c23989BWoA05 = C25479BxH.A05(c41681s6);
            uri = mediaResource.A0F;
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
            C25479BxH c25479BxH = c23989BWoA05.A00;
            c25479BxH.A07 = interfaceC162197iLA01;
            c23989BWoA05.A02.set(0);
            c25479BxH.A02 = c36485HVc;
            c25479BxH.A01 = 1;
            c25479BxH.A09 = true;
            c25479BxH.A08 = callerContextA00;
            c25479BxH.A00 = 1.0f;
            c25479BxH.A06 = c53fA0G;
            c23989BWoA05.A17(i);
            AbstractC88894Cm.A05(c23989BWoA05.A02, c23989BWoA05.A03, 1);
            c23989BWoA05.A0D();
            c4baA0F = c23989BWoA05.A00;
            C24750yX.A0F(c4baA0F);
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            uri = mediaResource.A0F;
            c53eA06.A2S(C5LL.A01(uri, null));
            c53eA06.A2T(callerContextA00);
            c53eA06.A2O(1.0f);
            c53eA06.A2R(c53fA0G);
            c53eA06.A17(i);
            c4baA0F = AbstractC22352AkD.A0F(c53eA06);
            C24750yX.A0F(c4baA0F);
        }
        arrayListA0t.add(c4baA0F);
        if (zA1W) {
            C272118f.A01(83103);
            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342998910444958L)) {
                long j = mediaResource.A08;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165617oR.A08(c41681s6, 2132344911));
                C2GD c2gd = C2GD.ABSOLUTE;
                Integer num2 = C0RG.A0Y;
                C29X c29xA0V = AbstractC22362AkN.A0V(C61692qy.A01(c29xA00, num2, c2gd, 1), AbstractC165607oQ.A0s(num2, 1, AbstractC480029j.A00(new C479229a(c41681s6))), 1, AbstractC480029j.A00(new C479229a(c41681s6)));
                C24894Bn9 c24894Bn9 = new C24894Bn9();
                c24894Bn9.A00 = j;
                c24894Bn9.A01 = c29xA0V;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c24894Bn9);
            } else {
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A0R();
                c49312FhA05.A1v(AnonymousClass277.ALL, 0.0f);
                c49312FhA05.A2R(C01892.msgr_ic_play_overlay_36dp);
                c49312FhA05.A2T(ImageView.ScaleType.CENTER_INSIDE);
                arrayListA0t.add(c49312FhA05.A2N());
            }
        }
        Boolean bool = this.A07;
        if (bool != null && bool.booleanValue()) {
            AbstractC480329m.A00(c479229a);
            if (sharedMedia.A08) {
                C24750yX.A0F(callerContextA00);
                C85Z c85z = (C85Z) AbstractC272018e.A05(67609);
                C53G c53gA002 = C53T.A00(c53f);
                ((HTF) c53gA002).A0A = c85z.A00();
                AbstractC22352AkD.A1F(c53gA002);
                if (mediaResource.A03()) {
                    c53gA002.A06(AbstractC22352AkD.A06(AbstractC480329m.A00(c479229a).getColor(C01872._name_removed__res_0x7f180258)));
                }
                C53E c53eA062 = C53C.A06(c41681s6);
                c53eA062.A0R();
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                c53eA062.A1v(anonymousClass277, 0.0f);
                c53eA062.A0G();
                c53eA062.A2P(uri);
                AbstractC165617oR.A18(c53eA062, c53gA002);
                c53eA062.A2T(callerContextA00);
                arrayListA0t.add(AbstractC165617oR.A0E(c53eA062));
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C2GG c2ggA05 = C2GF.A05(c41681s6);
                c2ggA05.A0R();
                c2ggA05.A1v(anonymousClass277, 0.0f);
                c2ggA05.A2U(ImageView.ScaleType.CENTER_INSIDE);
                c2ggA05.A2S(c45761zkA0O.A02(EnumC34141dR.A1O));
                c2ggA05.A2R(C01872._name_removed__res_0x7f180003);
                arrayListA0t.add(AbstractC165617oR.A0C(c2ggA05));
            }
        } else if (c1282862g != null) {
            arrayListA0t.add(new C9O6(AbstractC93754aD.A0O(), c1282862g, false, false));
        }
        C29X c29x = this.A02;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A1G, new ED7(6, c479229a, this), 2);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0d);
    }
}
