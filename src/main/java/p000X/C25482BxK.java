package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerImpressionEvent;
import com.google.common.collect.RegularImmutableMap;
import java.util.BitSet;
import java.util.EnumMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25482BxK extends AbstractC63432tz {
    public static final CallerContext A0I = CallerContext.A0B("StickerComponent");

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Fragment A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC25882CIc A07;
    public C89744Gn A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C146426sY A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Sticker A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22548AnS A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public COR A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC163967lM A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CKJ A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function2 A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    public C25482BxK() {
        super("StickerComponent");
        this.A01 = C01882._name_removed__res_0x7f190079;
        this.A02 = 2132344837;
    }

    public static BZS A05(C41681s6 c41681s6) {
        C25482BxK c25482BxK = new C25482BxK();
        BZS bzs = new BZS(c25482BxK, c41681s6, 0, 0);
        bzs.A03 = new String[]{"fbUserSession", "index", "sticker"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzs.A02 = bitSetA1D;
        bzs.A01 = c25482BxK;
        bzs.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzs;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f0  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        switch (c89744Gn.A01) {
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C25482BxK c25482BxK = (C25482BxK) c4aq;
                C25541ByH c25541ByH = (C25541ByH) AbstractC165617oR.A0K(c41681s6);
                Sticker sticker = c25482BxK.A0A;
                Function2 function2 = c25482BxK.A0F;
                COR cor = c25482BxK.A0C;
                C34631eO c34631eO = c25541ByH.A00;
                AbstractC22361AkM.A0y(1, sticker, cor, c34631eO);
                if (!c34631eO.A00()) {
                    if (function2 == null) {
                        C1GB c1gb = c41681s6.A02;
                        if (c1gb != null && (c89744Gn4 = ((C25482BxK) c1gb).A08) != null) {
                            StickerClickEvent stickerClickEvent = new StickerClickEvent();
                            stickerClickEvent.A00 = sticker;
                            stickerClickEvent.A01 = cor;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C170877yM.A00(c89744Gn4, stickerClickEvent);
                            break;
                        }
                    } else {
                        function2.invoke(sticker, cor);
                        break;
                    }
                }
                break;
            case -1336101728:
                z = false;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -129045829:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                C25482BxK c25482BxK2 = (C25482BxK) c4aq2;
                Sticker sticker2 = c25482BxK2.A0A;
                int i = c25482BxK2.A00;
                COR cor2 = c25482BxK2.A0C;
                C24750yX.A0I(c41681s62, sticker2);
                C24750yX.A0G(cor2, 3);
                C1GB c1gb2 = c41681s62.A02;
                if (c1gb2 != null && (c89744Gn3 = ((C25482BxK) c1gb2).A08) != null) {
                    StickerImpressionEvent stickerImpressionEvent = new StickerImpressionEvent();
                    stickerImpressionEvent.A01 = sticker2;
                    stickerImpressionEvent.A00 = i;
                    stickerImpressionEvent.A02 = cor2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C170877yM.A00(c89744Gn3, stickerImpressionEvent);
                    break;
                }
                break;
            case 71235917:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                C25482BxK c25482BxK3 = (C25482BxK) c4aq3;
                C25541ByH c25541ByH2 = (C25541ByH) AbstractC165617oR.A0K(c41681s63);
                Sticker sticker3 = c25482BxK3.A0A;
                Fragment fragment = c25482BxK3.A05;
                View view = c25482BxK3.A04;
                InterfaceC22548AnS interfaceC22548AnS = c25482BxK3.A0B;
                CKJ ckj = c25482BxK3.A0E;
                C146426sY c146426sY = c25482BxK3.A09;
                EnumC25882CIc enumC25882CIc = c25482BxK3.A07;
                COR cor3 = c25482BxK3.A0C;
                C34631eO c34631eO2 = c25541ByH2.A00;
                C18O.A1Q(sticker3, 1, cor3);
                C24750yX.A0G(c34631eO2, 10);
                if (c146426sY != null && ckj != null && view != null && interfaceC22548AnS != null) {
                    EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
                    enumMap.put((EnumMap) EnumC146436sZ.A0A, (EnumC146436sZ) new C28469DbK(c34631eO2, enumC25882CIc, c41681s63, cor3));
                    Context contextA00 = C41681s6.A00(c41681s63);
                    c146426sY.A03(contextA00, view, fragment, null, sticker3, interfaceC22548AnS, ckj, enumMap, C29596DvD.A00);
                    c146426sY.A02(contextA00, view, fragment, null, sticker3, interfaceC22548AnS, ckj);
                    C1GB c1gb3 = c41681s63.A02;
                    if (c1gb3 != null && (c89744Gn2 = ((C25482BxK) c1gb3).A08) != null) {
                        C170877yM.A00(c89744Gn2, AbstractC26589CgE.A00(COQ.A0C, new DYb("sticker"), RegularImmutableMap.A03));
                    }
                    z = true;
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A06;
        Sticker sticker = this.A0A;
        Uri uri = this.A03;
        boolean z = this.A0G;
        CKJ ckj = this.A0E;
        InterfaceC163967lM interfaceC163967lM = this.A0D;
        int i = this.A02;
        int i2 = this.A01;
        AbstractC93764aE.A13(c41681s6, fbUserSession, sticker);
        if (interfaceC163967lM == null) {
            interfaceC163967lM = (InterfaceC163967lM) AbstractC22356AkH.A0m(c41681s6, 83284);
        }
        C64X c64xA00 = AbstractC26591CgG.A00(c41681s6);
        String str = sticker.A0E;
        return interfaceC163967lM.AKa(c64xA00, uri, A0I, c41681s6, c41681s6.A0B(C25482BxK.class, "StickerComponent"), c41681s6.A0E(C25482BxK.class, "StickerComponent", 71235917), c41681s6.A0E(C25482BxK.class, "StickerComponent", -1336101728), c41681s6.A0E(C25482BxK.class, "StickerComponent", -129045829), sticker, ckj, (str == null || str.length() == 0) ? c41681s6.A0P(2132023217) : AbstractC165617oR.A0u(c41681s6, str, 2132033522), i, i2, z);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25541ByH();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25541ByH) abstractC64162vT).A00 = new C34631eO(C18N.A0B(C1CO.A0B(this.A06, 2), 36603532362980237L));
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0F, this.A0B, this.A07, this.A06, this.A05, Integer.valueOf(this.A00), this.A03, Boolean.valueOf(this.A0G), this.A0A, Integer.valueOf(this.A01), this.A09, this.A0D, this.A0C, Integer.valueOf(this.A02), Boolean.valueOf(this.A0H), this.A0E, this.A04};
    }
}
