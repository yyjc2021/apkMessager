package com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.groupblockeemessagesread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC164967n3;

/* loaded from: classes5.dex */
public final class GroupBlockeeMessagesReadLogging {
    public boolean A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC164967n3 A07;
    public final String A08;
    public final Map A09;
    public final Context A0A;

    public GroupBlockeeMessagesReadLogging(Context context, FbUserSession fbUserSession, InterfaceC164967n3 interfaceC164967n3) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(interfaceC164967n3, 3);
        this.A0A = context;
        this.A02 = fbUserSession;
        this.A07 = interfaceC164967n3;
        this.A06 = C273318u.A01(context, 66985);
        this.A05 = C273318u.A00(69122);
        this.A08 = ((FbUserSessionImpl) fbUserSession).A00;
        this.A03 = C273318u.A00(67032);
        this.A04 = C273518x.A00(67028);
        this.A09 = new LinkedHashMap();
    }

    public static final List A00(InterfaceC164967n3 interfaceC164967n3, String str) {
        UserKey userKey;
        try {
            int[] iArr = {interfaceC164967n3.Aoy(), interfaceC164967n3.Avf()};
            int i = iArr[0] ^ Integer.MIN_VALUE;
            for (char c = 1; c < 2; c = 2) {
                int i2 = iArr[c] ^ Integer.MIN_VALUE;
                if (i2 < i) {
                    i = i2;
                }
            }
            int i3 = i ^ Integer.MIN_VALUE;
            int iAoy = interfaceC164967n3.Aoy();
            int iAvf = interfaceC164967n3.Avf();
            int i4 = new int[]{iAoy, iAvf}[0];
            if (iAvf > i4) {
                i4 = iAvf;
            }
            ImmutableList immutableListAXj = interfaceC164967n3.AXj();
            if (immutableListAXj != null && i3 >= 0 && i4 < immutableListAXj.size()) {
                ImmutableList immutableListSubList = immutableListAXj.subList(i3, i4 + 1);
                C24750yX.A0C(immutableListSubList);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListSubList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof C181488gO) {
                        arrayListA0t.add(next);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj : arrayListA0t) {
                    ParticipantInfo participantInfo = ((C181488gO) obj).A03.A0L;
                    if (!C24750yX.areEqual((participantInfo == null || (userKey = participantInfo.A0G) == null) ? null : userKey.f3830id, str)) {
                        arrayListA0t2.add(obj);
                    }
                }
                return arrayListA0t2;
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        return null;
    }

    public static final void A01(C181488gO c181488gO, GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging) {
        UserKey userKey;
        String str;
        ParticipantInfo participantInfo = c181488gO.A03.A0L;
        if (participantInfo == null || (userKey = participantInfo.A0G) == null || (str = userKey.f3830id) == null) {
            return;
        }
        C03R c03rA17 = C18N.A17(str, String.valueOf(c181488gO.Auf()));
        Map map = groupBlockeeMessagesReadLogging.A09;
        Number number = (Number) map.get(c03rA17);
        AnonymousClass001.A1B(c03rA17, number != null ? 1 + number.longValue() : 1L, map);
    }
}
