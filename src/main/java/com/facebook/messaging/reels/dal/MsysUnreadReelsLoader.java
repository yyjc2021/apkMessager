package com.facebook.messaging.reels.dal;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.unreadviewer.model.SenderInfo;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Fetched;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel$ReceiverFetch$Pending;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC187648sH;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29000Dkq;
import p000X.C35637Gwm;
import p000X.C42811uK;
import p000X.C4ND;
import p000X.C6FH;
import p000X.C6FI;
import p000X.C6FJ;
import p000X.C78923lg;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class MsysUnreadReelsLoader {
    public C78923lg A00;
    public final FbUserSession A01;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A08;
    public final AtomicReference A07 = new AtomicReference();
    public final AtomicReference A06 = new AtomicReference();
    public final C273418w A03 = C273518x.A00(67028);
    public final C273418w A02 = C273518x.A00(131160);

    public MsysUnreadReelsLoader(FbUserSession fbUserSession, Context context) {
        this.A08 = context;
        this.A01 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 82737);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67461);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C6FH c6fh, MsysUnreadReelsLoader msysUnreadReelsLoader, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29000Dkq c29000Dkq;
        String string;
        String string2;
        Long nullableLong;
        SenderInfo senderInfo;
        UnreadReelModel.SenderCopy senderCopy;
        String str;
        boolean z;
        String str2;
        JSONObject jSONObject = null;
        if (C29000Dkq.A00(3, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i2 = c29000Dkq.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(msysUnreadReelsLoader, interfaceC09350Kg, 3);
            }
        }
        Object objA0F = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i3 = c29000Dkq.A00;
        if (i3 == 0) {
            C0AX.A01(objA0F);
            string = c6fh.mResultSet.getString(i, 14);
            String string3 = c6fh.mResultSet.getString(i, 15);
            String string4 = c6fh.mResultSet.getString(i, 21);
            String string5 = c6fh.mResultSet.getString(i, 20);
            String string6 = c6fh.mResultSet.getString(i, 17);
            Integer nullableInteger = c6fh.mResultSet.getNullableInteger(i, 23);
            if (nullableInteger != null) {
                boolean z2 = nullableInteger.intValue() == 3006;
                String string7 = c6fh.mResultSet.getString(i, 24);
                string2 = c6fh.mResultSet.getString(i, 3);
                nullableLong = c6fh.mResultSet.getNullableLong(i, 1);
                if (string4 == null || string6 == null) {
                    return null;
                }
                AbstractC272018e.A05(69518);
                Long nullableLong2 = c6fh.mResultSet.getNullableLong(i, 4);
                String string8 = nullableLong2 != null ? nullableLong2.toString() : null;
                senderInfo = new SenderInfo();
                senderInfo.A00 = string4;
                senderInfo.A01 = string5;
                senderInfo.A03 = string6;
                senderInfo.A02 = string8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (z2) {
                    String string9 = c6fh.mResultSet.getString(i, 27);
                    str = null;
                    if (string9 != null) {
                        try {
                            AbstractC187648sH abstractC187648sHA02 = new C6FI(new JSONObject(string9)).A02(C6FJ.class, AbstractC93724aA.A00(1169));
                            if (abstractC187648sHA02 != null) {
                                if (abstractC187648sHA02.A0B(C18M.A00(149)).hashCode() != 990464298) {
                                    z = false;
                                } else {
                                    jSONObject = abstractC187648sHA02.A00;
                                    z = true;
                                }
                                if (z) {
                                    String strOptString = jSONObject.optString(AbstractC22351AkC.A00(77));
                                    C24750yX.A0C(strOptString);
                                    str = strOptString;
                                }
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    C273418w.A0G(msysUnreadReelsLoader.A04);
                    if (C18N.A1X(C1CO.A03(), 72341792024633040L)) {
                        if (string == null || str == null) {
                            return null;
                        }
                        UnreadReelModel$ReceiverFetch$Pending unreadReelModel$ReceiverFetch$Pending = new UnreadReelModel$ReceiverFetch$Pending();
                        unreadReelModel$ReceiverFetch$Pending.A04 = string;
                        unreadReelModel$ReceiverFetch$Pending.A03 = str;
                        unreadReelModel$ReceiverFetch$Pending.A00 = senderInfo;
                        unreadReelModel$ReceiverFetch$Pending.A02 = string2;
                        unreadReelModel$ReceiverFetch$Pending.A01 = nullableLong;
                        senderCopy = unreadReelModel$ReceiverFetch$Pending;
                    } else if (string7 != null) {
                        FbUserSession fbUserSession = msysUnreadReelsLoader.A01;
                        c29000Dkq.A01 = string;
                        c29000Dkq.A02 = string2;
                        c29000Dkq.A03 = nullableLong;
                        c29000Dkq.A04 = senderInfo;
                        c29000Dkq.A05 = str;
                        c29000Dkq.A00 = 1;
                        String str3 = C42811uK.__redex_internal_original_name;
                        C42811uK c42811uK = new C42811uK(1, C0AV.A02(c29000Dkq));
                        c42811uK.A0G();
                        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 82252);
                        C4ND c4nd = new C4ND(c42811uK, 1);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        mailboxFutureImpl.D4A(c4nd);
                        C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C35637Gwm(mailboxFeature, mailboxFutureImpl, string7, 0), false);
                        objA0F = c42811uK.A0F();
                        if (objA0F == c0ay) {
                            return c0ay;
                        }
                    } else {
                        str2 = null;
                    }
                } else {
                    if (string == null || string3 == null) {
                        return null;
                    }
                    UnreadReelModel.SenderCopy senderCopy2 = new UnreadReelModel.SenderCopy();
                    senderCopy2.A04 = string;
                    senderCopy2.A03 = string3;
                    senderCopy2.A00 = senderInfo;
                    senderCopy2.A02 = string2;
                    senderCopy2.A01 = nullableLong;
                    senderCopy = senderCopy2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return senderCopy;
            }
            if (string != null || str == null || str2 == null) {
                return null;
            }
            return new UnreadReelModel$ReceiverFetch$Fetched(senderInfo, nullableLong, string, str, str2, string2);
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        str = (String) c29000Dkq.A05;
        senderInfo = (SenderInfo) c29000Dkq.A04;
        nullableLong = (Long) c29000Dkq.A03;
        string2 = (String) c29000Dkq.A02;
        string = (String) c29000Dkq.A01;
        C0AX.A01(objA0F);
        str2 = (String) objA0F;
        return string != null ? null : null;
    }
}
