package p000X;

import android.content.Context;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2a7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53572a7 {
    public static final String A00(Context context, EnumC53342Zk enumC53342Zk, ImmutableList immutableList, CharSequence charSequence, boolean z, boolean z2) {
        long j;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(enumC53342Zk, 5);
        StringBuilder sb = new StringBuilder();
        if (charSequence != null) {
            A01(charSequence, sb);
        }
        if (z && immutableList != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                A01(AnonymousClass001.A0h(it), sb);
            }
        }
        if (enumC53342Zk != EnumC53342Zk.A0G && z2) {
            String strA0t = null;
            C5GN c5gn = (C5GN) C1Y5.A00("com_facebook_mig_profileimage_plugins_interfaces_badge_BadgeInterfaceSpec", "Badge", new Object[]{C1BN.A05(context)});
            String string = enumC53342Zk.toString();
            C5GO c5go = c5gn.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c5go.A0L;
            c1ye.A05("mig.profileimage.badge.BadgeInterfaceSpec", "getBadgeContentDescription");
            try {
                try {
                    try {
                        if (string.equals("ACTIVE_NOW") && C5GO.A03(c5go)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.presence.badge.active.ActiveNowBadgeImplementation", "getBadgeContentDescription");
                            strA0t = C18N.A0t(context, 2132017900);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        } else if (string.equals("TINCAN") && C5GO.A09(c5go)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(1362), "getBadgeContentDescription");
                            strA0t = C18N.A0t(context, 2132034600);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        } else if (string.equals("FACEBOOK_APP") && C5GO.A00(c5go)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(1349), "getBadgeContentDescription");
                            strA0t = C18N.A0t(context, 2132022451);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        } else if (string.equals("INSTAGRAM_APP") && C5GO.A01(c5go)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(1350), "getBadgeContentDescription");
                            strA0t = C18N.A0t(context, 2132024215);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        } else if (string.equals("REPORTED_USER") && C5GO.A02(c5go)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(1352), "getBadgeContentDescription");
                            strA0t = C18N.A0t(context, 2132031657);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        } else {
                            if (string.equals("UNREAD_REELS") && C5GO.A04(c5go)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04(AbstractC93724aA.A00(1357), "getBadgeContentDescription");
                                strA0t = C18N.A0t(context, 2132034917);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            }
                            c1ye.A00();
                            A01(strA0t, sb);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        }
        String string2 = sb.toString();
        C24750yX.A0C(string2);
        return string2;
    }

    @NeverInline
    public static final void A01(CharSequence charSequence, StringBuilder sb) {
        if (charSequence == null || AbstractC18130li.A0Q(charSequence)) {
            return;
        }
        if (sb.length() > 0) {
            AnonymousClass001.A1G(sb);
        }
        sb.append(charSequence);
    }
}
