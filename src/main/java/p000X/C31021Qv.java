package p000X;

import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.base.Preconditions;

/* renamed from: X.1Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C31021Qv implements EventBuilder {
    public static final ThreadLocal A04 = new ThreadLocal();
    public C4ET A00;
    public C0FE A01;
    public QuickEventImpl A02;
    public InterfaceC89454Ff A03;

    @Override // com.facebook.quicklog.EventBuilder
    public boolean isSampled() {
        return true;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public void report() {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            InterfaceC89454Ff interfaceC89454Ff = this.A03;
            if (interfaceC89454Ff != null) {
                interfaceC89454Ff.BT1(quickEventImpl.mMarkerId);
            }
            C4ET c4et = this.A00;
            if (c4et == null) {
                Preconditions.checkNotNull(c4et);
                throw C0RU.createAndThrow();
            }
            c4et.Cv5(this.A01, this.A02);
        }
        this.A02 = null;
        this.A00 = null;
        A04.set(this);
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder setActionId(short s) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A0L = s;
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder setLevel(int i) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A00 = i;
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, boolean z) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A05(str, z);
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, String str2) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A8W(str, str2);
        return this;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, long j) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A8V(str, j);
        return this;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, int i) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A04(str, i);
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, long[] jArr) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A08(str, jArr);
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, double d) {
        QuickEventImpl quickEventImpl = this.A02;
        if (quickEventImpl != null) {
            quickEventImpl.A03(str, d);
            return this;
        }
        Preconditions.checkNotNull(quickEventImpl);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, double[] dArr) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A06(str, dArr);
        return this;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, int[] iArr) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A07(str, iArr);
        return this;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, String[] strArr) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A8X(str, strArr);
        return this;
    }

    @Override // com.facebook.quicklog.EventBuilder
    public EventBuilder annotate(String str, boolean[] zArr) {
        QuickEventImpl quickEventImpl = this.A02;
        Preconditions.checkNotNull(quickEventImpl);
        quickEventImpl.A09(str, zArr);
        return this;
    }
}
