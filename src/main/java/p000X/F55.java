package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class F55 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public G03 A01;
    public GQV A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0034  */
    @Override // p000X.InterfaceC36357HPi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        EnumC1080255i enumC1080255i;
        String str;
        C35794H2k c35794H2k = (C35794H2k) C32393FEv.A00((C32393FEv) c34199GCc.A02, 20);
        String str2 = c35794H2k.type;
        C24750yX.A0G(str2, 0);
        if (str2.length() == 0) {
            throw AnonymousClass001.A0L("Type can't be null");
        }
        Locale locale = Locale.getDefault();
        C24750yX.A0C(locale);
        String strA1B = AbstractC93734aB.A1B(locale, str2);
        switch (strA1B.hashCode()) {
            case -2123860664:
                if (!strA1B.equals("forced_fetch_admined_pages")) {
                    enumC1080255i = EnumC1080255i.A0B;
                    break;
                } else {
                    enumC1080255i = EnumC1080255i.A04;
                    break;
                }
            case -1280264551:
                if (strA1B.equals("message_unsubscribe")) {
                    enumC1080255i = EnumC1080255i.A07;
                    break;
                }
                break;
            case -4976785:
                if (strA1B.equals("pages_extensions")) {
                    enumC1080255i = EnumC1080255i.A09;
                    break;
                }
                break;
            case 98120385:
                if (strA1B.equals("games")) {
                    enumC1080255i = EnumC1080255i.A05;
                    break;
                }
                break;
            case 660388626:
                if (strA1B.equals("message_subscribe")) {
                    enumC1080255i = EnumC1080255i.A06;
                    break;
                }
                break;
            case 1177897535:
                if (strA1B.equals(AbstractC50862Ofx.A00(82))) {
                    enumC1080255i = EnumC1080255i.A03;
                    break;
                }
                break;
            case 1987723516:
                if (strA1B.equals(AbstractC93724aA.A00(435))) {
                    enumC1080255i = EnumC1080255i.A0A;
                    break;
                }
                break;
            case 2058969292:
                if (strA1B.equals("messenger_kids_entry")) {
                    enumC1080255i = EnumC1080255i.A08;
                    break;
                }
                break;
        }
        C35827H3r c35827H3r = c35794H2k.threadKey;
        ThreadKey threadKeyA01 = c35827H3r != null ? this.A02.A01(c35827H3r) : null;
        Long l = c35794H2k.composerBadgeCount;
        Integer numA0r = l != null ? ECH.A0r(l) : null;
        Long l2 = c35794H2k.tabBadgeCount;
        Integer numA0r2 = l2 != null ? ECH.A0r(l2) : null;
        Boolean bool = c35794H2k.invalidate_cache;
        Boolean bool2 = c35794H2k.reset_all;
        G03 g03 = this.A01;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C1080155h c1080155h = (C1080155h) C1C7.A02(null, fbUserSession, 100859);
        boolean zA01 = true;
        if (C18O.A1Y(bool2, true)) {
            C28051Cd c28051Cd = C1080155h.A02;
            C273418w.A0B(c1080155h.A01).AFq(C273418w.A0B(c1080155h.A01).AvC(C1080155h.A00(c1080155h.A00, enumC1080255i, null)));
        } else {
            zA01 = false;
        }
        if (threadKeyA01 != null) {
            zA01 |= C1080155h.A01(c1080155h, enumC1080255i, threadKeyA01, numA0r);
        }
        if (c1080155h.A03(enumC1080255i, bool) | C1080155h.A01(c1080155h, enumC1080255i, null, numA0r2) | zA01) {
            int iOrdinal = enumC1080255i.ordinal();
            if (iOrdinal != 0) {
                str = iOrdinal == 2 ? "com.facebook.orca.ACTION_BADGING_DISCOVER_TAB_DATA_UPDATED" : "com.facebook.orca.ACTION_BADGING_GAME_HUB_DATA_UPDATED";
            }
            g03.A00.Cur(AnonymousClass001.A08(str));
        }
        if (EnumC1080255i.A04 == enumC1080255i) {
            g03.A00.Cur(AnonymousClass001.A08("com.facebook.orca.ACTION_ADMINED_PAGES_INVALIDATE"));
        }
    }
}
