package p000X;

import android.net.Uri;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes7.dex */
public final class GRd {
    public static final Function A01 = H7Z.A00;
    public final C56662gH A00 = (C56662gH) C272118f.A01(16824);

    public static final ImmutableList A00(String str) {
        List listA0t;
        List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
            while (listIteratorA0z.hasPrevious()) {
                if (C18P.A09(listIteratorA0z) != 0) {
                    listA0t = C18P.A0t(listA04, listIteratorA0z);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (String str2 : strArrA1b) {
            try {
                Uri uriA04 = C0C4.A04(str2);
                if (uriA04 != null) {
                    builder.add((Object) uriA04);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return C1C4.A01(builder);
    }

    public static final String A01(ImmutableList immutableList) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (immutableList != null) {
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                int iA06 = ECF.A06(immutableList);
                Object obj = immutableList.get(i);
                if (i != iA06) {
                    sbA0k.append(obj);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                } else {
                    sbA0k.append(obj);
                }
            }
        }
        return sbA0k.toString();
    }

    public final PlatformSearchUserData A02(C34181GBe c34181GBe) {
        EnumC32503FMv enumC32503FMv = c34181GBe.A07;
        Preconditions.checkArgument(C18O.A1W(enumC32503FMv, EnumC32503FMv.A0D), "Cannot create a PlatformSearchUserData from a SearchCacheItem of type %s", enumC32503FMv);
        GJD gjd = new GJD(0);
        gjd.A08 = c34181GBe.A0D;
        gjd.A01 = new Name(c34181GBe.A0E, c34181GBe.A0G, c34181GBe.A0C);
        String str = c34181GBe.A0J;
        gjd.A02 = new PicSquare(str != null ? new PicSquareUrlWithSize(this.A00.A01(), str) : null, null, null);
        gjd.A0B = c34181GBe.A00(C0RG.A01);
        gjd.A0A = c34181GBe.A00(C0RG.A0C);
        return new PlatformSearchUserData(gjd);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ThreadSummary A03(C34181GBe c34181GBe) {
        boolean z;
        boolean z2;
        ThreadKey threadKeyA08;
        Uri uriA04;
        Uri uriA042;
        String str;
        C24750yX.A0G(c34181GBe, 0);
        String str2 = c34181GBe.A0D;
        Uri uriA043 = null;
        if (Long.parseLong(str2) == -1) {
            return null;
        }
        EnumC32503FMv enumC32503FMv = c34181GBe.A07;
        boolean zA1W = C18O.A1W(enumC32503FMv, EnumC32503FMv.A05);
        if (enumC32503FMv != EnumC32503FMv.A04) {
            z = enumC32503FMv == EnumC32503FMv.A0I;
        }
        C24750yX.A0G(enumC32503FMv, 0);
        EnumC32503FMv enumC32503FMv2 = EnumC32503FMv.A0B;
        if (enumC32503FMv == enumC32503FMv2 || enumC32503FMv == EnumC32503FMv.A0H || enumC32503FMv == EnumC32503FMv.A0E) {
            z2 = true;
        } else {
            z2 = false;
            if (enumC32503FMv == EnumC32503FMv.A0G) {
            }
        }
        Preconditions.checkArgument(enumC32503FMv == EnumC32503FMv.A09 || AbstractC34391GLo.A01(enumC32503FMv) || zA1W || z || z2, "Cannot create a ThreadSummary from a SearchCacheItem of type %s", enumC32503FMv);
        if (z) {
            long j = Long.parseLong(str2);
            String str3 = c34181GBe.A0C;
            long j2 = c34181GBe.A03;
            String str4 = c34181GBe.A0J;
            if (str4 != null) {
                try {
                    uriA043 = C0C4.A04(str4);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            C2MQ c2mq = new C2MQ();
            c2mq.A02(ThreadKey.A09(j));
            c2mq.A0c = EnumC28011By.A0F;
            c2mq.A1s = str3;
            c2mq.A06 = j2;
            c2mq.A0S = uriA043;
            return ECF.A0q(c2mq);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = c34181GBe.A09;
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                C34181GBe c34181GBe2 = (C34181GBe) c4ggA0e.next();
                C79113lz c79113lzA0l = ECF.A0l();
                c79113lzA0l.A0A = C18N.A0a(c34181GBe2.A0D);
                c79113lzA0l.A0E = c34181GBe2.A0C;
                c79113lzA0l.A0C = c34181GBe2.A08;
                ParticipantInfo participantInfoA00 = c79113lzA0l.A00();
                C2ME c2me = new C2ME();
                c2me.A01(participantInfoA00);
                C2MG c2mg = c34181GBe2.A06;
                if (c2mg == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c2me.A02(c2mg);
                builder.add((Object) new ThreadParticipant(c2me));
            }
        }
        if (zA1W) {
            threadKeyA08 = ThreadKey.A05(Long.parseLong(str2));
        } else {
            EnumC52332Tp enumC52332Tp = c34181GBe.A05;
            if (enumC52332Tp == EnumC52332Tp.A08 || enumC52332Tp == EnumC52332Tp.A09) {
                threadKeyA08 = ThreadKey.A08(Long.parseLong(str2));
            } else if (enumC52332Tp == EnumC52332Tp.A07) {
                threadKeyA08 = ThreadKey.A07(Long.parseLong(str2));
            } else if (AbstractC34391GLo.A01(enumC32503FMv)) {
                String str5 = c34181GBe.A0H;
                threadKeyA08 = (str5 == null || Long.parseLong(str5) <= 0) ? enumC32503FMv == EnumC32503FMv.A07 ? ThreadKey.A0F(Long.parseLong(str2)) : ThreadKey.A0G(Long.parseLong(str2)) : enumC32503FMv == EnumC32503FMv.A07 ? ThreadKey.A01(Long.parseLong(str5)) : ThreadKey.A02(Long.parseLong(str5));
            } else {
                threadKeyA08 = c34181GBe.A00 > 0 ? ThreadKey.A03(Long.parseLong(str2)) : ECH.A0M(str2);
            }
        }
        C24750yX.A0F(threadKeyA08);
        EnumC28011By enumC28011By = zA1W ? EnumC28011By.A0E : EnumC28011By.A0M;
        String str6 = c34181GBe.A0J;
        if (str6 == null) {
            uriA04 = null;
        } else {
            try {
                uriA04 = C0C4.A04(str6);
            } catch (SecurityException | UnsupportedOperationException unused2) {
                uriA04 = null;
            }
        }
        String str7 = c34181GBe.A0A;
        if (str7 == null) {
            uriA042 = null;
        } else {
            try {
                uriA042 = C0C4.A04(str7);
            } catch (SecurityException | UnsupportedOperationException unused3) {
                uriA042 = null;
            }
        }
        boolean z3 = c34181GBe.A0R;
        String str8 = c34181GBe.A0F;
        C2MQ c2mqA0U = ECG.A0U(threadKeyA08);
        c2mqA0U.A1s = c34181GBe.A0C;
        c2mqA0U.A0c = enumC28011By;
        c2mqA0U.A0S = uriA04;
        c2mqA0U.A0D(builder.build());
        c2mqA0U.A29 = c34181GBe.A0K;
        c2mqA0U.A2W = true;
        c2mqA0U.A06 = c34181GBe.A03;
        c2mqA0U.A0Q = uriA042;
        c2mqA0U.A1k = c34181GBe.A0B;
        c2mqA0U.A0U = c34181GBe.A05;
        c2mqA0U.A2W = c34181GBe.A0Q;
        c2mqA0U.A1T = Integer.valueOf(z3 ? 1 : 0);
        if (str8 != null) {
            try {
                uriA043 = C0C4.A04(str8);
            } catch (SecurityException | UnsupportedOperationException unused4) {
            }
        }
        c2mqA0U.A0R = uriA043;
        if (AbstractC34391GLo.A01(enumC32503FMv)) {
            c2mqA0U.A1Y = C18O.A0c(str2);
        }
        if (enumC32503FMv == enumC32503FMv2 || enumC32503FMv == EnumC32503FMv.A0H || enumC32503FMv == EnumC32503FMv.A0E || enumC32503FMv == EnumC32503FMv.A0G) {
            c2mqA0U.A1M = Boolean.valueOf(c34181GBe.A0O);
        }
        if (threadKeyA08.A1L() || threadKeyA08.A1P() || threadKeyA08.A14()) {
            String str9 = c34181GBe.A0I;
            if (str9 != null) {
                c2mqA0U.A1A = A00(str9);
            }
        } else if ((threadKeyA08.A11() || threadKeyA08.A06 == C2M9.A0K) && (str = c34181GBe.A0I) != null) {
            c2mqA0U.A16 = A00(str);
        }
        if (threadKeyA08.A14()) {
            long j3 = c34181GBe.A00;
            if (j3 > 0) {
                c2mqA0U.A1V = Long.valueOf(j3);
            }
        }
        return ECF.A0q(c2mqA0U);
    }

    public final User A04(C34181GBe c34181GBe) {
        C24750yX.A0G(c34181GBe, 0);
        EnumC32503FMv enumC32503FMv = c34181GBe.A07;
        Preconditions.checkArgument(AbstractC34391GLo.A02(enumC32503FMv), "Cannot create a User from a SearchCacheItem of type %s", enumC32503FMv);
        C1CR c1cr = C1CR.A03;
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(c34181GBe.A0D);
        c1cpA0g.A0v = c34181GBe.A0C;
        c1cpA0g.A0w = c34181GBe.A0E;
        c1cpA0g.A0y = c34181GBe.A0G;
        String str = c34181GBe.A0J;
        c1cpA0g.A1U = str;
        int iOrdinal = enumC32503FMv.ordinal();
        c1cpA0g.A03(iOrdinal != 1 ? iOrdinal != 7 ? C0RG.A0N : C0RG.A0C : C0RG.A01);
        c1cpA0g.A2M = c34181GBe.A00(C0RG.A01);
        c1cpA0g.A0P = c1cr;
        c1cpA0g.A0j = c34181GBe.A08;
        c1cpA0g.A1q = c34181GBe.A0N;
        c1cpA0g.A0E = c34181GBe.A01;
        c1cpA0g.A0F = c34181GBe.A02;
        c1cpA0g.A20 = C18O.A1W(enumC32503FMv, EnumC32503FMv.A02);
        if (str != null) {
            ECI.A1S(c1cpA0g, str, this.A00.A01());
        }
        c1cpA0g.A1i = c34181GBe.A0M;
        c1cpA0g.A1w = c34181GBe.A0P;
        return ECF.A11(c1cpA0g);
    }
}
