package com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BRZ;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0GK;
import p000X.C186448q1;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C2C2;
import p000X.C4GJ;
import p000X.C5Y9;
import p000X.C5qI;
import p000X.EGD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.L7B;

/* loaded from: classes4.dex */
public final class ReplyReminderJewelContentResolver {
    public final Context A00;
    public final C4GJ A01;
    public final C5Y9 A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public ReplyReminderJewelContentResolver(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        C4GJ c4gj = (C4GJ) C1C7.A02(null, fbUserSession, 16585);
        this.A01 = c4gj;
        this.A02 = new C5Y9(c4gj);
        L7B l7b = C5Y9.A00;
        String str = (String) l7b.A00(1);
        C24750yX.A0C(str);
        this.A04 = str;
        String str2 = (String) l7b.A00(2);
        C24750yX.A0C(str2);
        this.A06 = str2;
        String str3 = (String) l7b.A00(6);
        C24750yX.A0C(str3);
        this.A07 = str3;
        String str4 = (String) l7b.A00(3);
        C24750yX.A0C(str4);
        this.A03 = str4;
        String str5 = (String) l7b.A00(5);
        C24750yX.A0C(str5);
        this.A05 = str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(List list, InterfaceC09350Kg interfaceC09350Kg) throws JSONException {
        C186448q1 c186448q1;
        ReplyReminderJewelContentResolver replyReminderJewelContentResolver;
        if (C186448q1.A00(7, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 7);
            }
        }
        Object objA00 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            ArrayList<C5qI> arrayList = new ArrayList();
            for (Object obj : list) {
                if (C24750yX.areEqual(((C5qI) obj).A04, "msgr_e2ee_message_reminder")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (C5qI c5qI : arrayList) {
                String strA01 = c5qI.A01("sender_fbid");
                String strA012 = c5qI.A01("timestamp_in_ms");
                if (strA01 != null && strA012 != null) {
                    arrayList2.add(AbstractC93754aD.A0y(this.A06, strA012, C18N.A17(this.A04, strA01)));
                }
            }
            if (arrayList2.isEmpty()) {
                return C05A.A0E();
            }
            C5Y9 c5y9 = this.A02;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y9.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EGD(10, c5y9, mailboxFutureImplA04, arrayList2), false);
            c186448q1.A01 = this;
            c186448q1.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c186448q1);
            if (objA00 == c0ay) {
                return c0ay;
            }
            replyReminderJewelContentResolver = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            replyReminderJewelContentResolver = (ReplyReminderJewelContentResolver) c186448q1.A01;
            C0AX.A01(objA00);
        }
        C0GK c0gk = new C0GK();
        for (Map map : (List) objA00) {
            Object obj2 = map.get(replyReminderJewelContentResolver.A04);
            String string = obj2 != null ? obj2.toString() : null;
            Object obj3 = map.get(replyReminderJewelContentResolver.A07);
            String string2 = obj3 != null ? obj3.toString() : null;
            Object obj4 = map.get(replyReminderJewelContentResolver.A03);
            String string3 = obj4 != null ? obj4.toString() : null;
            Object obj5 = map.get(replyReminderJewelContentResolver.A05);
            String string4 = obj5 != null ? obj5.toString() : null;
            if (string != null && string.length() != 0 && string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0 && string4 != null && string4.length() != 0) {
                c0gk.put(string, new BRZ(string2, string3, string4, 2));
            }
        }
        return c0gk.A06();
    }
}
