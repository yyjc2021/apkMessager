package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.8pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186338pp extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f413$t = 1;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C186338pp(InterfaceC1519178w interfaceC1519178w, C139816gW c139816gW, List list) {
        C24750yX.A0J(interfaceC1519178w, list);
        this.A02 = c139816gW;
        this.A01 = interfaceC1519178w;
        this.A00 = list;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "RTC_VIDEO_CALL";
            case 2:
                return "RTC_MISSED_AUDIO_CALL";
            case 3:
                return "RTC_MISSED_VIDEO_CALL";
            case 4:
                return "RTC_GROUP_AUDIO_CALL";
            case 5:
                return "RTC_GROUP_VIDEO_CALL";
            case 6:
                return "RTC_MISSED_GROUP_AUDIO_CALL";
            case 7:
                return "RTC_MISSED_GROUP_VIDEO_CALL";
            case 8:
                return "RTC_ONGOING_AUDIO_CALL";
            case 9:
                return "RTC_ONGOING_VIDEO_CALL";
            default:
                return "RTC_AUDIO_CALL";
        }
    }

    public boolean equals(Object obj) {
        C186338pp c186338pp;
        if (this.f413$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186338pp)) {
                return false;
            }
            c186338pp = (C186338pp) obj;
            if (c186338pp.f413$t != 1 || !C24750yX.areEqual(this.A02, c186338pp.A02)) {
                return false;
            }
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186338pp)) {
                return false;
            }
            c186338pp = (C186338pp) obj;
            if (c186338pp.f413$t != 0 || this.A02 != c186338pp.A02) {
                return false;
            }
        }
        return C24750yX.areEqual(this.A01, c186338pp.A01) && C24750yX.areEqual(this.A00, c186338pp.A00);
    }

    public int hashCode() {
        int iHashCode;
        if (this.f413$t != 0) {
            iHashCode = AnonymousClass002.A03(this.A01, AnonymousClass001.A00(this.A02) * 31);
        } else {
            Integer num = (Integer) this.A02;
            iHashCode = (((A00(num).hashCode() + num.intValue()) * 31) + this.A01.hashCode()) * 31;
        }
        return iHashCode + this.A00.hashCode();
    }

    public String toString() {
        if (this.f413$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XmaCallMetadata(xmaCallContentType=");
        Integer num = (Integer) this.A02;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", threadKey=");
        sbA0k.append(this.A01);
        sbA0k.append(", participantIds=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C186338pp(ThreadKey threadKey, ImmutableList immutableList, Integer num) {
        this.A02 = num;
        this.A01 = threadKey;
        this.A00 = immutableList;
    }
}
