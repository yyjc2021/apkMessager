package p000X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: X.8fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181248fy extends C0JW {
    public final long A00;
    public final Context A01;
    public final InterfaceC182638if A02;
    public final ThreadSummary A03;
    public final MontageBucketInfo A04;
    public final C60Y A05;
    public final MessageDeepLinkInfo A06;
    public final Capabilities A07;
    public final ImmutableList A08;
    public final Collection A09;
    public final List A0A;
    public final List A0B;
    public final Set A0C;
    public final Set A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C181248fy(Context context, InterfaceC182638if interfaceC182638if, ThreadSummary threadSummary, MontageBucketInfo montageBucketInfo, C60Y c60y, MessageDeepLinkInfo messageDeepLinkInfo, Capabilities capabilities, ImmutableList immutableList, Collection collection, List list, List list2, Set set, Set set2, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A01 = context;
        this.A05 = c60y;
        this.A0A = list;
        this.A03 = threadSummary;
        this.A0D = set;
        this.A0F = z;
        this.A0G = z2;
        this.A0B = list2;
        this.A08 = immutableList;
        this.A09 = collection;
        this.A04 = montageBucketInfo;
        this.A0E = z3;
        this.A0J = z4;
        this.A0C = set2;
        this.A02 = interfaceC182638if;
        this.A0I = z5;
        this.A00 = j;
        this.A06 = messageDeepLinkInfo;
        this.A0H = z6;
        this.A07 = capabilities;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C181248fy) {
                C181248fy c181248fy = (C181248fy) obj;
                if (!C24750yX.areEqual(this.A01, c181248fy.A01) || !C24750yX.areEqual(this.A05, c181248fy.A05) || !C24750yX.areEqual(this.A0A, c181248fy.A0A) || !C24750yX.areEqual(this.A03, c181248fy.A03) || !C24750yX.areEqual(this.A0D, c181248fy.A0D) || this.A0F != c181248fy.A0F || this.A0G != c181248fy.A0G || !C24750yX.areEqual(this.A0B, c181248fy.A0B) || !C24750yX.areEqual(this.A08, c181248fy.A08) || !C24750yX.areEqual(this.A09, c181248fy.A09) || !C24750yX.areEqual(this.A04, c181248fy.A04) || this.A0E != c181248fy.A0E || this.A0J != c181248fy.A0J || !C24750yX.areEqual(this.A0C, c181248fy.A0C) || !C24750yX.areEqual(this.A02, c181248fy.A02) || this.A0I != c181248fy.A0I || this.A00 != c181248fy.A00 || !C24750yX.areEqual(this.A06, c181248fy.A06) || this.A0H != c181248fy.A0H || !C24750yX.areEqual(this.A07, c181248fy.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A07, AbstractC56782gY.A01((AnonymousClass002.A01(this.A00, AbstractC56782gY.A01((AnonymousClass002.A03(this.A0C, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A0B, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A0A, AnonymousClass002.A03(this.A05, C18N.A06(this.A01))))), this.A0F), this.A0G)))) + AnonymousClass001.A00(this.A04)) * 31, this.A0E), this.A0J)) + AnonymousClass001.A00(this.A02)) * 31, this.A0I)) + AbstractC93734aB.A02(this.A06)) * 31, this.A0H));
    }
}
