package com.facebook.messaging.inbox.jewel.plugins.mention.resultstransformer;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.LinkedHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonObject;
import p000X.AbstractC29061Hl;
import p000X.AbstractC51127Okb;
import p000X.AbstractC62092re;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C158057bA;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29007Dkx;
import p000X.C2C2;
import p000X.C5qI;
import p000X.C81123pj;
import p000X.EnumC122785qF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.S0Y;

/* loaded from: classes4.dex */
public final class MentionJewelResultsTransformer {
    public final C273418w A00;
    public final C81123pj A01;
    public final FbUserSession A02;

    public MentionJewelResultsTransformer(FbUserSession fbUserSession, C81123pj c81123pj) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c81123pj, 2);
        this.A02 = fbUserSession;
        this.A01 = c81123pj;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 82744);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C5qI c5qI, MentionJewelResultsTransformer mentionJewelResultsTransformer, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        String string;
        MentionJewelResultsTransformer mentionJewelResultsTransformer2 = mentionJewelResultsTransformer;
        C5qI c5qI2 = c5qI;
        if (C29007Dkx.A03(20, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(mentionJewelResultsTransformer2, interfaceC09350Kg, 20);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String strA02 = C158057bA.A00.A02(c5qI2, "offline_threading_id");
            if (strA02 != null) {
                MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(mentionJewelResultsTransformer2.A00);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0Y(mailboxFeature, mailboxFutureImplA04, strA02, 2), false);
                c29007Dkx.A01 = mentionJewelResultsTransformer2;
                c29007Dkx.A02 = c5qI2;
                c29007Dkx.A00 = 1;
                objA00 = C2C2.A00(mailboxFutureImplA04, c29007Dkx);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            mentionJewelResultsTransformer2.A01.A00(c5qI2);
            return null;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c5qI2 = (C5qI) c29007Dkx.A02;
        mentionJewelResultsTransformer2 = (MentionJewelResultsTransformer) c29007Dkx.A01;
        C0AX.A01(objA00);
        Object obj = ((MailboxNullable) objA00).value;
        if (obj != null && (string = obj.toString()) != null) {
            C24750yX.A0G(c5qI2, 0);
            JsonObject jsonObjectA01 = C158057bA.A01(c5qI2);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
            linkedHashMapA10.put("thread_pk", new JsonLiteral(string, true));
            String string2 = new JsonObject(C05A.A05(jsonObjectA01, new JsonObject(linkedHashMapA10))).toString();
            String str = c5qI2.A0A;
            String str2 = c5qI2.A0B;
            String str3 = c5qI2.A04;
            EnumC122785qF enumC122785qF = c5qI2.A07;
            String str4 = c5qI2.A05;
            String str5 = c5qI2.A03;
            String str6 = c5qI2.A0C;
            String str7 = c5qI2.A0D;
            Integer num = c5qI2.A08;
            long j = c5qI2.A06;
            long j2 = c5qI2.A01;
            long j3 = c5qI2.A00;
            String str8 = c5qI2.A0E;
            String str9 = c5qI2.A09;
            C24750yX.A0G(str, 0);
            C18Q.A0J(1, str2, str3, enumC122785qF, str4);
            AbstractC93754aD.A1M(str5, str6);
            C24750yX.A0G(num, 8);
            return new C5qI(enumC122785qF, num, str, str2, str3, str4, str5, str6, str7, str8, str9, string2, j, j2, j3);
        }
        mentionJewelResultsTransformer2.A01.A00(c5qI2);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C5qI c5qI, MentionJewelResultsTransformer mentionJewelResultsTransformer, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object obj;
        if (C29007Dkx.A03(21, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(mentionJewelResultsTransformer, interfaceC09350Kg, 21);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String strA02 = C158057bA.A00.A02(c5qI, "offline_threading_id");
            if (strA02 == null) {
                obj = null;
                if (!C18O.A1Y(obj, true)) {
                    return c5qI;
                }
                mentionJewelResultsTransformer.A01.A00(c5qI);
                return null;
            }
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(mentionJewelResultsTransformer.A00);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0Y(mailboxFeature, mailboxFutureImplA04, strA02, 1), false);
            c29007Dkx.A01 = mentionJewelResultsTransformer;
            c29007Dkx.A02 = c5qI;
            c29007Dkx.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29007Dkx);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c5qI = (C5qI) c29007Dkx.A02;
            mentionJewelResultsTransformer = (MentionJewelResultsTransformer) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        obj = ((MailboxNullable) objA00).value;
        if (!C18O.A1Y(obj, true)) {
        }
    }
}
