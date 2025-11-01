package p000X;

import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import dalvik.annotation.optimization.NeverInline;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.K4q */
/* loaded from: classes8.dex */
public abstract class AbstractC42362K4q implements InterfaceC17310kC {
    public C1P1 A00;
    public InterfaceC17310kC A01;
    public String A02;
    public SimpleDateFormat A03;

    @NeverInline
    public static C39705ItX A00(Object obj) {
        C24750yX.A0G(obj, 0);
        return C39705ItX.A00;
    }

    private final String A01(String str) {
        String strA0k;
        String str2 = this.A02;
        return (str2 == null || (strA0k = AbstractC10760Rg.A0k(str2, ": ", str)) == null) ? str : strA0k;
    }

    public static void A02(AbstractC42362K4q abstractC42362K4q, Object obj, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        abstractC42362K4q.mo3i(str2, sb.toString());
    }

    @NeverInline
    public static void A03(AbstractC42362K4q abstractC42362K4q, Object obj, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        abstractC42362K4q.mo0d(str2, sb.toString());
    }

    public static void A04(AbstractC42362K4q abstractC42362K4q, String str, String str2, StringBuilder sb) {
        sb.append(str);
        abstractC42362K4q.mo1e(str2, sb.toString());
    }

    public static void A05(AbstractC42362K4q abstractC42362K4q, String str, String str2, StringBuilder sb) {
        sb.append(str);
        abstractC42362K4q.mo3i(str2, sb.toString());
    }

    public static void A06(AbstractC42362K4q abstractC42362K4q, String str, String str2, StringBuilder sb) {
        sb.append(str);
        abstractC42362K4q.mo0d(str2, sb.toString());
    }

    @NeverInline
    public static void A07(AbstractC42362K4q abstractC42362K4q, String str, String str2, StringBuilder sb, Throwable th) {
        sb.append(str);
        abstractC42362K4q.mo2e(str2, sb.toString(), th);
    }

    public static void A08(AbstractC42362K4q abstractC42362K4q, String str, StringBuilder sb) {
        sb.append(str);
        abstractC42362K4q.mo3i(ConstellationAuthentication.TAG, sb.toString());
    }

    private final void A09(String str, String str2, String str3) {
        StringBuilder sbA0n = AnonymousClass001.A0n(this.A03.format(new Date()));
        sbA0n.append(" - ");
        sbA0n.append(str);
        sbA0n.append('/');
        sbA0n.append(str2);
        String strA0n = C18P.A0n(": ", str3, sbA0n);
        synchronized (this) {
            this.A00.A04(strA0n);
        }
    }

    @Override // p000X.InterfaceC17310kC
    public int B0a() {
        return C18960nH.A01.B0a();
    }

    @Override // p000X.InterfaceC17310kC
    public boolean BYv(int i) {
        return this.A01.BYv(i);
    }

    @Override // p000X.InterfaceC17310kC
    public void Bep(int i, String str, String str2) {
        C18P.A1I(str, str2);
        this.A01.Bep(i, A01(str), str2);
        A09(String.valueOf(i), A01(str), str2);
    }

    @Override // p000X.InterfaceC17310kC
    public void D1O(int i) {
        C18960nH.A00(i);
    }

    @Override // p000X.InterfaceC17310kC
    public void DMl(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.DMl(A01(str), str2);
        A09("WTF", A01(str), str2);
    }

    @Override // p000X.InterfaceC17310kC
    public void DMm(String str, String str2, Throwable th) {
        AbstractC93764aE.A13(str, str2, th);
        this.A01.DMm(A01(str), str2, th);
        A09("WTF", A01(str), AbstractC10760Rg.A0k(str2, " - ", AbstractC22810u3.A00(th)));
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: d */
    public void mo0d(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.mo0d(A01(str), str2);
        A09("D", A01(str), str2);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: e */
    public void mo2e(String str, String str2, Throwable th) {
        AbstractC93764aE.A13(str, str2, th);
        this.A01.mo2e(A01(str), str2, th);
        A09("E", A01(str), AbstractC10760Rg.A0k(str2, " - ", AbstractC22810u3.A00(th)));
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: i */
    public void mo3i(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.mo3i(A01(str), str2);
        A09("I", A01(str), str2);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: w */
    public void mo5w(String str, String str2, Throwable th) {
        AbstractC93764aE.A13(str, str2, th);
        this.A01.mo5w(A01(str), str2, th);
        A09("W", A01(str), AbstractC10760Rg.A0k(str2, " - ", AbstractC22810u3.A00(th)));
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: e */
    public void mo1e(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.mo1e(A01(str), str2);
        A09("E", A01(str), str2);
    }

    @Override // p000X.InterfaceC17310kC
    /* renamed from: w */
    public void mo4w(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.mo4w(A01(str), str2);
        A09("W", A01(str), str2);
    }
}
