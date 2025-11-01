package p000X;

import android.content.Context;
import java.util.Comparator;

/* renamed from: X.8Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174808Dy extends P38 implements InterfaceC56131RwW {
    public C21123A9f A00;
    public final InterfaceC22331Ajs A01;
    public volatile C53937QjI A02;
    public volatile InterfaceC56149Rwo A03;

    public C174808Dy(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A01 = (InterfaceC22331Ajs) ((P38) this).A00.AfK(InterfaceC22331Ajs.A00);
    }

    public static C53937QjI A00(Context context, InterfaceC56158Rwx interfaceC56158Rwx, InterfaceC22331Ajs interfaceC22331Ajs, String str) {
        String strA00;
        C8E3 c8e3;
        boolean z;
        C174818Dz c174818Dz = new C174818Dz(interfaceC56158Rwx);
        Comparator comparator = C8E0.A02;
        C24750yX.A0G(context, 0);
        if (AbstractC12100Xa.A15(AbstractC16250gj.A1E("com.instagram.android", "com.instagram.android.debug"), context.getPackageName())) {
            c8e3 = new C8E3();
            if (interfaceC22331Ajs instanceof C8CZ) {
                AbstractC93764aE.A0i();
            }
        } else {
            switch (str.hashCode()) {
                case -2109762974:
                    strA00 = "ar_ads_camera";
                    break;
                case -1872202802:
                    strA00 = "messenger_camera_composer";
                    break;
                case -1860080918:
                    strA00 = AbstractC36434HSp.A00(48);
                    break;
                case -1344425781:
                    strA00 = "inspiration_camera_shortcut";
                    break;
                case -1180487979:
                    strA00 = "inspiration_composer";
                    break;
                case -875891333:
                    strA00 = "inspiration_other";
                    break;
                case -873570300:
                    strA00 = "inspiration_reels";
                    break;
                case -725934347:
                    strA00 = "inspiration_composer_comment";
                    break;
                case -656087042:
                    strA00 = "inspiration_stories";
                    break;
                case 3628448:
                    if (!str.equals("vros")) {
                        return null;
                    }
                    c8e3 = new C8E3();
                    z = true;
                    return new C53937QjI(context, c174818Dz, interfaceC56158Rwx, interfaceC22331Ajs, c8e3, z);
                case 165128166:
                    strA00 = "messenger_camera_chathead";
                    break;
                case 267394712:
                    strA00 = "messenger_camera_inbox";
                    break;
                case 287240773:
                    strA00 = "msqrd_player_app";
                    break;
                case 628042777:
                    strA00 = "messenger_kids";
                    break;
                case 2017524177:
                    strA00 = "messenger_camera";
                    break;
                default:
                    return null;
            }
            if (!str.equals(strA00)) {
                return null;
            }
            c8e3 = new C8E3();
        }
        z = false;
        return new C53937QjI(context, c174818Dz, interfaceC56158Rwx, interfaceC22331Ajs, c8e3, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0009 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(String str) {
        String strA00;
        switch (str.hashCode()) {
            case -2109762974:
                strA00 = "ar_ads_camera";
                break;
            case -1872202802:
                strA00 = "messenger_camera_composer";
                break;
            case -1860080918:
                strA00 = AbstractC36434HSp.A00(48);
                break;
            case -1344425781:
                strA00 = "inspiration_camera_shortcut";
                break;
            case -1180487979:
                strA00 = "inspiration_composer";
                break;
            case -875891333:
                strA00 = "inspiration_other";
                break;
            case -873570300:
                strA00 = "inspiration_reels";
                break;
            case -817936692:
                strA00 = "instagram_reels";
                break;
            case -725934347:
                strA00 = "inspiration_composer_comment";
                break;
            case -656087042:
                strA00 = "inspiration_stories";
                break;
            case 17032470:
                strA00 = "instagram_direct";
                break;
            case 165128166:
                strA00 = "messenger_camera_chathead";
                break;
            case 267394712:
                strA00 = "messenger_camera_inbox";
                break;
            case 1268202694:
                strA00 = "instagram_stories";
                break;
            case 2017524177:
                strA00 = "messenger_camera";
                break;
            default:
                return false;
        }
        if (str.equals(strA00)) {
            return true;
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A06() {
        A0B();
    }

    @Override // p000X.AbstractC54466R6z
    public void A07() {
        A09();
    }

    @Override // p000X.AbstractC54466R6z
    public void A09() {
        C53937QjI c53937QjI = this.A02;
        if (c53937QjI != null) {
            c53937QjI.A05();
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0A() {
        C53937QjI c53937QjI = this.A02;
        if (c53937QjI != null) {
            c53937QjI.A05();
            c53937QjI.A0G.A05.A01("d");
            c53937QjI.A09.post(new RLZ(c53937QjI));
        }
        this.A03 = null;
        this.A02 = null;
    }

    @Override // p000X.AbstractC54466R6z
    public void A0B() {
        C21123A9f c21123A9f = this.A00;
        if (c21123A9f != null) {
            c21123A9f.A00 = 0L;
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        Q6E q6e = InterfaceC56158Rwx.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        InterfaceC56158Rwx interfaceC56158Rwx = (InterfaceC56158Rwx) interfaceC56103Rvt.AfK(q6e);
        String str = (String) A0E(QWL.A02);
        this.A03 = (InterfaceC56149Rwo) A0D(InterfaceC56149Rwo.A01);
        interfaceC56103Rvt.Afr(QDK.A01);
        this.A02 = A00(interfaceC56103Rvt.getContext(), interfaceC56158Rwx, this.A01, str);
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return InterfaceC56131RwW.A00;
    }
}
