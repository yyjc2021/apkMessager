package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes6.dex */
public abstract class CZT {
    public void A03(FbUserSession fbUserSession) {
        if (this instanceof C7A) {
            return;
        }
        if (this instanceof C79) {
            C24750yX.A0G(fbUserSession, 0);
            new C22371AkX(4, fbUserSession, this).invoke();
        } else {
            C24750yX.A0G(fbUserSession, 0);
            C7B.A02((C7B) this, "open_content_panel", null);
        }
    }

    public void A04(FbUserSession fbUserSession) {
        int i;
        if (this instanceof C7A) {
            C24750yX.A0G(fbUserSession, 0);
            i = 3;
        } else {
            if (this instanceof C7B) {
                C7B c7b = (C7B) this;
                C24750yX.A0G(fbUserSession, 0);
                if (c7b.A05 || !C18N.A1X(C1CO.A03(), 72340744051889989L)) {
                    return;
                }
                c7b.A05 = true;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_thread_gallery_impression");
                if (c62112rgA0A.isSampled()) {
                    AbstractC165637oT.A19(c62112rgA0A, c7b.A03);
                    c62112rgA0A.A0E("is_e2ee");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            C24750yX.A0G(fbUserSession, 0);
            i = 6;
        }
        new C22371AkX(i, fbUserSession, this).invoke();
    }

    public void A05(FbUserSession fbUserSession, EnumC25958CLe enumC25958CLe) {
        if (this instanceof C79) {
            return;
        }
        if (!(this instanceof C7B)) {
            C24750yX.A0G(fbUserSession, 0);
            new C22371AkX(2, fbUserSession, this).invoke();
            return;
        }
        C7B c7b = (C7B) this;
        C24750yX.A0I(fbUserSession, enumC25958CLe);
        int iOrdinal = enumC25958CLe.ordinal();
        String str = "click_shared_link";
        switch (iOrdinal) {
            case 0:
            case 3:
                str = "click_shared_media";
                break;
            case 2:
            case 4:
                str = "click_shared_file";
                break;
        }
        String str2 = "links_tab";
        switch (iOrdinal) {
            case 0:
            case 3:
                str2 = "media_tab";
                break;
            case 2:
            case 4:
                str2 = "files_tab";
                break;
        }
        C7B.A02(c7b, str, str2);
    }

    public void A06(FbUserSession fbUserSession, EnumC25958CLe enumC25958CLe) {
        if (this instanceof C7A) {
            C24750yX.A0I(fbUserSession, enumC25958CLe);
            C7A.A01((C7A) this, enumC25958CLe, 707723266);
        } else {
            if (this instanceof C79) {
                return;
            }
            C7B.A01((C7B) this, enumC25958CLe, 707723266);
        }
    }

    public void A07(FbUserSession fbUserSession, EnumC25958CLe enumC25958CLe) {
        if (this instanceof C7A) {
            C24750yX.A0I(fbUserSession, enumC25958CLe);
            C7A.A01((C7A) this, enumC25958CLe, 707723265);
        } else if (this instanceof C7B) {
            C24750yX.A0G(enumC25958CLe, 1);
            C7B.A01((C7B) this, enumC25958CLe, 707723265);
        }
    }

    public void A08(EnumC25958CLe enumC25958CLe) {
        if (!(this instanceof C7A)) {
            if (this instanceof C79) {
                return;
            }
            C7B c7b = (C7B) this;
            C24750yX.A0G(enumC25958CLe, 1);
            C273418w.A0C(c7b.A01).markerEnd(707723266, C7B.A00(c7b, enumC25958CLe), (short) 2);
            C273418w.A0C(c7b.A01).markerEnd(707723265, C7B.A00(c7b, enumC25958CLe), (short) 2);
            return;
        }
        C7A c7a = (C7A) this;
        C24750yX.A0G(enumC25958CLe, 1);
        if (C273418w.A0C(c7a.A01).isMarkerOn(707723266, C7A.A00(c7a, enumC25958CLe))) {
            C273418w.A0C(c7a.A01).markerEnd(707723266, C7A.A00(c7a, enumC25958CLe), (short) 2);
        }
        if (C273418w.A0C(c7a.A01).isMarkerOn(707723265, C7A.A00(c7a, enumC25958CLe))) {
            C273418w.A0C(c7a.A01).markerEnd(707723265, C7A.A00(c7a, enumC25958CLe), (short) 2);
        }
    }

    public void A09(EnumC25958CLe enumC25958CLe) {
        if (this instanceof C7B) {
            C7B c7b = (C7B) this;
            C24750yX.A0G(enumC25958CLe, 1);
            String str = "open_links_tab";
            switch (enumC25958CLe.ordinal()) {
                case 0:
                case 3:
                    str = "open_media_tab";
                    break;
                case 1:
                case 5:
                    break;
                case 2:
                case 4:
                    str = "open_files_tab";
                    break;
                default:
                    throw C18N.A16();
            }
            C7B.A02(c7b, str, null);
        }
    }

    public void A0A(EnumC25958CLe enumC25958CLe, Integer num) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int iA00;
        String str;
        if (this instanceof C7A) {
            C7A c7a = (C7A) this;
            C18P.A1I(num, enumC25958CLe);
            quickPerformanceLoggerA0C = C273418w.A0C(c7a.A01);
            iA00 = C7A.A00(c7a, enumC25958CLe);
        } else {
            if (this instanceof C79) {
                return;
            }
            C7B c7b = (C7B) this;
            C18P.A1I(num, enumC25958CLe);
            quickPerformanceLoggerA0C = C273418w.A0C(c7b.A01);
            iA00 = C7B.A00(c7b, enumC25958CLe);
        }
        switch (num.intValue()) {
            case 0:
                str = "START_OPEN";
                break;
            case 1:
                str = "END_OPEN";
                break;
            case 2:
                str = "START_EB";
                break;
            case 3:
                str = "END_EB";
                break;
            case 4:
                str = "START_ECHO";
                break;
            default:
                str = "END_ECHO";
                break;
        }
        quickPerformanceLoggerA0C.markerPoint(707723266, iA00, str);
    }
}
