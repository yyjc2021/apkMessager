package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes7.dex */
public final class GRh {
    public static final Set A03 = ECG.A18(new FOJ[]{FOJ.CREATE_COMMUNITY, FOJ.ACCOUNT_SWITCHER, FOJ.QR_CODE, FOJ.SETTINGS, FOJ.CREATE_AN_AI});
    public final AtomicReference A00 = new AtomicReference(null);
    public final C34831en A01 = (C34831en) C272118f.A01(68049);
    public final C124205t1 A02 = (C124205t1) C272118f.A01(99777);

    public static final void A00(FOU fou, CNR cnr, FOJ foj, FOJ foj2, FOC foc, FNY fny, Long l, Long l2, Long l3, String str, String str2) {
        C30582ETj c30582ETj;
        C24750yX.A0G(foj, 2);
        C30581ETi c30581ETi = new C30581ETi();
        ECF.A1M(foj, c30581ETi);
        if (foc != null) {
            c30581ETi.A01(foc, "minor_surface");
        }
        if (foj2 != null) {
            c30581ETi.A01(foj2, "entry_point");
        }
        C30584ETl c30584ETl = new C30584ETl();
        c30584ETl.A01(fny, "type");
        C30585ETm c30585ETm = null;
        AbstractC22355AkG.A19(fou, new C30583ETk(), c30584ETl);
        if (l == null || l.longValue() <= 0) {
            c30582ETj = null;
        } else {
            c30582ETj = new C30582ETj();
            c30582ETj.A06("count", l);
        }
        c30584ETl.A02(c30582ETj, C18M.A00(331));
        if (l2 != null || l3 != null) {
            c30585ETm = new C30585ETm();
            if (l2 != null) {
                c30585ETm.A06("absolute_position", AbstractC93744aC.A0Y(l2));
            }
            if (l3 != null) {
                c30585ETm.A06("relative_position", AbstractC93744aC.A0Y(l3));
            }
        }
        c30584ETl.A02(c30585ETm, "ranking");
        C30579ETg c30579ETg = new C30579ETg();
        C30580ETh c30580ETh = new C30580ETh();
        c30580ETh.A07("id", str);
        c30579ETg.A02(c30580ETh, "menu_session");
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1869));
        if (c62112rgA0A.isSampled() && C18N.A1X(C1CO.A03(), 72342814227178671L)) {
            c62112rgA0A.A5q(cnr, "event_type");
            C62112rg.A01(c30581ETi, c30584ETl, c62112rgA0A);
            c62112rgA0A.A7h(c30579ETg, "action_context");
            c62112rgA0A.A7f("ui_design", str2);
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(GRh gRh, Integer num, Integer num2, Integer num3) {
        FOU fou;
        C18P.A1I(num, num2);
        CNR cnr = CNR.SINGLE_CLICK;
        FOJ fojA00 = AbstractC33218Flu.A00(num);
        FNY fny = FNY.A01;
        switch (num2.intValue()) {
            case 14:
                fou = FOU.A02;
                break;
            case 15:
                fou = FOU.A05;
                break;
            case 16:
                fou = FOU.A09;
                break;
            case 17:
            default:
                fou = FOU.A0S;
                break;
            case 18:
                fou = FOU.A0F;
                break;
            case 19:
                fou = FOU.A0G;
                break;
            case 20:
                fou = FOU.A0K;
                break;
            case 21:
                fou = FOU.A0L;
                break;
            case 22:
                fou = FOU.A0M;
                break;
            case 23:
                fou = FOU.A0T;
                break;
            case 24:
                fou = FOU.A0Q;
                break;
        }
        A00(fou, cnr, fojA00, null, null, fny, num3 != null ? C18O.A0b(num3) : null, null, null, (String) gRh.A00.get(), ECI.A0w());
    }

    @NeverInline
    public final void A02(FbUserSession fbUserSession, DrawerFolderKey drawerFolderKey, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A05(fbUserSession, drawerFolderKey != null ? C34346GJd.A00.A00(drawerFolderKey) : C0RG.A03, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(FbUserSession fbUserSession, Integer num) {
        AtomicReference atomicReference;
        C24750yX.A0I(fbUserSession, num);
        CNR cnr = CNR.ONE_PX_IMPRESSION;
        FOJ foj = FOJ.MENU_MAIN_PAGE;
        FOJ fojA00 = AbstractC33218Flu.A00(num);
        String strA0w = ECI.A0w();
        if (AbstractC12100Xa.A15(A03, fojA00)) {
            atomicReference = this.A00;
            if (atomicReference.get() == null) {
                atomicReference = this.A00;
                atomicReference.set(C18O.A0e());
            }
        }
        C30588ETp c30588ETp = new C30588ETp();
        ECH.A1D(foj, fojA00, c30588ETp, "major_surface");
        C30586ETn c30586ETn = new C30586ETn();
        C30587ETo c30587ETo = new C30587ETo();
        c30587ETo.A07("id", (String) atomicReference.get());
        c30586ETn.A02(c30587ETo, "menu_session");
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msgr_menu_event_impression");
        if (c62112rgA0A.isSampled() && C18N.A1X(C1CO.A03(), 72342814227178671L)) {
            c62112rgA0A.A5q(cnr, "event_type");
            c62112rgA0A.A7h(c30588ETp, "surface");
            c62112rgA0A.A7h(c30586ETn, "action_context");
            c62112rgA0A.A7f("ui_design", strA0w);
            c62112rgA0A.Beo();
        }
    }

    public final void A04(FbUserSession fbUserSession, Integer num, Integer num2, boolean z) {
        FOU fou;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, num);
        CNR cnr = CNR.SINGLE_CLICK;
        FOJ foj = FOJ.MENU_MAIN_PAGE;
        FOC focA00 = z ? FOC.TOOL_BAR_BUTTONS : num2 != null ? AbstractC33214Flq.A00(num2) : FOC.OTHER;
        FNY fny = FNY.A01;
        int iIntValue = num.intValue();
        if (iIntValue == zA0Q) {
            fou = FOU.A0U;
        } else if (iIntValue == 0) {
            fou = FOU.A0V;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            fou = FOU.A0D;
        }
        Long lA0s = ECI.A0s();
        A00(fou, cnr, foj, null, focA00, fny, null, lA0s, lA0s, (String) this.A00.get(), ECI.A0w());
    }

    public final void A05(FbUserSession fbUserSession, Integer num, boolean z) {
        C24750yX.A0I(fbUserSession, num);
        A00((z || C34831en.A00()) ? FOU.A04 : FOU.A0Q, CNR.SINGLE_CLICK, AbstractC33218Flu.A00(num), null, null, FNY.A01, null, null, null, null, ECI.A0w());
    }
}
