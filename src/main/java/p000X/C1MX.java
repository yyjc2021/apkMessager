package p000X;

/* renamed from: X.1MX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1MX extends C63082tI {
    public static C1MV A01;
    public static C1MX A02;
    public C06T A00;

    @Override // p000X.C63082tI
    public C06T A07() {
        C06T c06t = this.A00;
        if (c06t != null) {
            return c06t;
        }
        C06T c06tA02 = A01.A0L.A02();
        this.A00 = c06tA02;
        return c06tA02;
    }

    @Override // p000X.C63082tI
    public void A09() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sbA0k.append("SampledOutEvent is logged: ");
            AnonymousClass001.A1H(sbA0k, stackTraceElement);
            sbA0k.append("\n");
        }
        C18960nH.A0G("SampledOutEventBuilder", sbA0k.toString());
        this.A00 = null;
    }

    @Override // p000X.C63082tI
    public void A0A(long j) {
    }

    @Override // p000X.C63082tI
    public void A0B(String str, Boolean bool) {
    }

    @Override // p000X.C63082tI
    public void A0C(String str, Number number) {
    }

    @Override // p000X.C63082tI
    public void A0D(String str, String str2) {
    }

    @Override // p000X.C63082tI
    public boolean A0F() {
        return false;
    }
}
