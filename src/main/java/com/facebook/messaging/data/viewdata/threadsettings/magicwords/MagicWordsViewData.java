package com.facebook.messaging.data.viewdata.threadsettings.magicwords;

import android.content.Context;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC12960b4;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC26436CdR;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C1070751e;
import p000X.C112785Qg;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1A;
import p000X.C1B;
import p000X.C1CO;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C22451Alr;
import p000X.C22479AmJ;
import p000X.C23627BFo;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C54182bI;
import p000X.C58472je;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CPL;
import p000X.CSS;
import p000X.ECE;
import p000X.EZI;
import p000X.GxE;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.NsM;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MagicWordsViewData {
    public int A00;
    public Context A01;
    public LiveData A02;
    public LiveData A03;
    public LiveData A04;
    public MediatorLiveData A05;
    public MutableLiveData A06;
    public FbUserSession A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public Emoji A0I;
    public CharSequence A0J;
    public String A0K;
    public HashSet A0L;
    public LinkedHashMap A0M;
    public List A0N;
    public boolean A0O;

    public static final void A00(MagicWordsViewData magicWordsViewData, Map map, boolean z) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMap = magicWordsViewData.A0M;
        Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            MagicWord magicWord = (MagicWord) entryA13.getValue();
            MagicWord magicWord2 = (MagicWord) map.get(key);
            if (!z) {
                if (magicWord2 != null) {
                    if (!AbstractC26436CdR.A00(magicWord, magicWord2)) {
                        magicWordsViewData.A0L.add(magicWord2);
                    }
                }
                linkedHashMapA10.put(key, magicWord);
            } else if (magicWord2 == null) {
                linkedHashMapA10.put(key, magicWord);
            }
        }
        linkedHashMap.clear();
        linkedHashMap.putAll(linkedHashMapA10);
    }

    public final CPL A01() {
        String string;
        Map map;
        CharSequence charSequence = this.A0J;
        if (charSequence == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0r = AbstractC93744aC.A0r(charSequence);
        Locale locale = Locale.ROOT;
        String strA1B = AbstractC93734aB.A1B(locale, strA0r);
        CSS css = (CSS) this.A05.getValue();
        Map map2 = css != null ? css.A01 : null;
        C273418w.A0G(this.A0B);
        int iA08 = C18N.A08(C1CO.A0B(this.A07, 0), 36596574516547008L);
        CSS css2 = (CSS) this.A05.getValue();
        if ((((css2 == null || (map = css2.A01) == null) ? 0 : map.size()) + this.A0M.size()) - this.A0L.size() < iA08) {
            if ((map2 != null && map2.get(strA1B) != null) || this.A0M.containsKey(strA1B)) {
                HashSet hashSet = this.A0L;
                if (!(hashSet instanceof Collection) || !hashSet.isEmpty()) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = ((MagicWord) it.next()).A03;
                        C24750yX.A0C(str);
                        if (AbstractC93734aB.A1B(locale, str).equals(strA1B)) {
                        }
                    }
                }
                string = AbstractC93744aC.A06(this.A0G).getString(2132025028);
            }
            LinkedHashMap linkedHashMap = this.A0M;
            Emoji emoji = this.A0I;
            if (emoji == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA00 = emoji.A00();
            if (strA00 != null) {
                linkedHashMap.put(strA1B, new MagicWord(-1L, strA00, 0, strA0r));
                return C1B.A00;
            }
            C2N6.A07(strA00, "emojiString");
            throw C0RU.createAndThrow();
        }
        string = AbstractC93744aC.A06(this.A0G).getString(2132025026, AnonymousClass001.A1Z(iA08));
        C24750yX.A0C(string);
        C1A c1a = new C1A();
        c1a.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        MagicWordsViewData magicWordsViewData;
        if (C22451Alr.A01(19, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 19);
            }
        }
        Object objA02 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C22479AmJ c22479AmJ = new C22479AmJ(FlowLiveDataConversions.asFlow(this.A05), 8);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA02 = AbstractC12960b4.A02(c22451AlrA00, c22479AmJ);
            if (objA02 == c0ay) {
                return c0ay;
            }
            magicWordsViewData = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            magicWordsViewData = (MagicWordsViewData) c22451AlrA00.A01;
            C0AX.A01(objA02);
        }
        CSS css = (CSS) objA02;
        Iterator it = magicWordsViewData.A0N.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            LinkedHashMap linkedHashMap = magicWordsViewData.A0M;
            String strA04 = C24750yX.A04(strA0h);
            String str = magicWordsViewData.A0K;
            if (str == null) {
                C2N6.A07(str, "emojiString");
                throw C0RU.createAndThrow();
            }
            linkedHashMap.put(strA04, new MagicWord(-1L, str, 0, strA0h));
        }
        A00(magicWordsViewData, css.A01, true);
        magicWordsViewData.A03();
        return C0Es.A00;
    }

    public final void A03() {
        HashSet hashSet;
        long jA0w;
        LinkedHashMap linkedHashMap = this.A0M;
        if (linkedHashMap.isEmpty() && this.A0L.isEmpty()) {
            return;
        }
        Object value = this.A06.getValue();
        if (value == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) value;
        if (((C54182bI) C273418w.A0D(this.A08)).A00(threadKey) || threadKey.A15()) {
            C273418w.A0G(this.A0E);
            FbUserSession fbUserSession = this.A07;
            hashSet = this.A0L;
            C18O.A1K(fbUserSession, 0, threadKey);
            C24750yX.A0G(hashSet, 3);
            Set setEntrySet = linkedHashMap.entrySet();
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(setEntrySet));
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                linkedHashMapA0s.put(entryA13.getKey(), AbstractC93754aD.A0y("emoji", ((MagicWord) entryA13.getValue()).A02, C18N.A17(ECE.A00(151), String.valueOf(((MagicWord) entryA13.getValue()).A01))));
            }
            ArrayList arrayListA1S = AnonymousClass177.A1S(hashSet);
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                arrayListA1S.add(((MagicWord) it2.next()).A03);
            }
            List listA0m = AbstractC12100Xa.A0m(arrayListA1S);
            if (threadKey.A15()) {
                MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65701);
                String strA01 = ((C112785Qg) C272118f.A01(68564)).A01(threadKey);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                int iA03 = AbstractC62092re.A03(c1070751e, "setThreadMagicWordsWithThreadIdentifier");
                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new NsM(mailboxFeatureA0Z, listA0m, linkedHashMapA0s, c1070751e, strA01, iA03, 2), false), iA03);
            } else {
                MailboxFeature mailboxFeatureA0Z2 = AbstractC22355AkG.A0Z(fbUserSession, 82472);
                if (ThreadKey.A0q(threadKey)) {
                    jA0w = threadKey.A02;
                } else {
                    if (!threadKey.A1L()) {
                        throw new UnsupportedOperationException();
                    }
                    jA0w = threadKey.A0w();
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeatureA0Z2, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new GxE(2, jA0w, mailboxFeatureA0Z2, linkedHashMapA0s, listA0m, mailboxFutureImplA04), false);
            }
        } else {
            C273418w.A0G(this.A0C);
            FbUserSession fbUserSession2 = this.A07;
            hashSet = this.A0L;
            C24750yX.A0G(fbUserSession2, 0);
            boolean zA1a = AbstractC22357AkI.A1a(hashSet);
            ArrayList arrayListA0u = AnonymousClass001.A0u(linkedHashMap.size());
            Iterator itA10 = AnonymousClass001.A10(linkedHashMap);
            while (itA10.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(50);
                c58472jeA0H.A0A("emoji", ((MagicWord) entryA132.getValue()).A02);
                c58472jeA0H.A0A("magic_word", ((MagicWord) entryA132.getValue()).A03);
                arrayListA0u.add(c58472jeA0H);
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(hashSet);
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                arrayListA1R.add(((MagicWord) it3.next()).A03);
            }
            EZI ezi = new EZI(42);
            ezi.A0A("thread_id", C18O.A0g(threadKey));
            ezi.A0B("magic_words_to_add", arrayListA0u);
            ezi.A0B("magic_words_to_remove", arrayListA1R);
            C1OB c1obA02 = C1O9.A02(fbUserSession2);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23627BFo.class, "MessengerSetMagicWords", null, "input", "fbandroid", 2100944780, 128, 2828539721L, 2828539721L, false, zA1a));
            AbstractC93734aB.A1N(c99824lLA02, 442780740380519L);
            c1obA02.A04(c99824lLA02);
        }
        linkedHashMap.clear();
        hashSet.clear();
    }
}
