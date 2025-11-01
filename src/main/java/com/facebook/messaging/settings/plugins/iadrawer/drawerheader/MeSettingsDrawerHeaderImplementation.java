package com.facebook.messaging.settings.plugins.iadrawer.drawerheader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC165617oR;
import p000X.AbstractC18130li;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22998Av9;
import p000X.AbstractC22999AvA;
import p000X.AbstractC49292Ff;
import p000X.AbstractC49542Gf;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTP;
import p000X.C124255t9;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22540AnK;
import p000X.C22598AoH;
import p000X.C22995Av6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C31951Xi;
import p000X.C34831en;
import p000X.C36571hz;
import p000X.C42271tO;
import p000X.C4C0;
import p000X.C4FL;
import p000X.C4GU;
import p000X.C51332Ox;
import p000X.EEG;
import p000X.EnumC34131dQ;
import p000X.EnumC46659MKl;
import p000X.EnumC51172Oe;
import p000X.EnumC53342Zk;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MeSettingsDrawerHeaderImplementation {
    public static final BTP A0E = new BTP(EnumC46659MKl.A01, EEG.A0M, "ia_drawer");
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C4FL A08;
    public C124255t9 A09;
    public C4GU A0A;
    public C22598AoH A0B;
    public Boolean A0C;
    public Runnable A0D;

    /* JADX WARN: Removed duplicated region for block: B:134:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22995Av6 A00(MeSettingsDrawerHeaderImplementation meSettingsDrawerHeaderImplementation) {
        String strA0t;
        boolean z;
        boolean z2;
        C51332Ox c51332OxA0D;
        int i;
        Object[] objArr;
        User userA0Y = C18P.A0Y();
        String str = null;
        if (userA0Y == null || (strA0t = AbstractC22353AkE.A0z(userA0Y)) == null || strA0t.length() == 0) {
            strA0t = C18N.A0t(meSettingsDrawerHeaderImplementation.A00, 2132021773);
        } else {
            str = strA0t;
        }
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
        String string = C34831en.A00() ? meSettingsDrawerHeaderImplementation.A00.getString(2132029831) : null;
        String strA01 = meSettingsDrawerHeaderImplementation.A01(userA0Y);
        if (string == null) {
            string = strA01;
        } else if (!AbstractC18130li.A0Q(string) && strA01 != null && !AbstractC18130li.A0Q(strA01)) {
            string = AbstractC165617oR.A0s(meSettingsDrawerHeaderImplementation.A00, string, strA01, 2132029827);
        } else if (AbstractC18130li.A0Q(string)) {
        }
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A02);
        Context context = meSettingsDrawerHeaderImplementation.A00;
        String strA012 = meSettingsDrawerHeaderImplementation.A01(userA0Y);
        int i2 = ((C4C0) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03)).A00.A00;
        C24750yX.A0G(context, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str != null) {
            z = AbstractC22353AkE.A1Z(str);
        }
        if (strA012 != null) {
            z2 = AbstractC22353AkE.A1Z(strA012);
        }
        if (z) {
            if (z2) {
                i = 2132033164;
                objArr = new Object[]{str, strA012};
            } else {
                i = 2132033163;
                objArr = new Object[]{str};
            }
            AbstractC49542Gf.A08(context.getString(i, objArr), sbA0k, false);
        }
        AbstractC49542Gf.A08(context.getString(2132033817), sbA0k, z);
        if (i2 > 0) {
            AbstractC49542Gf.A08(AbstractC22360AkL.A0r(context.getResources(), i2, R.plurals._name_removed__res_0x7f120109), sbA0k, true);
        }
        String strA03 = C24750yX.A03(sbA0k);
        FbUserSession fbUserSession = meSettingsDrawerHeaderImplementation.A01;
        C36571hz c36571hzA0W = AbstractC22356AkH.A0W(fbUserSession);
        UserKey userKey = null;
        if (userA0Y == null) {
            c51332OxA0D = userKey != null ? c36571hzA0W.A0D() : c36571hzA0W.A0L(userKey, EnumC51172Oe.A0T);
        } else {
            PicSquare picSquareA04 = userA0Y.A04();
            if (picSquareA04 != null) {
                c51332OxA0D = c36571hzA0W.A0N(picSquareA04, EnumC51172Oe.A0T);
            } else {
                userKey = userA0Y.A0n;
                if (userKey != null) {
                }
            }
        }
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
        C42271tO c42271tO = C34831en.A00() ? C42271tO.A02 : ((C4C0) C273418w.A0D(meSettingsDrawerHeaderImplementation.A03)).A00;
        C24750yX.A0F(c42271tO);
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
        EnumC53342Zk enumC53342Zk = (C18N.A1X(AbstractC93734aB.A0o(meSettingsDrawerHeaderImplementation.A01, 0), 72342814226130092L) && ((C31951Xi) C273418w.A0D(meSettingsDrawerHeaderImplementation.A06)).A07()) ? EnumC53342Zk.A03 : EnumC53342Zk.A0G;
        int iA04 = AbstractC165617oR.A0D(meSettingsDrawerHeaderImplementation.A04).A04(EnumC34131dQ.A1r);
        int iA042 = AbstractC165617oR.A0D(meSettingsDrawerHeaderImplementation.A04).A04(EnumC34131dQ.A6h);
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A05);
        C42271tO c42271tO2 = C34831en.A00() ? C42271tO.A02 : new C42271tO(meSettingsDrawerHeaderImplementation.A09.A01("settings"), AbstractC165597oP.A00(69));
        C24750yX.A0F(c42271tO2);
        C273418w.A0G(meSettingsDrawerHeaderImplementation.A02);
        String strA0t2 = C18N.A0t(context, 2132025347);
        boolean zA1T = C18O.A1T(meSettingsDrawerHeaderImplementation.A09.A01("settings"));
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        AbstractC49542Gf.A08(strA0t2, sbA0k2, false);
        if (zA1T) {
            AbstractC49542Gf.A08(context.getResources().getString(2132032920), sbA0k2, true);
        }
        String strA032 = C24750yX.A03(sbA0k2);
        AbstractC165617oR.A19(meSettingsDrawerHeaderImplementation.A05, fbUserSession, 0);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72342814226130092L);
        C22540AnK c22540AnKA01 = C22540AnK.A01(meSettingsDrawerHeaderImplementation, 19);
        C22540AnK c22540AnKA012 = C22540AnK.A01(meSettingsDrawerHeaderImplementation, 20);
        AbstractC165617oR.A1U(c51332OxA0D, 3, c42271tO2);
        C22995Av6 c22995Av6 = new C22995Av6();
        c22995Av6.A09 = strA0t;
        c22995Av6.A08 = string;
        c22995Av6.A05 = c51332OxA0D;
        c22995Av6.A03 = c42271tO;
        c22995Av6.A01 = iA04;
        c22995Av6.A00 = iA042;
        c22995Av6.A0B = c22540AnKA01;
        c22995Av6.A02 = c42271tO2;
        c22995Av6.A07 = strA032;
        c22995Av6.A0A = c22540AnKA012;
        c22995Av6.A06 = strA03;
        c22995Av6.A04 = enumC53342Zk;
        c22995Av6.A0C = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22995Av6;
    }

    private final String A01(User user) {
        String str;
        byte directionality;
        String strA00 = null;
        if (user != null && (str = user.A1S) != null && !AbstractC18130li.A0Q(str) && AbstractC22998Av9.A01()) {
            strA00 = AbstractC22999AvA.A00(str);
            if (AbstractC49292Ff.A00(this.A00) && (strA00 == null || strA00.length() == 0 || ((directionality = Character.getDirectionality(strA00.codePointAt(0))) != 1 && directionality != 2))) {
                return AbstractC10760Rg.A0N(strA00, '\u200f');
            }
        }
        return strA00;
    }
}
