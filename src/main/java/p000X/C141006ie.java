package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.6ie */
/* loaded from: classes4.dex */
public final class C141006ie {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public ThreadKey A08;
    public NavigationTrigger A09;
    public MessageDeepLinkInfo A0A;
    public ThreadAndMaybeMessage A0B;
    public ThreadViewMessagesInitParams A0C;
    public FKV A0D;
    public EnumC28021Bz A0E = EnumC28021Bz.A1r;
    public ThreadPreviewParams A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public List A0T;
    public List A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;

    @NeverInline
    public C141006ie() {
    }

    @NeverInline
    public final void A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        this.A08 = threadKey;
    }

    public final void A01(ThreadViewParams threadViewParams) {
        this.A08 = threadViewParams.A08;
        this.A0E = threadViewParams.A0E;
        this.A0C = threadViewParams.A0C;
        this.A09 = threadViewParams.A09;
        this.A0A = threadViewParams.A0A;
        this.A02 = threadViewParams.A02;
        this.A0k = threadViewParams.A0k;
        this.A04 = threadViewParams.A04;
        this.A0Y = threadViewParams.A0Y;
        this.A0X = threadViewParams.A0X;
        this.A0Z = threadViewParams.A0Z;
        this.A0a = threadViewParams.A0a;
        this.A0d = threadViewParams.A0d;
        this.A06 = threadViewParams.A06;
        this.A0D = threadViewParams.A0D;
        this.A0W = threadViewParams.A0W;
        this.A0G = threadViewParams.A0G;
        this.A0F = threadViewParams.A0F;
        this.A0B = threadViewParams.A0B;
        this.A0c = threadViewParams.A0c;
        this.A0P = threadViewParams.A0P;
        this.A0Q = threadViewParams.A0Q;
        this.A07 = threadViewParams.A07;
        this.A0b = threadViewParams.A0b;
        this.A01 = threadViewParams.A01;
        this.A0I = threadViewParams.A0I;
        this.A0J = threadViewParams.A0J;
        this.A0K = threadViewParams.A0K;
        this.A0M = threadViewParams.A0M;
        this.A0L = threadViewParams.A0L;
        this.A0N = threadViewParams.A0N;
        this.A0O = threadViewParams.A0O;
        this.A0U = threadViewParams.A0U;
        this.A0T = threadViewParams.A0T;
        this.A0j = threadViewParams.A0j;
        this.A0S = threadViewParams.A0S;
        this.A0h = threadViewParams.A0h;
        this.A0R = threadViewParams.A0R;
        this.A00 = threadViewParams.A00;
        this.A05 = threadViewParams.A05;
        this.A03 = threadViewParams.A03;
        this.A0e = threadViewParams.A0e;
        this.A0i = threadViewParams.A0i;
        this.A0g = threadViewParams.A0g;
        this.A0H = threadViewParams.A0H;
        this.A0V = threadViewParams.A0V;
    }

    @NeverInline
    public final void A02(EnumC28021Bz enumC28021Bz) {
        C24750yX.A0G(enumC28021Bz, 0);
        this.A0E = enumC28021Bz;
    }
}
