package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl;
import com.facebook.messaging.communitymessaging.plugins.events.threadview.EventsThreadViewSubtitle;
import com.facebook.messaging.communitymessaging.plugins.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.events.plugins.threadview.eventssubtitle.EventsSubtitleImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.threadsubtitle.TasLabelSubtitleComponent;
import com.facebook.messaging.presence.plugins.core.threadsubtitle.PresenceSubtitleTextKotlin;
import com.facebook.messaging.publicchats.broadcastchats.plugins.threadview.threadsubtitle.DiscoverablePublicBroadcastChatSubtitle;
import com.facebook.messaging.publicchats.plugins.threadview.threadtitle.ThreadSubtitleImplementation;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.plugins.thread.threadsubtitle.NotesThreadSubtitle;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6aa */
/* loaded from: classes4.dex */
public final class C136476aa {
    public ThreadSummary A01;
    public C179738cc A02;
    public C179768cf A03;
    public C136496ac A04;
    public UserKey A06;
    public final Context A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B = C273518x.A00(16661);
    public final C273418w A0C = C273518x.A00(131142);
    public C56K A05 = C56K.A08;
    public Pair A00 = new Pair("", 0);
    public C0MK A07 = new C0MK(null, 0, false);
    public final InterfaceC162637j3 A0E = new AEL(this, 1);
    public final HO6 A0D = new HO6() { // from class: X.6ab
        public C136486ab() {
        }

        @Override // p000X.HO6
        public final void CJ3() {
            this.A00.A02();
        }
    };

    public C136476aa(FbUserSession fbUserSession, Context context) {
        this.A08 = context;
        this.A09 = fbUserSession;
        this.A0A = C273318u.A01(context, 99973);
    }

    public final void A00() {
        C0M4 c0m4 = this.A0A.A00;
        ((C136096Zp) c0m4.get()).A07(this.A09, false);
        ((C79H) c0m4.get()).A00 = null;
        ((C136096Zp) c0m4.get()).A01 = null;
    }

    public final void A01() {
        C0M4 c0m4 = this.A0A.A00;
        ((C79H) c0m4.get()).A00 = this.A0E;
        ((C136096Zp) c0m4.get()).A01 = this.A0D;
        ((C136096Zp) c0m4.get()).A07(this.A09, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:797:0x03b8, code lost:
    
        if (r5 != null) goto L798;
     */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x0812 A[Catch: all -> 0x0952, PHI: r1 r3
      0x0812: PHI (r1v46 long) = (r1v41 long), (r1v55 long), (r1v64 long) binds: [B:986:0x074c, B:1022:0x0809, B:1024:0x0810] A[DONT_GENERATE, DONT_INLINE]
      0x0812: PHI (r3v9 java.lang.Object) = (r3v7 java.lang.Object), (r3v10 java.lang.Object), (r3v14 java.lang.Object) binds: [B:986:0x074c, B:1022:0x0809, B:1024:0x0810] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0952, blocks: (B:961:0x06ba, B:963:0x06c0, B:984:0x0744, B:1025:0x0812, B:1028:0x0828, B:1030:0x082e, B:1032:0x083b, B:1034:0x0841, B:1097:0x094e, B:1098:0x0951, B:1096:0x094a, B:966:0x06ce, B:968:0x06d4, B:1023:0x080a, B:971:0x06e2, B:973:0x06e8, B:1020:0x0801, B:1031:0x0837, B:1090:0x0944, B:977:0x0700, B:979:0x0724, B:983:0x072f, B:982:0x0729, B:1094:0x0948, B:987:0x074e, B:989:0x075c, B:990:0x076a, B:992:0x0776, B:993:0x077c, B:995:0x0786, B:996:0x0788, B:998:0x0792, B:999:0x0798, B:1001:0x079c, B:1003:0x07a0, B:1004:0x07a4, B:1007:0x07aa, B:1013:0x07d0, B:1015:0x07d9, B:1016:0x07e3, B:1017:0x07f0), top: B:1105:0x06ba, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x0828 A[Catch: all -> 0x0952, TRY_ENTER, TryCatch #0 {all -> 0x0952, blocks: (B:961:0x06ba, B:963:0x06c0, B:984:0x0744, B:1025:0x0812, B:1028:0x0828, B:1030:0x082e, B:1032:0x083b, B:1034:0x0841, B:1097:0x094e, B:1098:0x0951, B:1096:0x094a, B:966:0x06ce, B:968:0x06d4, B:1023:0x080a, B:971:0x06e2, B:973:0x06e8, B:1020:0x0801, B:1031:0x0837, B:1090:0x0944, B:977:0x0700, B:979:0x0724, B:983:0x072f, B:982:0x0729, B:1094:0x0948, B:987:0x074e, B:989:0x075c, B:990:0x076a, B:992:0x0776, B:993:0x077c, B:995:0x0786, B:996:0x0788, B:998:0x0792, B:999:0x0798, B:1001:0x079c, B:1003:0x07a0, B:1004:0x07a4, B:1007:0x07aa, B:1013:0x07d0, B:1015:0x07d9, B:1016:0x07e3, B:1017:0x07f0), top: B:1105:0x06ba, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x085b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:1044:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:1051:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:1065:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:1118:0x05da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1120:0x06fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x06fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:850:0x04d4 A[Catch: Exception -> 0x0925, all -> 0x0927, TryCatch #7 {Exception -> 0x0925, blocks: (B:762:0x0334, B:764:0x034d, B:765:0x034f, B:767:0x0355, B:769:0x035d, B:771:0x0361, B:772:0x0368, B:774:0x036e, B:776:0x0372, B:778:0x0378, B:781:0x0380, B:783:0x0384, B:786:0x03a0, B:798:0x03ba, B:800:0x03c9, B:789:0x03a7, B:799:0x03c0, B:796:0x03b4, B:825:0x0437, B:827:0x0451, B:829:0x0459, B:831:0x045f, B:833:0x0470, B:835:0x0480, B:836:0x0486, B:837:0x0498, B:839:0x049e, B:841:0x04ac, B:843:0x04b2, B:848:0x04c2, B:850:0x04d4, B:852:0x04ff, B:858:0x0513, B:860:0x0518, B:862:0x051c, B:868:0x0528, B:871:0x0530), top: B:1108:0x0334, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:865:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:909:0x05d4 A[PHI: r10
      0x05d4: PHI (r10v22 java.lang.String) = (r10v23 java.lang.String), (r10v49 java.lang.String) binds: [B:905:0x05c1, B:908:0x05d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:914:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:927:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:930:0x0638  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02() {
        C0MK c0mk;
        C179768cf c179768cf;
        int iIntValue;
        boolean z;
        C136496ac c136496ac;
        int iCsG;
        Object c33r;
        long j;
        long jA0w;
        String str;
        ThreadKey threadKey;
        Pair pair;
        C179738cc c179738cc;
        int iIntValue2;
        boolean z2;
        C136496ac c136496ac2;
        String strA0t;
        long j2;
        boolean zA0F;
        Throwable th;
        long j3;
        Long lAvK;
        Note noteA00;
        ThreadKey threadKey2;
        Object objValueOf;
        int i;
        Object[] objArr;
        Object next;
        Pair pair2 = this.A00;
        C0MK c0mk2 = this.A07;
        C179738cc c179738cc2 = this.A02;
        if (c179738cc2 == null && this.A03 == null) {
            return;
        }
        boolean z3 = true;
        if (c179738cc2 != null) {
            Object obj = pair2.first;
            C24750yX.A0B(obj);
            String str2 = (String) obj;
            C179738cc c179738cc3 = this.A02;
            if (c179738cc3 == null) {
                pair = new Pair("", 0);
                this.A00 = pair;
                c179738cc = this.A02;
                if (c179738cc != null) {
                    C179728cb c179728cb = c179738cc.A00.A00;
                    C1Y5.A04.getAndIncrement();
                    c179728cb.A0M.A05("messaging.threadview.titlebar.subtitle.TitleBarSubtitleSpec", "updateTitleBarDueToSubtitleChange");
                }
                Object obj2 = this.A00.second;
                C24750yX.A0B(obj2);
                iIntValue2 = ((Number) obj2).intValue();
                Object obj3 = pair2.second;
                C24750yX.A0B(obj3);
                int iIntValue3 = ((Number) obj3).intValue();
                if (iIntValue2 != 21 || iIntValue3 == 21 || iIntValue2 == 8 || iIntValue3 == 4 || iIntValue3 == 8 || iIntValue2 == 16) {
                    z2 = true;
                    c136496ac2 = this.A04;
                    if (c136496ac2 != null) {
                        c136496ac2.A00(null, (String) this.A00.first, false, z2, false);
                    }
                } else {
                    z2 = false;
                    if (iIntValue2 == 22) {
                    }
                    c136496ac2 = this.A04;
                    if (c136496ac2 != null) {
                    }
                }
            } else {
                C179728cb c179728cb2 = c179738cc3.A00.A00;
                int[] iArr = c179728cb2.A08;
                if (iArr == null) {
                    int i2 = c179728cb2.A00;
                    if (i2 == -1) {
                        i2 = C179728cb.A04(c179728cb2) ? 1 : 0;
                        if (C179728cb.A06(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A03(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A0A(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A09(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A05(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A0B(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A08(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A02(c179728cb2)) {
                            i2++;
                        }
                        if (C179728cb.A07(c179728cb2)) {
                            i2++;
                        }
                        c179728cb2.A00 = i2;
                    }
                    iArr = new int[i2];
                    int i3 = 0;
                    if (C179728cb.A04(c179728cb2)) {
                        iArr[0] = 19;
                        i3 = 1;
                    }
                    if (C179728cb.A06(c179728cb2)) {
                        iArr[i3] = 15;
                        i3++;
                    }
                    if (C179728cb.A03(c179728cb2)) {
                        iArr[i3] = 11;
                        i3++;
                    }
                    if (C179728cb.A0A(c179728cb2)) {
                        iArr[i3] = 13;
                        i3++;
                    }
                    if (C179728cb.A09(c179728cb2)) {
                        iArr[i3] = 17;
                        i3++;
                    }
                    if (C179728cb.A05(c179728cb2)) {
                        iArr[i3] = 8;
                        i3++;
                    }
                    if (C179728cb.A0B(c179728cb2)) {
                        iArr[i3] = 7;
                        i3++;
                    }
                    if (C179728cb.A08(c179728cb2)) {
                        iArr[i3] = 1;
                        i3++;
                    }
                    if (C179728cb.A02(c179728cb2)) {
                        iArr[i3] = 14;
                        i3++;
                    }
                    if (C179728cb.A07(c179728cb2)) {
                        iArr[i3] = 3;
                    }
                    c179728cb2.A08 = iArr;
                }
                for (int i4 : iArr) {
                    C136096Zp c136096Zp = (C136096Zp) this.A0A.A00.get();
                    C179728cb c179728cb3 = c179738cc3.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = c179728cb3.A0M;
                    c1ye.A05("messaging.threadview.titlebar.subtitle.TitleBarSubtitleSpec", "subtitleText");
                    if (i4 == 19) {
                        try {
                            if (C179728cb.A04(c179728cb3)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.threadedreplies.threadviewsubtitle.sidechatthreadviewsubtitle.SidechatThreadviewSubtitleImplementation", "subtitleText");
                                try {
                                    try {
                                        strA0t = c179728cb3.A02.A00.A1u;
                                        if (strA0t == null) {
                                            strA0t = "";
                                        }
                                        if (zA0F) {
                                            C0CT.A00(j3, 820237276);
                                        }
                                        if (strA0t != null) {
                                            if (strA0t.length() == 0) {
                                                pair = new Pair(strA0t, Integer.valueOf(i4));
                                                break;
                                            }
                                        } else {
                                            continue;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    th = th;
                                    j2 = c1ye.A00;
                                    if (!Systrace.A0F(j2)) {
                                    }
                                    C0CT.A00(j2, 820237276);
                                    throw th;
                                }
                            }
                        } finally {
                            c1ye.A00();
                        }
                    } else if (i4 == 15) {
                        if (C179728cb.A06(c179728cb3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.events.threadview.eventssubtitle.EventsSubtitleImplementation", "subtitleText");
                            EventsSubtitleImplementation eventsSubtitleImplementation = c179728cb3.A03;
                            Object objA02 = eventsSubtitleImplementation.A04.A02(AbstractC165597oP.A00(526), null);
                            if (objA02 == null) {
                                throw C18N.A0j();
                            }
                            Iterator it = ((List) objA02).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                BQZ bqz = (BQZ) next;
                                Long l = bqz.A06;
                                long jLongValue = l != null ? l.longValue() : 0L;
                                Long l2 = bqz.A05;
                                if (Math.max(jLongValue, l2 != null ? l2.longValue() : 0L) > C273418w.A00(eventsSubtitleImplementation.A01)) {
                                    Long l3 = bqz.A06;
                                    if ((l3 != null ? l3.longValue() : 0L) < C273418w.A00(eventsSubtitleImplementation.A01) + 172800000) {
                                        break;
                                    }
                                }
                            }
                            BQZ bqz2 = (BQZ) next;
                            if (bqz2 == null) {
                                strA0t = "";
                            } else {
                                Context context = eventsSubtitleImplementation.A00;
                                String string = context.getString(2132034525);
                                C27399CuM c27399CuM = (C27399CuM) C273418w.A0D(eventsSubtitleImplementation.A02);
                                Long l4 = bqz2.A06;
                                long jLongValue2 = l4 != null ? l4.longValue() : 0L;
                                Long l5 = bqz2.A05;
                                strA0t = AbstractC10760Rg.A0b(string, c27399CuM.A00(context, jLongValue2, l5 != null ? l5.longValue() : 0L), ' ');
                            }
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            if (strA0t != null) {
                            }
                        }
                    } else if (i4 == 11) {
                        if (C179728cb.A03(c179728cb3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.events.threadview.EventsThreadViewSubtitle", "subtitleText");
                            EventsThreadViewSubtitle eventsThreadViewSubtitle = c179728cb3.A01;
                            ThreadSummary threadSummary = eventsThreadViewSubtitle.A02;
                            EventData eventData = threadSummary.A0Z;
                            if (eventData == null) {
                                throw AnonymousClass001.A0O();
                            }
                            strA0t = threadSummary.A1j;
                            String strA00 = ((C27399CuM) C273418w.A0D(eventsThreadViewSubtitle.A01)).A00(eventsThreadViewSubtitle.A00, eventData.A01, eventData.A00);
                            if (strA0t == null || AbstractC18130li.A0Q(strA0t)) {
                                strA0t = strA00;
                            } else if (!AbstractC18130li.A0Q(strA00)) {
                                strA0t = AbstractC10760Rg.A0k(strA0t, " \u2022 ", strA00);
                            }
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            if (strA0t != null) {
                            }
                        }
                    } else if (i4 == 13) {
                        if (C179728cb.A0A(c179728cb3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threadview.threadtitle.ThreadSubtitleImplementation", "subtitleText");
                            ThreadSubtitleImplementation threadSubtitleImplementation = c179728cb3.A06;
                            C273418w c273418wA00 = C273518x.A00(68618);
                            ThreadSummary threadSummary2 = threadSubtitleImplementation.A02;
                            if (threadSummary2 != null) {
                                int size = (C2TH.A05(threadSummary2) && C18N.A1X(C273418w.A08(c273418wA00), 36318990781528872L)) ? (int) threadSummary2.A0E : threadSummary2.A1B.size();
                                Integer numValueOf = Integer.valueOf(size);
                                Context context2 = threadSubtitleImplementation.A00;
                                String strA002 = C0RB.A00(C18N.A0F(context2), numValueOf, null, false, true, false);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append(context2.getString(2132033235));
                                sbA0k.append(" \u2022 ");
                                sbA0k.append(strA002);
                                sbA0k.append(' ');
                                strA0t = AnonymousClass001.A0e(context2.getResources().getString(size == 1 ? 2132033236 : 2132033237), sbA0k);
                            } else {
                                strA0t = null;
                            }
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            if (strA0t != null) {
                            }
                        }
                    } else if (i4 == 17) {
                        if (C179728cb.A09(c179728cb3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.publicchats.broadcastchats.threadview.threadsubtitle.DiscoverablePublicBroadcastChatSubtitle", "subtitleText");
                            DiscoverablePublicBroadcastChatSubtitle discoverablePublicBroadcastChatSubtitle = c179728cb3.A05;
                            ThreadSummary threadSummary3 = discoverablePublicBroadcastChatSubtitle.A01;
                            strA0t = threadSummary3 != null ? C7BR.A00.A01(discoverablePublicBroadcastChatSubtitle.A00, (int) threadSummary3.A0E) : null;
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            if (strA0t != null) {
                            }
                        }
                    } else {
                        if (i4 == 8) {
                            if (C179728cb.A05(c179728cb3)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.copresence.threadheader.threadsubtitle.CopresenceThreadsubtitleImplementation", "subtitleText");
                                try {
                                    try {
                                        Context context3 = c179728cb3.A0J;
                                        C33901cz c33901cz = c179728cb3.A0P;
                                        ThreadSummary threadSummary4 = c179728cb3.A0L;
                                        AbstractC90674Kz abstractC90674Kz = c179728cb3.A0K;
                                        C24750yX.A0H(context3, 1, c33901cz);
                                        C24750yX.A0G(abstractC90674Kz, 4);
                                        C182418iB c182418iB = (C182418iB) c33901cz.A02(null, C182418iB.class);
                                        if (ThreadKey.A0q(threadSummary4 != null ? threadSummary4.A0i : null)) {
                                            C182418iB c182418iB2 = (C182418iB) c33901cz.A02(null, C182418iB.class);
                                            if (c182418iB2 != null && c182418iB2.A05) {
                                                strA0t = context3.getString(2132021054);
                                                C24750yX.A0C(strA0t);
                                            }
                                            strA0t = "";
                                        } else if (threadSummary4 == null || (threadKey2 = threadSummary4.A0i) == null || (!(threadKey2.A1L() || threadKey2.A1P()) || c182418iB == null || c182418iB.A02 == null)) {
                                            strA0t = "";
                                        } else {
                                            C194999Ho c194999Ho = ((C48030MsO) abstractC90674Kz.A00(131652)).A00;
                                            User user = (User) c194999Ho.A01;
                                            int i5 = c194999Ho.A00;
                                            Integer num = (Integer) c194999Ho.A02;
                                            if (num != C0RG.A00 || user == null || (objValueOf = user.A0a.firstName) == null) {
                                                Integer num2 = C0RG.A01;
                                                if (num != num2 || i5 <= 1) {
                                                    if (num == num2) {
                                                        if (i5 == 1) {
                                                            if (user != null) {
                                                                objValueOf = user.A0a.firstName;
                                                            }
                                                        }
                                                    }
                                                    strA0t = "";
                                                } else {
                                                    i = 2132021049;
                                                    objArr = new Object[1];
                                                    objValueOf = Integer.valueOf(i5);
                                                    objArr[0] = objValueOf;
                                                    strA0t = context3.getString(i, objArr);
                                                    C24750yX.A0C(strA0t);
                                                }
                                            }
                                            i = 2132021048;
                                            objArr = new Object[1];
                                            objArr[0] = objValueOf;
                                            strA0t = context3.getString(i, objArr);
                                            C24750yX.A0C(strA0t);
                                        }
                                        C18P.A18(c1ye);
                                        if (strA0t.length() == 0) {
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j2 = c1ye.A00;
                                    if (!Systrace.A0F(j2)) {
                                        throw th;
                                    }
                                    C0CT.A00(j2, 820237276);
                                    throw th;
                                }
                            }
                        } else if (i4 == 7) {
                            if (C179728cb.A0B(c179728cb3)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("presence.note.thread.threadsubtitle.NotesThreadSubtitle", "subtitleText");
                                NotesThreadSubtitle notesThreadSubtitle = c179728cb3.A07;
                                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                                Note note = (Note) notesThreadSubtitle.A01.A02("note", null);
                                if (note == null || (noteA00 = note.A00(interfaceC17960lN)) == null || (strA0t = noteA00.A02(C18N.A0F(notesThreadSubtitle.A00))) == null) {
                                    strA0t = "";
                                }
                                j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                                if (strA0t != null) {
                                }
                            }
                        } else if (i4 == 1) {
                            if (C179728cb.A08(c179728cb3)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.presence.core.threadsubtitle.PresenceSubtitleTextKotlin", "subtitleText");
                                PresenceSubtitleTextKotlin presenceSubtitleTextKotlin = c179728cb3.A04;
                                UserKey userKey = c179728cb3.A0O;
                                ThreadSummary threadSummary5 = c179728cb3.A0L;
                                C24750yX.A0G(str2, 2);
                                C24750yX.A0G(c136096Zp, 3);
                                FbUserSession fbUserSession = presenceSubtitleTextKotlin.A01;
                                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16783);
                                if (threadSummary5 != null) {
                                    ThreadKey threadKey3 = threadSummary5.A0i;
                                    if ((threadKey3.A1L() || threadKey3.A1P()) && C18N.A1X(C273418w.A09(presenceSubtitleTextKotlin.A02), 36315262748010084L)) {
                                        C51222Ok c51222Ok = (C51222Ok) C273418w.A0D(c273418wA02);
                                        ImmutableList immutableListA00 = c51222Ok.A00(threadSummary5);
                                        if (immutableListA00.isEmpty()) {
                                            C4GG it2 = ((C2NJ) c51222Ok.A04.get()).A09(threadSummary5).iterator();
                                            long j4 = -1;
                                            while (it2.hasNext()) {
                                                UserKey userKey2 = (UserKey) it2.next();
                                                C46M c46m = c51222Ok.A05;
                                                if (!c46m.BcN(userKey2) && (lAvK = c46m.AvK(userKey2)) != null) {
                                                    long jLongValue3 = lAvK.longValue();
                                                    if (jLongValue3 > j4) {
                                                        j4 = jLongValue3;
                                                    }
                                                }
                                            }
                                            strA0t = j4 > 0 ? ((C1517578f) c51222Ok.A02.get()).A01(c51222Ok.A01, j4) : "";
                                        } else {
                                            strA0t = c51222Ok.A01(immutableListA00);
                                        }
                                    } else {
                                        User userA00 = ((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744)).A00(userKey);
                                        C179818cm c179818cm = (C179818cm) presenceSubtitleTextKotlin.A04.A02(null, C179818cm.class);
                                        Context context4 = presenceSubtitleTextKotlin.A00;
                                        String strA05 = c136096Zp.A05(context4, fbUserSession, userA00, C0RG.A01, str2, false);
                                        strA0t = (strA05 == null || strA05.equals(context4.getString(2132030030))) ? "" : strA05;
                                        if (c179818cm != null) {
                                            boolean z4 = true;
                                            if (!c179818cm.A02 || !c179818cm.A03 || c179818cm.A00 != EnumC168497uK.CALL_REQUEST_GREEN_ICON) {
                                                z4 = false;
                                            }
                                            if (strA05 != null && userA00 != null && userA00.A0D() && z4) {
                                                C273418w.A0G(presenceSubtitleTextKotlin.A03);
                                                strA0t = context4.getString(2132030924);
                                                C24750yX.A0C(strA0t);
                                            }
                                        }
                                    }
                                    long j5 = c1ye.A00;
                                    if (Systrace.A0F(j5)) {
                                        C0CT.A00(j5, 820237276);
                                    }
                                    if (strA0t != null) {
                                    }
                                }
                            }
                        } else if (i4 == 14) {
                            if (C179728cb.A02(c179728cb3)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.business.p2bdifferentiation.titlebarsubtitle.P2BIdentityThreadTitleBarSubtitle", "subtitleText");
                                Context context5 = c179728cb3.A0J;
                                C24750yX.A0G(context5, 0);
                                strA0t = C18N.A0t(context5, 2132034159);
                                j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                                if (strA0t != null) {
                                }
                            }
                        } else if (i4 == 3 && C179728cb.A07(c179728cb3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.interop.core.threadviewsubtitle.ActorTypeSubtitleTextKotlin", "subtitleText");
                            User user2 = c179728cb3.A0N;
                            strA0t = "";
                            if (user2 != null && user2.A0C()) {
                                String str3 = user2.A1S;
                                if (!AbstractC18140lj.A0c(str3, user2.A0a.displayName, true) && str3 != null) {
                                    strA0t = str3;
                                }
                            }
                            j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                            if (strA0t != null) {
                            }
                        }
                    }
                }
                pair = new Pair("", 0);
                this.A00 = pair;
                c179738cc = this.A02;
                if (c179738cc != null) {
                }
                Object obj22 = this.A00.second;
                C24750yX.A0B(obj22);
                iIntValue2 = ((Number) obj22).intValue();
                Object obj32 = pair2.second;
                C24750yX.A0B(obj32);
                int iIntValue32 = ((Number) obj32).intValue();
                if (iIntValue2 != 21) {
                    z2 = true;
                    c136496ac2 = this.A04;
                    if (c136496ac2 != null) {
                    }
                }
            }
        }
        C179768cf c179768cf2 = this.A03;
        if (c179768cf2 == null) {
            return;
        }
        C179758ce c179758ce = c179768cf2.A00.A00;
        int[] iArr2 = c179758ce.A04;
        if (iArr2 == null) {
            int i6 = c179758ce.A00;
            if (i6 == -1) {
                i6 = C179758ce.A02(c179758ce) ? 1 : 0;
                if (C179758ce.A01(c179758ce)) {
                    i6++;
                }
                if (C179758ce.A00(c179758ce)) {
                    i6++;
                }
                c179758ce.A00 = i6;
            }
            iArr2 = new int[i6];
            int i7 = 0;
            if (C179758ce.A02(c179758ce)) {
                iArr2[0] = 16;
                i7 = 1;
            }
            if (C179758ce.A01(c179758ce)) {
                iArr2[i7] = 21;
                i7++;
            }
            if (C179758ce.A00(c179758ce)) {
                iArr2[i7] = 22;
            }
            c179758ce.A04 = iArr2;
        }
        for (int i8 : iArr2) {
            String str4 = (String) this.A00.first;
            C179758ce c179758ce2 = c179768cf2.A00.A00;
            AtomicInteger atomicInteger2 = C1Y5.A04;
            atomicInteger2.getAndIncrement();
            C1YE c1ye2 = c179758ce2.A08;
            c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "getSubtitleComponent");
            Boolean bool = null;
            try {
                try {
                    if (i8 == 16) {
                        try {
                            if (C179758ce.A02(c179758ce2)) {
                                atomicInteger2.getAndIncrement();
                                c1ye2.A04("messaging.nativepagereply.biimthreadactionsystem.threadsubtitle.TasLabelSubtitleComponent", "getSubtitleComponent");
                                TasLabelSubtitleComponent tasLabelSubtitleComponent = c179758ce2.A03;
                                EnumC681638s enumC681638s = (EnumC681638s) tasLabelSubtitleComponent.A02.A02(null, EnumC681638s.class);
                                AbstractC272018e.A05(67372);
                                Context context6 = tasLabelSubtitleComponent.A00;
                                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context6, 66203);
                                ThreadThemeInfo threadThemeInfo = tasLabelSubtitleComponent.A03;
                                C24750yX.A0G(migColorScheme, 1);
                                if (threadThemeInfo == null || (iCsG = threadThemeInfo.A0N) == 0) {
                                    iCsG = migColorScheme.CsG(C29V.A0B);
                                }
                                c33r = new C33R(context6, tasLabelSubtitleComponent.A01, C29T.A04, enumC681638s, migColorScheme, iCsG);
                                j = c1ye2.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                c1ye2.A00();
                                atomicInteger2.getAndIncrement();
                                c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "shouldOverrideBaseTitleBarSubtitle");
                                if (i8 != 22 && C179758ce.A00(c179758ce2)) {
                                    atomicInteger2.getAndIncrement();
                                    c1ye2.A04("messaging.business.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl", "shouldOverrideBaseTitleBarSubtitle");
                                    try {
                                        try {
                                            bool = true;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye2.A00();
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Throwable th3) {
                                        AbstractC93754aD.A11(j);
                                        throw th3;
                                    }
                                }
                                c0mk = new C0MK(c33r, Integer.valueOf(i8), Boolean.valueOf(C24750yX.areEqual(bool, true)));
                            } else {
                                c1ye2.A00();
                            }
                        } finally {
                            c1ye2.A00();
                        }
                    } else if (i8 == 21) {
                        if (C179758ce.A01(c179758ce2)) {
                            atomicInteger2.getAndIncrement();
                            c1ye2.A04("messaging.communitymessaging.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation", "getSubtitleComponent");
                            CommunityChatTitleBarSubtitleImplementation communityChatTitleBarSubtitleImplementation = c179758ce2.A02;
                            C33901cz c33901cz2 = communityChatTitleBarSubtitleImplementation.A04;
                            ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) c33901cz2.A02(null, ThreadViewColorScheme.class);
                            if (threadViewColorScheme == null) {
                                threadViewColorScheme = (ThreadViewColorScheme) C273318u.A05(communityChatTitleBarSubtitleImplementation.A00, 66153);
                                C24750yX.A0C(threadViewColorScheme);
                            }
                            ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) c33901cz2.A02(null, ThreadThemeInfo.class);
                            ThreadSummary threadSummary6 = communityChatTitleBarSubtitleImplementation.A03;
                            Long lValueOf = threadSummary6 != null ? Long.valueOf(threadSummary6.A0E) : null;
                            EnumC177648We enumC177648We = (EnumC177648We) c33901cz2.A02(null, EnumC177648We.class);
                            if (enumC177648We == null) {
                                enumC177648We = EnumC177648We.A02;
                            }
                            C177658Wf c177658Wf = (C177658Wf) c33901cz2.A02(null, C177658Wf.class);
                            Integer numValueOf2 = c177658Wf != null ? Integer.valueOf(c177658Wf.A00) : null;
                            FbUserSession fbUserSession2 = communityChatTitleBarSubtitleImplementation.A01;
                            if (threadSummary6 == null || (threadKey = threadSummary6.A0i) == null) {
                                jA0w = -1;
                                if (threadSummary6 != null) {
                                }
                                str = "";
                                MigColorScheme migColorScheme2 = threadViewColorScheme.A0E;
                                C24750yX.A0C(migColorScheme2);
                                c33r = new C177668Wg(fbUserSession2, enumC177648We, migColorScheme2, threadThemeInfo2, numValueOf2, lValueOf, str, communityChatTitleBarSubtitleImplementation.A05, jA0w);
                                j = c1ye2.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                                c1ye2.A00();
                                atomicInteger2.getAndIncrement();
                                c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "shouldOverrideBaseTitleBarSubtitle");
                                if (i8 != 22) {
                                    c0mk = new C0MK(c33r, Integer.valueOf(i8), Boolean.valueOf(C24750yX.areEqual(bool, true)));
                                }
                            } else {
                                jA0w = threadKey.A0w();
                            }
                            str = threadSummary6.A1j;
                            if (str == null) {
                                str = "";
                            }
                            MigColorScheme migColorScheme22 = threadViewColorScheme.A0E;
                            C24750yX.A0C(migColorScheme22);
                            c33r = new C177668Wg(fbUserSession2, enumC177648We, migColorScheme22, threadThemeInfo2, numValueOf2, lValueOf, str, communityChatTitleBarSubtitleImplementation.A05, jA0w);
                            j = c1ye2.A00;
                            if (Systrace.A0F(j)) {
                            }
                            c1ye2.A00();
                            atomicInteger2.getAndIncrement();
                            c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "shouldOverrideBaseTitleBarSubtitle");
                            if (i8 != 22) {
                            }
                        } else {
                            c1ye2.A00();
                        }
                    } else if (i8 == 22 && C179758ce.A00(c179758ce2)) {
                        atomicInteger2.getAndIncrement();
                        c1ye2.A04("messaging.business.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl", "getSubtitleComponent");
                        BusinessChatTitleBarSubtitleComponentImpl businessChatTitleBarSubtitleComponentImpl = c179758ce2.A01;
                        FbUserSession fbUserSession3 = businessChatTitleBarSubtitleComponentImpl.A00;
                        Long l6 = BusinessChatTitleBarSubtitleComponentImpl.A03;
                        boolean z5 = true;
                        if (l6 == null) {
                            BusinessChatTitleBarSubtitleComponentImpl.A03 = Long.valueOf(System.currentTimeMillis());
                        } else if (System.currentTimeMillis() - l6.longValue() > 29000) {
                            z5 = false;
                        }
                        c33r = new C183328jv(fbUserSession3, str4, new C186568qF(businessChatTitleBarSubtitleComponentImpl, 34), z5);
                        j = c1ye2.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                        c1ye2.A00();
                        atomicInteger2.getAndIncrement();
                        c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "shouldOverrideBaseTitleBarSubtitle");
                        if (i8 != 22) {
                        }
                    } else {
                        c1ye2.A00();
                    }
                    this.A07 = c0mk;
                    boolean zBooleanValue = ((Boolean) c0mk.third).booleanValue();
                    if (!new Pair("", 0).equals(this.A00) || zBooleanValue) {
                        c179768cf = this.A03;
                        if (c179768cf == null) {
                            C179758ce c179758ce3 = c179768cf.A00.A00;
                            AtomicInteger atomicInteger3 = C1Y5.A04;
                            atomicInteger3.getAndIncrement();
                            c1ye2 = c179758ce3.A08;
                            c1ye2.A05("messaging.threadview.titlebar.subtitlecomponent.TitleBarSubtitleComponentSpec", "shouldUpdateTitleBar");
                            if (C179758ce.A01(c179758ce3)) {
                                atomicInteger3.getAndIncrement();
                                c1ye2.A04("messaging.communitymessaging.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation", "shouldUpdateTitleBar");
                                long j6 = c1ye2.A00;
                                if (Systrace.A0F(j6)) {
                                    C0CT.A00(j6, 820237276);
                                }
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        iIntValue = ((Number) this.A07.second).intValue();
                        int iIntValue4 = ((Number) c0mk2.second).intValue();
                        if (iIntValue != 21 || iIntValue4 == 21 || iIntValue == 8 || iIntValue4 == 4 || iIntValue4 == 8 || iIntValue == 16) {
                            z = true;
                        } else {
                            z = false;
                            if (iIntValue == 22) {
                            }
                        }
                        C0MK c0mk3 = this.A07;
                        boolean zBooleanValue2 = ((Boolean) c0mk3.third).booleanValue();
                        c136496ac = this.A04;
                        if (c136496ac == null) {
                            c136496ac.A00((C1H4) c0mk3.first, zBooleanValue2 ? "" : null, z3, z, true);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (Throwable th4) {
                C18P.A18(c1ye2);
                throw th4;
            }
        }
        c0mk = new C0MK(null, 0, false);
        this.A07 = c0mk;
        boolean zBooleanValue3 = ((Boolean) c0mk.third).booleanValue();
        if (new Pair("", 0).equals(this.A00)) {
        }
        c179768cf = this.A03;
        if (c179768cf == null) {
        }
        iIntValue = ((Number) this.A07.second).intValue();
        int iIntValue42 = ((Number) c0mk2.second).intValue();
        if (iIntValue != 21) {
            z = true;
        }
        C0MK c0mk32 = this.A07;
        boolean zBooleanValue22 = ((Boolean) c0mk32.third).booleanValue();
        c136496ac = this.A04;
        if (c136496ac == null) {
        }
    }
}
