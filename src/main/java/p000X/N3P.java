package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class N3P {
    public long A00;
    public long A01;
    public Bundle A02;
    public OW4 A03;
    public BugReportExtraData A04;
    public ThreadKey A06;
    public C4H4 A07;
    public Optional A08;
    public ImmutableSet A09;
    public ImmutableSet A0A;
    public BugReportAttachment A0B;
    public Boolean A0C;
    public Boolean A0D;
    public Long A0E;
    public Long A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public WeakReference A0O;
    public ArrayList A0P;
    public List A0Q;
    public List A0R;
    public List A0S;
    public Map A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public WeakReference A0N = AbstractC93734aB.A1C(null);
    public FN1 A05 = FN1.A08;

    public N3P() {
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        this.A09 = regularImmutableSet;
        this.A0A = regularImmutableSet;
        this.A08 = Absent.INSTANCE;
        this.A0R = AnonymousClass001.A0t();
        this.A0Q = AnonymousClass001.A0t();
        this.A0S = AnonymousClass001.A0t();
        this.A0W = false;
        this.A01 = -1L;
        this.A0V = true;
        this.A0U = false;
        this.A0D = null;
        this.A0T = AnonymousClass001.A0w();
    }

    public void A00(Context context) {
        this.A0N = AbstractC93734aB.A1C(context);
    }

    public void A01(FN1 fn1) {
        Preconditions.checkNotNull(fn1);
        this.A05 = fn1;
    }

    public void A02(boolean z) {
        this.A0D = Boolean.valueOf(z);
    }
}
