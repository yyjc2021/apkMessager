package p000X;

import android.os.Parcelable;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.iabeventlogging.model.IABLandingPageViewEndedEvent;
import com.facebook.iabeventlogging.model.IABOpenExternalEvent;
import com.facebook.iabeventlogging.model.IABReportStartEvent;
import com.facebook.iabeventlogging.model.IABShareEvent;
import com.facebook.iabeventlogging.model.IABUnifiedEvent;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.N3o */
/* loaded from: classes9.dex */
public final class C48408N3o {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public IabCommonTrait A0P;
    public InterfaceC17960lN A0Q;
    public ZonedValue A0R;
    public ZonePolicy A0S;
    public Boolean A0T;
    public Boolean A0U;
    public Double A0V;
    public Long A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public ArrayList A0e;
    public List A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;

    public static long A00(C48408N3o c48408N3o) {
        return c48408N3o.A0Q.now();
    }

    public IABEvent A01() {
        if (!this.A0g) {
            return IABEvent.A04;
        }
        Parcelable.Creator creator = IABEvent.CREATOR;
        String str = this.A0a;
        long j = this.A0J;
        long jA00 = A00(this);
        ZonedValue zonedValue = this.A0R;
        IabCommonTrait iabCommonTrait = this.A0P;
        List list = this.A0f;
        Long l = this.A0W;
        Double d = this.A0V;
        AbstractC22360AkL.A1N(str, zonedValue);
        IABLandingPageViewEndedEvent iABLandingPageViewEndedEvent = new IABLandingPageViewEndedEvent(MJe.A0J, str, j, jA00);
        iABLandingPageViewEndedEvent.A00 = jA00;
        iABLandingPageViewEndedEvent.A02 = zonedValue;
        iABLandingPageViewEndedEvent.A01 = iabCommonTrait;
        iABLandingPageViewEndedEvent.A05 = list;
        iABLandingPageViewEndedEvent.A04 = l;
        iABLandingPageViewEndedEvent.A03 = d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iABLandingPageViewEndedEvent;
    }

    public IABEvent A02(MJR mjr, Integer num, String str) {
        if (!this.A0g) {
            return IABEvent.A04;
        }
        long jA00 = A00(this);
        return new IABUnifiedEvent(this.A0P, mjr, num, this.A0a, str, this.A0d, this.A0f, jA00, jA00);
    }

    public IABEvent A03(String str) {
        if (!this.A0g) {
            return IABEvent.A04;
        }
        long jA00 = A00(this);
        String str2 = this.A0a;
        String str3 = this.A0X;
        ZonedValue zonedValue = this.A0R;
        IABReportStartEvent iABReportStartEvent = new IABReportStartEvent(MJe.A0W, str2, jA00, jA00);
        iABReportStartEvent.A01 = str3;
        iABReportStartEvent.A00 = zonedValue;
        iABReportStartEvent.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iABReportStartEvent;
    }

    public IABEvent A04(String str) {
        if (!this.A0g) {
            return IABEvent.A04;
        }
        long jA00 = A00(this);
        String str2 = this.A0a;
        String str3 = (String) this.A0R.A01;
        IabCommonTrait iabCommonTrait = this.A0P;
        List list = this.A0f;
        IABShareEvent iABShareEvent = new IABShareEvent(MJe.A0Y, str2, jA00, jA00);
        iABShareEvent.A02 = str3;
        iABShareEvent.A01 = str;
        iABShareEvent.A00 = iabCommonTrait;
        iABShareEvent.A03 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iABShareEvent;
    }

    public IABEvent A05(String str, String str2) {
        if (!this.A0g) {
            return IABEvent.A04;
        }
        long jA00 = A00(this);
        String str3 = this.A0a;
        IabCommonTrait iabCommonTrait = this.A0P;
        List list = this.A0f;
        IABOpenExternalEvent iABOpenExternalEvent = new IABOpenExternalEvent(MJe.A0N, str3, jA00, jA00);
        iABOpenExternalEvent.A01 = str;
        iABOpenExternalEvent.A02 = str2;
        iABOpenExternalEvent.A00 = iabCommonTrait;
        iABOpenExternalEvent.A03 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iABOpenExternalEvent;
    }
}
