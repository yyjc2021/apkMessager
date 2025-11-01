package com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.data.fetch.MSGRJewelNotificationsGraphqlUtil;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import p000X.AbstractC065506r;
import p000X.AbstractC09700Me;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC23840wB;
import p000X.AbstractC51127Okb;
import p000X.AbstractC53813Qbn;
import p000X.AbstractC62092re;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C065606s;
import p000X.C066307b;
import p000X.C06q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DM;
import p000X.C22090sl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C29007Dkx;
import p000X.C2C2;
import p000X.C31001EfS;
import p000X.C31002EfT;
import p000X.C48c;
import p000X.C58472je;
import p000X.C59011Tgi;
import p000X.C5I4;
import p000X.C5I5;
import p000X.CCS;
import p000X.ECS;
import p000X.HIZ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class MentionJewelGenerator {
    public static final long A07 = C065606s.A04(AbstractC065506r.A02(C06q.A02, 1));
    public static final C28061Ce A08 = C1DM.A6u.A06("mention_jewel_last_checked_time_ms");
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C0K4 A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0152  */
    /* JADX WARN: Type inference failed for: r15v3, types: [X.ECS] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MentionJewelGenerator mentionJewelGenerator, CCS ccs, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        CCS ccs2;
        Object next;
        HT4 ht4A0J;
        if (C29007Dkx.A03(19, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(mentionJewelGenerator, interfaceC09350Kg, 19);
            }
        }
        Object objA01 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        String strA0t = null;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (ccs == null || C18N.A04(ccs) == 0) {
                return null;
            }
            int iA04 = C18N.A04(ccs);
            ArrayList arrayListA0u = AnonymousClass001.A0u(iA04);
            for (int i3 = 0; i3 < iA04; i3++) {
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(64);
                c58472jeA0H.A0A("notif_subtype", AbstractC76793hO.A00(79));
                c58472jeA0H.A0A("thread_id", AbstractC22356AkH.A0s(ccs.mResultSet, i3, 1));
                c58472jeA0H.A0A(AbstractC93724aA.A00(1649), AbstractC22356AkH.A0s(ccs.mResultSet, i3, 3));
                c58472jeA0H.A0A("actor_id", AbstractC22356AkH.A0s(ccs.mResultSet, i3, 2));
                String strA0W = AbstractC10760Rg.A0W("messenger_mention:", AbstractC22353AkE.A07(ccs, i3, 1));
                C24750yX.A0G(strA0W, 0);
                c58472jeA0H.A0A("hash_id", strA0W);
                C5I5 c5i5 = C5I4.A03;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                String strA16 = AbstractC93734aB.A16(ccs, i3, 0);
                SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
                linkedHashMapA10.put("offline_threading_id", strA16 == null ? JsonNull.A00 : new JsonLiteral(strA16, true));
                Boolean boolValueOf = Boolean.valueOf(ccs.mResultSet.getBoolean(i3, 4));
                linkedHashMapA10.put("is_e2ee", boolValueOf == null ? JsonNull.A00 : new JsonLiteral(boolValueOf, false));
                c58472jeA0H.A0A(AbstractC93724aA.A00(289), c5i5.A01(new JsonObject(linkedHashMapA10), AbstractC53813Qbn.A02(AbstractC23840wB.A00(JsonObject.class), c5i5.A02)));
                arrayListA0u.add(c58472jeA0H);
            }
            MSGRJewelNotificationsGraphqlUtil mSGRJewelNotificationsGraphqlUtil = (MSGRJewelNotificationsGraphqlUtil) mentionJewelGenerator.A06.getValue();
            FbUserSession fbUserSession = mentionJewelGenerator.A01;
            C29007Dkx.A00(mentionJewelGenerator, ccs, c29007Dkx, 1);
            objA01 = mSGRJewelNotificationsGraphqlUtil.A01(fbUserSession, arrayListA0u, c29007Dkx);
            ccs2 = ccs;
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            ?? r15 = (ECS) c29007Dkx.A02;
            C0AX.A01(objA01);
            ccs2 = r15;
        }
        HT4 ht4 = (HT4) objA01;
        ImmutableList immutableListA0x = (ht4 == null || (ht4A0J = C18N.A0J(ht4, C31002EfT.class, 262258008, 757957330)) == null) ? null : AbstractC165607oQ.A0x(ht4A0J, C31001EfS.class, 1097546742, 101985408);
        C066307b c066307bA14 = AbstractC22359AkK.A14(ccs2);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c066307bA14));
        Iterator it = c066307bA14.iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            linkedHashMap.put(AbstractC10760Rg.A0W("messenger_mention:", AbstractC22353AkE.A07(ccs2, iA00, 1)), new Long(ccs2.mResultSet.getLong(iA00, 3)));
        }
        if (immutableListA0x != null) {
            Iterator it2 = new C22090sl(immutableListA0x).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (C24750yX.areEqual(((HT4) next).A0t(-892481550), "success")) {
                    break;
                }
            }
            HT4 ht42 = (HT4) next;
            if (ht42 != null) {
                strA0t = ht42.A0t(697527788);
            }
        }
        return linkedHashMap.get(strA0t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ed, code lost:
    
        if (r5 == r7) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        HIZ hiz;
        long jA0B;
        MentionJewelGenerator mentionJewelGenerator;
        if (HIZ.A01(0, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            long jA00 = C273418w.A00(this.A02);
            long jAxM = C273418w.A0B(this.A03).AxM(AbstractC22356AkH.A0a(C28061Ce.A01, A08, this.A01), jA00 - A07);
            C273418w.A0G(this.A05);
            long jMax = Math.max(jAxM, jA00 - C065606s.A04(AbstractC065506r.A03(C06q.A02, C18N.A0B(AbstractC93734aB.A0o(this.A01, 0), 72623821051397613L))));
            C273418w.A0G(this.A05);
            jA0B = jA00 - C18N.A0B(AbstractC93734aB.A0o(this.A01, 0), 72623821051463150L);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A04);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59011Tgi(2, jA0B, jMax, mailboxFeatureA0Z, mailboxFutureImplA04), false);
            hiz.A02 = this;
            hiz.A01 = jA0B;
            hiz.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, hiz);
            if (objA00 != c0ay) {
                mentionJewelGenerator = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            jA0B = hiz.A01;
            mentionJewelGenerator = (MentionJewelGenerator) hiz.A02;
            C0AX.A01(objA00);
            Number number = (Number) objA00;
            if (number != null) {
                jA0B = number.longValue();
            }
            C48c c48cA0A = C273418w.A0A(mentionJewelGenerator.A03);
            c48cA0A.CkB(AbstractC22356AkH.A0a(C28061Ce.A01, A08, mentionJewelGenerator.A01), jA0B);
            c48cA0A.commit();
            return C0Es.A00;
        }
        jA0B = hiz.A01;
        mentionJewelGenerator = (MentionJewelGenerator) hiz.A02;
        C0AX.A01(objA00);
        CCS ccs = (CCS) ((MailboxNullable) objA00).value;
        hiz.A02 = mentionJewelGenerator;
        hiz.A01 = jA0B;
        hiz.A00 = 2;
        objA00 = A00(mentionJewelGenerator, ccs, hiz);
    }
}
