package p000X;

import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.GQh */
/* loaded from: classes7.dex */
public final class C34416GQh {
    public static volatile FOP A0H;
    public final FOP A00;
    public final InboxTrackableItem A01;
    public final ThreadKey A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final ImmutableMap A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final Set A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C34416GQh(FOP fop, InboxTrackableItem inboxTrackableItem, ThreadKey threadKey, ImmutableList immutableList, ImmutableList immutableList2, ImmutableMap immutableMap, String str, String str2, String str3, String str4, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A00 = fop;
        C2N6.A07(str, "entryPoint");
        this.A06 = str;
        this.A01 = inboxTrackableItem;
        this.A0B = z;
        this.A0C = z2;
        this.A0D = z3;
        this.A0E = z4;
        this.A0F = z5;
        C2N6.A07(str2, "roomCreatorId");
        this.A07 = str2;
        this.A08 = str3;
        this.A03 = immutableList;
        this.A09 = str4;
        this.A04 = immutableList2;
        C2N6.A07(immutableMap, "roomsInvitedNotJoinedUserActionsMap");
        this.A05 = immutableMap;
        this.A0G = z6;
        this.A02 = threadKey;
        this.A0A = Collections.unmodifiableSet(set);
    }

    public static void A00(C209149wt c209149wt, C185128nE c185128nE, C34416GQh c34416GQh, String str) {
        c209149wt.A04 = str;
        c209149wt.A03 = c34416GQh.A02();
        c185128nE.A03(new C209619xx(c209149wt));
    }

    public static boolean A01(C35465Gsm c35465Gsm) {
        return c35465Gsm.B0k().A0G.A0E;
    }

    public FOP A02() {
        if (this.A0A.contains("actionsSource")) {
            return this.A00;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = FOP.A01;
                }
            }
        }
        return A0H;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C34416GQh) {
                C34416GQh c34416GQh = (C34416GQh) obj;
                if (A02() != c34416GQh.A02() || !C24750yX.areEqual(this.A06, c34416GQh.A06) || !C24750yX.areEqual(this.A01, c34416GQh.A01) || this.A0B != c34416GQh.A0B || this.A0C != c34416GQh.A0C || this.A0D != c34416GQh.A0D || this.A0E != c34416GQh.A0E || this.A0F != c34416GQh.A0F || !C24750yX.areEqual(this.A07, c34416GQh.A07) || !C24750yX.areEqual(this.A08, c34416GQh.A08) || !C24750yX.areEqual(this.A03, c34416GQh.A03) || !C24750yX.areEqual(this.A09, c34416GQh.A09) || !C24750yX.areEqual(this.A04, c34416GQh.A04) || !C24750yX.areEqual(this.A05, c34416GQh.A05) || this.A0G != c34416GQh.A0G || !C24750yX.areEqual(this.A02, c34416GQh.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A09, C2N6.A04(this.A03, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A04(this.A06, AbstractC165647oU.A08(A02()) + 31)), this.A0B), this.A0C), this.A0D), this.A0E), this.A0F))))))), this.A0G));
    }
}
