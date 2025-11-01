package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;

/* loaded from: classes5.dex */
public final class AVU implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMentionsSearchController$2";
    public final /* synthetic */ C2NJ A00;
    public final /* synthetic */ C137666ce A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ ListenableFuture A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ Locale A06;

    public AVU(C2NJ c2nj, C137666ce c137666ce, ThreadSummary threadSummary, ImmutableList immutableList, ListenableFuture listenableFuture, String str, Locale locale) {
        this.A01 = c137666ce;
        this.A06 = locale;
        this.A05 = str;
        this.A03 = immutableList;
        this.A00 = c2nj;
        this.A02 = threadSummary;
        this.A04 = listenableFuture;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        boolean z2;
        boolean zStartsWith;
        IYH iyh;
        ImmutableList.Builder builder = ImmutableList.builder();
        C137666ce c137666ce = this.A01;
        C137656cd c137656cd = c137666ce.A06;
        Locale locale = this.A06;
        String str = this.A05;
        C137606cY c137606cY = c137656cd.A00;
        builder.addAll(C137606cY.A02(c137606cY, c137606cY.A0D, str, locale).build());
        builder.addAll(C137606cY.A02(c137606cY, c137606cY.A0F, str, locale).build());
        C4GG it = this.A03.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            C2NJ c2nj = this.A00;
            ThreadSummary threadSummary = this.A02;
            String strA0E = c2nj.A0E(threadSummary, userA0Z.A0n.f3830id);
            String str2 = userA0Z.A1b;
            if (AbstractC29281Ij.A09(str2) || !AbstractC52392Tx.A03(threadSummary)) {
                z = false;
            } else {
                strA0E = str2;
                z = true;
            }
            if (userA0Z.A0C()) {
                strA0E = userA0Z.A1S;
            }
            C24750yX.A0G(str, 0);
            String strA18 = C24750yX.A0W("@", 1, str) ? AbstractC93734aB.A18(str, 1) : str;
            if (userA0Z.A02() != C2MA.NOT_BLOCKED) {
                z2 = ((GLG) c137666ce.A03.get()).A01();
            }
            C24750yX.A0G(locale, 3);
            if (z2) {
                if (strA0E != null) {
                    zStartsWith = AbstractC93734aB.A1B(locale, strA0E).equals(strA18);
                    if (!zStartsWith) {
                        iyh = new IYH(userA0Z, strA0E, false);
                    }
                }
                if (z) {
                    iyh = new IYH(userA0Z, strA0E, true);
                }
            } else {
                if (strA0E != null) {
                    zStartsWith = AbstractC93734aB.A1B(locale, strA0E).startsWith(strA18);
                    if (!zStartsWith) {
                    }
                }
                if (z) {
                }
            }
            builder.add((Object) iyh);
        }
        builder.addAll(C137606cY.A02(c137606cY, c137606cY.A0E, str, locale).build());
        C18N.A14(c137666ce.A05).execute(new RunnableC21565ARp(this, builder.build()));
    }
}
