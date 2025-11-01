package p000X;

import android.graphics.Color;
import android.os.BaseBundle;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KJc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42729KJc implements InterfaceC44368KvW {

    /* renamed from: $t */
    public final int f2449$t;
    public final Object A00;
    public final Object A01;

    public C42729KJc(Object obj, Object obj2, int i) {
        this.f2449$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x026f  */
    @Override // p000X.InterfaceC44368KvW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DL1(int i, Object obj) {
        BaseBundle baseBundle;
        boolean z;
        String str;
        BaseBundle baseBundle2;
        int color;
        String str2;
        List listEmptyList;
        AbstractC88894Cm abstractC88894Cm;
        AnonymousClass277 anonymousClass277;
        AbstractC88894Cm abstractC88894Cm2;
        AnonymousClass277 anonymousClass2772;
        AbstractC88894Cm abstractC88894Cm3;
        AnonymousClass277 anonymousClass2773;
        AbstractC88894Cm abstractC88894Cm4;
        AnonymousClass277 anonymousClass2774;
        AbstractC88894Cm abstractC88894Cm5;
        AnonymousClass277 anonymousClass2775;
        AbstractC88894Cm abstractC88894Cm6;
        AnonymousClass277 anonymousClass2776;
        AbstractC88894Cm abstractC88894Cm7;
        AnonymousClass277 anonymousClass2777;
        switch (this.f2449$t) {
            case 0:
                if (i == 35) {
                    baseBundle = (BaseBundle) this.A01;
                    z = AnonymousClass001.A01(obj) != 1;
                    str = "title_bar_is_present";
                } else {
                    if (i != 36) {
                        if (i != 38) {
                            if (i != 40) {
                                if (i == 44) {
                                    baseBundle = (BaseBundle) this.A01;
                                    z = AnonymousClass001.A01(obj) == 1;
                                    str = "fetch_content_screen";
                                } else if (i != 48) {
                                    if (i != 49 || !((C118825ig) this.A00).A05) {
                                        return false;
                                    }
                                } else if (!((C118825ig) this.A00).A05) {
                                    return false;
                                }
                            } else if (((C118825ig) this.A00).A05) {
                                return false;
                            }
                            baseBundle2 = (BaseBundle) this.A01;
                            color = Color.parseColor(AnonymousClass001.A0Z(obj, "#", AnonymousClass001.A0k()));
                            baseBundle2.putInt("title_bar_up_button_color_int", color);
                            baseBundle2.putInt("title_bar_title_text_color_int", color);
                            str2 = "title_bar_search_button_color_int";
                            baseBundle2.putInt(str2, color);
                            return false;
                        }
                        if (((C118825ig) this.A00).A05) {
                            return false;
                        }
                        baseBundle2 = (BaseBundle) this.A01;
                        color = Color.parseColor(AnonymousClass001.A0Z(obj, "#", AnonymousClass001.A0k()));
                        str2 = "title_bar_background_color_int";
                        baseBundle2.putInt(str2, color);
                        return false;
                    }
                    baseBundle = (BaseBundle) this.A01;
                    z = AnonymousClass001.A01(obj) != 1;
                    str = "title_bar_search_button_visible";
                }
                baseBundle.putBoolean(str, z);
                return false;
            case 1:
                if (obj instanceof List) {
                    listEmptyList = (List) obj;
                    if (listEmptyList.isEmpty() || !(C18N.A0p(listEmptyList) instanceof L02)) {
                        listEmptyList = Collections.emptyList();
                    }
                }
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    L02 l02A14 = AbstractC36435HSq.A14(it);
                    if (((C42731KJe) l02A14).A02 && AbstractC41936Js2.A03((InterfaceC44311KuW) this.A01, l02A14)) {
                        ((J2H) this.A00).A00 = true;
                        return true;
                    }
                }
                return false;
            case 2:
                switch (i) {
                    case 54:
                        ((AbstractC88894Cm) this.A00).A1o(AbstractC40448JEr.A00((String) obj));
                        return false;
                    case 55:
                        abstractC88894Cm2 = (AbstractC88894Cm) this.A00;
                        anonymousClass2772 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm2.A22(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                        return false;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        abstractC88894Cm = (AbstractC88894Cm) this.A00;
                        anonymousClass277 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm.A1w(anonymousClass277, C18N.A00(obj));
                        return false;
                    case 57:
                        ((AbstractC88894Cm) this.A00).A18(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 58:
                        ((AbstractC88894Cm) this.A00).A00.A0J().A05(C18N.A00(obj));
                        return false;
                    case 59:
                        ((AbstractC88894Cm) this.A00).A0Y(C18N.A00(obj));
                        return false;
                    case 60:
                    case 64:
                    case 92:
                    case 103:
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    default:
                        return false;
                    case 61:
                        ((AbstractC88894Cm) this.A00).A0Z(C18N.A00(obj));
                        return false;
                    case 62:
                        ((AbstractC88894Cm) this.A00).A19(AbstractC36438HSt.A0M(obj));
                        return false;
                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                        ((AbstractC88894Cm) this.A00).A0b(C18N.A00(obj));
                        return false;
                    case 65:
                        abstractC88894Cm2 = (AbstractC88894Cm) this.A00;
                        anonymousClass2772 = AnonymousClass277.START;
                        abstractC88894Cm2.A22(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 66:
                        abstractC88894Cm = (AbstractC88894Cm) this.A00;
                        anonymousClass277 = AnonymousClass277.START;
                        abstractC88894Cm.A1w(anonymousClass277, C18N.A00(obj));
                        return false;
                    case 67:
                        abstractC88894Cm7 = (AbstractC88894Cm) this.A00;
                        anonymousClass2777 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm7.A1y(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 68:
                        if (AnonymousClass001.A01(obj) != 1) {
                            return false;
                        }
                        abstractC88894Cm6 = (AbstractC88894Cm) this.A00;
                        anonymousClass2776 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm6.A1q(anonymousClass2776);
                        return false;
                    case 69:
                        abstractC88894Cm5 = (AbstractC88894Cm) this.A00;
                        anonymousClass2775 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm5.A00.A0J().A0Y(anonymousClass2775, C18N.A00(obj));
                        return false;
                    case 70:
                        abstractC88894Cm7 = (AbstractC88894Cm) this.A00;
                        anonymousClass2777 = AnonymousClass277.START;
                        abstractC88894Cm7.A1y(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 71:
                        if (AnonymousClass001.A01(obj) != 1) {
                            return false;
                        }
                        abstractC88894Cm6 = (AbstractC88894Cm) this.A00;
                        anonymousClass2776 = AnonymousClass277.START;
                        abstractC88894Cm6.A1q(anonymousClass2776);
                        return false;
                    case 72:
                        abstractC88894Cm5 = (AbstractC88894Cm) this.A00;
                        anonymousClass2775 = AnonymousClass277.START;
                        abstractC88894Cm5.A00.A0J().A0Y(anonymousClass2775, C18N.A00(obj));
                        return false;
                    case 73:
                        abstractC88894Cm7 = (AbstractC88894Cm) this.A00;
                        anonymousClass2777 = AnonymousClass277.END;
                        abstractC88894Cm7.A1y(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 74:
                        if (AnonymousClass001.A01(obj) != 1) {
                            return false;
                        }
                        abstractC88894Cm6 = (AbstractC88894Cm) this.A00;
                        anonymousClass2776 = AnonymousClass277.END;
                        abstractC88894Cm6.A1q(anonymousClass2776);
                        return false;
                    case 75:
                        abstractC88894Cm5 = (AbstractC88894Cm) this.A00;
                        anonymousClass2775 = AnonymousClass277.END;
                        abstractC88894Cm5.A00.A0J().A0Y(anonymousClass2775, C18N.A00(obj));
                        return false;
                    case 76:
                        abstractC88894Cm7 = (AbstractC88894Cm) this.A00;
                        anonymousClass2777 = AnonymousClass277.TOP;
                        abstractC88894Cm7.A1y(anonymousClass2777, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 77:
                        if (AnonymousClass001.A01(obj) != 1) {
                            return false;
                        }
                        abstractC88894Cm6 = (AbstractC88894Cm) this.A00;
                        anonymousClass2776 = AnonymousClass277.TOP;
                        abstractC88894Cm6.A1q(anonymousClass2776);
                        return false;
                    case 78:
                        abstractC88894Cm5 = (AbstractC88894Cm) this.A00;
                        anonymousClass2775 = AnonymousClass277.TOP;
                        abstractC88894Cm5.A00.A0J().A0Y(anonymousClass2775, C18N.A00(obj));
                        return false;
                    case 79:
                        ((AbstractC88894Cm) this.A00).A1C(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 80:
                        ((AbstractC88894Cm) this.A00).A0d(C18N.A00(obj));
                        return false;
                    case 81:
                        ((AbstractC88894Cm) this.A00).A1D(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 82:
                        ((AbstractC88894Cm) this.A00).A0f(C18N.A00(obj));
                        return false;
                    case 83:
                        ((AbstractC88894Cm) this.A00).A1F(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 84:
                        ((AbstractC88894Cm) this.A00).A00.A0J().A0B(C18N.A00(obj));
                        return false;
                    case 85:
                        ((AbstractC88894Cm) this.A00).A1H(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 86:
                        ((AbstractC88894Cm) this.A00).A0i(C18N.A00(obj));
                        return false;
                    case 87:
                        abstractC88894Cm4 = (AbstractC88894Cm) this.A00;
                        anonymousClass2774 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm4.A20(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 88:
                        abstractC88894Cm3 = (AbstractC88894Cm) this.A00;
                        anonymousClass2773 = AnonymousClass277.BOTTOM;
                        abstractC88894Cm3.A1u(anonymousClass2773, C18N.A00(obj));
                        return false;
                    case 89:
                        abstractC88894Cm4 = (AbstractC88894Cm) this.A00;
                        anonymousClass2774 = AnonymousClass277.START;
                        abstractC88894Cm4.A20(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                        return false;
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                        abstractC88894Cm3 = (AbstractC88894Cm) this.A00;
                        anonymousClass2773 = AnonymousClass277.START;
                        abstractC88894Cm3.A1u(anonymousClass2773, C18N.A00(obj));
                        return false;
                    case 91:
                        abstractC88894Cm4 = (AbstractC88894Cm) this.A00;
                        anonymousClass2774 = AnonymousClass277.END;
                        abstractC88894Cm4.A20(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 93:
                        abstractC88894Cm3 = (AbstractC88894Cm) this.A00;
                        anonymousClass2773 = AnonymousClass277.END;
                        abstractC88894Cm3.A1u(anonymousClass2773, C18N.A00(obj));
                        return false;
                    case 94:
                        abstractC88894Cm4 = (AbstractC88894Cm) this.A00;
                        anonymousClass2774 = AnonymousClass277.TOP;
                        abstractC88894Cm4.A20(anonymousClass2774, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 95:
                        abstractC88894Cm3 = (AbstractC88894Cm) this.A00;
                        anonymousClass2773 = AnonymousClass277.TOP;
                        abstractC88894Cm3.A1u(anonymousClass2773, C18N.A00(obj));
                        return false;
                    case 96:
                        AbstractC88894Cm abstractC88894Cm8 = (AbstractC88894Cm) this.A00;
                        C2GD c2gd = ((String) obj).charAt(0) == 'a' ? C2GD.ABSOLUTE : C2GD.RELATIVE;
                        abstractC88894Cm8.A25(c2gd);
                        return false;
                    case 97:
                        abstractC88894Cm2 = (AbstractC88894Cm) this.A00;
                        anonymousClass2772 = AnonymousClass277.END;
                        abstractC88894Cm2.A22(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 98:
                        abstractC88894Cm = (AbstractC88894Cm) this.A00;
                        anonymousClass277 = AnonymousClass277.END;
                        abstractC88894Cm.A1w(anonymousClass277, C18N.A00(obj));
                        return false;
                    case 99:
                        abstractC88894Cm2 = (AbstractC88894Cm) this.A00;
                        anonymousClass2772 = AnonymousClass277.TOP;
                        abstractC88894Cm2.A22(anonymousClass2772, AbstractC36438HSt.A0M(obj));
                        return false;
                    case 100:
                        abstractC88894Cm = (AbstractC88894Cm) this.A00;
                        anonymousClass277 = AnonymousClass277.TOP;
                        abstractC88894Cm.A1w(anonymousClass277, C18N.A00(obj));
                        return false;
                    case 101:
                        ((AbstractC88894Cm) this.A00).A1J(AbstractC36438HSt.A0M(obj));
                        return false;
                    case 102:
                        ((AbstractC88894Cm) this.A00).A0q(C18N.A00(obj));
                        return false;
                    case 105:
                        ((AbstractC88894Cm) this.A00).A0V(C18N.A00(obj));
                        return false;
                }
            default:
                return false;
        }
    }
}
