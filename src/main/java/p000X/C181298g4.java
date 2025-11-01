package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.user.model.User;
import java.util.Map;

/* renamed from: X.8g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181298g4 extends C0JW {
    public final long A00;
    public final Message A01;
    public final Message A02;
    public final Message A03;
    public final Message A04;
    public final Message A05;
    public final Message A06;
    public final Message A07;
    public final Message A08;
    public final Message A09;
    public final User A0A;
    public final Long A0B;
    public final Map A0C;
    public final Map A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C181298g4(Message message, Message message2, Message message3, Message message4, Message message5, Message message6, Message message7, Message message8, Message message9, User user, Long l, Map map, Map map2, long j, boolean z, boolean z2) {
        this.A0A = user;
        this.A03 = message;
        this.A0B = l;
        this.A08 = message2;
        this.A09 = message3;
        this.A04 = message4;
        this.A05 = message5;
        this.A01 = message6;
        this.A06 = message7;
        this.A02 = message8;
        this.A07 = message9;
        this.A00 = j;
        this.A0D = map;
        this.A0C = map2;
        this.A0F = z;
        this.A0E = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C181298g4) {
                C181298g4 c181298g4 = (C181298g4) obj;
                if (!C24750yX.areEqual(this.A0A, c181298g4.A0A) || !C24750yX.areEqual(this.A03, c181298g4.A03) || !C24750yX.areEqual(this.A0B, c181298g4.A0B) || !C24750yX.areEqual(this.A08, c181298g4.A08) || !C24750yX.areEqual(this.A09, c181298g4.A09) || !C24750yX.areEqual(this.A04, c181298g4.A04) || !C24750yX.areEqual(this.A05, c181298g4.A05) || !C24750yX.areEqual(this.A01, c181298g4.A01) || !C24750yX.areEqual(this.A06, c181298g4.A06) || !C24750yX.areEqual(this.A02, c181298g4.A02) || !C24750yX.areEqual(this.A07, c181298g4.A07) || this.A00 != c181298g4.A00 || !C24750yX.areEqual(this.A0D, c181298g4.A0D) || !C24750yX.areEqual(this.A0C, c181298g4.A0C) || this.A0F != c181298g4.A0F || this.A0E != c181298g4.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A0C, AnonymousClass002.A03(this.A0D, AnonymousClass002.A01(this.A00, ((((((((((((((((((((AnonymousClass001.A00(this.A0A) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A07)) * 31))), this.A0F), this.A0E);
    }
}
