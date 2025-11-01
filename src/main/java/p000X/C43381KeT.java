package p000X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43381KeT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2549$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43381KeT(Object obj, int i, Object obj2, int i2, int i3) {
        super(0);
        this.f2549$t = i3;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008f, code lost:
    
        r3 = r7.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0092, code lost:
    
        if (r3 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        r2 = r5.A0T;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
    
        r2 = r5.A0V;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a2, code lost:
    
        if (p000X.AbstractC22359AkK.A1a(r2) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
    
        r6.mo3i(r4, p000X.AbstractC10760Rg.A0C(r3, r3, "No more ", " link leases, disconnecting "));
        p000X.AbstractC22355AkG.A1W(r2, false);
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object next;
        C194999Ho c194999HoA00;
        ArrayList arrayList;
        C0WC c0wc;
        Object objA0g;
        C0WC c0wc2;
        C0WC c0wc3;
        switch (this.f2549$t) {
            case 0:
                InterfaceC09250Jq interfaceC09250JqACl = ((C70403Kv) this.A03).A00.ACl("create_scaled_bitmap_error", 794504198);
                Throwable th = (Throwable) this.A02;
                if (th != null) {
                    interfaceC09250JqACl.CxF(th);
                }
                interfaceC09250JqACl.A8a("image_width", this.A01);
                interfaceC09250JqACl.A8a("image_height", this.A00);
                interfaceC09250JqACl.report();
                break;
            case 1:
                IR4 ir4 = (IR4) this.A03;
                C479229a c479229a = (C479229a) this.A02;
                int i = this.A00;
                int i2 = this.A01;
                GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                gradientDrawableA0Q.setColor(i);
                gradientDrawableA0Q.setStroke(AbstractC165617oR.A02(c479229a, ir4.A00), i2);
                gradientDrawableA0Q.setCornerRadius(AbstractC165637oT.A05(c479229a, 18.0d));
                return gradientDrawableA0Q;
            case 2:
                C42895KPv c42895KPv = (C42895KPv) this.A03;
                Object obj = c42895KPv.A04;
                Object obj2 = c42895KPv.A05;
                UUID uuid = (UUID) this.A02;
                int i3 = this.A01;
                int i4 = this.A00;
                synchronized (obj) {
                    synchronized (obj2) {
                        C41877Jqx c41877Jqx = c42895KPv.A0G;
                        long jA0F = AbstractC36436HSr.A0F(uuid);
                        IFF iffB02 = c42895KPv.B02();
                        UUID uuid2 = (UUID) iffB02.A02;
                        int i5 = iffB02.A00;
                        C18P.A1J(uuid, uuid2);
                        C41877Jqx.A02(EnumC40071Izl.LINK_LEASE_RELEASE, c41877Jqx, uuid2, uuid, i5, i3, jA0F);
                        C39705ItX c39705ItX = C39705ItX.A00;
                        String str = c42895KPv.A06;
                        c39705ItX.mo3i(str, AbstractC10760Rg.A0i("Disposing of a ", " link lease, since either `dispose()` was called, or it was garbage collected since there is no-longer a strong reference to the lease", i3));
                        Map map = c42895KPv.A07;
                        C42890KPp c42890KPp = (C42890KPp) map.remove(uuid);
                        if (c42890KPp != null) {
                            c42895KPv.A0N.A00(EnumC39757IuQ.A03, uuid, i3, i4);
                            Iterator itA0u = C18O.A0u(map);
                            while (true) {
                                if (itA0u.hasNext()) {
                                    next = itA0u.next();
                                    if (((C42890KPp) next).A01 == c42890KPp.A01) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            if (next == null) {
                                int i6 = c42890KPp.A01;
                                if (i6 != 1) {
                                    C0WC c0wc4 = c42895KPv.A0i;
                                    ArrayList arrayListA0z = AbstractC36438HSt.A0z(c0wc4);
                                    arrayListA0z.add(C42891KPq.A00(uuid, C43737KkL.A00, i4));
                                    c0wc4.D60(arrayListA0z);
                                    c42895KPv.A0j.D60(null);
                                    c0wc3 = c42895KPv.A0A;
                                } else {
                                    C0WC c0wc5 = c42895KPv.A0h;
                                    ArrayList arrayListA0z2 = AbstractC36438HSt.A0z(c0wc5);
                                    arrayListA0z2.add(C42891KPq.A00(uuid, C43736KkK.A00, i4));
                                    c0wc5.D60(arrayListA0z2);
                                    c42895KPv.A0g.D60(null);
                                    c0wc3 = c42895KPv.A09;
                                }
                                if (AbstractC22359AkK.A1a(c0wc3)) {
                                    c39705ItX.mo3i(str, AbstractC10760Rg.A0C(i6, i6, "No more ", " link leases, disconnecting "));
                                    c0wc2 = c0wc3;
                                    objA0g = C18N.A0g();
                                }
                            } else {
                                int i7 = c42890KPp.A01;
                                c39705ItX.mo3i(str, AbstractC10760Rg.A0D(i7, " has more link lease requests"));
                                if (i7 != 1) {
                                    c39705ItX.mo3i(str, "Add MWA WiFi lease to the flow. Collector to dispose.");
                                    C0WC c0wc6 = c42895KPv.A0i;
                                    ArrayList arrayListA0z3 = AbstractC36438HSt.A0z(c0wc6);
                                    c194999HoA00 = C42891KPq.A00(uuid, C43735KkJ.A00, i4);
                                    c0wc = c0wc6;
                                    arrayList = arrayListA0z3;
                                } else {
                                    c39705ItX.mo3i(str, "Add MWA BTC lease to the flow. Collector to dispose.");
                                    C0WC c0wc7 = c42895KPv.A0h;
                                    ArrayList arrayListA0z4 = AbstractC36438HSt.A0z(c0wc7);
                                    c194999HoA00 = C42891KPq.A00(uuid, C43734KkI.A00, i4);
                                    c0wc = c0wc7;
                                    arrayList = arrayListA0z4;
                                }
                                arrayList.add(c194999HoA00);
                                c0wc2 = c0wc;
                                objA0g = arrayList;
                            }
                            c0wc2.D60(objA0g);
                        }
                    }
                    break;
                }
            case 3:
                C42894KPu c42894KPu = (C42894KPu) this.A03;
                Object obj3 = c42894KPu.A0G;
                UUID uuid3 = (UUID) this.A02;
                int i8 = this.A01;
                int i9 = this.A00;
                synchronized (obj3) {
                    C41877Jqx c41877Jqx2 = c42894KPu.A08;
                    long jA0F2 = AbstractC36436HSr.A0F(uuid3);
                    IFF iffB022 = c42894KPu.B02();
                    UUID uuid4 = (UUID) iffB022.A02;
                    int i10 = iffB022.A00;
                    C18P.A1J(uuid3, uuid4);
                    C41877Jqx.A02(EnumC40071Izl.LINK_LEASE_RELEASE, c41877Jqx2, uuid4, uuid3, i10, i8, jA0F2);
                    C39705ItX c39705ItX2 = C39705ItX.A00;
                    String str2 = c42894KPu.A03;
                    c39705ItX2.mo3i(str2, AbstractC10760Rg.A0i("Disposing of a ", " link lease, since either `dispose()` was called, or it was garbage collected since there is no-longer a strong reference to the lease", i8));
                    Map map2 = c42894KPu.A0L;
                    C42890KPp c42890KPp2 = (C42890KPp) map2.remove(uuid3);
                    if (c42890KPp2 != null) {
                        c42894KPu.A0D.A00(EnumC39757IuQ.A03, uuid3, i8, i9);
                        Iterator itA0u2 = C18O.A0u(map2);
                        while (true) {
                            if (!itA0u2.hasNext()) {
                                break;
                            } else {
                                Object next2 = itA0u2.next();
                                if (((C42890KPp) next2).A01 == c42890KPp2.A01) {
                                    if (next2 == null) {
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                String str3 = ((C43264Kbt) this.A03).A00;
                CharSequence charSequence = (CharSequence) this.A02;
                int i11 = this.A01;
                return AbstractC10760Rg.A0x("Expected ", str3, " but got ", AbstractC22356AkH.A0u(charSequence, i11, this.A00 + i11 + 1));
        }
        return C0Es.A00;
    }
}
