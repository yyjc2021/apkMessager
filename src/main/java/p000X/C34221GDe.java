package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.GDe */
/* loaded from: classes7.dex */
public final class C34221GDe {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public ImmutableSet A03;
    public String A04;
    public String A05;
    public FOD A06;

    public static final void A00(FOD fod, C34221GDe c34221GDe, String str) {
        c34221GDe.A06 = fod;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "graph_contact_manager_contact_action");
        FOD fod2 = c34221GDe.A06;
        String str2 = c34221GDe.A05;
        if (str2 == null) {
            str2 = c34221GDe.A04;
        }
        if (!c62112rgA0A.isSampled() || str2 == null || fod2 == null) {
            return;
        }
        AbstractC93734aB.A1L(c62112rgA0A, str2);
        Long lA0g = AbstractC18180ln.A0g(str);
        if (lA0g != null) {
            c62112rgA0A.A6X("contact_id", lA0g);
            c62112rgA0A.A5q(fod2, "contact_action");
            c62112rgA0A.Beo();
        }
    }

    public final void A01() {
        if (this.A04 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "graph_contact_manager_session_end");
            String str = this.A04;
            if (c62112rgA0A.isSampled() && str != null) {
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
            ((C6Xc) C273418w.A0D(((C32661FUd) C273418w.A0D(this.A02)).A00)).A02();
            ((C8X8) C273418w.A0D(this.A01)).A00 = null;
            this.A04 = null;
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A05 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "graph_contact_manager_session_end");
            String str = this.A05;
            if (c62112rgA0A.isSampled() && str != null) {
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
            ((C6Xc) C273418w.A0D(((C32661FUd) C273418w.A0D(this.A02)).A01)).A02();
            C8X8 c8x8 = (C8X8) C273418w.A0D(this.A01);
            c8x8.A01 = "";
            c8x8.A03 = false;
            c8x8.A02 = null;
            this.A05 = null;
        }
    }

    public final void A03(String str, int i) {
        FOD fod;
        if (this.A05 == null && this.A04 == null) {
            return;
        }
        switch (i) {
            case 1:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_VIEW_PROFILE;
                break;
            case 2:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_MESSAGE;
                break;
            case 3:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_AUDIO_CALL;
                break;
            case 4:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_VIDEO_CALL;
                break;
            case 5:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_BLOCK;
                break;
            case 6:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_REPORT;
                break;
            case 7:
                fod = FOD.CONTACT_LONGPRESS_SELECTED_SHARE;
                break;
            default:
                return;
        }
        A00(fod, this, str);
    }
}
