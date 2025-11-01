package p000X;

import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapMedia;
import java.util.List;

/* loaded from: classes6.dex */
public final class BSi extends C0JW {

    /* renamed from: $t */
    public final int f1081$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public BSi(MsgrQuicksnapMedia msgrQuicksnapMedia, CJ2 cj2, String str, String str2, long j) {
        this.f1081$t = 2;
        this.A03 = str;
        this.A00 = j;
        this.A04 = str2;
        this.A01 = msgrQuicksnapMedia;
        this.A02 = cj2;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f1081$t) {
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSi)) {
                    return false;
                }
                BSi bSi = (BSi) obj;
                if (bSi.f1081$t != 1 || !C24750yX.areEqual(this.A03, bSi.A03) || this.A00 != bSi.A00 || !C24750yX.areEqual(this.A04, bSi.A04) || !C24750yX.areEqual(this.A02, bSi.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bSi.A01;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSi)) {
                    return false;
                }
                BSi bSi2 = (BSi) obj;
                if (bSi2.f1081$t != 2 || !C24750yX.areEqual(this.A03, bSi2.A03) || this.A00 != bSi2.A00 || !C24750yX.areEqual(this.A04, bSi2.A04) || !C24750yX.areEqual(this.A01, bSi2.A01)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = bSi2.A02;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return obj2 == obj3;
    }

    public int hashCode() {
        int iA03;
        Object obj;
        switch (this.f1081$t) {
            case 1:
                iA03 = (AnonymousClass001.A04(this.A04, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A03))) + AnonymousClass001.A00(this.A02)) * 31;
                obj = this.A01;
                break;
            case 2:
                iA03 = AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A04, AbstractC22364AkP.A00(this.A00, AbstractC93734aB.A03(this.A03))));
                obj = this.A02;
                break;
            default:
                return super.hashCode();
        }
        return C18N.A07(obj, iA03);
    }

    public String toString() {
        if (this.f1081$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DartsEvent(id=");
        sbA0k.append(this.A01);
        sbA0k.append(", timestamp_ms=");
        sbA0k.append(this.A00);
        sbA0k.append(", target_id=");
        sbA0k.append(this.A03);
        sbA0k.append(AnonymousClass000.A00(89));
        sbA0k.append(this.A02);
        sbA0k.append(", video_id=");
        return AbstractC22360AkL.A0t(this.A04, sbA0k);
    }

    public BSi(Integer num, String str, String str2, List list, int i, long j) {
        this.f1081$t = 3;
        list = (i & 8) != 0 ? null : list;
        str2 = (i & 16) != 0 ? null : str2;
        this.f1081$t = 3;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = j;
        this.A04 = str;
        this.A02 = list;
        this.A03 = str2;
    }

    public BSi(CNQ cnq, Long l, String str, long j) {
        this.f1081$t = 1;
        this.A03 = "community_member_list";
        this.A00 = j;
        this.A04 = str;
        this.A02 = l;
        this.A01 = cnq;
    }
}
