package com.facebook.messaging.msys.thread.writewithai.controller.helper;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0PP;
import p000X.C166767qn;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22388Ako;
import p000X.C28982DkX;
import p000X.C29004Dku;
import p000X.C58472je;
import p000X.EnumC170477xf;
import p000X.GxC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class ThreadSentMessagesFetcherHelper {
    public static final ThreadSentMessagesFetcherHelper A00 = new ThreadSentMessagesFetcherHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011a  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(FbUserSession fbUserSession, ThreadSentMessagesFetcherHelper threadSentMessagesFetcherHelper, InterfaceC09350Kg interfaceC09350Kg, int i, long j, boolean z) throws Throwable {
        C29004Dku c29004DkuA00;
        Map map;
        String strA0c;
        Number numberA0m;
        if (C29004Dku.A02(24, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i2 = c29004DkuA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(threadSentMessagesFetcherHelper, interfaceC09350Kg, 24);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        Object objA0t = C0AY.A02;
        int i3 = c29004DkuA00.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            C166767qn c166767qn = (C166767qn) AbstractC29061Hl.A06(fbUserSession, 68006);
            EnumC170477xf enumC170477xf = EnumC170477xf.A0A;
            c29004DkuA00.A01 = threadSentMessagesFetcherHelper;
            c29004DkuA00.A00 = 1;
            if (c166767qn.A03(enumC170477xf)) {
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99768);
                C0PP c0ppA15 = AbstractC22357AkI.A15(c29004DkuA00);
                C22388Ako c22388AkoA00 = C22388Ako.A00(c0ppA15, 94);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388AkoA00);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new GxC(i, 1, j, mailboxFutureImplA06, mailboxFeature, z), false);
                objA00 = c0ppA15.A00();
            } else {
                objA00 = null;
            }
            if (objA00 != objA0t) {
            }
            return objA0t;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        Collection collection = (List) objA00;
        if (collection == null) {
            return C17700kr.A00;
        }
        objA0t = AnonymousClass001.A0t();
        Iterator it = ((AbstractCollection) collection).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof HashMap) && (strA0c = AnonymousClass001.A0c("message_text", (map = (Map) next))) != null && (numberA0m = C18N.A0m("timestamp_ms", map)) != null) {
                long jLongValue = numberA0m.longValue();
                String strA0c2 = AnonymousClass001.A0c("sender_name", map);
                if (strA0c2 == null) {
                    strA0c2 = "";
                }
                String strA0c3 = AnonymousClass001.A0c("sender_full_name", map);
                if (strA0c3 == null) {
                    strA0c3 = "";
                }
                String strA0c4 = AnonymousClass001.A0c("thread_name", map);
                String str = strA0c4 != null ? strA0c4 : "";
                boolean zA1Y = C18O.A1Y(map.get("is_group_thread"), true);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(129);
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
                c58472jeA0H2.A0A("sensitive_string_value", strA0c);
                c58472jeA0H.A06(c58472jeA0H2, "body");
                c58472jeA0H.A0A("timestamp_ms", String.valueOf(jLongValue));
                C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(97);
                c58472jeA0H3.A0A("sensitive_string_value", strA0c3);
                c58472jeA0H.A06(c58472jeA0H3, "sender_full_name");
                C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(97);
                c58472jeA0H4.A0A("sensitive_string_value", strA0c2);
                c58472jeA0H.A06(c58472jeA0H4, "sender_short_name");
                C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(97);
                c58472jeA0H5.A0A("sensitive_string_value", str);
                c58472jeA0H.A06(c58472jeA0H5, "thread_name");
                c58472jeA0H.A07("is_thread_one_to_one", AbstractC22353AkE.A0q(zA1Y));
                objA0t.add(c58472jeA0H);
            }
        }
        return objA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, boolean z, boolean z2) {
        C28982DkX c28982DkX;
        int i3 = i2;
        if (interfaceC09350Kg instanceof C28982DkX) {
            c28982DkX = (C28982DkX) interfaceC09350Kg;
            int i4 = c28982DkX.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c28982DkX.label = i4 - Integer.MIN_VALUE;
            } else {
                c28982DkX = new C28982DkX(this, interfaceC09350Kg);
            }
        }
        Object objA00 = c28982DkX.result;
        C0AY c0ay = C0AY.A02;
        int i5 = c28982DkX.label;
        if (i5 == 0) {
            C0AX.A01(objA00);
            if (threadKey != null && z2) {
                long jA0x = threadKey.A0x();
                c28982DkX.I$0 = i3;
                c28982DkX.label = 1;
                objA00 = A00(fbUserSession, this, c28982DkX, i, jA0x, z);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return null;
        }
        if (i5 != 1) {
            throw AnonymousClass001.A0N();
        }
        i3 = c28982DkX.I$0;
        C0AX.A01(objA00);
        List list = (List) objA00;
        if (list.size() >= i3) {
            return list;
        }
        return null;
    }
}
