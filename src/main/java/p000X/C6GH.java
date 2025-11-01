package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;

/* renamed from: X.6GH */
/* loaded from: classes4.dex */
public final class C6GH {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    public C6GH(Context context) {
        C24750yX.A0G(context, 1);
        this.A07 = context;
        this.A06 = C273318u.A01(context, 65552);
        this.A00 = C273518x.A00(32879);
        this.A01 = C273518x.A00(131160);
        this.A02 = C273518x.A00(66287);
        this.A04 = C273518x.A00(32873);
        this.A05 = C273518x.A00(99625);
        this.A03 = C273518x.A00(67424);
    }

    @Deprecated(message = "")
    public static final long A00(Message message) {
        Long l = message.A1V;
        if (l == null || message.A2C) {
            C18960nH.A0E("MontageMessagesHelper", "Message with no MessageLifetime, defaulting to 1 day");
            return 86400000L;
        }
        long jLongValue = l.longValue();
        if (jLongValue == 0) {
            return 3144960000000L;
        }
        return jLongValue;
    }

    public static final MontageUser A01(Message message) {
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null) {
            return null;
        }
        String str = participantInfo.A0A.A00;
        if (str == null) {
            str = "";
        }
        UserKey userKey = participantInfo.A0G;
        if (userKey == null) {
            C2N6.A07(userKey, "userKey");
        } else {
            if (str != null) {
                return new MontageUser(userKey, str, 0L);
            }
            C2N6.A07(str, "userName");
        }
        throw C0RU.createAndThrow();
    }

    public static final ImmutableList A02(Message message, ImmutableList immutableList) {
        ImmutableList immutableListM410of;
        if (C2A7.A0n(message) || message.A04() == C2A9.A0A) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                MontageUser montageUser = (MontageUser) c4ggA0e.next();
                if (montageUser.A00 >= message.A05) {
                    builder.add((Object) montageUser);
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static final boolean A03(MontageCard montageCard) {
        C24750yX.A0G(montageCard, 0);
        ImmutableList immutableListA03 = montageCard.A03();
        C24750yX.A0C(immutableListA03);
        if (immutableListA03.isEmpty()) {
            return false;
        }
        C4GG it = immutableListA03.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            if (((MontageFeedbackOverlay) it.next()).A04 != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A04(MontageCard montageCard) {
        C24750yX.A0G(montageCard, 0);
        ImmutableList immutableListA03 = montageCard.A03();
        C24750yX.A0C(immutableListA03);
        if (immutableListA03.isEmpty()) {
            return false;
        }
        C4GG it = immutableListA03.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            if (((MontageFeedbackOverlay) it.next()).A05 != null) {
                return true;
            }
        }
        return false;
    }

    private final MontageCard A0C(FbUserSession fbUserSession, Message message, boolean z) {
        EnumC54922cc enumC54922ccA0D = A0D(fbUserSession, message);
        if (enumC54922ccA0D == null) {
            return null;
        }
        long jA05 = A05(fbUserSession, message);
        MontageMetadata montageMetadata = message.A0X;
        boolean z2 = montageMetadata != null ? montageMetadata.A0V : false;
        MontageUser montageUserA01 = A01(message);
        ThreadKey threadKey = message.A0V;
        long jA0w = threadKey != null ? threadKey.A0w() : -1L;
        String str = message.A1f;
        if (str == null) {
            str = "";
        }
        long j = message.A05;
        ImmutableMultimap immutableMultimap = message.A0A().A00;
        String str2 = message.A1n;
        ImmutableList immutableList = message.A15;
        MontageAttributionData montageAttributionData = message.A0W;
        ImmutableList immutableList2 = message.A10;
        ImmutableList immutableList3 = message.A18;
        String str3 = message.A1q;
        String str4 = message.A1i;
        String strA13 = AbstractC93734aB.A13(message);
        String str5 = strA13 != null ? strA13 : "";
        C2A9 c2a9A04 = message.A04();
        C7UF c7uf = C7UF.$redex_init_class;
        int iOrdinal = c2a9A04.ordinal();
        int i = 1;
        if (iOrdinal != 28) {
            i = 3;
            if (iOrdinal != 29) {
                i = iOrdinal != 1 ? 0 : 2;
            }
        }
        return new MontageCard(message.A0A, message, enumC54922ccA0D, montageUserA01, montageAttributionData, montageMetadata, immutableList, immutableList2, immutableList3, null, message.A1C, immutableMultimap, message.A1V, str, str2, null, str3, str4, str5, message.A1w, i, 0, jA0w, j, jA05, z, z2, false, false, false);
    }

    public final long A05(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        EnumC54922cc enumC54922ccA0D = A0D(fbUserSession, message);
        if (enumC54922ccA0D == null) {
            return 0L;
        }
        int iOrdinal = enumC54922ccA0D.ordinal();
        if (iOrdinal != 2) {
            return (iOrdinal == 0 || iOrdinal == 3 || iOrdinal == 4) ? 6000L : 0L;
        }
        if (((C83343tv) C273418w.A0D(this.A00)).A0C(message) != null) {
            return r0.A04;
        }
        return 6000L;
    }

    @Deprecated(message = "")
    public final long A06(Message message) {
        AbstractC93754aD.A14(this.A07);
        return message.A05 + A00(message);
    }

    public final long A07(MontageCard montageCard) {
        long jLongValue;
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A06.A00.get());
        long j = montageCard.A05;
        Long l = montageCard.A0F;
        if (l == null) {
            C18960nH.A0E("MontageMessagesHelper", "MontageCard with no Cardlifetime, defaulting to 1 day");
            jLongValue = 86400000;
        } else {
            jLongValue = l.longValue();
            if (jLongValue == 0) {
                jLongValue = 3144960000000L;
            }
        }
        return j + jLongValue;
    }

    public final Message A08(ImmutableList immutableList) {
        if (immutableList == null || immutableList.isEmpty()) {
            return null;
        }
        AbstractC93754aD.A14(this.A07);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        long jA00 = C273418w.A00(this.A01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(c4ggA0e);
            if (messageA0h != null && A0D(C1BN.A02(), messageA0h) != null && A06(messageA0h) > jA00) {
                arrayListA0t.add(messageA0h);
            }
        }
        C0XM.A0D(arrayListA0t);
        C4GG c4ggA0e2 = C18N.A0e(C18N.A0d(arrayListA0t));
        while (c4ggA0e2.hasNext()) {
            Message messageA0h2 = AbstractC93734aB.A0h(c4ggA0e2);
            AbstractC93754aD.A1J(messageA0h2);
            String str = messageA0h2.A1n;
            if ((!AbstractC29281Ij.A0C(str, "group", "event")) && !C24750yX.areEqual(EnumC54942ce.A0A.toString(), str)) {
                builderA0x.add((Object) messageA0h2);
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        Message message = null;
        if (immutableListBuild == null) {
            return null;
        }
        Iterator<E> it = immutableListBuild.iterator();
        Message message2 = null;
        while (it.hasNext()) {
            Message messageA0h3 = AbstractC93734aB.A0h(it);
            if (message2 == null || messageA0h3.A05 > message2.A05) {
                message2 = messageA0h3;
            }
            C24750yX.A0G(messageA0h3, 0);
            MontageMetadata montageMetadata = messageA0h3.A0X;
            if (montageMetadata != null && montageMetadata.A0W && (message == null || messageA0h3.A05 > message.A05)) {
                message = messageA0h3;
            }
        }
        return message == null ? message2 : message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MontageThreadPreview A09(ImmutableList immutableList) {
        Message messageA08;
        String str;
        ParticipantInfo participantInfo;
        Integer numA00;
        C2A9 c2a9;
        if (immutableList == null || (messageA08 = A08(immutableList)) == null || (str = messageA08.A1f) == null || (participantInfo = messageA08.A0L) == null || (numA00 = AbstractC33158Fkv.A00(messageA08.A04())) == null) {
            return null;
        }
        ImmutableList immutableList2 = messageA08.A18;
        MediaResource mediaResourceA0r = !immutableList2.isEmpty() ? AbstractC93734aB.A0r(immutableList2, 0) : null;
        MontageMetadata montageMetadata = messageA08.A0X;
        long j = messageA08.A05;
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            c2a9 = C2A9.A0N;
        } else if (iIntValue == 2) {
            c2a9 = C2A9.A0A;
        } else if (iIntValue == 1) {
            c2a9 = C2A9.A0M;
        } else {
            if (iIntValue != 3) {
                throw C18N.A16();
            }
            c2a9 = C2A9.A06;
        }
        String str2 = messageA08.A1w;
        String strA13 = AbstractC93734aB.A13(messageA08);
        ImmutableList immutableList3 = messageA08.A10;
        return new MontageThreadPreview(immutableList3.isEmpty() ? null : (Attachment) immutableList3.get(0), c2a9, participantInfo, montageMetadata, mediaResourceA0r, str, str2, strA13, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageBucketPreview A0A(FbUserSession fbUserSession, MontageBucketInfo montageBucketInfo) {
        boolean zA01;
        ImmutableList immutableListA00;
        C24750yX.A0G(fbUserSession, 0);
        this.A03.A00.get();
        if (montageBucketInfo != null) {
            ImmutableList immutableList = montageBucketInfo.A02;
            if (immutableList.isEmpty()) {
                zA01 = ((C868442g) C273418w.A0D(this.A05)).A01(fbUserSession, montageBucketInfo != null ? montageBucketInfo.A01 : -1L);
                if (montageBucketInfo == null) {
                    immutableListA00 = null;
                }
            } else {
                zA01 = ((MontageCard) immutableList.get(0)).A0Q;
            }
            immutableListA00 = montageBucketInfo.A00();
        }
        return A0B(fbUserSession, montageBucketInfo, immutableListA00, 1, zA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageBucketPreview A0B(FbUserSession fbUserSession, MontageBucketInfo montageBucketInfo, ImmutableList immutableList, int i, boolean z) {
        MontageCard montageCardA0C;
        ImmutableList immutableListA01;
        boolean z2;
        boolean z3;
        ImmutableList immutableListA0c = immutableList;
        if (montageBucketInfo != null) {
            if (montageBucketInfo.A05) {
                ImmutableList immutableList2 = montageBucketInfo.A02;
                if (immutableList2.isEmpty()) {
                    montageCardA0C = null;
                } else {
                    C7BW c7bw = C7BW.A00;
                    C24750yX.A0G(c7bw, 1);
                    Iterator<E> it = immutableList2.iterator();
                    montageCardA0C = null;
                    MontageCard montageCard = null;
                    while (it.hasNext()) {
                        MontageCard montageCard2 = (MontageCard) it.next();
                        if (montageCard == null || ((Boolean) c7bw.invoke(montageCard2, montageCard)).booleanValue()) {
                            montageCard = montageCard2;
                        }
                        if (montageCard2.A0R && (montageCardA0C == null || AnonymousClass001.A1U(c7bw.invoke(montageCard2, montageCardA0C)))) {
                            montageCardA0C = montageCard2;
                        }
                    }
                    if (montageCardA0C == null) {
                        montageCardA0C = montageCard;
                    }
                }
                if (immutableList == null) {
                    immutableListA0c = C18N.A0c();
                }
                immutableListA01 = AbstractC139246fZ.A01(immutableListA0c);
                if (montageCardA0C != null) {
                    z2 = montageCardA0C.A0R;
                    MontageUser montageUser = montageCardA0C.A08;
                    String str = montageUser != null ? montageUser.A02 : null;
                    if (z) {
                        z3 = z2;
                    }
                    return C55052cz.A00(montageCardA0C, str, immutableListA01, i, 0, z3, z, !z);
                }
            } else {
                Message messageA08 = A08(AbstractC30354EJm.A01(montageBucketInfo.A02));
                if (messageA08 != null) {
                    MontageMetadata montageMetadata = messageA08.A0X;
                    montageCardA0C = A0C(fbUserSession, messageA08, montageMetadata != null ? montageMetadata.A0W : false);
                    if (montageCardA0C != null) {
                        immutableListA01 = immutableList == null ? null : AbstractC139246fZ.A01(A02(messageA08, immutableListA0c));
                        if (montageMetadata != null) {
                            z2 = true;
                            if (!montageMetadata.A0W) {
                                z2 = false;
                            }
                        }
                        MontageUser montageUser2 = montageCardA0C.A08;
                        if (montageUser2 != null) {
                        }
                        if (z) {
                        }
                        return C55052cz.A00(montageCardA0C, str, immutableListA01, i, 0, z3, z, !z);
                    }
                }
            }
        }
        return null;
    }

    public final EnumC54922cc A0D(FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableSet immutableSet = C2A7.A07;
        ImmutableList immutableList = message.A19;
        if ((immutableList == null || immutableList.isEmpty()) && message.A09 == null && !ThreadKey.A0u(message.A0V)) {
            C4DA c4daA00 = C82883ss.A00((C82883ss) C273418w.A0D(this.A04), message);
            C24750yX.A0C(c4daA00);
            int iOrdinal = c4daA00.ordinal();
            if (iOrdinal != 6) {
                if (iOrdinal != 10) {
                    if (iOrdinal == 8) {
                        return EnumC54922cc.A06;
                    }
                    if (iOrdinal == 5) {
                        return EnumC54922cc.A04;
                    }
                } else if (message.A18.isEmpty() && message.A10.isEmpty()) {
                    return EnumC54922cc.A05;
                }
            } else {
                if (message.A18.size() <= 1 && message.A10.size() <= 1) {
                    return EnumC54922cc.A03;
                }
                if (C18N.A1X(C1CO.A08(), 36318690131589160L)) {
                    return EnumC54922cc.A02;
                }
            }
        }
        return null;
    }

    public final ImmutableList A0E(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Message messageA0h = AbstractC93734aB.A0h(c4ggA0e);
            if (messageA0h != null) {
                MontageMetadata montageMetadata = messageA0h.A0X;
                MontageCard montageCardA0C = A0C(fbUserSession, messageA0h, montageMetadata != null ? montageMetadata.A0W : false);
                if (montageCardA0C != null) {
                    builderA0x.add((Object) montageCardA0C);
                }
            }
        }
        return C1C4.A01(builderA0x);
    }

    public final ImmutableList A0F(ImmutableList immutableList) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            MontageCard montageCard = (MontageCard) it.next();
            if (!A0I(montageCard) && !EIF.A01(montageCard.A0J)) {
                builder.add((Object) montageCard);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @Deprecated(message = "")
    public final boolean A0G(Message message) {
        return message == null || A06(message) <= C273418w.A00(this.A01);
    }

    public final boolean A0H(MontageBucketInfo montageBucketInfo) {
        if (montageBucketInfo != null) {
            if (!montageBucketInfo.A05) {
                return A0K(AbstractC30354EJm.A01(montageBucketInfo.A02));
            }
            long jNow = ((InterfaceC17960lN) this.A01.A00.get()).now();
            ImmutableList immutableList = montageBucketInfo.A02;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    MontageCard montageCard = (MontageCard) it.next();
                    if (montageCard.A0R) {
                        long j = montageCard.A05;
                        Long l = montageCard.A0F;
                        if (j + (l != null ? l.longValue() : 0L) > jNow) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean A0I(MontageCard montageCard) {
        return montageCard == null || A07(montageCard) <= ((InterfaceC17960lN) this.A01.A00.get()).now();
    }

    public final boolean A0J(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        long jA00 = C273418w.A00(this.A01);
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Message messageA0h = AbstractC93734aB.A0h(it);
                if (messageA0h != null && A0D(C1BN.A02(), messageA0h) != null && A06(messageA0h) > jA00) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A0K(ImmutableList immutableList) {
        MontageMetadata montageMetadata;
        if (immutableList != null && !immutableList.isEmpty()) {
            long jA00 = C273418w.A00(this.A01);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    Message messageA0h = AbstractC93734aB.A0h(it);
                    if (messageA0h != null && A0D(C1BN.A02(), messageA0h) != null && A06(messageA0h) > jA00 && (montageMetadata = messageA0h.A0X) != null && montageMetadata.A0W) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
