package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.usernamesetting.plugins.mesetting.usernamesetting.UsernameSettingImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DRK implements UBW {

    /* renamed from: $t */
    public final int f1287$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public DRK(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1287$t = i;
        this.A04 = obj4;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A00 = obj5;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        if (this.f1287$t == 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addFlags(335544320);
            String str = C33651cP.A0l;
            C27646CzH c27646CzH = (C27646CzH) this.A02;
            String strA00 = c27646CzH.A00();
            String strA0x = AbstractC10760Rg.A0x(str, "&fbid=", strA00, "&referrer=android_messenger_me_tab");
            C24750yX.A0C(strA0x);
            MessengerKidsProfileSetting messengerKidsProfileSetting = (MessengerKidsProfileSetting) this.A04;
            C33806Fw2 c33806Fw2 = (C33806Fw2) C273418w.A0D(messengerKidsProfileSetting.A05);
            FbUserSession fbUserSession = messengerKidsProfileSetting.A01;
            int i = c27646CzH.A00;
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33806Fw2.A00), ECE.A00(179));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("action", "mk_kid_tapped");
                c62112rgA0A.A69("badge_count", Integer.valueOf(i));
                c62112rgA0A.A7f("kid_id", strA00);
                c62112rgA0A.Beo();
            }
            C27646CzH c27646CzH2 = new C27646CzH(c27646CzH.A01, c27646CzH.A02, c27646CzH.A03, new HashSet(c27646CzH.A04), 0);
            List list = (List) this.A01;
            int iIndexOf = list.indexOf(c27646CzH);
            list.remove(c27646CzH);
            list.add(iIndexOf, c27646CzH2);
            ((C32780Fbb) AbstractC29061Hl.A06(fbUserSession, 99063)).A04 = list;
            ((InterfaceC36308HNj) this.A03).DJE();
            Uri uriA0G = AbstractC93734aB.A0G(strA0x);
            C45611zV c45611zV = (C45611zV) C273418w.A0D(messengerKidsProfileSetting.A03);
            Integer num = C0RG.A07;
            Context context = (Context) this.A00;
            Intent data = intent.setData(uriA0G);
            C24750yX.A0C(data);
            C45611zV.A05(context, data, uriA0G, Uri.parse("https://m.facebook.com/neo/fallback"), fbUserSession, c45611zV, num, null);
            return;
        }
        UsernameSettingImplementation usernameSettingImplementation = (UsernameSettingImplementation) this.A04;
        Context context2 = (Context) this.A01;
        FbUserSession fbUserSession2 = (FbUserSession) this.A02;
        C0X0 c0x0 = (C0X0) this.A03;
        MigColorScheme migColorScheme = (MigColorScheme) this.A00;
        C26979Cmh c26979Cmh = (C26979Cmh) AbstractC29061Hl.A06(fbUserSession2, 82514);
        ((GC1) C273418w.A0D(usernameSettingImplementation.A01)).A00(fbUserSession2, "Username");
        String str2 = ((FbUserSessionImpl) fbUserSession2).A00;
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A0L;
        C2KO c2ko = C2KO.A0i;
        C2KS c2ks = C2KS.A06;
        Long lA0g = AbstractC18180ln.A0g(str2);
        EnumC81693qi enumC81693qi = EnumC81693qi.A1y;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26979Cmh.A00), C18M.A00(1749)), 119);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A08(c2kl, "event_type");
            C23316B1w c23316B1w = new C23316B1w();
            AbstractC76803hP.A0R(c2kn, c2ko, null, c23316B1w);
            c56332fO.A09(c23316B1w, "surface");
            C23318B1y c23318B1y = new C23318B1y();
            c23318B1y.A01(c2ks, "type");
            C18O.A10(new C23319B1z(), c23318B1y, lA0g);
            AbstractC22355AkG.A19(enumC81693qi, new C23317B1x(), c23318B1y);
            c56332fO.A09(c23318B1y, "target");
            c56332fO.Beo();
        }
        ((C26193CXv) C1C7.A02(null, fbUserSession2, 81972)).A01();
        CVU cvu = new CVU();
        cvu.A02 = fbUserSession2;
        cvu.A00 = context2;
        cvu.A01 = c0x0;
        cvu.A06 = migColorScheme;
        cvu.A04 = C273318u.A00(163910);
        cvu.A03 = C273318u.A00(163909);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        usernameSettingImplementation.A03 = cvu;
        C28210DQi c28210DQi = new C28210DQi(fbUserSession2, cvu, 1);
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
        MigColorScheme migColorScheme2 = cvu.A06;
        C24750yX.A0G(migColorScheme2, 0);
        c32799FcAA00.A04 = migColorScheme2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C273418w.A0G(cvu.A04);
        boolean z = !(C27825D8f.A00().length() == 0);
        C273418w.A0G(cvu.A04);
        arrayListA0t.add(new C28206DQe(null, cvu, z ? AbstractC10760Rg.A0Z("m.me/", C27825D8f.A00()) : "m.me/", 0));
        Context context3 = cvu.A00;
        arrayListA0t.add(new C28206DQe(EnumC34131dQ.A3h, cvu, AbstractC93744aC.A0k(context3.getResources(), 2132029702), 2132029702));
        arrayListA0t.add(new C28206DQe(EnumC34131dQ.A2H, cvu, AbstractC93744aC.A0k(context3.getResources(), 2132029694), 2132029694));
        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28210DQi, C18N.A0d(arrayListA0t));
        cvu.A05 = d5qA00;
        d5qA00.A03();
        c0x0.A0s();
        D5Q d5q = cvu.A05;
        if (d5q != null) {
            d5q.A02();
        }
    }
}
