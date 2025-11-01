package p000X;

import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;

/* renamed from: X.Cuc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27413Cuc {
    public final void A00(InterfaceC875145m interfaceC875145m, C4CP c4cp, String str) {
        C6HV c6hv;
        C24750yX.A0G(interfaceC875145m, 1);
        QrCodeFragment qrCodeFragment = new QrCodeFragment();
        qrCodeFragment.A04 = str;
        switch (str.hashCode()) {
            case -2006609155:
                if (str.equals("omnipicker_top")) {
                    c6hv = C6HV.A0a;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -1592068801:
                if (str.equals("direct_invite_sheet")) {
                    c6hv = C6HV.A09;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -1583681644:
                if (str.equals("channel_invite_link_sheet")) {
                    c6hv = C6HV.A06;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    c6hv = C6HV.A0k;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -887945998:
                if (str.equals("settings_2nd_section")) {
                    c6hv = C6HV.A0m;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -710148868:
                if (str.equals("search_bar")) {
                    c6hv = C6HV.A0l;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case -576155315:
                if (str.equals("settings_top_left")) {
                    c6hv = C6HV.A0p;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case 534700857:
                if (str.equals("settings_top")) {
                    c6hv = C6HV.A0o;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case 1075836154:
                if (str.equals("community_invite_link_sheet")) {
                    c6hv = C6HV.A07;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
            case 1692162257:
                if (str.equals(C18M.A00(110))) {
                    c6hv = C6HV.A0d;
                    qrCodeFragment.A02 = c6hv;
                    break;
                }
                break;
        }
        qrCodeFragment.A05 = false;
        if (c4cp != null) {
            qrCodeFragment.A03 = c4cp;
        }
        AbstractC22352AkD.A19(qrCodeFragment, interfaceC875145m, "QrCodeFragment");
    }
}
