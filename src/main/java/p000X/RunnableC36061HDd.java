package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.HDd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36061HDd implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerInviteToChannelFragment$afterOnViewCreated$1$1";
    public final /* synthetic */ C30604EVu A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ ListenableFuture A02;

    public RunnableC36061HDd(C30604EVu c30604EVu, ThreadSummary threadSummary, ListenableFuture listenableFuture) {
        this.A02 = listenableFuture;
        this.A00 = c30604EVu;
        this.A01 = threadSummary;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws NumberFormatException {
        String str;
        long jA07;
        C34558GbV c34558GbV;
        C34558GbV c34558GbV2;
        ThreadKey threadKey;
        long jA0w;
        long jA0w2;
        ThreadKey threadKey2;
        boolean z;
        long j;
        long jA00;
        HTL htl;
        C23116AxS c23116AxS;
        Long lA0j;
        C30458EOg c30458EOg;
        C34558GbV c34558GbV3;
        CommunityMemberListSource communityMemberListSource;
        try {
            jA07 = AnonymousClass001.A07(this.A02.get());
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while fetching community size.";
            C18960nH.A0Q("OmnipickerInviteToChannelFragment_invite", e, str);
            jA07 = 0;
            C30604EVu c30604EVu = this.A00;
            ThreadSummary threadSummary = this.A01;
            int i = C30604EVu.A0e;
            c34558GbV = c30604EVu.A05;
            if (c34558GbV != null) {
            }
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while fetching community size.";
            C18960nH.A0Q("OmnipickerInviteToChannelFragment_invite", e, str);
            jA07 = 0;
            C30604EVu c30604EVu2 = this.A00;
            ThreadSummary threadSummary2 = this.A01;
            int i2 = C30604EVu.A0e;
            c34558GbV = c30604EVu2.A05;
            if (c34558GbV != null) {
            }
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        C30604EVu c30604EVu22 = this.A00;
        ThreadSummary threadSummary22 = this.A01;
        int i22 = C30604EVu.A0e;
        c34558GbV = c30604EVu22.A05;
        if (c34558GbV != null) {
            c34558GbV.A03 = jA07;
            if (c34558GbV.A01 == AbstractC33026Fie.A00(C0RG.A0C) && c34558GbV.A0V == C0RG.A00 && c30604EVu22.getContext() != null) {
                Context context = c30604EVu22.getContext();
                if (context == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c30604EVu22.A0D = context.getResources().getString(2132020414);
            }
            C34558GbV c34558GbV4 = c30604EVu22.A05;
            if (c34558GbV4 != null) {
                int i3 = c34558GbV4.A01;
                Integer num = C0RG.A00;
                int iA00 = AbstractC33026Fie.A00(num);
                if (i3 != iA00 || c34558GbV4.A0V != num) {
                    c34558GbV2 = c30604EVu22.A05;
                    if (c34558GbV2 != null) {
                        int i4 = c34558GbV2.A01;
                        Integer num2 = C0RG.A01;
                        int iA002 = AbstractC33026Fie.A00(num2);
                        if (i4 == iA002 && jA07 > 10 && c34558GbV2.A0V == num) {
                            c30604EVu22.A0D = AbstractC93744aC.A05(c30604EVu22).getString(2132020413);
                        }
                        C34558GbV c34558GbV5 = c30604EVu22.A05;
                        if (c34558GbV5 != null) {
                            String strA05 = C30604EVu.A05(c30604EVu22);
                            if (strA05 != null) {
                                boolean z2 = strA05.length() == 0;
                                C33724FuZ c33724FuZ = c30604EVu22.A0P;
                                boolean zA1Y = AbstractC22357AkI.A1Y(c33724FuZ);
                                boolean zA04 = C2TH.A04(threadSummary22);
                                if (zA04) {
                                    ThreadKey threadKey3 = threadSummary22.A0i;
                                    if (threadKey3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    jA0w = threadKey3.A04;
                                } else {
                                    if (c34558GbV5.A01 == AbstractC33026Fie.A00(num2)) {
                                        threadKey = threadSummary22.A0i;
                                        if (threadKey == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    } else {
                                        threadKey = threadSummary22.A0g;
                                        if (threadKey == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                    }
                                    jA0w = threadKey.A0w();
                                }
                                c34558GbV5.A02 = jA0w;
                                C273418w.A0G(c34558GbV5.A0B);
                                Context context2 = c34558GbV5.A04;
                                long j2 = c34558GbV5.A02;
                                if (zA04) {
                                    ThreadKey threadKey4 = threadSummary22.A0i;
                                    if (threadKey4 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    jA0w2 = threadKey4.A04;
                                } else {
                                    jA0w2 = (c34558GbV5.A01 == AbstractC33026Fie.A00(num2) || (threadKey2 = c34558GbV5.A0O) == null) ? 0L : threadKey2.A0w();
                                }
                                FbUserSession fbUserSession = c34558GbV5.A07;
                                C24750yX.A0G(context2, 1);
                                C24750yX.A0G(fbUserSession, 4);
                                C22G c22g = (C22G) C272118f.A01(67682);
                                Long lValueOf = Long.valueOf(j2);
                                F0C f0c = new F0C();
                                ((AbstractC23113AxP) f0c).A00 = c22g;
                                ((AbstractC23113AxP) f0c).A01 = lValueOf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                f0c.A02 = context2;
                                f0c.A00 = j2;
                                f0c.A01 = jA0w2;
                                f0c.A03 = fbUserSession;
                                f0c.A05 = new C30260EFn(f0c, 3);
                                f0c.A04 = C273518x.A00(68574);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c34558GbV5.A0L = f0c;
                                String str2 = "directInvitePresetResource";
                                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(context2, fbUserSession, 65699);
                                long j3 = f0c.A00;
                                long j4 = f0c.A01;
                                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(f0c.A04).A00("447151659733423");
                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, zA1Y ? 1 : 0);
                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DTF(zA1Y ? 1 : 0, j3, j4, mailboxFeature, mailboxFutureImplA04, privacyContextA00), zA1Y);
                                F0C f0c2 = c34558GbV5.A0L;
                                if (f0c2 != null) {
                                    LifecycleOwner lifecycleOwner = c34558GbV5.A05;
                                    ECG.A1C(lifecycleOwner, f0c2, new C29971E3m(31, c33724FuZ, c34558GbV5), 9);
                                    Map map = c34558GbV5.A0j;
                                    boolean z3 = true;
                                    map.put("COPY_LINK", AbstractC22353AkE.A0q(C18O.A1Y(map.get("COPY_LINK"), zA1Y)));
                                    if (!c34558GbV5.A0F()) {
                                        z = false;
                                        if (c34558GbV5.A0E()) {
                                        }
                                        c34558GbV5.A0p = z;
                                        if (c34558GbV5.A0V == num) {
                                            if (!C1289065j.A01(Long.valueOf(c34558GbV5.A02), threadSummary22.A06) && !threadSummary22.A0i.A1J()) {
                                            }
                                            c34558GbV5.A0r = z3;
                                            c34558GbV5.A0B(c33724FuZ);
                                            if (zA04) {
                                                htl = (HTL) C273418w.A0D(c34558GbV5.A0E);
                                                jA00 = c34558GbV5.A02;
                                            } else {
                                                String strA0y = c34558GbV5.A0b;
                                                if (strA0y == null) {
                                                    strA0y = AbstractC22353AkE.A0y(threadSummary22);
                                                    c34558GbV5.A0b = strA0y;
                                                    if (strA0y == null) {
                                                        j = 0;
                                                    }
                                                    jA00 = C1289065j.A00(j, Long.valueOf(c34558GbV5.A02));
                                                    htl = (HTL) C273418w.A0D(c34558GbV5.A0E);
                                                }
                                                j = Long.parseLong(strA0y);
                                                jA00 = C1289065j.A00(j, Long.valueOf(c34558GbV5.A02));
                                                htl = (HTL) C273418w.A0D(c34558GbV5.A0E);
                                            }
                                            C23116AxS c23116AxSA0N = htl.A0N(context2, fbUserSession, jA00);
                                            c34558GbV5.A0N = c23116AxSA0N;
                                            ECG.A1C(lifecycleOwner, c23116AxSA0N, new C22400Al0(6, c34558GbV5, c33724FuZ, z2), 9);
                                            if (C18P.A1Z(c34558GbV5.A0o) && C1289065j.A02(c34558GbV5.A0b)) {
                                                if (c34558GbV5.A0O != null) {
                                                    C273418w.A0G(c34558GbV5.A0D);
                                                    long j5 = c34558GbV5.A02;
                                                    ThreadKey threadKey5 = c34558GbV5.A0O;
                                                    long jA0w3 = threadKey5 != null ? threadKey5.A0w() : 0L;
                                                    Integer num3 = c34558GbV5.A0U;
                                                    C24750yX.A0G(num3, 4);
                                                    C30458EOg c30458EOg2 = new C30458EOg();
                                                    c30458EOg2.A02 = context2;
                                                    c30458EOg2.A00 = j5;
                                                    c30458EOg2.A01 = jA0w3;
                                                    c30458EOg2.A07 = num3;
                                                    c30458EOg2.A03 = fbUserSession;
                                                    c30458EOg2.A04 = C273518x.A00(67682);
                                                    c30458EOg2.A05 = C273518x.A00(68574);
                                                    c30458EOg2.A06 = new C30260EFn(c30458EOg2, 6);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c34558GbV5.A0M = c30458EOg2;
                                                }
                                                c30458EOg = c34558GbV5.A0M;
                                                str2 = "groupThreadResource";
                                                if (c30458EOg != null) {
                                                    C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(c30458EOg.A02, c30458EOg.A03, 65699);
                                                    PrivacyContext privacyContextA002 = AbstractC22357AkI.A0f(c30458EOg.A05).A00("447151659733423");
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c52742Wq, zA1Y ? 1 : 0);
                                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new EDN(c52742Wq, mailboxFutureImplA042, privacyContextA002, 5), zA1Y);
                                                    MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A04(c30458EOg.A02, c30458EOg.A03, 65699);
                                                    long j6 = c30458EOg.A00;
                                                    long j7 = c30458EOg.A01;
                                                    int iA003 = AbstractC33074FjW.A00(c30458EOg.A07);
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(mailboxFeature2, zA1Y ? 1 : 0);
                                                    MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                                                    MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                                                    AbstractC22360AkL.A1J(mailboxFutureImplA043, mailboxFutureImplA044, interfaceExecutorC879147rA0P3, new C35685Gyi(iA003, 1, j6, j7, mailboxFeature2, mailboxFutureImplA044, mailboxFutureImplA043), zA1Y);
                                                    if (c34558GbV5.A0V != C0RG.A0u) {
                                                        c34558GbV5.A0s = zA1Y;
                                                    }
                                                    C30458EOg c30458EOg3 = c34558GbV5.A0M;
                                                    if (c30458EOg3 != null) {
                                                        ECG.A1C(lifecycleOwner, c30458EOg3, new C29971E3m(32, c33724FuZ, c34558GbV5), 9);
                                                    }
                                                }
                                            }
                                            c34558GbV5.A0T = ImmutableList.m410of();
                                            c23116AxS = c34558GbV5.A0N;
                                            str2 = "memberListResource";
                                            if (c23116AxS != null) {
                                                c23116AxS.A03(new BTQ(c34558GbV5.A01 == AbstractC33026Fie.A00(num2) ? null : c34558GbV5.A0O, C24750yX.A07(CL8.A03), 4), c34558GbV5.A0V, c34558GbV5.A0X, c34558GbV5.A00, true);
                                                C23116AxS c23116AxS2 = c34558GbV5.A0N;
                                                if (c23116AxS2 != null) {
                                                    c23116AxS2.A01();
                                                    C23116AxS c23116AxS3 = c34558GbV5.A0N;
                                                    if (c23116AxS3 != null) {
                                                        c23116AxS3.A02();
                                                    }
                                                    C34558GbV c34558GbV6 = c30604EVu22.A05;
                                                    if (c34558GbV6 != null) {
                                                        if (c34558GbV6.A01 == iA00) {
                                                            ThreadKey threadKey6 = c34558GbV6.A0O;
                                                            if (threadKey6 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            lA0j = AbstractC165617oR.A0j(threadKey6);
                                                        } else {
                                                            lA0j = null;
                                                        }
                                                        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu22.A0J);
                                                        C34558GbV c34558GbV7 = c30604EVu22.A05;
                                                        if (c34558GbV7 != null) {
                                                            String strA07 = c34558GbV7.A07();
                                                            C34558GbV c34558GbV8 = c30604EVu22.A05;
                                                            if (c34558GbV8 != null) {
                                                                String str3 = c34558GbV8.A0b;
                                                                Long lA0c = str3 != null ? C18O.A0c(str3) : null;
                                                                Integer num4 = c34558GbV8.A0V;
                                                                String str4 = c34558GbV8.A0f;
                                                                boolean zA1P = AnonymousClass001.A1P(c34558GbV8.A01, iA002);
                                                                C24750yX.A0G(num4, 3);
                                                                c34441GSb.A05 = strA07;
                                                                c34441GSb.A02 = lA0c;
                                                                c34441GSb.A03 = lA0j;
                                                                c34441GSb.A06 = zA1P;
                                                                c34441GSb.A00 = C34441GSb.A00(c34441GSb, num4);
                                                                c34441GSb.A01 = num4;
                                                                c34441GSb.A04 = str4;
                                                                return;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z3 = false;
                                        c34558GbV5.A0r = z3;
                                        c34558GbV5.A0B(c33724FuZ);
                                        if (zA04) {
                                        }
                                        C23116AxS c23116AxSA0N2 = htl.A0N(context2, fbUserSession, jA00);
                                        c34558GbV5.A0N = c23116AxSA0N2;
                                        ECG.A1C(lifecycleOwner, c23116AxSA0N2, new C22400Al0(6, c34558GbV5, c33724FuZ, z2), 9);
                                        if (C18P.A1Z(c34558GbV5.A0o)) {
                                            if (c34558GbV5.A0O != null) {
                                            }
                                            c30458EOg = c34558GbV5.A0M;
                                            str2 = "groupThreadResource";
                                            if (c30458EOg != null) {
                                            }
                                        }
                                        c34558GbV5.A0T = ImmutableList.m410of();
                                        c23116AxS = c34558GbV5.A0N;
                                        str2 = "memberListResource";
                                        if (c23116AxS != null) {
                                        }
                                    }
                                    z = true;
                                    c34558GbV5.A0p = z;
                                    if (c34558GbV5.A0V == num) {
                                    }
                                    z3 = false;
                                    c34558GbV5.A0r = z3;
                                    c34558GbV5.A0B(c33724FuZ);
                                    if (zA04) {
                                    }
                                    C23116AxS c23116AxSA0N22 = htl.A0N(context2, fbUserSession, jA00);
                                    c34558GbV5.A0N = c23116AxSA0N22;
                                    ECG.A1C(lifecycleOwner, c23116AxSA0N22, new C22400Al0(6, c34558GbV5, c33724FuZ, z2), 9);
                                    if (C18P.A1Z(c34558GbV5.A0o)) {
                                    }
                                    c34558GbV5.A0T = ImmutableList.m410of();
                                    c23116AxS = c34558GbV5.A0N;
                                    str2 = "memberListResource";
                                    if (c23116AxS != null) {
                                    }
                                }
                                C24750yX.A0O(str2);
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                } else if (jA07 <= 10) {
                    c34558GbV3 = c30604EVu22.A05;
                    if (c34558GbV3 != null) {
                        communityMemberListSource = CommunityMemberListSource.A0F;
                        c34558GbV3.A00 = communityMemberListSource.value;
                        c34558GbV2 = c30604EVu22.A05;
                        if (c34558GbV2 != null) {
                        }
                    }
                } else {
                    C34558GbV c34558GbV9 = c30604EVu22.A05;
                    if (c34558GbV9 != null) {
                        if (!c34558GbV9.A0E()) {
                            c34558GbV3 = c30604EVu22.A05;
                            if (c34558GbV3 != null) {
                                communityMemberListSource = CommunityMemberListSource.A0B;
                                c34558GbV3.A00 = communityMemberListSource.value;
                            }
                        }
                        c34558GbV2 = c30604EVu22.A05;
                        if (c34558GbV2 != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O("viewDataModel");
        throw C0RU.createAndThrow();
    }
}
