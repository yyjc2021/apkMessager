package com.facebook.messaging.highlightstab.listener.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22360AkL;
import p000X.AbstractC33014Fhr;
import p000X.AbstractC33099Fjv;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22370AkW;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27765D3a;
import p000X.C30299EHe;
import p000X.C34337GIt;
import p000X.C34665GdJ;
import p000X.C42811uK;
import p000X.C5L7;
import p000X.CLU;
import p000X.ECI;
import p000X.EXm;
import p000X.GKE;
import p000X.HIY;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class FriendsTabThreadKeyRepository {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public User A05;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(HighlightsFeedContent highlightsFeedContent, Long l, InterfaceC09350Kg interfaceC09350Kg) {
        HIY hiy;
        long jLongValue;
        FriendsTabThreadKeyRepository friendsTabThreadKeyRepository;
        Object objA0F;
        Iterable iterable;
        if (HIY.A00(1, interfaceC09350Kg)) {
            hiy = (HIY) interfaceC09350Kg;
            int i = hiy.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiy.A00 = i - Integer.MIN_VALUE;
            } else {
                hiy = new HIY(this, interfaceC09350Kg, 1);
            }
        }
        Object objA0F2 = hiy.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = hiy.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F2);
            boolean zA1P = AnonymousClass001.A1P(highlightsFeedContent.A01, CLU.A08.value);
            List list = highlightsFeedContent.A0k;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                Integer num = ((HighlightsMemberContent) obj).A02;
                if (num != null && num.intValue() == 1) {
                    arrayListA0t.add(obj);
                }
            }
            if (!zA1P || arrayListA0t.size() <= 1) {
                if (zA1P) {
                    if (arrayListA0t.isEmpty()) {
                        return null;
                    }
                    jLongValue = ((HighlightsMemberContent) arrayListA0t.get(0)).A00;
                } else {
                    if (l == null && (l = highlightsFeedContent.A0L) == null) {
                        return null;
                    }
                    jLongValue = l.longValue();
                }
                hiy.A02 = this;
                hiy.A03 = highlightsFeedContent;
                hiy.A01 = jLongValue;
                hiy.A00 = 3;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(hiy);
                C27765D3a.A0A.A01(this.A00, this.A01, highlightsFeedContent.A0B, new C22370AkW(c42811uKA0w, 32), jLongValue);
                objA0F2 = c42811uKA0w.A0F();
                if (objA0F2 == c0ay) {
                }
            } else {
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(new Long(((HighlightsMemberContent) it.next()).A00));
                }
                hiy.A02 = this;
                hiy.A00 = 1;
                C30299EHe c30299EHe = (C30299EHe) C273418w.A0D(this.A04);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                Iterator it2 = arrayListA1S.iterator();
                while (it2.hasNext()) {
                    arrayListA1S2.add(UserKey.A00(new Long(ECI.A07(it2))));
                }
                ImmutableList immutableListA0d = C18N.A0d(arrayListA1S2);
                C34337GIt c34337GIt = C34337GIt.A05;
                C24750yX.A0G(c34337GIt, 1);
                objA0F2 = C5L7.A00(c30299EHe.A01.ATu(c30299EHe.A00, c34337GIt, immutableListA0d), hiy);
                if (objA0F2 != c0ay) {
                    friendsTabThreadKeyRepository = this;
                    Collection collection = (Collection) objA0F2;
                    hiy.A02 = friendsTabThreadKeyRepository;
                    hiy.A03 = collection;
                    hiy.A00 = 2;
                    C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(hiy);
                    ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02 = new EXm(c42811uKA0w2, friendsTabThreadKeyRepository, 0);
                    ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02(friendsTabThreadKeyRepository.A01, AbstractC33099Fjv.A00(friendsTabThreadKeyRepository.A05, C18N.A0d(collection), true, false));
                    objA0F = c42811uKA0w2.A0F();
                    if (objA0F != c0ay) {
                    }
                }
            }
            return c0ay;
        }
        if (i2 == 1) {
            friendsTabThreadKeyRepository = (FriendsTabThreadKeyRepository) hiy.A02;
            C0AX.A01(objA0F2);
            Collection collection2 = (Collection) objA0F2;
            hiy.A02 = friendsTabThreadKeyRepository;
            hiy.A03 = collection2;
            hiy.A00 = 2;
            C42811uK c42811uKA0w22 = AbstractC22360AkL.A0w(hiy);
            ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02 = new EXm(c42811uKA0w22, friendsTabThreadKeyRepository, 0);
            ((C34665GdJ) C273418w.A0D(friendsTabThreadKeyRepository.A03)).A02(friendsTabThreadKeyRepository.A01, AbstractC33099Fjv.A00(friendsTabThreadKeyRepository.A05, C18N.A0d(collection2), true, false));
            objA0F = c42811uKA0w22.A0F();
            if (objA0F != c0ay) {
                iterable = collection2;
                objA0F2 = objA0F;
                if (objA0F2 == null) {
                }
            }
            return c0ay;
        }
        if (i2 == 2) {
            iterable = (Iterable) hiy.A03;
            friendsTabThreadKeyRepository = (FriendsTabThreadKeyRepository) hiy.A02;
            C0AX.A01(objA0F2);
            if (objA0F2 == null) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) friendsTabThreadKeyRepository.A05);
                builder.addAll(iterable);
                ThreadKey threadKeyA00 = GKE.A00((GKE) C273418w.A0D(friendsTabThreadKeyRepository.A02), builder.build(), AbstractC33014Fhr.A00(C0RG.A1O), null);
                C24750yX.A0C(threadKeyA00);
                return threadKeyA00;
            }
        } else {
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA0F2);
        }
        return objA0F2;
    }
}
